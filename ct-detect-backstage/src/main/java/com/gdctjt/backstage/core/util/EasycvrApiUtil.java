package com.gdctjt.backstage.core.util;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.gdctjt.backstage.core.constant.VideoRecorderManagerConstant;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.servlet.http.HttpServletRequest;
import java.net.HttpCookie;
import java.net.InetAddress;
import java.util.*;

/**
 * EasyCVR网络平台api工具类
 * @author leiyunhong
 * @date 2022-10-13 11:25:29
 */
public class EasycvrApiUtil
{
    /**
     * 连接超时时间
     */
    private static int timeout = 15000;
    
    /**
     * 登录接口
     * @author 钱星辉
     * @date 2024-01-23 17:43:24
     * @param address ip+端口
     * @param loginApi 登录api
     * @param username 用户名
     * @param password 密码
     */
    public static Map<String,Object> login(String address, String loginApi, String username, String password)
    {
        Map<String,Object> map = new HashMap<>();
        HttpCookie httpCookie = null;
        String url = address+loginApi+"?username="+username+"&password="+SecureUtil.md5(password);
        HttpResponse response = HttpRequest.get(url).timeout(timeout).execute();
        System.out.println(response.body());
        JSONObject resultObject = JSONObject.parseObject(response.body());
        String easyDarwin = resultObject.getString("EasyDarwin");
        JSONObject resultObjectEasyDarwin = JSONObject.parseObject(easyDarwin);
        String body = resultObjectEasyDarwin.getString("Body");
        JSONObject resultObjectBody = JSONObject.parseObject(body);
        String token = resultObjectBody.getString("Token");
        httpCookie = response.getCookie("token");
        map.put("httpCookie",httpCookie);
        map.put("token",token);
        return map;
    }

    /**
     * 设备列表
     * @author 钱星辉
     * @date 2024-01-23 17:43:24
     * @param address ip+端口
     * @param devicesconfigApi 登录api
     * @param start 分页开始,从零开始
     * @param limit 分页大小
     * @param token 用户名
     */
    public static List<Devices> devicesconfig(String address, String devicesconfigApi, String start,String limit,HttpCookie httpCookie,String token)
    {
        List<Devices> devicesList = new ArrayList<>();
        String url = address+devicesconfigApi+"?start="+start+"&limit="+limit+"&q=";
        HashMap<String, String> headers = new HashMap<>();//存放请求头，可以存放多个请求头
        headers.put("Content-Type", "application/json");
        headers.put("charset", "UTF-8");
        headers.put("Token",token);
        String response = HttpRequest.get(url).timeout(timeout).addHeaders(headers).cookie(httpCookie).execute().body();
        System.out.println(response);
        JSONObject resultObject = JSONObject.parseObject(response);
        String easyDarwin = resultObject.getString("EasyDarwin");
        JSONObject resultObjectEasyDarwin = JSONObject.parseObject(easyDarwin);
        String body = resultObjectEasyDarwin.getString("Body");
        JSONObject resultObjectBody = JSONObject.parseObject(body);
        String devices = resultObjectBody.getString("Devices");
        devicesList = JSONObject.parseArray(devices, Devices.class);
        return devicesList;
    }

    /**
     * 设备列表
     * @author 钱星辉
     * @date 2024-01-23 17:43:24
     * @param address ip+端口
     * @param channelsconfigApi 登录api
     * @param start 分页开始,从零开始
     * @param limit 分页大小
     * @param token 用户名
     */
    public static List<Channel> channelsconfig(String address, String channelsconfigApi, String start,String limit,HttpCookie httpCookie,String token)
    {
        List<Channel> channelList = new ArrayList<>();
        String url = address+channelsconfigApi+"?start="+start+"&limit="+limit+"&q=";
        HashMap<String, String> headers = new HashMap<>();//存放请求头，可以存放多个请求头
        headers.put("Content-Type", "application/json");
        headers.put("charset", "UTF-8");
        headers.put("Token",token);
        String response = HttpRequest.get(url).timeout(timeout).addHeaders(headers).cookie(httpCookie).execute().body();
        System.out.println(response);
        JSONObject resultObject = JSONObject.parseObject(response);
        String easyDarwin = resultObject.getString("EasyDarwin");
        JSONObject resultObjectEasyDarwin = JSONObject.parseObject(easyDarwin);
        String body = resultObjectEasyDarwin.getString("Body");
        JSONObject resultObjectBody = JSONObject.parseObject(body);
        String devices = resultObjectBody.getString("Channels");
        channelList = JSONObject.parseArray(devices, Channel.class);
        return channelList;
    }

    /**
     * 获取设备通道直播链接
     * @author 钱星辉
     * @date 2024-01-23 17:43:24
     * @param address ip+端口
     * @param channelsconfigApi 登录api
     * @param device 分页开始,从零开始
     * @param channel 分页大小
     * @param token 用户名
     */
    public static Channelstream channelstreamconfig(String address, String channelsconfigApi, String device,String channel,String protocol,HttpCookie httpCookie,String token)
    {
        String url = address+channelsconfigApi+"?device="+device+"&channel="+channel+"&protocol="+protocol+"&stream=main";
        HashMap<String, String> headers = new HashMap<>();//存放请求头，可以存放多个请求头
        headers.put("Content-Type", "application/json");
        headers.put("charset", "UTF-8");
        headers.put("Token",token);
        String response = HttpRequest.get(url).timeout(timeout).addHeaders(headers).cookie(httpCookie).execute().body();
        System.out.println(response);
        JSONObject resultObject = JSONObject.parseObject(response);
        String easyDarwin = resultObject.getString("EasyDarwin");
        JSONObject resultObjectEasyDarwin = JSONObject.parseObject(easyDarwin);
        String body = resultObjectEasyDarwin.getString("Body");
        Channelstream channelstream = JSONObject.parseObject(body,Channelstream.class);
        channelstream.setURL(address+channelstream.getURL());
        channelstream.setSnapURL(address+channelstream.getSnapURL());
        return channelstream;
    }

    /**
     * 分组列表
     * @author 钱星辉
     * @date 2024-01-23 17:43:24
     * @param address ip+端口
     * @param labellistApi 登录api
     * @param pageindex 分页开始,从0开始
     * @param pagesize 分页大小
     * @param token 用户名
     */
    public static List<GroupTree> labellistconfig(String address, String labellistApi, String pageindex,String pagesize,HttpCookie httpCookie,String token)
    {
        List<GroupTree> groupTreeList = new ArrayList<>();
        String url = address+labellistApi+"?pageindex="+pageindex+"&pagesize="+pagesize;
        HashMap<String, String> headers = new HashMap<>();//存放请求头，可以存放多个请求头
        headers.put("Content-Type", "application/json");
        headers.put("charset", "UTF-8");
        headers.put("Token",token);
        String response = HttpRequest.get(url).timeout(timeout).addHeaders(headers).cookie(httpCookie).execute().body();
        System.out.println(response);
        JSONObject resultObject = JSONObject.parseObject(response);
        String data = resultObject.getString("data");
        groupTreeList = JSONObject.parseArray(data, GroupTree.class);
        return groupTreeList;
    }

    /**
     * 设备列表
     * @author 钱星辉
     * @date 2024-01-23 17:43:24
     * @param address ip+端口
     * @param labeldeviceowninfoApi 登录api
     * @param deviceid 设备id
     * @param labelid 分组id
     * @param start 分页开始,从0开始
     * @param limit 分页大小
     * @param token 用户名
     */
    public static List<Channel> labeldeviceowninfoconfig(String address, String labeldeviceowninfoApi, String deviceid,String labelid,String start,String limit,HttpCookie httpCookie,String token)
    {
        List<Channel> channelList = new ArrayList<>();
        String url = address+labeldeviceowninfoApi+"?deviceid="+deviceid+"&labelid="+labelid;
        HashMap<String, String> headers = new HashMap<>();//存放请求头，可以存放多个请求头
        headers.put("Content-Type", "application/json");
        headers.put("charset", "UTF-8");
        headers.put("Token",token);
        String response = HttpRequest.get(url).timeout(timeout).addHeaders(headers).cookie(httpCookie).execute().body();
        System.out.println(response);
        JSONObject resultObject = JSONObject.parseObject(response);
        String data = resultObject.getString("data");
        channelList = JSONObject.parseArray(data, Channel.class);
        return channelList;
    }

    /**
     * 设备列表
     * @author 钱星辉
     * @date 2024-01-23 17:43:24
     * @param address ip+端口
     * @param labelowninfoApi 登录api
     * @param labelid 分组id
     * @param token 用户名
     */
    public static List<GroupTree> labelowninfoApiconfig(String address, String labelowninfoApi,String labelid,Boolean isSearchDevice,HttpCookie httpCookie,String token)
    {
        List<GroupTree> groupTreeList = new ArrayList<>();
        String url = address+labelowninfoApi+"?labelid="+labelid+"&isSearchDevice="+isSearchDevice;
        HashMap<String, String> headers = new HashMap<>();//存放请求头，可以存放多个请求头
        headers.put("Content-Type", "application/json");
        headers.put("charset", "UTF-8");
        headers.put("Token",token);
        String response = HttpRequest.get(url).timeout(timeout).addHeaders(headers).cookie(httpCookie).execute().body();
        System.out.println(response);
        JSONObject resultObject = JSONObject.parseObject(response);
        String data = resultObject.getString("data");
        groupTreeList = JSONObject.parseArray(data, GroupTree.class);
        return groupTreeList;
    }

    /**
     * 按日查询通道录像（云端/设备）
     * @author 钱星辉
     * @date 2024-01-23 17:43:24
     * @param address ip+端口
     * @param querydailyApi 登录api
     * @param id id
     * @param period 日期
     * @param start 分页开始
     * @param limit 分页大小
     * @param token 用户名
     */
    public static List<Recording> querydailyApiconfig(String address, String querydailyApi,String id,String period,String start,String limit,HttpCookie httpCookie,String token)
    {
        List<Recording> recordingList = new ArrayList<>();

        String url = address+querydailyApi+"?id="+id+"&recordType=Device&start="+start+"&limit="+limit+"&period="+period;
        HashMap<String, String> headers = new HashMap<>();//存放请求头，可以存放多个请求头
        headers.put("Content-Type", "application/json");
        headers.put("charset", "UTF-8");
        headers.put("Token",token);
        String response = HttpRequest.get(url).timeout(timeout).addHeaders(headers).cookie(httpCookie).execute().body();
        System.out.println(response);
        JSONObject resultObject = JSONObject.parseObject(response);
        String list = resultObject.getString("list");
        recordingList = JSONObject.parseArray(list, Recording.class);
        return recordingList;
    }



    /**
     * 获取设备录像回看流地址
     * @author 钱星辉
     * @date 2024-01-23 17:43:24
     * @param address ip+端口
     * @param querydailyApi 登录api
     * @param file 名称
     * @param duration 日期
     * @param stime 开始时间
     * @param token 用户名
     */
    public static String playbackApiconfig(String address, String querydailyApi,String file,String duration,String stime,String etime,String channel,String protocol,HttpCookie httpCookie,String token,String backUrl)
    {
        List<Recording> recordingList = new ArrayList<>();
        String url = "";
        if(Util.blank.isNotBlank(backUrl))
        {
            url = address+querydailyApi+"?file="+file+"&duration="+duration+"&stime="+stime+"&etime="+etime+"&channel="+channel+"&protocol="+protocol;
        }
        else
        {
            url = address+querydailyApi+"?file="+file+"&duration="+duration+"&stime="+stime+"&etime="+etime+"&channel="+channel+"&protocol="+protocol+"&url="+backUrl;
        }
        HashMap<String, String> headers = new HashMap<>();//存放请求头，可以存放多个请求头
        headers.put("Content-Type", "application/json");
        headers.put("charset", "UTF-8");
        headers.put("Token",token);
        String response = HttpRequest.get(url).timeout(timeout).addHeaders(headers).cookie(httpCookie).execute().body();
        System.out.println(response);
        JSONObject resultObject = JSONObject.parseObject(response);
        String easyDarwin = resultObject.getString("EasyDarwin");
        JSONObject resultObjectEasyDarwin = JSONObject.parseObject(easyDarwin);
        String body = resultObjectEasyDarwin.getString("Body");
        JSONObject resultObjectBody = JSONObject.parseObject(body);
        String URL = resultObjectBody.getString("URL");
        try {
            String ip = InetAddress.getLocalHost().getHostAddress();
            URL = URL.replace(ip,"192.1.40.233");
        }catch (Exception e)
        {
            e.printStackTrace();
        }
        if(Util.blank.isNotBlank(URL))
        {
            URL = address+URL;
        }
        return URL;
    }

    /**
     * 获取通道Gps信息
     * @author 钱星辉
     * @date 2024-01-23 17:43:24
     * @param address ip+端口
     * @param querydailyApi 登录api
     * @param channel id
     * @param starttime 日期
     * @param endtime 日期
     * @param start 分页开始
     * @param limit 分页大小
     * @param token 用户名
     */
    public static List<Channel> gpsApiconfig(String address, String querydailyApi,String channel,String device,String starttime,String endtime,String start,String limit,HttpCookie httpCookie,String token)
    {
        List<Channel> channelList = new ArrayList<>();
        String url = address+querydailyApi+"?channel="+channel+"&device="+device+"&starttime="+starttime+"&endtime="+endtime+"&start="+start+"&limit="+limit;
        HashMap<String, String> headers = new HashMap<>();//存放请求头，可以存放多个请求头
        headers.put("Content-Type", "application/json");
        headers.put("charset", "UTF-8");
        headers.put("Token",token);
        String response = HttpRequest.get(url).timeout(timeout).addHeaders(headers).cookie(httpCookie).execute().body();
        System.out.println(response);
        JSONObject resultObject = JSONObject.parseObject(response);
        String body = resultObject.getString("Body");
        JSONObject resultBody = JSONObject.parseObject(body);
        String list = resultObject.getString("list");
        channelList = JSONObject.parseArray(list, Channel.class);
        return channelList;
    }

    /**
     * 设备列表
     * @author 钱星辉
     * @date 2024-01-23 17:43:24
     * @param address ip+端口
     * @param searchApi 登录api
     * @param key 搜索
     * @param token 用户名
     */
    public static List<TreeNode> searchApiconfig(String address, String searchApi,String key,HttpCookie httpCookie,String token)
    {
        List<TreeNode> treeNodeList = new ArrayList<>();
        String url = address+searchApi+"?key="+key;
        HashMap<String, String> headers = new HashMap<>();//存放请求头，可以存放多个请求头
        headers.put("Content-Type", "application/json");
        headers.put("charset", "UTF-8");
        headers.put("Token",token);
        String response = HttpRequest.get(url).timeout(timeout).addHeaders(headers).cookie(httpCookie).execute().body();
        System.out.println(response);
        JSONObject resultObject = JSONObject.parseObject(response);
        String data = resultObject.getString("data");
        treeNodeList = JSONObject.parseArray(data, TreeNode.class);
        return treeNodeList;
    }

    public static void main(String[] args)
    {
        try
        {
            // 1.登录
            String address = "http://192.1.80.89:18000";
            String loginApi = "/api/v1/login";
            String devicesconfigApi = "/api/v1/devicesconfig";
            String channelsconfigApi = "/api/v1/channelsconfig";
            String channelstreamApi = "/api/v1/devices/channelstream";
            String labellistApi = "/api/v1/labellist";
            String labeldeviceowninfoApi = "/api/v1/labeldeviceowninfo";
            String labelowninfoApi = "/api/v1/labelowninfo";
            String querydailyApi = "/api/v1/record/querydaily";
            String playbackApi = "/api/v1/devices/record/playback";
            String gpsApi = "/api/v1/gps";
            String searchApi = "/api/v1/labels/search";

            String username = "easycvr";
            String password = "easycvr";
            // 1.登录
            Map<String,Object>  map = login(address, loginApi, username, password);
            HttpCookie httpCookie = (HttpCookie)map.getOrDefault("httpCookie","");
            String token = map.getOrDefault("token","").toString();
            if (Util.blank.isNotBlank(httpCookie))
            {
//                // 2.获取设备列表
//                List<Devices> devicesList =  devicesconfig(address, devicesconfigApi,"0","50", httpCookie,token);
//
//                // 3.获取通道列表
//                List<Channel> channelList =  channelsconfig(address, channelsconfigApi,"0","1000", httpCookie,token);
//                // 4.获取设备通道直播链接
                Channelstream channelstream =  channelstreamconfig(address, channelstreamApi,"10","194","FLV", httpCookie,token);
//
//                // 5.分组列表
//                List<GroupTree> groupTreeList =  labellistconfig(address, labellistApi,"0","50", httpCookie,token);
//                // 6.分组下设备包含的通道
//                List<Channel> channelList2 =  labeldeviceowninfoconfig(address, labeldeviceowninfoApi,devicesList.get(0).getDeviceID(),groupTreeList.get(0).getID(),"0","50", httpCookie,token);
//                // 7.分组包含的下级分组和设备
//                boolean isSearchDevice = true;
//                List<GroupTree> groupTreeList2 =  labelowninfoApiconfig(address, labelowninfoApi,groupTreeList.get(0).getID(),isSearchDevice, httpCookie,token);

                //8.按日查询通道录像（云端/设备）
//                List<Recording> recordingList = querydailyApiconfig(address, querydailyApi,"194","20240123","0","20", httpCookie,token);
                //9.获取设备录像回看流地址
//                String url  = playbackApiconfig(address, playbackApi,recordingList.get(0).name,recordingList.get(0).getDuration(),recordingList.get(0).getStartAt(),recordingList.get(0).getStartAt(),"194", httpCookie,token);
                // 10.获取通道Gps信息
//                List<Channel> gps =  gpsApiconfig(address, gpsApi,"194","10","20240120000000","20240125000000","0","1000", httpCookie,token);
                // 11.搜索树
                List<TreeNode> treeNodeList =  searchApiconfig(address, searchApi,"", httpCookie,token);

            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
    /**
     * 设备
     */
    @Data
    public static class Devices
    {
        /**
         * 设备ID
         */
        private String DeviceID;
        /**
         * 设备名称
         */
        private String DeviceName;
        /**
         * 端口
         */
        private String DevicePort;
        /**
         * 设备ip地址
         */
        private String DeviceIp;
        /**
         * 设备类型
         */
        private String DeviceType;
        /**
         * 设备厂商
         */
        private String Manufacturer;
        /**
         * 是否启用
         */
        private String Enable;
        /**
         * 传输协议
         */
        private String Transport;
        /**
         * 在线状态
         */
        private String Online;
        /**
         * Ehome设备原始id E86162103
         */
        private String OriginalID;

    }

    /**
     * 通道
     */
    @Data
    public static class Channel
    {
        /**
         * 通道号
         */
        private String ChannelID;
        /**
         * 通道接入类型
         */
        private String ChannelType;
        /**
         * 是否启用
         */
        private String Enable;
        /**
         * 按需直播
         */
        private String OnDemand;
        /**
         * 通道名称
         */
        private String Name;
        /**
         * 通道IP
         */
        private String IP;
        /**
         * 通道端口
         */
        private String Port;
        /**
         * 用户名
         */
        private String UserName;
        /**
         * 密码
         */
        private String Password;
        /**
         * 国标设备id
         */
        private String GBDeviceID;
        /**
         * 国标通道id
         */
        private String GBChannelID;
        /**
         * 自定义经度
         */
        private String GpsLongitude;
        /**
         * 自定义纬度
         */
        private String GpsLatitude;
        /**
         * GB设备上报经度
         */
        private String Longitude;
        /**
         * GB设备上报纬度
         */
        private String Latitude;
        /**
         * 快照地址
         */
        private String SnapUrl;
        /**
         * rtsp协议接入的地址
         */
        private String RtspUrl;
        /**
         * 传输协议
         */
        private String Transport;
        /**
         * 开启录像
         */
        private String EnableRecord;
        /**
         * 开启音频
         */
        private String EnableAudio;
        /**
         * 开启cdn
         */
        private String EnableCdn;
        /**
         * 所属设备id
         */
        private String ParentDeviceID;
        /**
         *
         */
        private String Online;

    }
    /**
     * 获取直播实体
     */
    @Data
    public static class Channelstream
    {
        /**
         * 直播链接
         */
        private String URL;
        /**
         * 通道名称
         */
        private String ChannelName;
        /**
         * 接入协议
         */
        private String DeviceType;
        /**
         * 设备ID
         */
        private String DeviceID;
        /**
         * 通道ID
         */
        private String ChannelID;
        /**
         * 快照地址
         */
        private String SnapURL;
    }

    /**
     * 分组列表树
     */
    @Data
    public static class GroupTree
    {
        /**
         * 分组ID
         */
        private String ID;
        /**
         * 分组名称
         */
        private String Name;
        /**
         * 节点编码
         */
        private String CustomID;
        /**
         * 父级ID
         */
        private String ParentID;
        /**
         * 子级分组
         */
        private String Children;
        /**
         * 更新时间
         */
        private String UpdateTime;
        /**
         * 创建时间
         */
        private String CreateTime;
        /**
         * 在线状态
         */
        private String Online;
        /**
         * 节点类型 directory/device 分组/设备
         */
        private String NodeType;
    }
    /**
     * 获取录像
     */
    @Data
    public static class Recording
    {
        /**
         * 录像文件名称
         */
        private String name;
        /**
         * 开始时间, YYYYMMDDHHmmss
         */
        private String startAt;
        /**
         * 结束时间, YYYYMMDDHHmmss
         */
        private String endAt;
        /**
         * 录像时长(秒)
         */
        private String duration;
        /**
         * 录像播放链接,云端录像时有
         */
        private String hls;
        /**
         * 重要标记,云端录像时有
         */
        private String important;
        /**
         * 录像片段快照,云端录像时有
         */
        private String snap;
        /**
         * 地址
         */
        private String url;
    }

    /**
     * 树
     */
    @Data
    public static class TreeNode
    {
        /**
         * 分组ID
         */
        private String ID;
        /**
         * 分组名称
         */
        private String Name;
        /**
         * 节点编码
         */
        private String CustomID;
        /**
         * 父级ID
         */
        private String ParentID;
        /**
         * 子级分组
         */
        private List<TreeNode> Children;
        /**
         * 更新时间
         */
        private String UpdateTime;
        /**
         * 创建时间
         */
        private String CreateTime;
        /**
         * 在线状态
         */
        private String Online;
        /**
         * 节点类型 directory/device 分组/设备
         */
        private String NodeType;
    }


}
