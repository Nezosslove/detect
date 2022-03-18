package com.gdctjt.core.repeatsubmit;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.redis.util.RedisUtil;
import javax.servlet.http.HttpServletRequest;

@Aspect
@Component
public class RepeatSubmitAspect {

	private static final Logger LOGGER = LoggerFactory.getLogger(RepeatSubmitAspect.class);

	@Autowired
	private RedisUtil redisUtil;

	@Around("within(@org.springframework.web.bind.annotation.RestController *) && @annotation(RepeatSubmit)")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
		int lockSeconds = 10;
        HttpServletRequest request = Util.request.getRequest();
        String token = request.getHeader("token");
        String path = request.getServletPath();
        String key = getKey(token, path);
        boolean isSuccess = redisUtil.tryLock(key, token, lockSeconds);
        LOGGER.info("tryLock key = [{}]", key);
        if (isSuccess) {
            LOGGER.info("tryLock success, key = [{}]", key);
            // 获取锁成功
            Object result;
            try {
                // 执行进程
                result = pjp.proceed();
            } finally {
                // 解锁
            	redisUtil.unlock(key, token);
                LOGGER.info("releaseLock success, key = [{}]", key);
            }
            return result;
        } else {
            // 获取锁失败，认为是重复提交的请求
            LOGGER.info("tryLock fail, key = [{}]", key);
            return new RestResult<String>(RestCode.REPEAT_SUBMIT.getCode(), RestCode.REPEAT_SUBMIT.getMessage());
        }
    }

	private String getKey(String token, String path) {
		return "REPEAT_SUBMIT" + token + path;
	}
}
