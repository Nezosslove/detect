package com.gdctjt.backstage.core.minio;

import io.minio.MinioClient;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author liujing
 * @Description: TODO
 * @date 2019/7/27 17:01
 */
@Data
@Configuration
public class MinioConfig
{

	@Value("${minio.endpoint}")
	private String endpoint;
	@Value("${minio.intranetEndpoint}")
	private String intranetEndpoint;
	@Value("${minio.mdbEndpoint}")
	private String mdbEndpoint;
	@Value("${minio.accessKey}")
	private String accessKey;
	@Value("${minio.secretKey}")
	private String secretKey;
	@Value("${minio.bucketName.default}")
	private String bucketName;
	@Value("${minio.bucketName.mdb}")
	private String mdbBucketName;

	@Bean
	public MinioClient minioClient() throws Exception
	{
		return new MinioClient(endpoint, accessKey, secretKey);
	}

	@Bean
	public MinioClient intranetMinioClient() throws Exception
	{
		return new MinioClient(intranetEndpoint,accessKey,secretKey);
	}

	@Bean
	public MinioClient mdbMinioClient() throws Exception
	{
		return new MinioClient(mdbEndpoint,accessKey,secretKey);
	}
}
