package com.gdctjt.backstage.core.util;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.gdctjt.backstage.core.constant.VideoRecorderManagerConstant;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * WVP网络平台api工具类
 * @author leiyunhong
 * @date 2022-10-13 11:25:29
 */
public class WvpApiUtil
{
    /**
     * 连接超时时间
     */
    private static int timeout = 15000;
    
    /**
     * 登录接口
     * @author leiyunhong
     * @date 2022-10-13 17:43:24
     * @param address ip+端口
     * @param loginApi 登录api
     * @param username 用户名
     * @param password 密码
     */
    public static HttpCookie login(String address, String loginApi, String username, String password)
    {
        HttpCookie httpCookie = null;
        HttpResponse response = HttpRequest.get(address + StrUtil.format(loginApi, username, SecureUtil.md5(password))).timeout(timeout).execute();
        RestResult loginRestResult = JSONObject.parseObject(response.body(), RestResult.class);
        if (0 == loginRestResult.getCode() && "success".equals(loginRestResult.getMsg()))
        {
            httpCookie = response.getCookie("JSESSIONID");
        }
        return httpCookie;
    }

    /**
     * 获取直播视频地址
     * @author leiyunhong
     * @date 2022-10-13 17:46:49
     * @param address ip+端口
     * @param videoAddressApi 根据应用名和流id获取播放地址api
     * @param httpCookie cookie
     * @param mediaServerId 媒体服务器id（ZLMediaKit配置文件config.ini）
     * @param app 应用名
     * @param stream 流id
     */
    public static String getVideoAddress(String address, String videoAddressApi, HttpCookie httpCookie, String mediaServerId, String app, String stream)
    {
        String videoUrl = null;
        String videoAddressRestResultStr = HttpRequest.get(address + StrUtil.format(videoAddressApi, mediaServerId, app, stream))
                .timeout(timeout).cookie(httpCookie).execute().body();
        RestResult videoAddressRestResult = JSONObject.parseObject(videoAddressRestResultStr, RestResult.class);
        if (0 == videoAddressRestResult.getCode() && "scccess".equals(videoAddressRestResult.getMsg()))
        {
            Map<String, Object> map = BeanUtil.beanToMap(videoAddressRestResult.getData());
            videoUrl = map.get("flv").toString();
        }
        return videoUrl;
    }

    /**
     * 保存拉流代理
     * @author leiyunhong
     * @date 2022-10-13 17:57:16
     * @param address ip+端口
     * @param saveApi 保存api
     * @param httpCookie cookie
     * @param mediaServerId 媒体服务器id（ZLMediaKit配置文件config.ini）
     * @param app 应用名-传桥梁标识（必填，允许重复）
     * @param stream 流id-填写摄像头的子码流标识（必填，app内唯一）
     * @param gbId 国标编码（必填，不可重复）
     * @param url 拉流地址（必填）
     */
    public static boolean saveStreamProxy(String address, String saveApi, HttpCookie httpCookie, String mediaServerId, String app, String stream, String gbId, String url)
    {
        boolean result = false;
        StreamProxyItem streamProxyItem = new StreamProxyItem();
        streamProxyItem.setApp(app);
        // 定时修改不同的流ID
        streamProxyItem.setStream(stream);
        streamProxyItem.setMediaServerId(mediaServerId);
        streamProxyItem.setGbId(gbId);
        // rtsp://username:password@<ip>:<port>/Streaming/Channels/<id>
        // id：通道号+0+码流类型，如：101，表示通道号为1，码流为1则为主码流，2为字码流，3为第三码流
        streamProxyItem.setUrl(url);
        String saveRestResultStr = HttpRequest.post(address + saveApi).body(JSONObject.toJSONString(streamProxyItem)).timeout(timeout).execute().body();
        RestResult saveRestResult = JSONObject.parseObject(saveRestResultStr, RestResult.class);
        if (saveRestResult.getCode() == 0 && "保存成功".equals(saveRestResult.getMsg()))
        {
            result = true;
        }
        return result;
    }

    /**
     * 保存回放拉流代理
     * @author leiyunhong
     * @date 2022-10-13 17:57:16
     * @param address ip+端口
     * @param saveApi 保存api
     * @param httpCookie cookie
     * @param app 应用名-传桥梁标识（必填，允许重复）
     * @param stream 流id-填写摄像头的子码流标识（必填，app内唯一）
     * @param mediaServerId 媒体服务器id（ZLMediaKit配置文件config.ini）
     * @param gbId 国标编码（必填，不可重复）
     * @param type 设备类型（必填，海康/大华）
     * @param url 拉流地址（必填）
     * @param startDate 开始时间
     * @param endDate 结束时间
     */
    public static boolean saveTracksProxy(String address, String saveApi, HttpCookie httpCookie, String mediaServerId, String app, String stream, String gbId, String url, String type, Date startDate, Date endDate)
    {
        boolean result = false;
        StreamProxyItem streamProxyItem = new StreamProxyItem();
        streamProxyItem.setApp(app);
        streamProxyItem.setStream(stream);
        streamProxyItem.setMediaServerId(mediaServerId);
        streamProxyItem.setGbId(gbId);
        String format;
        if (VideoRecorderManagerConstant.DIC_BRAND_MODEL_DH.equals(type))
        {
            // rtsp://username:password@<ip>:<port>/cam/playback?channel=1&subtype=0&starttime=2016_04_18_11_50_00&endtime=YYYY_MM_DD_HH_mm_SS
            format = "yyyy_MM_dd_HH_mm_ss";
        }
        else
        {
            // rtsp://username:password@<ip>:<port>/Streaming/tracks/<id>(?starttime=...&endtime=...)
            // id：通道号+0+码流类型，如：101，表示通道号为1，码流为1则为主码流，回放地址仅支持主码流
            // starttime：开始时间，格式要符合ISO 8601，如：20221011t020202z
            // endtime：结束时间，格式要符合ISO 8601，如：20221011t060606z
            format = "yyyyMMdd'T'HHmmss'Z'";
        }
        String startTime = DateUtil.format(startDate, format);
        String endTime = DateUtil.format(endDate, format);
        streamProxyItem.setUrl(StrUtil.format(url, startTime, endTime));
        String saveRestResultStr = HttpRequest.post(address + saveApi).body(JSONObject.toJSONString(streamProxyItem)).timeout(timeout).execute().body();
        RestResult saveRestResult = JSONObject.parseObject(saveRestResultStr, RestResult.class);
        if (saveRestResult.getCode() == 0 && "保存成功".equals(saveRestResult.getMsg()))
        {
            result = true;
        }
        return result;
    }

    /**
     * 停用拉流代理
     * @author leiyunhong
     * @date 2022-10-13 18:10:40
     * @param address ip+端口
     * @param stopApi 停用api
     * @param httpCookie cookie
     * @param app 应用名-传桥梁标识（必填，允许重复）
     * @param stream 流id-填写摄像头的子码流标识（必填，app内唯一）
     */
    public static boolean stopStreamProxy(String address, String stopApi, HttpCookie httpCookie, String app, String stream)
    {
        boolean result = false;
        String stopRestResultStr = HttpRequest.get(address + StrUtil.format(stopApi, app, stream)).timeout(timeout).cookie(httpCookie).execute().body();
        // 其返回值为文本，success：成功；fail：失败
        if ("success".equals(stopRestResultStr))
        {
            result = true;
        }
        return result;
    }

    /**
     * 启用拉流代理
     * @author leiyunhong
     * @date 2022-10-13 18:10:40
     * @param address ip+端口
     * @param startApi 启用api
     * @param httpCookie cookie
     * @param app 应用名-传桥梁标识（必填，允许重复）
     * @param stream 流id-填写摄像头的子码流标识（必填，app内唯一）
     */
    public static boolean startStreamProxy(String address, String startApi, HttpCookie httpCookie, String app, String stream)
    {
        boolean result = false;
        String stopRestResultStr = HttpRequest.get(address + StrUtil.format(startApi, app, stream)).timeout(timeout).cookie(httpCookie).execute().body();
        // 其返回值为文本，success：成功；fail：失败
        if ("success".equals(stopRestResultStr))
        {
            result = true;
        }
        return result;
    }

    /**
     * 删除拉流代理
     * @author leiyunhong
     * @date 2022-10-13 18:18:18
     * @param address ip+端口
     * @param delApi 删除api
     * @param httpCookie cookie
     * @param app 应用名-传桥梁标识（必填，允许重复）
     * @param stream 流id-填写摄像头的子码流标识（必填，app内唯一）
     */
    public static boolean delStreamProxy(String address, String delApi, HttpCookie httpCookie, String app, String stream)
    {
        boolean result = false;
        String delRestResultStr = HttpRequest.delete(address + StrUtil.format(delApi, app, stream)).timeout(timeout).cookie(httpCookie).execute().body();
        RestResult delRestResult = JSONObject.parseObject(delRestResultStr, RestResult.class);
        if (delRestResult.getCode() == 0 && "success".equals(delRestResult.getMsg()))
        {
            result = true;
        }
        return result;
    }

    /**
     * 查询拉流代理列表
     * @author leiyunhong
     * @date 2022-10-14 09:11:42
     * @param address ip+端口
     * @param listApi 列表api
     * @param httpCookie cookie
     */
    public static List<StreamProxyItem> listStreamProxy(String address, String listApi, HttpCookie httpCookie)
    {
        List<StreamProxyItem> streamProxyItems = new ArrayList<>();
        String listRestResultStr = HttpRequest.get(address + StrUtil.format(listApi, Integer.MAX_VALUE)).timeout(timeout).cookie(httpCookie).execute().body();
        PageInfo pageInfo = JSONObject.parseObject(listRestResultStr, PageInfo.class);
        for (Object object : pageInfo.getList())
        {
            StreamProxyItem streamProxyItem = BeanUtil.toBean(object, StreamProxyItem.class);
            streamProxyItems.add(streamProxyItem);
        }
        return streamProxyItems;
    }

    public static void main(String[] args)
    {
        String address = "http://192.1.80.102:18080";
        String loginApi = "/api/user/login?username={}&password={}";
        String username = "admin";
        String password = "admin";
        String saveApi = "/api/proxy/save";
        try
        {
            // 1.登录
            HttpCookie httpCookie = login(address, loginApi, username, password);
            if (Util.blank.isNotBlank(httpCookie))
            {
                // 2.获取直播视频地址
                // String videoAddressApi = "/api/media/stream_info_by_app_and_stream?mediaServerId={}&app={}&stream={}";
                // String videoUrl = getVideoAddress(address, videoAddressApi, httpCookie, "q73KwhEEb5k2b9BN", "jiangwandaqiao", "202");
                // System.out.println(videoUrl);
                // 3.创建拉流代理
//                String jiefangUrl = "rtsp://admin:fairway123@36.141.37.130:48554/Streaming/Channels/102";
//                saveStreamProxy(address, saveApi, httpCookie, "q73KwhEEb5k2b9BN", "jiefangdaqiao", "102", "102", jiefangUrl);
                // 4.停用拉流代理
                // String stopApi = "/api/proxy/stop?app={}&stream={}";
                // stopStreamProxy(address, stopApi, httpCookie, "jiefangdaqiao", "202");
                // 5.启用拉流代理
                // String startApi = "/api/proxy/start?app={}&stream={}";
                // stopStreamProxy(address, startApi, httpCookie, "jiefangdaqiao", "202");
                // 6.删除拉流代理
                // String delApi = "/api/proxy/del?app={}&stream={}";
                // delStreamProxy(address, delApi, httpCookie, "jiefangdaqiao", "202");
                // 7.创建回放拉流代理
                 Date endDate = DateUtil.parseDateTime("2023-07-03 08:00:00");
                 Date startDate = DateUtil.offsetSecond(endDate, -300);
                 //rtsp://admin:Ct123456@192.1.40.221:554/Streaming/Channels/102
//                 String url = "rtsp://admin:Ct123456@192.1.40.221:554/Streaming/tracks/101?starttime={}&endtime={}";
                 String url = "rtsp://admin:calqgs168@121.8.234.94:30555/cam/playback?channel=1&subtype=0&starttime={}&endtime={}";
                 String streamId = IdUtil.fastSimpleUUID();
                 // saveTracksProxy(address, saveApi, httpCookie, "q73KwhEEb5k2b9BN", "202305171746-playback", streamId, streamId, url, VideoRecorderManagerConstant.DIC_BRAND_MODEL_DH, startDate, endDate);
                // 8.查询拉流代理列表
                // String listApi = "/api/proxy/list?page=1&count={}";
                // List<StreamProxyItem> streamProxyItemList = listStreamProxy(address, listApi, httpCookie);
                // System.out.println(streamProxyItemList);
                // 9.判断播放地址是否正常
                String videoUrl = "http://192.1.80.102:13800/202305171746-playback/8662de66b29349c6aa3d9d5640db8882.flv";
                System.out.println(Util.request.streamCheck(videoUrl));

            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    /**
     * 拉流代理实体类
     * app+stream标识一个拉流代理
     */
    @Data
    public static class StreamProxyItem
    {
        /**
         * （必填）媒体服务器id（ZLMediaKit配置文件config.ini）
         * 默认传：auto ，也可以为空
         */
        private String mediaServerId = "auto";
        /**
         * *应用名-传实验室标识（必填，允许重复）
         */
        private String app;
        /**
         * 流id-填写摄像头的子码流标识（必填，app内唯一）
         */
        private String stream;
        /**
         * 国标编码（必填，不可重复，长度50）
         */
        private String gbId;
        /**
         * 创建时间
         */
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
        @JSONField(format="yyyy-MM-dd HH:mm:ss")
        @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        private Date createTime;
        /**
         * rtmp的播放地址，自动生成，如：rtmp://127.0.0.1:1935/102/102
         */
        private String dst_url;
        /**
         * 是否启用，false：停用；true：启用（ 必填）
         */
        private boolean enable = true;
        /**
         * 是否转HLS，false：否；true：是（必填）
         */
        private boolean enable_hls = true;
        /**
         * 是否进行MP4录制，false：否；true：是（必填）
         */
        private boolean enable_mp4 = false;
        /**
         * 拉流地址（必填）
         */
        private String url;
        /**
         * 代理类型，有：default、ffmpeg（必填）
         */
        private String type = "default";
        /**
         * 名称
         */
        private String name;
        /**
         * 纬度
         */
        private double latitude;
        /**
         * 经度
         */
        private double longitude;
        private String platformGbId;
        private String platformId;
        /**
         * 拉流方式，有0：TCP；1：UDP；2：组播
         */
        private String rtp_type;
        /**
         * 默认为：false，值不影响保存的数据，数据库中的值
         */
        private boolean status = true;
        /**
         * 默认为：proxy
         */
        private String streamType;
        /**
         * 超时时间:毫秒
         */
        private int timeout_ms;
        /**
         * FFmpeg命令模板
         */
        private String ffmpeg_cmd_key;
        /**
         * ffmpeg的拉流地址
         */
        private String src_url;
    }

    @Data
    public static class PageInfo<T>
    {
        /**
         * 总条数
         */
        private Long total;
        /**
         * 数据列表
         */
        private List<T> list;
        /**
         * 当前分页数
         */
        private Long pageNum;
        /**
         * 当前分页长度
         */
        private Long pageSize;
        /**
         * 当前分页数量
         */
        private Long size;
        /**
         * 由第几条开始
         */
        private Long startRow;
        /**
         * 到第几条结束
         */
        private Long endRow;
        /**
         * 总页数
         */
        private Long pages;
        /**
         * 上一页数
         */
        private Long prePage;
        /**
         * 下一页数
         */
        private Long nextPage;
        /**
         * 是否第一页
         */
        private Boolean isFirstPage;
        /**
         * 是否最后一页
         */
        private Boolean isLastPage;
        /**
         * 是否有上一页
         */
        private Boolean hasPreviousPage;
        /**
         * 是否有下一页
         */
        private Boolean hasNextPage;
        /**
         * 每页显示的页码个数
         */
        private Long navigatePages;
        /**
         * 页码数
         */
        private List<Long> navigatepageNums;
        /**
         * 首页
         */
        private Long navigateFirstPage;
        /**
         * 尾页
         */
        private Long navigateLastPage;
    }
}
