package com.gdctjt.backstage.testdetect.videorecordermanager;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

/**
 * 录像机管理
 * @author xiaoqiang
 * @date 2023年5月12日
 */
@Repository
public interface VideoRecorderManagerRepository extends IBaseRepository<VideoRecorderManager, String>
{
	
}
