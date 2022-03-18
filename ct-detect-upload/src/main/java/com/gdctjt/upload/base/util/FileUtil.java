package com.gdctjt.upload.base.util;

import lombok.extern.slf4j.Slf4j;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.codec.digest.DigestUtils;

import com.gdctjt.upload.upload.chunk.Chunk;

/**
 * 文件上传工具类
 * 
 * @author chenguang
 * @date 2019-09-14 12:58:23
 */
@Slf4j
public class FileUtil
{
	public static String generatePath(String uploadFolder, Chunk chunk)
	{
		StringBuilder sb = new StringBuilder();
		sb.append(uploadFolder).append("/").append(chunk.getIdentifier()).append("/").append(chunk.getUserId())
				.append("/").append(chunk.getUniqueId()); // 指定目录/文件md5值/userId/
		// 判断uploadFolder/identifier 路径是否存在，不存在则创建
		if (!Files.isWritable(Paths.get(sb.toString())))
		{
			log.info("path not exist,create path: {}", sb.toString());
			try
			{
				Files.createDirectories(Paths.get(sb.toString()));
			}
			catch (IOException e)
			{
				log.error(e.getMessage(), e);
			}
		}

		return sb.append("/").append(chunk.getIdentifier())
				.append(chunk.getFileName().substring(chunk.getFileName().lastIndexOf("."))).append("-")
				.append(chunk.getChunkNumber()).toString();
	}

	/**
	 * 文件合并
	 *
	 * @param targetFile
	 * @param folder
	 * @throws Exception
	 */
	public static String mergeAndCheckMd5(String targetFile, String folder, String filename) throws Exception
	{
		MessageDigest MD5 = MessageDigest.getInstance("MD5");
		try
		{
			Files.createFile(Paths.get(targetFile));
			Files.list(Paths.get(folder)).filter(path -> !path.getFileName().toString().equals(filename))
					.sorted((o1, o2) ->
					{
						String p1 = o1.getFileName().toString();
						String p2 = o2.getFileName().toString();
						int i1 = p1.lastIndexOf("-");
						int i2 = p2.lastIndexOf("-");
						return Integer.valueOf(p2.substring(i2)).compareTo(Integer.valueOf(p1.substring(i1)));
					}).forEach(path ->
					{
						try
						{
							byte[] buffer = Files.readAllBytes(path);
							// 以追加形式更新md5
							MD5.update(buffer, 0, buffer.length);
							// 以追加的形式写入文件
							Files.write(Paths.get(targetFile), buffer, StandardOpenOption.APPEND);
							// 合并后删除该块
							Files.delete(path);
						}
						catch (IOException e)
						{
							log.error(e.getMessage(), e);
							e.printStackTrace();
						}
					});
		}
		catch (IOException e)
		{
			log.error(e.getMessage(), e);
		}
		return new String(Hex.encodeHex(MD5.digest()));
	}

	/**
	 * 删除文件分块
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-08 16:17:09
	 *       </p>
	 * @param path
	 * @throws Exception
	 *                   </p>
	 */
	public static void deleteChunk(String path) throws Exception
	{
		File file = new File(path);
		if (file.exists())
		{
			Files.list(Paths.get(path)).forEach(path1 ->
			{
				try
				{
					Files.delete(path1);
				}
				catch (Exception e)
				{
					e.printStackTrace();
				}
			});
		}
	}

	/**
	 * 删除文件
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-11 13:39:17
	 *       </p>
	 * @param path
	 * @throws Exception
	 *                   </p>
	 */
	public static void deleteFile(String path) throws Exception
	{
		File file = new File(path);
		deleteAllFilesOfDir(file);
	}

	/**
	 * 删除文件(强制)
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-11 13:37:57
	 *       </p>
	 * @param path
	 *             </p>
	 */
	public static void deleteAllFilesOfDir(File path)
	{
		if (null != path)
		{
			if (!path.exists())
				return;
			if (path.isFile())
			{
				boolean result = path.delete();
				int tryCount = 0;
				while (!result && tryCount++ < 10)
				{
					System.gc(); // 回收资源
					result = path.delete();
				}
			}
			File[] files = path.listFiles();
			if (null != files)
			{
				for (int i = 0; i < files.length; i++)
				{
					deleteAllFilesOfDir(files[i]);
				}
			}
			path.delete();
		}
	}

	/**
	 * 获取路径
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-11 09:20:28
	 *       </p>
	 * @return
	 *         </p>
	 */
	public static String getPath()
	{
		String saveDirectory = System.getProperty("user.dir");
		File saveDirectoryFile = new File(saveDirectory);
		String tmpPath = "";
		try
		{
			tmpPath = saveDirectoryFile.getParentFile().getAbsoluteFile()
					+ "/ct-template-upload/src/main/resources/static/upload";
		}
		catch (Exception e)
		{
			tmpPath = "/data/upload";
		}
		return tmpPath;
	}

	/**
	 * 校验文件分块的md5值
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2021年1月20日下午1:42:10
	 *       </p>
	 * @param chunk
	 * @return
	 * </p>
	 * @throws IOException
	 * @throws FileNotFoundException
	 */
	public static boolean checkChunkMd5(Chunk chunk) throws FileNotFoundException, IOException
	{
		String md5 = DigestUtils.md5Hex(new ByteArrayInputStream(chunk.getFile().getBytes()));
		if (chunk.getChunkIdentifier().equals(md5))
		{
			return true;
		}
		else
		{
			return false;
		}
	}

	/**
	 * 获取一个文件的md5值(可处理大文件)
	 * 
	 * @return md5 value
	 */
	public static String getMD5(InputStream fis)
	{
		try
		{
			MessageDigest MD5 = MessageDigest.getInstance("MD5");
			byte[] buffer = new byte[8192];
			int length;
			while ((length = fis.read(buffer)) != -1)
			{
				MD5.update(buffer, 0, length);
			}
			return new String(Hex.encodeHex(MD5.digest()));
		}
		catch (Exception e)
		{
			e.printStackTrace();
			return null;
		}
		finally
		{
			try
			{
				if (fis != null)
				{
					fis.close();
				}
			}
			catch (IOException e)
			{
				e.printStackTrace();
			}
		}
	}

}
