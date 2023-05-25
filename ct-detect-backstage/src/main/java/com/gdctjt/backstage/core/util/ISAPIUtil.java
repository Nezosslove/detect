package com.gdctjt.backstage.core.util;

import cn.hutool.core.io.FileUtil;
import com.alibaba.fastjson.JSONObject;
import com.gdctjt.backstage.core.entity.HKChanStatusMessage;
import com.gdctjt.backstage.core.entity.HKChanStatusMessage.ChanStatus;
import com.gdctjt.core.utils.Util;

import lombok.extern.slf4j.Slf4j;
import org.apache.http.Header;
import org.apache.http.HttpHeaders;
import org.apache.http.HttpHost;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.AuthCache;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.impl.auth.BasicScheme;
import org.apache.http.impl.client.BasicAuthCache;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * 录像机ISAPI工具类
 * @author leiyunhong
 * @date 2022-09-14 09:12:27
 */
@Slf4j
public class ISAPIUtil
{
    /** 获取接口的XML信息.
     * @param ip 摄像机ip地址.
     * @param port 摄像机端口号.
     * @param userName 摄像机带外管理登录的用户名.
     * @param password 摄像机带外管理登录的密码.
     * @param url ISAPI资源地址.
     * @param fileFullPath 文件保存位置.
     */
    public static String getXml(String ip, int port, String userName, String password, String url, String fileFullPath)
    {
        // 1、创建HttpClient对象.
        CloseableHttpClient httpClient = HttpClients.createDefault();
        // 2、创建请求的协议、ip和端口等信息.
        HttpHost targetHost = new HttpHost(ip, port, "http");
        // 3、创建Rest风格的Get请求，还有：HttpPost、HttpPut等.
        HttpGet httpGet = new HttpGet(url);
        // 定义请求返回值的格式（海康的ISAPI基本上都是返回XML的）
        httpGet.addHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_XML_VALUE);

        // 4、创建请求上下文信息，用于设置登录凭证和认证缓存信息等.
        HttpClientContext context = HttpClientContext.create();
        // 4.1、登录的凭证信息.
        CredentialsProvider credsProvider = new BasicCredentialsProvider();
        credsProvider.setCredentials(new AuthScope(ip, port), new UsernamePasswordCredentials(userName, password));
        // 这种方式也行，绑定的参数更少
        // credsProvider.setCredentials(AuthScope.ANY, new UsernamePasswordCredentials(userName, password));
        context.setCredentialsProvider(credsProvider);

        // 4.2、将身份验证放入缓存中.
        // 写入这4行代码表示使用：Basic Auth的方式进行请求
        // 不写则表示使用：Digest Auth的方式进行请求
        AuthCache authCache = new BasicAuthCache();
        BasicScheme basicAuth = new BasicScheme();
        authCache.put(targetHost, basicAuth);
        context.setAuthCache(authCache);

        CloseableHttpResponse response;
        String xmlContent = "";
        try
        {
            // 5、发送请求.
            response = httpClient.execute(targetHost, httpGet, context);
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode == HttpStatus.OK.value())
            {
                // 6、解析返回内容.
                Header contentTypeHeader = response.getFirstHeader(HttpHeaders.CONTENT_TYPE);
                log.info(contentTypeHeader.getValue());
                if (Util.blank.isNotBlank(fileFullPath))
                {
                    InputStream inputStream = response.getEntity().getContent();
                    FileUtil.writeFromStream(inputStream, fileFullPath);
                    xmlContent = fileFullPath;
                }
                else
                {
                    xmlContent = EntityUtils.toString(response.getEntity(), StandardCharsets.UTF_8);
                }
            }
            else
            {
                xmlContent = EntityUtils.toString(response.getEntity(), StandardCharsets.UTF_8);
                log.error("请求({})有误！，状态码为：{}，错误信息为{}", url, statusCode, xmlContent);
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            // 7、释放资源.
            httpGet.releaseConnection();
            try
            {
                httpClient.close();
            }
            catch (IOException e)
            {
                e.printStackTrace();
            }
        }
        return xmlContent;
    }
    
    /**
     * 获取所有通道的状态
     * @author xiaoqiang
     * @date 2023年5月18日
     * @param ip 录像机ip
     * @param port 录像机端口
     * @param userName 用户名
     * @param password 密码
     * @return List<ChanStatus>
     */
    public static List<ChanStatus> getAllChannelStatus(String ip, String port, String userName, String password)
	{
    	List<ChanStatus> result = new ArrayList<ChanStatus>();
		String xml = getXml(ip, Integer.valueOf(port), userName, password,
				"/ISAPI/System/workingstatus/chanStatus?format=json", null);
		HKChanStatusMessage HKChanStatusMessage = JSONObject.parseObject(xml, HKChanStatusMessage.class);
		if (BaseUtils.blank.isNotBlank(HKChanStatusMessage)
				&& BaseUtils.blank.isNotBlank(HKChanStatusMessage.getChanStatusList()))
		{
			result = HKChanStatusMessage.getChanStatusList().getChanStatus();
		}
		return result;
	}
//    /**
//     * 获取摄像头经纬度
//     * @author xiaoqiang
//     * @date 2023年5月19日
//     * @param ip 摄像头ip
//     * @param port 摄像头端口
//     * @param userName 用户名
//     * @param password 密码
//     * @return List<GPSPoint>
//     */
//    public static List<GPSPoint> getGPS(String ip, String port, String userName, String password)
//    {
//    	List<GPSPoint> gpsPointList = new ArrayList<GPSPoint>();
//    	try
//		{
//    		String xml = getXml(ip, Integer.valueOf(port), userName, password, "/ISAPI/GIS/channels", null);
////    		String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><GISList version=\"2.0\" xmlns=\"http://www.hikvision.com/ver20/XMLSchema\"><GIS version=\"2.0\" xmlns=\"http://www.hikvision.com/ver20/XMLSchema\"><id>1</id><AngleView><horizontalValue>0.0000</horizontalValue><verticalValue>0.0000</verticalValue><visibleRadius>0.0000</visibleRadius></AngleView><MaxViewRadius><mVisibleRadius>0.0000</mVisibleRadius></MaxViewRadius><AbsoluteHigh><elevation>0</elevation><azimuth>0</azimuth><absoluteZoom>0</absoluteZoom></AbsoluteHigh><Sensor><SensorType>CCD</SensorType><hor>0.0000</hor><ver>0.0000</ver><fold>0.0000</fold></Sensor><longitudeType>E</longitudeType><latitudeType>N</latitudeType><Longitude><degree>0</degree><minute>0</minute><sec>0.000000</sec></Longitude><Latitude><degree>0</degree><minute>0</minute><sec>0.000000</sec></Latitude><azimuth>0.0000</azimuth><HorizontalValueRange><minHorizaontalValue>0.00</minHorizaontalValue><maxHorizaontalValue>0.00</maxHorizaontalValue></HorizontalValueRange><showFunctionType>Location</showFunctionType><centralAngleValue>0.00</centralAngleValue></GIS><GIS version=\"2.0\" xmlns=\"http://www.hikvision.com/ver20/XMLSchema\"><id>1</id><AngleView><horizontalValue>0.0000</horizontalValue><verticalValue>0.0000</verticalValue><visibleRadius>0.0000</visibleRadius></AngleView><MaxViewRadius><mVisibleRadius>0.0000</mVisibleRadius></MaxViewRadius><AbsoluteHigh><elevation>0</elevation><azimuth>0</azimuth><absoluteZoom>0</absoluteZoom></AbsoluteHigh><Sensor><SensorType>CCD</SensorType><hor>0.0000</hor><ver>0.0000</ver><fold>0.0000</fold></Sensor><longitudeType>E</longitudeType><latitudeType>N</latitudeType><Longitude><degree>0</degree><minute>0</minute><sec>0.000000</sec></Longitude><Latitude><degree>0</degree><minute>0</minute><sec>0.000000</sec></Latitude><azimuth>0.0000</azimuth><HorizontalValueRange><minHorizaontalValue>0.00</minHorizaontalValue><maxHorizaontalValue>0.00</maxHorizaontalValue></HorizontalValueRange><showFunctionType>Location</showFunctionType><centralAngleValue>0.00</centralAngleValue></GIS></GISList>";
//    		Map<String, Object> xmlToMap = XmlUtil.xmlToMap(xml);
//    		for (Entry entry : xmlToMap.entrySet())
//    		{
//    			Object value = entry.getValue();
//    			if (value instanceof List)
//    			{
//    				List<Object> list= (List<Object>) value;
//    				for (Object object : list)
//    				{
//    					GPSPoint gpsPoint = getGPSPoint(object);
//    					gpsPointList.add(gpsPoint);
//    				}
//    			}
//    			else
//    			{
//    				GPSPoint gpsPoint = getGPSPoint(value);
//    				gpsPointList.add(gpsPoint);
//    			}
//    		}
//		} catch (Exception e)
//		{
//			e.printStackTrace();
//		}
//    	 return gpsPointList;
//    }
    
//    /**
//	 *
//	 * @author xiaoqiang
//	 * @date 2023年5月19日
//	 * @param object
//	 * @return
//	 * @return GPSPoint
//	 */
//	private static GPSPoint getGPSPoint(Object object)
//	{
//		String Longitude = "";
//		String Latitude = "";
//		String channelCode = "";
//		Map<String, Object> map = (Map<String, Object>) object;
//		if (map.containsKey("id"))
//		{
//			channelCode = String.valueOf(map.get("id"));
//		}
//		if (map.containsKey("Longitude"))
//		{
//			Object longitudeObject = map.get("Longitude");
//			Map<String, Object> longitudeMap = (Map<String, Object>) longitudeObject;
//			String degree = String.valueOf(longitudeMap.get("degree"));
//			String minute = String.valueOf(longitudeMap.get("minute"));
//			String sec = String.valueOf(longitudeMap.get("sec"));
//			Longitude = String.valueOf(dfm2LatLng(degree + "°" + minute + "′" + sec + "'"));
//		}
//		if (map.containsKey("Latitude"))
//		{
//			Object latitudeObject = map.get("Latitude");
//			Map<String, Object> latitudeMap = (Map<String, Object>) latitudeObject;
//			String degree = String.valueOf(latitudeMap.get("degree"));
//			String minute = String.valueOf(latitudeMap.get("minute"));
//			String sec = String.valueOf(latitudeMap.get("sec"));
//			Latitude = String.valueOf(dfm2LatLng(degree + "°" + minute + "′" + sec + "'"));
//		}
//		return new GPSPoint(channelCode, Longitude, Latitude);
//	}

    public static void main(String[] args)
    {
        String ip = "192.1.40.221";
        int port = 80;
        String userName = "admin";
        String password = "Ct123456";
        // 登录
        // String xml = getXml(ip, port, userName, password, "/ISAPI/Security/userCheck", null);
        // log.info(xml);

        // 获取通道状态，其中online：表示在线状态；chanNo表示数字通道号，默认从1开始；
//        String xml = getXml(ip, port, userName, password, "/ISAPI/System/workingstatus/chanStatus?format=json", null);
//        String xml = getXml(ip, port, userName, password, "/ISAPI/GIS/channels", null);
//        System.err.println(xml);
//        HKChanStatusMessage HKChanStatusMessage = JSONObject.parseObject(xml, HKChanStatusMessage.class);
//        log.info(HKChanStatusMessage.toString());
    }
    
//    /**
//     * String lng = "28°45′29.46'";
//     * 度分秒转成经度/纬度
//     * @author xiaoqiang
//     * @date 2023年5月18日
//     * @param dms
//     * @return Double
//     */
//    public static double dfm2LatLng(String dms) 
//    {
//        if (dms == null) return 0;
//        try {
//            dms = dms.replace(" ", "");
//            String[] str2 = dms.split("°");
//            if (str2.length < 2) return 0;
//            int d = Integer.parseInt(str2[0]);
//            String[] str3 = str2[1].split("′");
//            if (str3.length < 2) return 0;
//            int f = Integer.parseInt(str3[0]);
//            String str4 = str3[1].substring(0, str3[1].length() - 1);
//            double m = Double.parseDouble(str4);
//            double fen = f + (m / 60);
//            double du = (fen / 60) + Math.abs(d);
//            if (d < 0) du = -du;
//            return Double.parseDouble(String.format("%.7f", du));
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return 0;
//    }
}
