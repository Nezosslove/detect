package com.gdctjt.upload.upload.minio;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.upload.base.service.UploadService;
import io.minio.MinioClient;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Query;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.List;

/**
 * 附件信息service
 * 
 * @author yekuncai
 * @date 2019-08-19 15:37:54
 */
@Service
@Slf4j
public class MinioService extends UploadService<Minio> implements IMinioService {

	@Resource
	private EntityManagerFactory entityManagerFactory;
	@Autowired
	private MinioClient minioClient;

	@SuppressWarnings("unchecked")
	@Override
	public List<Minio> findBySessionId(String sessionId) {
		String sessionIds = "";
		String[] split = sessionId.split(",");
		for (String id : split) {
			sessionIds += "'" + id + "',";
		}
		sessionIds = sessionIds.substring(0, sessionIds.length()-1);
		String condition = " from Minio where delFlag=:delFlag and sessionId in (" + sessionIds + ") order by createDate Desc ";
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		entityManager.getTransaction().begin();
		Query listQuery = entityManager.createQuery(condition);
		listQuery.setParameter(Constant.entity.FIELD_DELFLAG, Constant.entity.YES);
		List<Minio> list = listQuery.getResultList();
		entityManager.getTransaction().commit();
		entityManager.close();
		return list;
	}

	@Override
	public byte[] getDownloadByte(String bucketName, String objectName, Integer expires) {
		byte[] byteArray = null;
		try {
			// 获取原始文件内容
			String url = minioClient.presignedGetObject(bucketName, objectName, 60 * 60 * 24);
			CloseableHttpClient httpclient = HttpClients.createDefault();
			HttpGet httpGet = new HttpGet(url);
			CloseableHttpResponse response = httpclient.execute(httpGet);
			HttpEntity httpEntity = response.getEntity();
			InputStream fis = httpEntity.getContent();
			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			byte[] cache = new byte[1024];
			int n;
			while ((n = fis.read(cache)) != -1) {
				bos.write(cache, 0, n);
			}
			fis.close();
			bos.close();
			byteArray = bos.toByteArray();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return byteArray;
	}
}
