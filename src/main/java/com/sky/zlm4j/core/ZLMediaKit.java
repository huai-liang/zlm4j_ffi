package com.sky.zlm4j.core;

import com.sky.zlm4j.callback.*;
import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;
import static com.sky.zlm4j.core.InitEnv.loadLibrary;
import static java.lang.foreign.ValueLayout.*;


/**
 * MediaKit C API 的 Java FFI 绑定
 */
public final class ZLMediaKit {
    public static final ValueLayout C_INT = JAVA_INT;
    public static final ValueLayout C_LONG_LONG = JAVA_LONG; // long long也是8字节
    public static final ValueLayout C_SHORT = JAVA_SHORT;
    public static final ValueLayout C_FLOAT = JAVA_FLOAT;
    public static final AddressLayout C_POINTER = ADDRESS;
    public static final SymbolLookup LIB = SymbolLookup.loaderLookup();
    public static final Linker LINKER = Linker.nativeLinker();
    static {

        loadLibrary();
    }
    private static MethodHandle getHandle(String name, FunctionDescriptor descriptor) {
        try {
            return LINKER.downcallHandle(findSymbol(name), descriptor);
        } catch (Throwable e) {
            throw new RuntimeException("Failed to get handle for: " + name, e);
        }
    }
    private static MemorySegment findSymbol(String name) {
        return LIB.find(name)
                .orElseThrow(() -> new RuntimeException("Symbol not found: " + name));
    }
    // ==================== mk_common.h ====================
    /**
     * 初始化环境，调用该库前需要先调用此函数
     * cfg 库运行相关参数
     */
    public static final MethodHandle mk_env_init = getHandle("mk_env_init", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 初始化环境参数
     *  thread_num    线程数
     *  log_level     日志等级 0：TRACE 1：DEBUG 2：INFO 3：WARN 4：ERROR
     *  log_mask      日志输入 1：LOG_CONSOLE输出到控制台  2：LOG_FILE输入到文件 4：LOG_CALLBACK输出到回调函数
     *  log_file_path 文件日志保存路径,路径可以不存在(内部可以创建文件夹)，设置为NULL关闭日志输出至文件
     *  log_file_days 文件日志保存天数,设置为0关闭日志文件
     *  ini_is_path   配置文件是内容还是路径
     *  ini           配置文件内容或路径，可以为NULL,如果该文件不存在，那么将导出默认配置至该文件
     *  ssl_is_path   ssl证书是内容还是路径
     *  ssl           ssl证书内容或路径，可以为NULL
     *  ssl_pwd       证书密码，可以为NULL
     */
    //void mk_env_init2(int thread_num, int log_level, int log_mask, String log_file_path, int log_file_days, int ini_is_path, Pointer ini, int ssl_is_path, String ssl, String ssl_pwd);

    public static final MethodHandle mk_env_init2 = getHandle("mk_env_init2", FunctionDescriptor.ofVoid(C_INT, C_INT, C_INT, C_POINTER, C_INT, C_INT, C_POINTER, C_INT, C_POINTER, C_POINTER));

    /**
     * 关闭所有服务器，请在main函数退出时调用
     */
    public static final MethodHandle mk_stop_all_server = getHandle("mk_stop_all_server", FunctionDescriptor.ofVoid());

    /**
     * 设置日志文件
     *  file_max_size 单个切片文件大小(MB)
     *  file_max_count 切片文件个数
     */
    public static final MethodHandle mk_set_log = getHandle("mk_set_log", FunctionDescriptor.ofVoid(C_INT, C_INT));

//    /**
//     * 设置配置项
//     *  key 配置项名
//     *  val 配置项值
//     * @deprecated 请使用mk_ini_set_option替代
//     */
//    public static final MethodHandle mk_set_option = getHandle("mk_set_option", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));
//
//    /**
//     * 获取配置项的值
//     *  key 配置项名
//     * @deprecated 请使用mk_ini_get_option替代
//     */
//    public static final MethodHandle mk_get_option = getHandle("mk_get_option", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 创建http[s]服务器
     *  port htt监听端口，推荐80，传入0则随机分配
     *  ssl 是否为ssl类型服务器
     *  0:失败,非0:端口号
     */
    public static final MethodHandle mk_http_server_start = getHandle("mk_http_server_start", FunctionDescriptor.of(C_SHORT, C_SHORT, C_INT));

    /**
     * 创建rtsp[s]服务器
     *  port rtsp监听端口，推荐554，传入0则随机分配
     *  ssl 是否为ssl类型服务器
     *  0:失败,非0:端口号
     */
    public static final MethodHandle mk_rtsp_server_start = getHandle("mk_rtsp_server_start", FunctionDescriptor.of(C_SHORT, C_SHORT, C_INT));

    /**
     * 创建rtmp[s]服务器
     *  port rtmp监听端口，推荐1935，传入0则随机分配
     *  ssl 是否为ssl类型服务器
     *  0:失败,非0:端口号
     */
    public static final MethodHandle mk_rtmp_server_start = getHandle("mk_rtmp_server_start", FunctionDescriptor.of(C_SHORT, C_SHORT, C_INT));

    /**
     * 创建rtp服务器
     *  port rtp监听端口(包括udp/tcp)
     *  0:失败,非0:端口号
     */
    public static final MethodHandle mk_rtp_server_start = getHandle("mk_rtp_server_start", FunctionDescriptor.of(C_SHORT, C_SHORT));

    /**
     * 创建rtc服务器
     *  port rtc监听端口
     *  0:失败,非0:端口号
     */
    public static final MethodHandle mk_rtc_server_start = getHandle("mk_rtc_server_start", FunctionDescriptor.of(C_SHORT, C_SHORT));

    /**
     * 创建websocket[s]信令服务器
     *  port websocket监听端口
     *  ssl 是否为ssl类型服务器
     *  0:失败,非0:端口号
     */
    public static final MethodHandle mk_signaling_server_start = getHandle("mk_signaling_server_start", FunctionDescriptor.of(C_SHORT, C_SHORT, C_INT));

    /**
     * 创建ice服务器
     *  port ice监听端口
     *  0:失败,非0:端口号
     */
    public static final MethodHandle mk_ice_server_start = getHandle("mk_ice_server_start", FunctionDescriptor.of(C_SHORT, C_SHORT));

    /**
     * 创建srt服务器
     *  port srt监听端口
     *  0:失败,非0:端口号
     */
    public static final MethodHandle mk_srt_server_start = getHandle("mk_srt_server_start", FunctionDescriptor.of(C_SHORT, C_SHORT));

    /**
     * 创建shell服务器
     *  port shell监听端口
     *  0:失败,非0:端口号
     */
    public static final MethodHandle mk_shell_server_start = getHandle("mk_shell_server_start", FunctionDescriptor.of(C_SHORT, C_SHORT));

    // ==================== mk_frame.h ====================

    /**
     * 创建frame对象，并返回其引用
     *  codec_id 编解码类型，请参考MKCodecXXX定义
     *  dts 解码时间戳，单位毫秒
     *  pts 显示时间戳，单位毫秒
     *  data 单帧数据
     *  size 单帧数据长度
     *  cb data指针free释放回调, 如果为空，内部会拷贝数据
     *  user_data data指针free释放回调用户指针
     *  frame对象引用
     */
    public static final MethodHandle mk_frame_create = getHandle("mk_frame_create", FunctionDescriptor.of(C_POINTER, C_INT, C_LONG_LONG, C_LONG_LONG, C_POINTER, C_LONG_LONG, C_POINTER, C_POINTER));

    public static final MethodHandle mk_frame_create2 = getHandle("mk_frame_create2", FunctionDescriptor.of(C_POINTER, C_INT, C_LONG_LONG, C_LONG_LONG, C_POINTER, C_LONG_LONG, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 减引用frame对象
     *  frame 帧对象引用
     */
    public static final MethodHandle mk_frame_unref = getHandle("mk_frame_unref", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 引用frame对象
     *  frame 被引用的frame对象
     *  新的对象引用
     */
    public static final MethodHandle mk_frame_ref = getHandle("mk_frame_ref", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 获取frame 编码codec类型，请参考MKCodecXXX定义
     */
    public static final MethodHandle mk_frame_codec_id = getHandle("mk_frame_codec_id", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * 获取帧编码codec名称
     */
    public static final MethodHandle mk_frame_codec_name = getHandle("mk_frame_codec_name", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 帧是否为视频
     */
    public static final MethodHandle mk_frame_is_video = getHandle("mk_frame_is_video", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * 获取帧数据指针
     */
    public static final MethodHandle mk_frame_get_data = getHandle("mk_frame_get_data", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 获取帧数据指针长度
     */
    public static final MethodHandle mk_frame_get_data_size = getHandle("mk_frame_get_data_size", FunctionDescriptor.of(C_LONG_LONG, C_POINTER));

    /**
     * 返回帧数据前缀长度，譬如H264/H265前缀一般是0x00 00 00 01,那么本函数返回4
     */
    public static final MethodHandle mk_frame_get_data_prefix_size = getHandle("mk_frame_get_data_prefix_size", FunctionDescriptor.of(C_LONG_LONG, C_POINTER));

    /**
     * 获取解码时间戳，单位毫秒
     */
    public static final MethodHandle mk_frame_get_dts = getHandle("mk_frame_get_dts", FunctionDescriptor.of(C_LONG_LONG, C_POINTER));

    /**
     * 获取显示时间戳，单位毫秒
     */
    public static final MethodHandle mk_frame_get_pts = getHandle("mk_frame_get_pts", FunctionDescriptor.of(C_LONG_LONG, C_POINTER));

    /**
     * 获取帧flag，请参考 MK_FRAME_FLAG
     */
    public static final MethodHandle mk_frame_get_flags = getHandle("mk_frame_get_flags", FunctionDescriptor.of(C_INT, C_POINTER));

    // Frame Merger
    /**
     * 创建帧合并器
     *  type 起始头类型，0: none, 1: h264_prefix/AnnexB(0x 00 00 00 01), 2: mp4_nal_size(avcC)
     *  帧合并器
     */
    public static final MethodHandle mk_frame_merger_create = getHandle("mk_frame_merger_create", FunctionDescriptor.of(C_POINTER, C_INT));

    /**
     * 销毁帧合并器
     *  ctx 对象指针
     */
    public static final MethodHandle mk_frame_merger_release = getHandle("mk_frame_merger_release", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 清空merger对象缓冲，方便复用
     *  ctx 对象指针
     */
    public static final MethodHandle mk_frame_merger_clear = getHandle("mk_frame_merger_clear", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 输入frame到merger对象并合并
     *  ctx 对象指针
     *  frame 帧数据
     *  cb 帧合并回调函数
     *  user_data 帧合并回调函数用户数据指针
     */
    public static final MethodHandle mk_frame_merger_input = getHandle("mk_frame_merger_input", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 强制flush merger对象缓冲，调用此api前需要确保先调用mk_frame_merger_input函数并且回调参数有效
     *  ctx 对象指针
     */
    public static final MethodHandle mk_frame_merger_flush = getHandle("mk_frame_merger_flush", FunctionDescriptor.ofVoid(C_POINTER));

    // MPEG Muxer
    /**
     * mpeg-ps/ts 打包器
     *  cb 打包回调函数
     *  user_data 回调用户数据指针
     *  is_ps 是否是ps
     *  打包器对象
     */
    public static final MethodHandle mk_mpeg_muxer_create = getHandle("mk_mpeg_muxer_create", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER, C_INT));

    /**
     * 删除mpeg-ps/ts 打包器
     *  ctx 打包器
     */
    public static final MethodHandle mk_mpeg_muxer_release = getHandle("mk_mpeg_muxer_release", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 添加音视频track
     *  ctx mk_mpeg_muxer对象
     *  track mk_track对象，音视频轨道
     */
    public static final MethodHandle mk_mpeg_muxer_init_track = getHandle("mk_mpeg_muxer_init_track", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));

    /**
     * 初始化track完毕后调用此函数，
     * 在单track(只有音频或视频)时，因为ZLMediaKit不知道后续是否还要添加track，所以会多等待3秒钟
     * 如果产生的流是单Track类型，请调用此函数以便加快流生成速度，当然不调用该函数，影响也不大(会多等待3秒)
     *  ctx 对象指针
     */
    public static final MethodHandle mk_mpeg_muxer_init_complete = getHandle("mk_mpeg_muxer_init_complete", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 输入frame对象
     *  ctx mk_mpeg_muxer对象
     *  frame 帧对象
     *  1代表成功，0失败
     */
    public static final MethodHandle mk_mpeg_muxer_input_frame = getHandle("mk_mpeg_muxer_input_frame", FunctionDescriptor.of(C_INT, C_POINTER, C_POINTER));

    // PS Decoder
    /**
     * 创建一个ps解析器
     *  scb stream 回调; 可选, 如果明确知道数据类型也许不需要此回调创建track?
     *  dcb 数据回调；必填
     *  user_data 用户自定义数据
     * 
     */
    public static final MethodHandle mk_ps_decoder_create = getHandle("mk_ps_decoder_create", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 释放ps解析器
     *  ctx
     */
    public static final MethodHandle mk_ps_decoder_release = getHandle("mk_ps_decoder_release", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 输入ps数据
     *  ctx ps解析器指针
     *  data ps数据指针
     *  bytes 数据长度
     */
    public static final MethodHandle mk_ps_decoder_input = getHandle("mk_ps_decoder_input", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_LONG_LONG));

    // ==================== mk_h264_splitter.h ====================

    /**
     * 创建h264分帧器
     *  cb 分帧回调函数
     *  user_data 回调用户数据指针
     *  is_h265 是否是265
     *  分帧器对象
     */
    public static final MethodHandle mk_h264_splitter_create = getHandle("mk_h264_splitter_create", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER, C_INT));

    public static final MethodHandle mk_h264_splitter_create2 = getHandle("mk_h264_splitter_create2", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_INT));

    /**
     * 删除h264分帧器
     *  ctx 分帧器
     */
    public static final MethodHandle mk_h264_splitter_release = getHandle("mk_h264_splitter_release", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 输入数据并分帧
     *  ctx 分帧器
     *  data h264/h265数据
     *  size 数据长度
     */
    public static final MethodHandle mk_h264_splitter_input_data = getHandle("mk_h264_splitter_input_data", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_INT));

    // ==================== mk_httpclient.h ====================

    public static final MethodHandle mk_http_downloader_create = getHandle("mk_http_downloader_create", FunctionDescriptor.of(C_POINTER));
    public static final MethodHandle mk_http_downloader_release = getHandle("mk_http_downloader_release", FunctionDescriptor.ofVoid(C_POINTER));
    public static final MethodHandle mk_http_downloader_start = getHandle("mk_http_downloader_start", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_POINTER));
    public static final MethodHandle mk_http_downloader_start2 = getHandle("mk_http_downloader_start2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_POINTER));
    public static final MethodHandle mk_http_requester_create = getHandle("mk_http_requester_create", FunctionDescriptor.of(C_POINTER));
    public static final MethodHandle mk_http_requester_clear = getHandle("mk_http_requester_clear", FunctionDescriptor.ofVoid(C_POINTER));
    public static final MethodHandle mk_http_requester_release = getHandle("mk_http_requester_release", FunctionDescriptor.ofVoid(C_POINTER));
    public static final MethodHandle mk_http_requester_set_method = getHandle("mk_http_requester_set_method", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));
    public static final MethodHandle mk_http_requester_set_header = getHandle("mk_http_requester_set_header", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));
    public static final MethodHandle mk_http_requester_add_header = getHandle("mk_http_requester_add_header", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_INT));
    public static final MethodHandle mk_http_requester_set_body = getHandle("mk_http_requester_set_body", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));
    public static final MethodHandle mk_http_requester_get_response_status = getHandle("mk_http_requester_get_response_status", FunctionDescriptor.of(C_POINTER, C_POINTER));
    public static final MethodHandle mk_http_requester_get_response_header = getHandle("mk_http_requester_get_response_header", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER));
    public static final MethodHandle mk_http_requester_get_response_body = getHandle("mk_http_requester_get_response_body", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER));
    public static final MethodHandle mk_http_requester_get_response = getHandle("mk_http_requester_get_response", FunctionDescriptor.of(C_POINTER, C_POINTER));
    public static final MethodHandle mk_http_requester_set_cb = getHandle("mk_http_requester_set_cb", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));
    public static final MethodHandle mk_http_requester_set_cb2 = getHandle("mk_http_requester_set_cb2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER));
    public static final MethodHandle mk_http_requester_start = getHandle("mk_http_requester_start", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_FLOAT));

    // ==================== mk_media.h ====================

    /**
     * 创建一个媒体源
     *  vhost 虚拟主机名，一般为__defaultVhost__
     *  app 应用名，推荐为live
     *  stream 流id，例如camera
     *  duration 时长(单位秒)，直播则为0
     *  hls_enabled 是否生成hls
     *  mp4_enabled 是否生成mp4
     *  对象指针
     */
    public static final MethodHandle mk_media_create = getHandle("mk_media_create", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_FLOAT, C_INT, C_INT));

    /**
     * 创建一个媒体源
     *  vhost 虚拟主机名，一般为__defaultVhost__
     *  app 应用名，推荐为live
     *  stream 流id，例如camera
     *  duration 时长(单位秒)，直播则为0
     *  option ProtocolOption相关配置
     *  对象指针
     */
    public static final MethodHandle mk_media_create2 = getHandle("mk_media_create2", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_FLOAT, C_POINTER));

    /**
     * 销毁媒体源
     *  ctx 对象指针
     */
    public static final MethodHandle mk_media_release = getHandle("mk_media_release", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 添加音视频track
     *  ctx mk_media对象
     *  track mk_track对象，音视频轨道
     */
    public static final MethodHandle mk_media_init_track = getHandle("mk_media_init_track", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));

    /**
     * 添加视频轨道，请改用mk_media_init_track方法
     *  ctx 对象指针
     *  codec_id 0:CodecH264/1:CodecH265
     *  width 视频宽度; 在编码时才有效
     *  height 视频高度; 在编码时才有效
     *  fps 视频fps; 在编码时才有效
     *  bit_rate 视频比特率,单位bps; 在编码时才有效
     *  1代表成功，0失败
     */
    public static final MethodHandle mk_media_init_video = getHandle("mk_media_init_video", FunctionDescriptor.of(C_INT, C_POINTER, C_INT, C_INT, C_INT, C_FLOAT, C_INT));

    /**
     * 添加音频轨道，请改用mk_media_init_track方法
     *  ctx 对象指针
     *  codec_id 2:CodecAAC/3:CodecG711A/4:CodecG711U/5:OPUS
     *  channels 通道数
     *  sample_bit 采样位数，只支持16
     *  sample_rate 采样率
     *  1代表成功，0失败
     */
    public static final MethodHandle mk_media_init_audio = getHandle("mk_media_init_audio", FunctionDescriptor.of(C_INT, C_POINTER, C_INT, C_INT, C_INT, C_INT));

    /**
     * 初始化h264/h265/aac完毕后调用此函数，
     * 在单track(只有音频或视频)时，因为ZLMediaKit不知道后续是否还要添加track，所以会多等待3秒钟
     * 如果产生的流是单Track类型，请调用此函数以便加快流生成速度，当然不调用该函数，影响也不大(会多等待3秒)
     *  ctx 对象指针
     */
    public static final MethodHandle mk_media_init_complete = getHandle("mk_media_init_complete", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 输入frame对象
     *  ctx mk_media对象
     *  frame 帧对象
     *  1代表成功，0失败
     */
    public static final MethodHandle mk_media_input_frame = getHandle("mk_media_input_frame", FunctionDescriptor.of(C_INT, C_POINTER, C_POINTER));

    /**
     * 输入单帧H264视频，帧起始字节00 00 01,00 00 00 01均可，请改用mk_media_input_frame方法
     *  ctx 对象指针
     *  data 单帧H264数据
     *  len 单帧H264数据字节数
     *  dts 解码时间戳，单位毫秒
     *  pts 播放时间戳，单位毫秒
     *  1代表成功，0失败
     */
    public static final MethodHandle mk_media_input_h264 = getHandle("mk_media_input_h264", FunctionDescriptor.of(C_INT, C_POINTER, C_POINTER, C_INT, C_LONG_LONG, C_LONG_LONG));

    /**
     * 输入单帧H265视频，帧起始字节00 00 01,00 00 00 01均可，请改用mk_media_input_frame方法
     *  ctx 对象指针
     *  data 单帧H265数据
     *  len 单帧H265数据字节数
     *  dts 解码时间戳，单位毫秒
     *  pts 播放时间戳，单位毫秒
     *  1代表成功，0失败
     */
    public static final MethodHandle mk_media_input_h265 = getHandle("mk_media_input_h265", FunctionDescriptor.of(C_INT, C_POINTER, C_POINTER, C_INT, C_LONG_LONG, C_LONG_LONG));

    /**
     * 输入YUV视频数据
     *  ctx 对象指针
     *  yuv yuv420p数据
     *  linesize yuv420p linesize
     *  cts 视频采集时间戳，单位毫秒
     */
    public static final MethodHandle mk_media_input_yuv = getHandle("mk_media_input_yuv", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_LONG_LONG));

    /**
     * 输入单帧AAC音频(单独指定adts头)，请改用mk_media_input_frame方法
     *  ctx 对象指针
     *  data 不包含adts头的单帧AAC数据，adts头7个字节
     *  len 单帧AAC数据字节数
     *  dts 时间戳，毫秒
     *  adts adts头，可以为null
     *  1代表成功，0失败
     */
    public static final MethodHandle mk_media_input_aac = getHandle("mk_media_input_aac", FunctionDescriptor.of(C_INT, C_POINTER, C_POINTER, C_INT, C_LONG_LONG, C_POINTER));

    /**
     * 输入单帧PCM音频,启用ENABLE_FAAC编译时，该函数才有效
     *  ctx 对象指针
     *  data 单帧PCM数据
     *  len 单帧PCM数据字节数
     *  pts 时间戳，毫秒
     *  1代表成功，0失败
     */
    public static final MethodHandle mk_media_input_pcm = getHandle("mk_media_input_pcm", FunctionDescriptor.of(C_INT, C_POINTER, C_POINTER, C_INT, C_LONG_LONG));

    /**
     * 输入单帧OPUS/G711音频帧，请改用mk_media_input_frame方法
     *  ctx 对象指针
     *  data 单帧音频数据
     *  len 单帧音频数据字节数
     *  dts 时间戳，毫秒
     *  1代表成功，0失败
     */
    public static final MethodHandle mk_media_input_audio = getHandle("mk_media_input_audio", FunctionDescriptor.of(C_INT, C_POINTER, C_POINTER, C_INT, C_LONG_LONG));

    /**
     * 监听MediaSource.close()事件
     * 在选择关闭一个关联的MediaSource时，将会最终触发到该回调
     * 你应该通过该事件调用mk_media_release函数并且释放其他资源
     *  ctx 对象指针
     *  cb 回调指针
     *  user_data 用户数据指针
     */
    public static final MethodHandle mk_media_set_on_close = getHandle("mk_media_set_on_close", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_media_set_on_close2 = getHandle("mk_media_set_on_close2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 监听播放器seek请求事件
     *  ctx 对象指针
     *  cb 回调指针
     *  user_data 用户数据指针
     */
    public static final MethodHandle mk_media_set_on_seek = getHandle("mk_media_set_on_seek", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_media_set_on_seek2 = getHandle("mk_media_set_on_seek2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 监听播放器pause请求事件
     *  ctx 对象指针
     *  cb 回调指针
     *  user_data 用户数据指针
     */
    public static final MethodHandle mk_media_set_on_pause = getHandle("mk_media_set_on_pause", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_media_set_on_pause2 = getHandle("mk_media_set_on_pause2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 监听播放器speed请求事件
     *  ctx 对象指针
     *  cb 回调指针
     *  user_data 用户数据指针
     */
    public static final MethodHandle mk_media_set_on_speed = getHandle("mk_media_set_on_speed", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_media_set_on_speed2 = getHandle("mk_media_set_on_speed2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 获取总的观看人数
     *  ctx 对象指针
     *  观看人数
     */
    public static final MethodHandle mk_media_total_reader_count = getHandle("mk_media_total_reader_count", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * 设置MediaSource注册或注销事件回调函数
     *  ctx 对象指针
     *  cb 回调指针
     *  user_data 用户数据指针
     */
    public static final MethodHandle mk_media_set_on_regist = getHandle("mk_media_set_on_regist", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_media_set_on_regist2 = getHandle("mk_media_set_on_regist2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 开始发送一路ps-rtp流(通过ssrc区分多路)，此api线程安全
     *  ctx 对象指针
     *  dst_url 目标ip或域名
     *  dst_port 目标端口
     *  ssrc rtp的ssrc，10进制的字符串打印
     *  con_type 0: tcp主动，1：udp主动，2：tcp被动，3：udp被动
     *  cb 启动成功或失败回调
     *  user_data 回调用户指针
     */
    public static final MethodHandle mk_media_start_send_rtp = getHandle("mk_media_start_send_rtp", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_SHORT, C_POINTER, C_INT, C_POINTER, C_POINTER));

    public static final MethodHandle mk_media_start_send_rtp2 = getHandle("mk_media_start_send_rtp2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_SHORT, C_POINTER, C_INT, C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_media_start_send_rtp3 = getHandle("mk_media_start_send_rtp3", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_SHORT, C_POINTER, C_INT, C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_media_start_send_rtp4 = getHandle("mk_media_start_send_rtp4", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_SHORT, C_POINTER, C_INT, C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 停止某路或全部ps-rtp发送，此api线程安全
     *  ctx 对象指针
     *  ssrc rtp的ssrc，10进制的字符串打印，如果为null或空字符串，则停止所有rtp推流
     */
    public static final MethodHandle mk_media_stop_send_rtp = getHandle("mk_media_stop_send_rtp", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));

    /**
     * 获取所属线程
     *  ctx 对象指针
     */
    public static final MethodHandle mk_media_get_owner_thread = getHandle("mk_media_get_owner_thread", FunctionDescriptor.of(C_POINTER, C_POINTER));

    // ==================== mk_player.h ====================

    /**
     * 创建一个播放器,支持rtmp[s]/rtsp[s]
     *  播放器指针
     */
    public static final MethodHandle mk_player_create = getHandle("mk_player_create", FunctionDescriptor.of(C_POINTER));

    /**
     * 销毁播放器
     *  ctx 播放器指针
     */
    public static final MethodHandle mk_player_release = getHandle("mk_player_release", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 设置播放器配置选项
     *  ctx 播放器指针
     *  key 配置项键,支持 net_adapter/rtp_type/rtsp_user/rtsp_pwd/protocol_timeout_ms/media_timeout_ms/beat_interval_ms/wait_track_ready
     *  val 配置项值,如果是整形，需要转换成统一转换成string
     */
    public static final MethodHandle mk_player_set_option = getHandle("mk_player_set_option", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    /**
     * 开始播放url
     *  ctx 播放器指针
     *  url rtsp[s]/rtmp[s] url
     */
    public static final MethodHandle mk_player_play = getHandle("mk_player_play", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));

    /**
     * 暂停或恢复播放，仅对点播有用
     *  ctx 播放器指针
     *  pause 1:暂停播放，0：恢复播放
     */
    public static final MethodHandle mk_player_pause = getHandle("mk_player_pause", FunctionDescriptor.ofVoid(C_POINTER, C_INT));

    /**
     * 倍数播放，仅对点播有用
     *  ctx 播放器指针
     *  speed 0.5 1.0 2.0
     */
    public static final MethodHandle mk_player_speed = getHandle("mk_player_speed", FunctionDescriptor.ofVoid(C_POINTER, C_FLOAT));

    /**
     * 设置点播进度条
     *  ctx 对象指针
     *  progress 取值范围未 0.0～1.0
     */
    public static final MethodHandle mk_player_seekto = getHandle("mk_player_seekto", FunctionDescriptor.ofVoid(C_POINTER, C_FLOAT));

    /**
     * 设置点播进度条
     *  ctx 对象指针
     *  seek_pos 取值范围 相对于开始时间增量 单位秒
     */
    public static final MethodHandle mk_player_seekto_pos = getHandle("mk_player_seekto_pos", FunctionDescriptor.ofVoid(C_POINTER, C_INT));

    /**
     * 设置播放器开启播放结果回调函数
     *  ctx 播放器指针
     *  cb 回调函数指针,设置null立即取消回调
     *  user_data 用户数据指针
     */
    public static final MethodHandle mk_player_set_on_result = getHandle("mk_player_set_on_result", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_player_set_on_result2 = getHandle("mk_player_set_on_result2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 设置播放被异常中断的回调
     *  ctx 播放器指针
     *  cb 回调函数指针,设置null立即取消回调
     *  user_data 用户数据指针
     */
    public static final MethodHandle mk_player_set_on_shutdown = getHandle("mk_player_set_on_shutdown", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_player_set_on_shutdown2 = getHandle("mk_player_set_on_shutdown2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 获取点播节目时长，如果是直播返回0，否则返回秒数
     */
    public static final MethodHandle mk_player_duration = getHandle("mk_player_duration", FunctionDescriptor.of(C_FLOAT, C_POINTER));

    /**
     * 获取点播播放进度，取值范围 0.0～1.0
     */
    public static final MethodHandle mk_player_progress = getHandle("mk_player_progress", FunctionDescriptor.of(C_FLOAT, C_POINTER));

    /**
     * 获取点播播放进度位置，取值范围 相对于开始时间增量 单位秒
     */
    public static final MethodHandle mk_player_progress_pos = getHandle("mk_player_progress_pos", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * 获取丢包率，rtsp时有效
     *  ctx 对象指针
     *  track_type 0：视频，1：音频
     */
    public static final MethodHandle mk_player_loss_rate = getHandle("mk_player_loss_rate", FunctionDescriptor.of(C_FLOAT, C_POINTER, C_INT));

    // ==================== mk_proxyplayer.h ====================

    /**
     * 创建一个代理播放器
     *  vhost 虚拟主机名，一般为__defaultVhost__
     *  app 应用名
     *  stream 流名
     *  hls_enabled 是否生成hls
     *  mp4_enabled 是否生成mp4
     *  对象指针
     */
    public static final MethodHandle mk_proxy_player_create = getHandle("mk_proxy_player_create", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_INT, C_INT));

    /**
     * 创建一个代理播放器
     *  vhost 虚拟主机名，一般为__defaultVhost__
     *  app 应用名
     *  stream 流名
     *  option ProtocolOption相关配置
     *  对象指针
     */
    public static final MethodHandle mk_proxy_player_create2 = getHandle("mk_proxy_player_create2", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 创建一个代理播放器
     *  vhost 虚拟主机名，一般为__defaultVhost__
     *  app 应用名
     *  stream 流名
     *  hls_enabled 是否生成hls
     *  mp4_enabled 是否生成mp4
     *  retry_count 重试次数，当<0无限次重试
     *  对象指针
     */
    public static final MethodHandle mk_proxy_player_create3 = getHandle("mk_proxy_player_create3", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_INT, C_INT, C_INT));

    /**
     * 创建一个代理播放器
     *  vhost 虚拟主机名，一般为__defaultVhost__
     *  app 应用名
     *  stream 流名
     *  option ProtocolOption相关配置
     *  retry_count 重试次数，当<0无限次重试
     *  对象指针
     */
    public static final MethodHandle mk_proxy_player_create4 = getHandle("mk_proxy_player_create4", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_INT));

    /**
     * 销毁代理播放器
     *  ctx 对象指针
     */
    public static final MethodHandle mk_proxy_player_release = getHandle("mk_proxy_player_release", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 设置代理播放器配置选项
     *  ctx 代理播放器指针
     *  key 配置项键,支持 net_adapter/rtp_type/rtsp_user/rtsp_pwd/protocol_timeout_ms/media_timeout_ms/beat_interval_ms/rtsp_speed
     *  val 配置项值,如果是整形，需要转换成统一转换成string
     */
    public static final MethodHandle mk_proxy_player_set_option = getHandle("mk_proxy_player_set_option", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    /**
     * 开始播放
     *  ctx 对象指针
     *  url 播放url,支持rtsp/rtmp
     */
    public static final MethodHandle mk_proxy_player_play = getHandle("mk_proxy_player_play", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));

    /**
     * 监听MediaSource.close()事件
     * 在选择关闭一个关联的MediaSource时，将会最终触发到该回调
     * 你应该通过该事件调用mk_proxy_player_release函数并且释放其他资源
     *  ctx 对象指针
     *  cb 回调指针
     *  user_data 用户数据指针
     */
    public static final MethodHandle mk_proxy_player_set_on_close = getHandle("mk_proxy_player_set_on_close", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_proxy_player_set_on_close2 = getHandle("mk_proxy_player_set_on_close2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 设置代理第一次播放结果回调，如果第一次播放失败，可以认作是启动失败
     *  ctx 对象指针
     *  cb 回调指针
     *  user_data 用户数据指针
     *  user_data_free 用户数据释放回调
     */
    public static final MethodHandle mk_proxy_player_set_on_play_result = getHandle("mk_proxy_player_set_on_play_result", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 获取总的观看人数
     *  ctx 对象指针
     *  观看人数
     */
    public static final MethodHandle mk_proxy_player_total_reader_count = getHandle("mk_proxy_player_total_reader_count", FunctionDescriptor.of(C_INT, C_POINTER));

    // ==================== mk_pusher.h ====================

    /**
     * 绑定的MediaSource对象并创建rtmp[s]/rtsp[s]推流器
     * MediaSource通过mk_media_create或mk_proxy_player_create或推流生成
     * 该MediaSource对象必须已注册
     *  schema 绑定的MediaSource对象所属协议，支持rtsp/rtmp
     *  vhost 绑定的MediaSource对象的虚拟主机，一般为__defaultVhost__
     *  app 绑定的MediaSource对象的应用名，一般为live
     *  stream 绑定的MediaSource对象的流id
     *  对象指针
     */
    public static final MethodHandle mk_pusher_create = getHandle("mk_pusher_create", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 绑定的MediaSource对象并创建rtmp[s]/rtsp[s]推流器
     * MediaSource通过mk_media_create或mk_proxy_player_create或推流生成
     * 该MediaSource对象必须已注册
     *  src MediaSource对象
     *  对象指针
     */
    public static final MethodHandle mk_pusher_create_src = getHandle("mk_pusher_create_src", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 释放推流器
     *  ctx 推流器指针
     */
    public static final MethodHandle mk_pusher_release = getHandle("mk_pusher_release", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 设置推流器配置选项
     *  ctx 推流器指针
     *  key 配置项键,支持 net_adapter/rtp_type/rtsp_user/rtsp_pwd/protocol_timeout_ms/media_timeout_ms/beat_interval_ms
     *  val 配置项值,如果是整形，需要转换成统一转换成string
     */
    public static final MethodHandle mk_pusher_set_option = getHandle("mk_pusher_set_option", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    /**
     * 开始推流
     *  ctx 推流器指针
     *  url 推流地址，支持rtsp[s]/rtmp[s]
     */
    public static final MethodHandle mk_pusher_publish = getHandle("mk_pusher_publish", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));

    /**
     * 设置推流器推流结果回调函数
     *  ctx 推流器指针
     *  cb 回调函数指针,不得为null
     *  user_data 用户数据指针
     */
    public static final MethodHandle mk_pusher_set_on_result = getHandle("mk_pusher_set_on_result", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_pusher_set_on_result2 = getHandle("mk_pusher_set_on_result2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 设置推流被异常中断的回调
     *  ctx 推流器指针
     *  cb 回调函数指针,不得为null
     *  user_data 用户数据指针
     */
    public static final MethodHandle mk_pusher_set_on_shutdown = getHandle("mk_pusher_set_on_shutdown", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_pusher_set_on_shutdown2 = getHandle("mk_pusher_set_on_shutdown2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    // ==================== mk_recorder.h ====================

    /**
     * 创建flv录制器
     * 
     */
    public static final MethodHandle mk_flv_recorder_create = getHandle("mk_flv_recorder_create", FunctionDescriptor.of(C_POINTER));

    /**
     * 释放flv录制器
     *  ctx
     */
    public static final MethodHandle mk_flv_recorder_release = getHandle("mk_flv_recorder_release", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 开始录制flv
     *  ctx flv录制器
     *  vhost 虚拟主机
     *  app 绑定的RtmpMediaSource的 app名
     *  stream 绑定的RtmpMediaSource的 stream名
     *  file_path 文件存放地址
     *  0:开始超过，-1:失败,打开文件失败或该RtmpMediaSource不存在
     */
    public static final MethodHandle mk_flv_recorder_start = getHandle("mk_flv_recorder_start", FunctionDescriptor.of(C_INT, C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 获取录制状态
     *  type 0:hls,1:MP4
     *  vhost 虚拟主机
     *  app 应用名
     *  stream 流id
     *  录制状态, 0:未录制, 1:正在录制
     */
    public static final MethodHandle mk_recorder_is_recording = getHandle("mk_recorder_is_recording", FunctionDescriptor.of(C_INT, C_INT, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 开始录制
     *  type 0:hls-ts,1:MP4,2:hls-fmp4,3:http-fmp4,4:http-ts
     *  vhost 虚拟主机
     *  app 应用名
     *  stream 流id
     *  customized_path 录像文件保存自定义目录，默认为空或null则自动生成
     *  max_second mp4录制最大切片时间，单位秒，置0则采用配置文件配置
     *  1代表成功，0代表失败
     */
    public static final MethodHandle mk_recorder_start = getHandle("mk_recorder_start", FunctionDescriptor.of(C_INT, C_INT, C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_LONG_LONG));

    /**
     * 停止录制
     *  type 0:hls-ts,1:MP4,2:hls-fmp4,3:http-fmp4,4:http-ts
     *  vhost 虚拟主机
     *  app 应用名
     *  stream 流id
     *  1:成功，0：失败
     */
    public static final MethodHandle mk_recorder_stop = getHandle("mk_recorder_stop", FunctionDescriptor.of(C_INT, C_INT, C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_recorder_start_task = getHandle("mk_recorder_start_task", FunctionDescriptor.of(C_INT, C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_INT, C_INT));

    /**
     * 加载mp4
     *  vhost 虚拟主机
     *  app app
     *  stream 流id
     *  file_path 文件路径
     *  file_repeat 循环解复用
     */
    public static final MethodHandle mk_load_mp4_file = getHandle("mk_load_mp4_file", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_INT));

    public static final MethodHandle mk_load_mp4_file2 = getHandle("mk_load_mp4_file2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_INT, C_POINTER));

    // ==================== mk_rtp_server.h ====================

    /**
     * 创建GB28181 RTP 服务器
     *  port 监听端口，0则为随机
     *  tcp_mode tcp模式(0: 不监听端口 1: 监听端口 2: 主动连接到服务端)
     *  stream_id 该端口绑定的流id
     * 
     */
    public static final MethodHandle mk_rtp_server_create = getHandle("mk_rtp_server_create", FunctionDescriptor.of(C_POINTER, C_SHORT, C_INT, C_POINTER));

    public static final MethodHandle mk_rtp_server_create2 = getHandle("mk_rtp_server_create2", FunctionDescriptor.of(C_POINTER, C_SHORT, C_INT, C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_rtp_server_create3 = getHandle("mk_rtp_server_create3", FunctionDescriptor.of(C_POINTER, C_SHORT, C_INT, C_POINTER, C_POINTER, C_POINTER, C_INT));

    /**
     * TCP 主动模式时连接到服务器
     *  ctx 服务器对象
     *  dst_url 服务端地址
     *  dst_port 服务端端口
     *  cb 连接到服务器是否成功的回调
     *  user_data 用户数据指针
     * 
     */
    public static final MethodHandle mk_rtp_server_connect = getHandle("mk_rtp_server_connect", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_SHORT, C_POINTER, C_POINTER));

    public static final MethodHandle mk_rtp_server_connect2 = getHandle("mk_rtp_server_connect2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_SHORT, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 销毁GB28181 RTP 服务器
     *  ctx 服务器对象
     */
    public static final MethodHandle mk_rtp_server_release = getHandle("mk_rtp_server_release", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 获取本地监听的端口号
     *  ctx 服务器对象
     *  端口号
     */
    public static final MethodHandle mk_rtp_server_port = getHandle("mk_rtp_server_port", FunctionDescriptor.of(C_SHORT, C_POINTER));

    /**
     * 监听B28181 RTP 服务器接收流超时事件
     *  ctx 服务器对象
     *  cb 回调函数
     *  user_data 回调函数用户数据指针
     */
    public static final MethodHandle mk_rtp_server_set_on_detach = getHandle("mk_rtp_server_set_on_detach", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_rtp_server_set_on_detach2 = getHandle("mk_rtp_server_set_on_detach2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 更新RTP服务器过滤SSRC
     *  ctx 服务器对象
     *  ssrc 十进制ssrc
     */
    public static final MethodHandle mk_rtp_server_update_ssrc = getHandle("mk_rtp_server_update_ssrc", FunctionDescriptor.ofVoid(C_POINTER, C_INT));

    /**
     * 获取rtp推流信息
     *  app 应用名
     *  stream 流id
     *  cb rtp信息获取回调
     */
    public static final MethodHandle mk_rtp_get_info = getHandle("mk_rtp_get_info", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    /**
     * 暂停RTP超时检查
     *  app 应用名
     *  stream 流id
     */
    public static final MethodHandle mk_rtp_pause_check = getHandle("mk_rtp_pause_check", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));

    /**
     * 恢复RTP超时检查
     *  app 应用名
     *  stream 流id
     */
    public static final MethodHandle mk_rtp_resume_check = getHandle("mk_rtp_resume_check", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));

    // ==================== mk_tcp.h ====================

    public static final MethodHandle mk_buffer_from_char = getHandle("mk_buffer_from_char", FunctionDescriptor.of(C_POINTER, C_POINTER, C_LONG_LONG, C_POINTER, C_POINTER));
    public static final MethodHandle mk_buffer_from_char2 = getHandle("mk_buffer_from_char2", FunctionDescriptor.of(C_POINTER, C_POINTER, C_LONG_LONG, C_POINTER, C_POINTER, C_POINTER));
    public static final MethodHandle mk_buffer_ref = getHandle("mk_buffer_ref", FunctionDescriptor.of(C_POINTER, C_POINTER));
    public static final MethodHandle mk_buffer_unref = getHandle("mk_buffer_unref", FunctionDescriptor.ofVoid(C_POINTER));
    public static final MethodHandle mk_buffer_get_data = getHandle("mk_buffer_get_data", FunctionDescriptor.of(C_POINTER, C_POINTER));
    public static final MethodHandle mk_buffer_get_size = getHandle("mk_buffer_get_size", FunctionDescriptor.of(C_LONG_LONG, C_POINTER));
    public static final MethodHandle mk_sock_info_peer_ip = getHandle("mk_sock_info_peer_ip", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER));
    public static final MethodHandle mk_sock_info_local_ip = getHandle("mk_sock_info_local_ip", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER));
    public static final MethodHandle mk_sock_info_peer_port = getHandle("mk_sock_info_peer_port", FunctionDescriptor.of(C_SHORT, C_POINTER));
    public static final MethodHandle mk_sock_info_local_port = getHandle("mk_sock_info_local_port", FunctionDescriptor.of(C_SHORT, C_POINTER));
    public static final MethodHandle mk_tcp_session_get_sock_info = getHandle("mk_tcp_session_get_sock_info", FunctionDescriptor.of(C_POINTER, C_POINTER));
    public static final MethodHandle mk_tcp_session_shutdown = getHandle("mk_tcp_session_shutdown", FunctionDescriptor.ofVoid(C_POINTER, C_INT, C_POINTER));
    public static final MethodHandle mk_tcp_session_send = getHandle("mk_tcp_session_send", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_LONG_LONG));
    public static final MethodHandle mk_tcp_session_send_buffer = getHandle("mk_tcp_session_send_buffer", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));
    public static final MethodHandle mk_tcp_session_send_safe = getHandle("mk_tcp_session_send_safe", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_LONG_LONG));
    public static final MethodHandle mk_tcp_session_send_buffer_safe = getHandle("mk_tcp_session_send_buffer_safe", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));
    public static final MethodHandle mk_tcp_session_ref_from = getHandle("mk_tcp_session_ref_from", FunctionDescriptor.of(C_POINTER, C_POINTER));
    public static final MethodHandle mk_tcp_session_ref_release = getHandle("mk_tcp_session_ref_release", FunctionDescriptor.ofVoid(C_POINTER));
    public static final MethodHandle mk_tcp_session_from_ref = getHandle("mk_tcp_session_from_ref", FunctionDescriptor.of(C_POINTER, C_POINTER));
    public static final MethodHandle mk_tcp_session_set_user_data = getHandle("mk_tcp_session_set_user_data", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));
    public static final MethodHandle mk_tcp_session_set_user_data2 = getHandle("mk_tcp_session_set_user_data2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));
    public static final MethodHandle mk_tcp_session_get_user_data = getHandle("mk_tcp_session_get_user_data", FunctionDescriptor.of(C_POINTER, C_POINTER));
    public static final MethodHandle mk_tcp_server_start = getHandle("mk_tcp_server_start", FunctionDescriptor.of(C_SHORT, C_SHORT, C_INT));
    public static final MethodHandle mk_tcp_server_events_listen = getHandle("mk_tcp_server_events_listen", FunctionDescriptor.ofVoid(C_POINTER));
    public static final MethodHandle mk_tcp_client_get_sock_info = getHandle("mk_tcp_client_get_sock_info", FunctionDescriptor.of(C_POINTER, C_POINTER));
    public static final MethodHandle mk_tcp_client_create = getHandle("mk_tcp_client_create", FunctionDescriptor.of(C_POINTER, C_POINTER, C_INT));
    public static final MethodHandle mk_tcp_client_release = getHandle("mk_tcp_client_release", FunctionDescriptor.ofVoid(C_POINTER));
    public static final MethodHandle mk_tcp_client_connect = getHandle("mk_tcp_client_connect", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_SHORT, C_FLOAT));
    public static final MethodHandle mk_tcp_client_send = getHandle("mk_tcp_client_send", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_INT));
    public static final MethodHandle mk_tcp_client_send_buffer = getHandle("mk_tcp_client_send_buffer", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));
    public static final MethodHandle mk_tcp_client_send_safe = getHandle("mk_tcp_client_send_safe", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_INT));
    public static final MethodHandle mk_tcp_client_send_buffer_safe = getHandle("mk_tcp_client_send_buffer_safe", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));
    public static final MethodHandle mk_tcp_client_set_user_data = getHandle("mk_tcp_client_set_user_data", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));
    public static final MethodHandle mk_tcp_client_set_user_data2 = getHandle("mk_tcp_client_set_user_data2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));
    public static final MethodHandle mk_tcp_client_get_user_data = getHandle("mk_tcp_client_get_user_data", FunctionDescriptor.of(C_POINTER, C_POINTER));

    // ==================== mk_thread.h ====================

    public static final MethodHandle mk_thread_from_tcp_session = getHandle("mk_thread_from_tcp_session", FunctionDescriptor.of(C_POINTER, C_POINTER));
    public static final MethodHandle mk_thread_from_tcp_client = getHandle("mk_thread_from_tcp_client", FunctionDescriptor.of(C_POINTER, C_POINTER));
    public static final MethodHandle mk_thread_from_pool = getHandle("mk_thread_from_pool", FunctionDescriptor.of(C_POINTER));
    public static final MethodHandle mk_thread_from_pool_work = getHandle("mk_thread_from_pool_work", FunctionDescriptor.of(C_POINTER));
    public static final MethodHandle mk_thread_pool_create = getHandle("mk_thread_pool_create", FunctionDescriptor.of(C_POINTER, C_POINTER, C_LONG_LONG, C_INT));
    public static final MethodHandle mk_thread_pool_release = getHandle("mk_thread_pool_release", FunctionDescriptor.of(C_INT, C_POINTER));
    public static final MethodHandle mk_thread_from_thread_pool = getHandle("mk_thread_from_thread_pool", FunctionDescriptor.of(C_POINTER, C_POINTER));
    public static final MethodHandle mk_async_do = getHandle("mk_async_do", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));
    public static final MethodHandle mk_async_do2 = getHandle("mk_async_do2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER));
    public static final MethodHandle mk_async_do_delay = getHandle("mk_async_do_delay", FunctionDescriptor.ofVoid(C_POINTER, C_LONG_LONG, C_POINTER, C_POINTER));
    public static final MethodHandle mk_async_do_delay2 = getHandle("mk_async_do_delay2", FunctionDescriptor.ofVoid(C_POINTER, C_LONG_LONG, C_POINTER, C_POINTER, C_POINTER));
    public static final MethodHandle mk_sync_do = getHandle("mk_sync_do", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));
    public static final MethodHandle mk_timer_create = getHandle("mk_timer_create", FunctionDescriptor.of(C_POINTER, C_POINTER, C_LONG_LONG, C_POINTER, C_POINTER));
    public static final MethodHandle mk_timer_create2 = getHandle("mk_timer_create2", FunctionDescriptor.of(C_POINTER, C_POINTER, C_LONG_LONG, C_POINTER, C_POINTER, C_POINTER));
    public static final MethodHandle mk_timer_release = getHandle("mk_timer_release", FunctionDescriptor.ofVoid(C_POINTER));
    public static final MethodHandle mk_sem_create = getHandle("mk_sem_create", FunctionDescriptor.of(C_POINTER));
    public static final MethodHandle mk_sem_release = getHandle("mk_sem_release", FunctionDescriptor.ofVoid(C_POINTER));
    public static final MethodHandle mk_sem_post = getHandle("mk_sem_post", FunctionDescriptor.ofVoid(C_POINTER, C_LONG_LONG));
    public static final MethodHandle mk_sem_wait = getHandle("mk_sem_wait", FunctionDescriptor.ofVoid(C_POINTER));

    // ==================== mk_track.h ====================

    /**
     * 创建track对象引用
     *  codec_id 请参考MKCodecXXX 常量定义
     *  args 视频或音频参数
     *  track对象引用
     */
    public static final MethodHandle mk_track_create = getHandle("mk_track_create", FunctionDescriptor.of(C_POINTER, C_INT, C_POINTER));

    /**
     * 减引用track对象
     *  track track对象
     */
    public static final MethodHandle mk_track_unref = getHandle("mk_track_unref", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 引用track对象
     *  track track对象
     *  新的track引用对象
     */
    public static final MethodHandle mk_track_ref = getHandle("mk_track_ref", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 获取track 编码codec类型，请参考MKCodecXXX定义
     */
    public static final MethodHandle mk_track_codec_id = getHandle("mk_track_codec_id", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * 获取编码codec名称
     */
    public static final MethodHandle mk_track_codec_name = getHandle("mk_track_codec_name", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 获取比特率信息
     */
    public static final MethodHandle mk_track_bit_rate = getHandle("mk_track_bit_rate", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * 获取轨道是否准备好
     */
    public static final MethodHandle mk_track_ready = getHandle("mk_track_ready", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * 获取累计帧数
     */
    public static final MethodHandle mk_track_frames = getHandle("mk_track_frames", FunctionDescriptor.of(C_LONG_LONG, C_POINTER));

    /**
     * 获取时间
     */
    public static final MethodHandle mk_track_duration = getHandle("mk_track_duration", FunctionDescriptor.of(C_LONG_LONG, C_POINTER));

    /**
     * 监听frame输出事件
     *  track track对象
     *  cb frame输出回调
     *  user_data frame输出回调用户指针参数
     */
    public static final MethodHandle mk_track_add_delegate = getHandle("mk_track_add_delegate", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_track_add_delegate2 = getHandle("mk_track_add_delegate2", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 取消frame输出事件监听
     *  track track对象
     *  tag mk_track_add_delegate返回值
     */
    public static final MethodHandle mk_track_del_delegate = getHandle("mk_track_del_delegate", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));

    /**
     * 输入frame到track，通常你不需要调用此api
     */
    public static final MethodHandle mk_track_input_frame = getHandle("mk_track_input_frame", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));

    /**
     * track是否为视频
     */
    public static final MethodHandle mk_track_is_video = getHandle("mk_track_is_video", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * 获取视频宽度
     */
    public static final MethodHandle mk_track_video_width = getHandle("mk_track_video_width", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * 获取视频高度
     */
    public static final MethodHandle mk_track_video_height = getHandle("mk_track_video_height", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * 获取视频帧率
     */
    public static final MethodHandle mk_track_video_fps = getHandle("mk_track_video_fps", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * 获取视频累计关键帧数
     */
    public static final MethodHandle mk_track_video_key_frames = getHandle("mk_track_video_key_frames", FunctionDescriptor.of(C_LONG_LONG, C_POINTER));

    /**
     * 获取视频GOP关键帧间隔
     */
    public static final MethodHandle mk_track_video_gop_size = getHandle("mk_track_video_gop_size", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * 获取视频累计关键帧间隔(毫秒)
     */
    public static final MethodHandle mk_track_video_gop_interval_ms = getHandle("mk_track_video_gop_interval_ms", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * 获取音频采样率
     */
    public static final MethodHandle mk_track_audio_sample_rate = getHandle("mk_track_audio_sample_rate", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * 获取音频通道数
     */
    public static final MethodHandle mk_track_audio_channel = getHandle("mk_track_audio_channel", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * 获取音频位数，一般为16bit
     */
    public static final MethodHandle mk_track_audio_sample_bit = getHandle("mk_track_audio_sample_bit", FunctionDescriptor.of(C_INT, C_POINTER));

    // ==================== mk_transcode.h ====================

//    public static final MethodHandle mk_decoder_create = getHandle("mk_decoder_create",
//            FunctionDescriptor.of(C_POINTER, C_POINTER, C_INT));

//    public static final MethodHandle mk_decoder_create2 = getHandle("mk_decoder_create2",
//            FunctionDescriptor.of(C_POINTER, C_POINTER, C_INT, C_POINTER));

//    public static final MethodHandle mk_decoder_release = getHandle("mk_decoder_release",
//            FunctionDescriptor.ofVoid(C_POINTER, C_INT));
//
//    public static final MethodHandle mk_decoder_decode = getHandle("mk_decoder_decode",
//            FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_INT, C_INT));
//
//    public static final MethodHandle mk_decoder_set_max_async_frame_size = getHandle("mk_decoder_set_max_async_frame_size",
//            FunctionDescriptor.ofVoid(C_POINTER, C_LONG_LONG));
//
//    public static final MethodHandle mk_decoder_set_cb = getHandle("mk_decoder_set_cb",
//            FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));
//
//    public static final MethodHandle mk_decoder_set_cb2 = getHandle("mk_decoder_set_cb2",
//            FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER));
//
//    public static final MethodHandle mk_decoder_get_context = getHandle("mk_decoder_get_context",
//            FunctionDescriptor.of(C_POINTER, C_POINTER));
//
//    public static final MethodHandle mk_frame_pix_ref = getHandle("mk_frame_pix_ref",
//            FunctionDescriptor.of(C_POINTER, C_POINTER));
//
//    public static final MethodHandle mk_frame_pix_unref = getHandle("mk_frame_pix_unref",
//            FunctionDescriptor.ofVoid(C_POINTER));
//
//    public static final MethodHandle mk_frame_pix_from_av_frame = getHandle("mk_frame_pix_from_av_frame",
//            FunctionDescriptor.of(C_POINTER, C_POINTER));
//
//    public static final MethodHandle mk_frame_pix_from_buffer = getHandle("mk_frame_pix_from_buffer",
//            FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER, C_INT));
//
//    public static final MethodHandle mk_frame_pix_get_av_frame = getHandle("mk_frame_pix_get_av_frame",
//            FunctionDescriptor.of(C_POINTER, C_POINTER));
//
//    public static final MethodHandle mk_swscale_create = getHandle("mk_swscale_create",
//            FunctionDescriptor.of(C_POINTER, C_INT, C_INT, C_INT));
//
//    public static final MethodHandle mk_swscale_release = getHandle("mk_swscale_release",
//            FunctionDescriptor.ofVoid(C_POINTER));
//
//    public static final MethodHandle mk_swscale_input_frame = getHandle("mk_swscale_input_frame",
//            FunctionDescriptor.of(C_INT, C_POINTER, C_POINTER, C_POINTER));
//
//    public static final MethodHandle mk_swscale_input_frame2 = getHandle("mk_swscale_input_frame2",
//            FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER));
//
//    public static final MethodHandle mk_get_av_frame_data = getHandle("mk_get_av_frame_data",
//            FunctionDescriptor.of(C_POINTER, C_POINTER));
//
//    public static final MethodHandle mk_set_av_frame_data = getHandle("mk_set_av_frame_data",
//            FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_INT));
//
//    public static final MethodHandle mk_get_av_frame_line_size = getHandle("mk_get_av_frame_line_size",
//            FunctionDescriptor.of(C_POINTER, C_POINTER));
//
//    public static final MethodHandle mk_set_av_frame_line_size = getHandle("mk_set_av_frame_line_size",
//            FunctionDescriptor.ofVoid(C_POINTER, C_INT, C_INT));
//
//    public static final MethodHandle mk_get_av_frame_dts = getHandle("mk_get_av_frame_dts",
//            FunctionDescriptor.of(C_LONG_LONG, C_POINTER));
//
//    public static final MethodHandle mk_set_av_frame_dts = getHandle("mk_set_av_frame_dts",
//            FunctionDescriptor.ofVoid(C_POINTER, C_LONG_LONG));
//
//    public static final MethodHandle mk_get_av_frame_pts = getHandle("mk_get_av_frame_pts",
//            FunctionDescriptor.of(C_LONG_LONG, C_POINTER));
//
//    public static final MethodHandle mk_set_av_frame_pts = getHandle("mk_set_av_frame_pts",
//            FunctionDescriptor.ofVoid(C_POINTER, C_LONG_LONG));
//
//    public static final MethodHandle mk_get_av_frame_width = getHandle("mk_get_av_frame_width",
//            FunctionDescriptor.of(C_INT, C_POINTER));
//
//    public static final MethodHandle mk_set_av_frame_width = getHandle("mk_set_av_frame_width",
//            FunctionDescriptor.ofVoid(C_POINTER, C_INT));
//
//    public static final MethodHandle mk_get_av_frame_height = getHandle("mk_get_av_frame_height",
//            FunctionDescriptor.of(C_INT, C_POINTER));
//
//    public static final MethodHandle mk_set_av_frame_height = getHandle("mk_set_av_frame_height",
//            FunctionDescriptor.ofVoid(C_POINTER, C_INT));
//
//    public static final MethodHandle mk_get_av_frame_format = getHandle("mk_get_av_frame_format",
//            FunctionDescriptor.of(C_INT, C_POINTER));
//
//    public static final MethodHandle mk_set_av_frame_format = getHandle("mk_set_av_frame_format",
//            FunctionDescriptor.ofVoid(C_POINTER, C_INT));

    // ==================== mk_util.h ====================

    /**
     * 释放mk api内部malloc的资源
     */
    public static final MethodHandle mk_free = getHandle("mk_free", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 获取本程序可执行文件路径
     *  文件路径，使用完后需要自己mk_free
     */
    public static final MethodHandle mk_util_get_exe_path = getHandle("mk_util_get_exe_path", FunctionDescriptor.of(C_POINTER));

    /**
     * 获取本程序可执行文件相同目录下文件的绝对路径
     *  relative_path 同目录下文件的路径相对,可以为null
     *  文件路径，使用完后需要自己mk_free
     */
    public static final MethodHandle mk_util_get_exe_dir = getHandle("mk_util_get_exe_dir", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 获取unix标准的系统时间戳
     *  当前系统时间戳
     */
    public static final MethodHandle mk_util_get_current_millisecond = getHandle("mk_util_get_current_millisecond", FunctionDescriptor.of(C_LONG_LONG));

    /**
     * 获取时间字符串
     *  fmt 时间格式，譬如%Y-%m-%d %H:%M:%S
     *  时间字符串，使用完后需要自己mk_free
     */
    public static final MethodHandle mk_util_get_current_time_string = getHandle("mk_util_get_current_time_string", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 打印二进制为字符串
     *  buf 二进制数据
     *  len 数据长度
     *  可打印的调试信息，使用完后需要自己mk_free
     */
    public static final MethodHandle mk_util_hex_dump = getHandle("mk_util_hex_dump", FunctionDescriptor.of(C_POINTER, C_POINTER, C_INT));

    /**
     * 创建ini配置对象
     */
    public static final MethodHandle mk_ini_create = getHandle("mk_ini_create", FunctionDescriptor.of(C_POINTER));

    /**
     * 返回全局默认ini配置
     *  全局默认ini配置，请勿用mk_ini_release释放它
     */
    public static final MethodHandle mk_ini_default = getHandle("mk_ini_default", FunctionDescriptor.of(C_POINTER));

    /**
     * 加载ini配置文件内容
     *  ini ini对象
     *  str 配置文件内容
     */
    public static final MethodHandle mk_ini_load_string = getHandle("mk_ini_load_string", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));

    /**
     * 加载ini配置文件
     *  ini ini对象
     *  file 配置文件路径
     */
    public static final MethodHandle mk_ini_load_file = getHandle("mk_ini_load_file", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));

    /**
     * 销毁ini配置对象
     */
    public static final MethodHandle mk_ini_release = getHandle("mk_ini_release", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 添加或覆盖配置项
     *  ini 配置对象
     *  key 配置名，两段式，如：field.key
     *  value 配置值
     */
    public static final MethodHandle mk_ini_set_option = getHandle("mk_ini_set_option", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_ini_set_option_int = getHandle("mk_ini_set_option_int", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_INT));

    /**
     * 获取配置项
     *  ini 配置对象
     *  key 配置名，两段式，如：field.key
     *  配置不存在返回NULL，否则返回配置值
     */
    public static final MethodHandle mk_ini_get_option = getHandle("mk_ini_get_option", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER));

    /**
     * 删除配置项
     *  ini 配置对象
     *  key 配置名，两段式，如：field.key
     *  1: 成功，0: 该配置不存在
     */
    public static final MethodHandle mk_ini_del_option = getHandle("mk_ini_del_option", FunctionDescriptor.of(C_INT, C_POINTER, C_POINTER));

    /**
     * 导出为配置文件内容
     *  ini 配置对象
     *  配置文件内容字符串，用完后需要自行mk_free
     */
    public static final MethodHandle mk_ini_dump_string = getHandle("mk_ini_dump_string", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 导出配置文件到文件
     *  ini 配置对象
     *  file 配置文件路径
     */
    public static final MethodHandle mk_ini_dump_file = getHandle("mk_ini_dump_file", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));

    /**
     * 获取内存数据统计
     *  cb 回调函数
     *  user_data 用户数据指针
     *  free_cb 用户数据释放回调
     */
    public static final MethodHandle mk_get_statistic = getHandle("mk_get_statistic", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_log_printf = getHandle("mk_log_printf", FunctionDescriptor.ofVoid(C_INT, C_POINTER, C_POINTER, C_INT, C_POINTER, C_POINTER));

    // ==================== mk_events.h ====================



    public static final MethodHandle mk_events_listen = getHandle("mk_events_listen", FunctionDescriptor.ofVoid(C_POINTER));

    // ==================== mk_events_objects.h ====================

    /**
     * GMT 标准时间，单位秒
     */
    public static final MethodHandle mk_record_info_get_start_time = getHandle("mk_record_info_get_start_time", FunctionDescriptor.of(C_LONG_LONG, C_POINTER));

    /**
     * 录像长度，单位秒
     */
    public static final MethodHandle mk_record_info_get_time_len = getHandle("mk_record_info_get_time_len", FunctionDescriptor.of(C_FLOAT, C_POINTER));

    /**
     * 文件大小，单位 BYTE
     */
    public static final MethodHandle mk_record_info_get_file_size = getHandle("mk_record_info_get_file_size", FunctionDescriptor.of(C_LONG_LONG, C_POINTER));

    /**
     * 文件路径
     */
    public static final MethodHandle mk_record_info_get_file_path = getHandle("mk_record_info_get_file_path", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 文件名称
     */
    public static final MethodHandle mk_record_info_get_file_name = getHandle("mk_record_info_get_file_name", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 文件夹路径
     */
    public static final MethodHandle mk_record_info_get_folder = getHandle("mk_record_info_get_folder", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 播放路径
     */
    public static final MethodHandle mk_record_info_get_url = getHandle("mk_record_info_get_url", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 虚拟主机
     */
    public static final MethodHandle mk_record_info_get_vhost = getHandle("mk_record_info_get_vhost", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 应用名称
     */
    public static final MethodHandle mk_record_info_get_app = getHandle("mk_record_info_get_app", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 流 ID
     */
    public static final MethodHandle mk_record_info_get_stream = getHandle("mk_record_info_get_stream", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * Parser::Method(),获取命令字，譬如GET/POST
     */
    public static final MethodHandle mk_parser_get_method = getHandle("mk_parser_get_method", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * Parser::Url(),获取HTTP的访问url(不包括?后面的参数)
     */
    public static final MethodHandle mk_parser_get_url = getHandle("mk_parser_get_url", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * Parser::Params(),?后面的参数字符串
     */
    public static final MethodHandle mk_parser_get_url_params = getHandle("mk_parser_get_url_params", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * Parser::getUrlArgs()["key"],获取?后面的参数中的特定参数
     */
    public static final MethodHandle mk_parser_get_url_param = getHandle("mk_parser_get_url_param", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER));

    /**
     * Parser::Tail()，获取协议相关信息，譬如 HTTP/1.1
     */
    public static final MethodHandle mk_parser_get_tail = getHandle("mk_parser_get_tail", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * Parser::getValues()["key"],获取HTTP头中特定字段
     */
    public static final MethodHandle mk_parser_get_header = getHandle("mk_parser_get_header", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER));

    /**
     * Parser::Content(),获取HTTP body
     */
    public static final MethodHandle mk_parser_get_content = getHandle("mk_parser_get_content", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER));

    /**
     * 循环获取所有header
     */
    public static final MethodHandle mk_parser_headers_for_each = getHandle("mk_parser_headers_for_each", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    /**
     * MediaInfo::param_strs
     */
    public static final MethodHandle mk_media_info_get_params = getHandle("mk_media_info_get_params", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * MediaInfo::schema
     */
    public static final MethodHandle mk_media_info_get_schema = getHandle("mk_media_info_get_schema", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * MediaInfo::vhost
     */
    public static final MethodHandle mk_media_info_get_vhost = getHandle("mk_media_info_get_vhost", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * MediaInfo::app
     */
    public static final MethodHandle mk_media_info_get_app = getHandle("mk_media_info_get_app", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * MediaInfo::stream
     */
    public static final MethodHandle mk_media_info_get_stream = getHandle("mk_media_info_get_stream", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * MediaInfo::host
     */
    public static final MethodHandle mk_media_info_get_host = getHandle("mk_media_info_get_host", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * MediaInfo::port
     */
    public static final MethodHandle mk_media_info_get_port = getHandle("mk_media_info_get_port", FunctionDescriptor.of(C_SHORT, C_POINTER));

    /**
     * MediaSource::getSchema()
     */
    public static final MethodHandle mk_media_source_get_schema = getHandle("mk_media_source_get_schema", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * MediaSource::getVhost()
     */
    public static final MethodHandle mk_media_source_get_vhost = getHandle("mk_media_source_get_vhost", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * MediaSource::getApp()
     */
    public static final MethodHandle mk_media_source_get_app = getHandle("mk_media_source_get_app", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * MediaSource::getId()
     */
    public static final MethodHandle mk_media_source_get_stream = getHandle("mk_media_source_get_stream", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * MediaSource::readerCount()
     */
    public static final MethodHandle mk_media_source_get_reader_count = getHandle("mk_media_source_get_reader_count", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * MediaSource::totalReaderCount()
     */
    public static final MethodHandle mk_media_source_get_total_reader_count = getHandle("mk_media_source_get_total_reader_count", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * get track count from MediaSource
     */
    public static final MethodHandle mk_media_source_get_track_count = getHandle("mk_media_source_get_track_count", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * copy track reference by index from MediaSource, please use mk_track_unref to release it
     */
    public static final MethodHandle mk_media_source_get_track = getHandle("mk_media_source_get_track", FunctionDescriptor.of(C_POINTER, C_POINTER, C_INT));

    /**
     * MediaSource::Track:loss
     */
    public static final MethodHandle mk_media_source_get_track_loss = getHandle("mk_media_source_get_track_loss", FunctionDescriptor.of(C_FLOAT, C_POINTER, C_POINTER));

    /**
     * MediaSource::broadcastMessage
     */
    public static final MethodHandle mk_media_source_broadcast_msg = getHandle("mk_media_source_broadcast_msg", FunctionDescriptor.of(C_INT, C_POINTER, C_POINTER, C_LONG_LONG));

    /**
     * MediaSource::getOriginUrl()
     */
    public static final MethodHandle mk_media_source_get_origin_url = getHandle("mk_media_source_get_origin_url", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * MediaSource::getOriginType()
     */
    public static final MethodHandle mk_media_source_get_origin_type = getHandle("mk_media_source_get_origin_type", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * MediaSource::getOriginTypeStr()
     */
    public static final MethodHandle mk_media_source_get_origin_type_str = getHandle("mk_media_source_get_origin_type_str", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * MediaSource::getCreateStamp()
     */
    public static final MethodHandle mk_media_source_get_create_stamp = getHandle("mk_media_source_get_create_stamp", FunctionDescriptor.of(C_LONG_LONG, C_POINTER));

    /**
     * MediaSource::isRecording()
     */
    public static final MethodHandle mk_media_source_is_recording = getHandle("mk_media_source_is_recording", FunctionDescriptor.of(C_INT, C_POINTER, C_INT));

    /**
     * MediaSource::getBytesSpeed()
     */
    public static final MethodHandle mk_media_source_get_bytes_speed = getHandle("mk_media_source_get_bytes_speed", FunctionDescriptor.of(C_INT, C_POINTER));

    /**
     * MediaSource::getAliveSecond()
     */
    public static final MethodHandle mk_media_source_get_alive_second = getHandle("mk_media_source_get_alive_second", FunctionDescriptor.of(C_LONG_LONG, C_POINTER));

    /**
     * MediaSource::close(),
     * 直播源在ZLMediaKit中被称作为MediaSource，
     * 目前支持3种，分别是RtmpMediaSource、RtspMediaSource、HlsMediaSource
     * 源的产生有被动和主动方式:
     * 被动方式分别是rtsp/rtmp/rtp推流、mp4点播
     * 主动方式包括mk_media_create创建的对象(DevChannel)、mk_proxy_player_create创建的对象(PlayerProxy)
     * 被动方式你不用做任何处理，ZLMediaKit已经默认适配了MediaSource::close()事件，都会关闭直播流
     * 主动方式你要设置这个事件的回调，你要自己选择删除对象
     * 通过mk_proxy_player_set_on_close、mk_media_set_on_close函数可以设置回调,
     * 请在回调中删除对象来完成媒体的关闭，否则又为什么要调用mk_media_source_close函数？
     *  ctx 对象
     *  force 是否强制关闭，如果强制关闭，在有人观看的情况下也会关闭
     *  0代表失败，1代表成功
     */
    public static final MethodHandle mk_media_source_close = getHandle("mk_media_source_close", FunctionDescriptor.of(C_INT, C_POINTER, C_INT));

    /**
     * MediaSource::seekTo()
     */
    public static final MethodHandle mk_media_source_seek_to = getHandle("mk_media_source_seek_to", FunctionDescriptor.of(C_INT, C_POINTER, C_INT));

    public static final MethodHandle mk_media_source_set_speed = getHandle("mk_media_source_set_speed", FunctionDescriptor.ofVoid(C_POINTER, C_FLOAT));

    /**
     * rtp推流成功与否的回调(第一次成功后，后面将一直重试)
     * MediaSource::startSendRtp,请参考mk_media_start_send_rtp,注意ctx参数类型不一样
     */
    public static final MethodHandle mk_media_source_start_send_rtp = getHandle("mk_media_source_start_send_rtp", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_SHORT, C_POINTER, C_INT, C_POINTER, C_POINTER));

    public static final MethodHandle mk_media_source_start_send_rtp2 = getHandle("mk_media_source_start_send_rtp2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_SHORT, C_POINTER, C_INT, C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_media_source_start_send_rtp3 = getHandle("mk_media_source_start_send_rtp3", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_SHORT, C_POINTER, C_INT, C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_media_source_start_send_rtp4 = getHandle("mk_media_source_start_send_rtp4", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_SHORT, C_POINTER, C_INT, C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * MediaSource::stopSendRtp，请参考mk_media_stop_send_rtp,注意ctx参数类型不一样
     */
    public static final MethodHandle mk_media_source_stop_send_rtp = getHandle("mk_media_source_stop_send_rtp", FunctionDescriptor.of(C_INT, C_POINTER));

    public static final MethodHandle mk_media_source_find = getHandle("mk_media_source_find", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_INT, C_POINTER, C_POINTER));

    public static final MethodHandle mk_media_source_find2 = getHandle("mk_media_source_find2", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_INT));

    public static final MethodHandle mk_media_source_for_each = getHandle("mk_media_source_for_each", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 生成HttpStringBody
     *  str 字符串指针
     *  len 字符串长度，为0则用strlen获取
     */
    public static final MethodHandle mk_http_body_from_string = getHandle("mk_http_body_from_string", FunctionDescriptor.of(C_POINTER, C_POINTER, C_LONG_LONG));

    /**
     * 生成HttpBufferBody
     *  buffer mk_buffer对象
     */
    public static final MethodHandle mk_http_body_from_buffer = getHandle("mk_http_body_from_buffer", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 生成HttpFileBody
     *  file_path 文件完整路径
     */
    public static final MethodHandle mk_http_body_from_file = getHandle("mk_http_body_from_file", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 生成HttpMultiFormBody
     *  key_val 参数key-value
     *  file_path 文件完整路径
     */
    public static final MethodHandle mk_http_body_from_multi_form = getHandle("mk_http_body_from_multi_form", FunctionDescriptor.of(C_POINTER, C_POINTER, C_POINTER));

    /**
     * 销毁HttpBody
     */
    public static final MethodHandle mk_http_body_release = getHandle("mk_http_body_release", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * HttpSession::HttpResponseInvoker(const string &codeOut, const StrCaseMap &headerOut, const HttpBody::Ptr &body);
     *  response_code 譬如200
     *  response_header 返回的http头
     *  response_body body对象
     */
    public static final MethodHandle mk_http_response_invoker_do = getHandle("mk_http_response_invoker_do", FunctionDescriptor.ofVoid(C_POINTER, C_INT, C_POINTER, C_POINTER));

    /**
     * HttpSession::HttpResponseInvoker(const string &codeOut, const StrCaseMap &headerOut, const string &body);
     *  response_code 譬如200
     *  response_header 返回的http头
     *  response_content 返回的content部分，譬如一个网页内容
     */
    public static final MethodHandle mk_http_response_invoker_do_string = getHandle("mk_http_response_invoker_do_string", FunctionDescriptor.ofVoid(C_POINTER, C_INT, C_POINTER, C_POINTER));

    /**
     * HttpSession::HttpResponseInvoker(const StrCaseMap &requestHeader,const StrCaseMap &responseHeader,const string &filePath);
     *  request_parser 请求事件中的mk_parser对象，用于提取其中http头中的Range字段，通过该字段先fseek然后再发送文件部分片段
     *  response_header 返回的http头
     *  response_file_path 返回的content部分，譬如/path/to/html/file
     */
    public static final MethodHandle mk_http_response_invoker_do_file = getHandle("mk_http_response_invoker_do_file", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 克隆mk_http_response_invoker对象，通过克隆对象为堆对象，可以实现跨线程异步执行mk_http_response_invoker_do
     * 如果是同步执行mk_http_response_invoker_do，那么没必要克隆对象
     */
    public static final MethodHandle mk_http_response_invoker_clone = getHandle("mk_http_response_invoker_clone", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 销毁堆上的克隆对象
     */
    public static final MethodHandle mk_http_response_invoker_clone_release = getHandle("mk_http_response_invoker_clone_release", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * HttpSession::HttpAccessPathInvoker(const string &errMsg,const string &accessPath, int cookieLifeSecond);
     *  err_msg 如果为空，则代表鉴权通过，否则为错误提示,可以为null
     *  access_path 运行或禁止访问的根目录,可以为null
     *  cookie_life_second 鉴权cookie有效期
     */
    public static final MethodHandle mk_http_access_path_invoker_do = getHandle("mk_http_access_path_invoker_do", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_INT));

    /**
     * 克隆mk_http_access_path_invoker对象，通过克隆对象为堆对象，可以实现跨线程异步执行mk_http_access_path_invoker_do
     * 如果是同步执行mk_http_access_path_invoker_do，那么没必要克隆对象
     */
    public static final MethodHandle mk_http_access_path_invoker_clone = getHandle("mk_http_access_path_invoker_clone", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 销毁堆上的克隆对象
     */
    public static final MethodHandle mk_http_access_path_invoker_clone_release = getHandle("mk_http_access_path_invoker_clone_release", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 执行RtspSession::onGetRealm
     *  realm 该rtsp流是否需要开启rtsp专属鉴权，至null或空字符串则不鉴权
     */
    public static final MethodHandle mk_rtsp_get_realm_invoker_do = getHandle("mk_rtsp_get_realm_invoker_do", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));

    /**
     * 克隆mk_rtsp_get_realm_invoker对象，通过克隆对象为堆对象，可以实现跨线程异步执行mk_rtsp_get_realm_invoker_do
     * 如果是同步执行mk_rtsp_get_realm_invoker_do，那么没必要克隆对象
     */
    public static final MethodHandle mk_rtsp_get_realm_invoker_clone = getHandle("mk_rtsp_get_realm_invoker_clone", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 销毁堆上的克隆对象
     */
    public static final MethodHandle mk_rtsp_get_realm_invoker_clone_release = getHandle("mk_rtsp_get_realm_invoker_clone_release", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 执行RtspSession::onAuth
     *  encrypted 为true是则表明是md5加密的密码，否则是明文密码, 在请求明文密码时如果提供md5密码者则会导致认证失败
     *  pwd_or_md5 明文密码或者md5加密的密码
     */
    public static final MethodHandle mk_rtsp_auth_invoker_do = getHandle("mk_rtsp_auth_invoker_do", FunctionDescriptor.ofVoid(C_POINTER, C_INT, C_POINTER));

    /**
     * 克隆mk_rtsp_auth_invoker对象，通过克隆对象为堆对象，可以实现跨线程异步执行mk_rtsp_auth_invoker_do
     * 如果是同步执行mk_rtsp_auth_invoker_do，那么没必要克隆对象
     */
    public static final MethodHandle mk_rtsp_auth_invoker_clone = getHandle("mk_rtsp_auth_invoker_clone", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 销毁堆上的克隆对象
     */
    public static final MethodHandle mk_rtsp_auth_invoker_clone_release = getHandle("mk_rtsp_auth_invoker_clone_release", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 执行Broadcast::PublishAuthInvoker
     *  err_msg 为空或null则代表鉴权成功
     *  enable_hls 是否允许转换hls
     *  enable_mp4 是否运行MP4录制
     */
    public static final MethodHandle mk_publish_auth_invoker_do = getHandle("mk_publish_auth_invoker_do", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_INT, C_INT));

    public static final MethodHandle mk_publish_auth_invoker_do2 = getHandle("mk_publish_auth_invoker_do2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    /**
     * 克隆mk_publish_auth_invoker对象，通过克隆对象为堆对象，可以实现跨线程异步执行mk_publish_auth_invoker_do
     * 如果是同步执行mk_publish_auth_invoker_do，那么没必要克隆对象
     */
    public static final MethodHandle mk_publish_auth_invoker_clone = getHandle("mk_publish_auth_invoker_clone", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 销毁堆上的克隆对象
     */
    public static final MethodHandle mk_publish_auth_invoker_clone_release = getHandle("mk_publish_auth_invoker_clone_release", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 执行Broadcast::AuthInvoker
     *  err_msg 为空或null则代表鉴权成功
     */
    public static final MethodHandle mk_auth_invoker_do = getHandle("mk_auth_invoker_do", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));

    /**
     * 克隆mk_auth_invoker对象，通过克隆对象为堆对象，可以实现跨线程异步执行mk_auth_invoker_do
     * 如果是同步执行mk_auth_invoker_do，那么没必要克隆对象
     */
    public static final MethodHandle mk_auth_invoker_clone = getHandle("mk_auth_invoker_clone", FunctionDescriptor.of(C_POINTER, C_POINTER));

    /**
     * 销毁堆上的克隆对象
     */
    public static final MethodHandle mk_auth_invoker_clone_release = getHandle("mk_auth_invoker_clone_release", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * 发送rtc数据通道
     *  ctx 数据通道对象
     *  streamId 流id
     *  ppid 协议id
     *  msg 数据
     *  len 数据长度
     */
    public static final MethodHandle mk_rtc_send_datachannel = getHandle("mk_rtc_send_datachannel", FunctionDescriptor.ofVoid(C_POINTER, C_SHORT, C_INT, C_POINTER, C_LONG_LONG));

    // ==================== mk_webrtc.h ====================

    /**
     * webrtc交换sdp，根据offer sdp生成answer sdp
     *  user_data 回调用户指针
     *  cb 回调函数
     *  type webrtc插件类型，支持echo,play,push
     *  offer webrtc offer sdp
     *  url rtc url, 例如 rtc://__defaultVhost/app/stream?key1=val1&key2=val2
     */
    public static final MethodHandle mk_webrtc_get_answer_sdp = getHandle("mk_webrtc_get_answer_sdp", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_webrtc_get_answer_sdp2 = getHandle("mk_webrtc_get_answer_sdp2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * 获取webrtc proxy player 信息
     *  ctx
     *  cb
     */
    public static final MethodHandle mk_webrtc_get_proxy_player_info = getHandle("mk_webrtc_get_proxy_player_info", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER));

    /**
     * WebRTC-注册到信令服务器
     *  room_id 房间id
     *  server_host 信令服务器host
     *  server_port 信令服务器port
     *  ssl 是否启用ssl
     *  cb 回调函数
     */
    public static final MethodHandle mk_webrtc_add_room_keeper = getHandle("mk_webrtc_add_room_keeper", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_SHORT, C_INT, C_POINTER, C_POINTER));

    public static final MethodHandle mk_webrtc_add_room_keeper2 = getHandle("mk_webrtc_add_room_keeper2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_SHORT, C_INT, C_POINTER, C_POINTER, C_POINTER));

    /**
     * WebRTC-从信令服务器注销
     *  room_key 房间key
     *  cb 回调函数
     */
    public static final MethodHandle mk_webrtc_del_room_keeper = getHandle("mk_webrtc_del_room_keeper", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER));

    public static final MethodHandle mk_webrtc_del_room_keeper2 = getHandle("mk_webrtc_del_room_keeper2", FunctionDescriptor.ofVoid(C_POINTER, C_POINTER, C_POINTER, C_POINTER));

    /**
     * WebRTC-Peer查看注册信息
     */
    public static final MethodHandle mk_webrtc_list_room_keeper = getHandle("mk_webrtc_list_room_keeper", FunctionDescriptor.ofVoid(C_POINTER));

    /**
     * WebRTC-信令服务器查看注册信息
     */
    public static final MethodHandle mk_webrtc_list_rooms = getHandle("mk_webrtc_list_rooms", FunctionDescriptor.ofVoid(C_POINTER));



    //======================================================回调=================================================
//    private static MethodHandle createInvokeHandle(Class<?> targetClass, String methodName,
//                                                   Class<?> returnType, Class<?>... paramTypes) {
//        try {
//            return MethodHandles.lookup().findVirtual(targetClass, methodName,MethodType.methodType(returnType, paramTypes));
//        } catch (NoSuchMethodException | IllegalAccessException e) {
//            throw new RuntimeException("Failed to create MethodHandle for " + methodName, e);
//        }
//    }
//    /**
//     * 通用回调转换方法
//     * @param callback 回调实例
//     * @param methodHandle 对应的 MethodHandle
//     * @param paramTypes 参数类型数组
//     * @param arena 内存作用域
//     * @return Native 函数指针
//     */
//    public static MemorySegment toNativeCallback(Object callback, MethodHandle methodHandle,
//                                                 Class<?>[] paramTypes, Arena arena) {
//        if (callback == null) {
//            return MemorySegment.NULL;
//        }
//        MethodHandle boundHandle = methodHandle.bindTo(callback);
//        FunctionDescriptor descriptor = descriptorOf(void.class, paramTypes);
//        return LINKER.upcallStub(boundHandle, descriptor, arena);
//    }


//    /**
//     * 带返回值的通用回调转换方法
//     */
//    public static MemorySegment toNativeCallbackWithReturn(Object callback, MethodHandle methodHandle,
//                                                           Class<?> returnType, Class<?>[] paramTypes, Arena arena) {
//        if (callback == null) {
//            return MemorySegment.NULL;
//        }
//        MethodHandle boundHandle = methodHandle.bindTo(callback);
//        FunctionDescriptor descriptor = descriptorOf(returnType, paramTypes);
//        return LINKER.upcallStub(boundHandle, descriptor, arena);
//    }
//
//    public static FunctionDescriptor descriptorOf(Class<?> returnType, Class<?>... paramTypes) {
//        SequenceLayout addressLayout = MemoryLayout.sequenceLayout(0, ValueLayout.ADDRESS);
//        MemoryLayout[] paramLayouts = new MemoryLayout[paramTypes.length];
//        for (int i = 0; i < paramTypes.length; i++) {
//            if (paramTypes[i] == MemorySegment.class) {
//                paramLayouts[i] = ValueLayout.ADDRESS;
//            } else if (paramTypes[i] == int.class) {
//                paramLayouts[i] = ValueLayout.JAVA_INT;
//            } else if (paramTypes[i] == long.class) {
//                paramLayouts[i] = ValueLayout.JAVA_LONG;
//            } else if (paramTypes[i] == short.class) {
//                paramLayouts[i] = ValueLayout.JAVA_SHORT;
//            } else if (paramTypes[i] == byte.class) {
//                paramLayouts[i] = ValueLayout.JAVA_BYTE;
//            } else if (paramTypes[i] == float.class) {
//                paramLayouts[i] = ValueLayout.JAVA_FLOAT;
//            } else if (paramTypes[i] == double.class) {
//                paramLayouts[i] = ValueLayout.JAVA_DOUBLE;
//            } else if (paramTypes[i] == boolean.class) {
//                paramLayouts[i] = ValueLayout.JAVA_BOOLEAN;
//            } else {
//                // String 或其他引用类型 -> 转为 ADDRESS (C 字符串指针)
//                paramLayouts[i] = ValueLayout.ADDRESS;
//            }
//        }
//
//        MemoryLayout returnLayout;
//        if (returnType == void.class) {
//            return FunctionDescriptor.ofVoid(paramLayouts);
//        } else if (returnType == int.class) {
//            return FunctionDescriptor.of(ValueLayout.JAVA_INT, paramLayouts);
//        } else if (returnType == long.class) {
//            return FunctionDescriptor.of(ValueLayout.JAVA_LONG, paramLayouts);
//        } else if (returnType == short.class) {
//            return FunctionDescriptor.of(ValueLayout.JAVA_SHORT, paramLayouts);
//        } else if (returnType == byte.class) {
//            return FunctionDescriptor.of(ValueLayout.JAVA_BYTE, paramLayouts);
//        } else if (returnType == float.class) {
//            return FunctionDescriptor.of(ValueLayout.JAVA_FLOAT, paramLayouts);
//        } else if (returnType == double.class) {
//            return FunctionDescriptor.of(ValueLayout.JAVA_DOUBLE, paramLayouts);
//        } else if (returnType == boolean.class) {
//            return FunctionDescriptor.of(ValueLayout.JAVA_BOOLEAN, paramLayouts);
//        } else {
//            return FunctionDescriptor.of(ValueLayout.ADDRESS, paramLayouts);
//        }
//    }
//
//    private static final MethodHandle IMKCloseEventCallBack = createInvokeHandle(IMKCloseEventCallBack.class, "invoke", void.class, MemorySegment.class);
//    private static final MethodHandle IMKFlowReportCallBack = createInvokeHandle(IMKFlowReportCallBack.class, "invoke", void.class, MemorySegment.class, long.class, long.class, int.class, MemorySegment.class);
//    private static final MethodHandle IMKFrameDataRelease = createInvokeHandle(IMKFrameDataRelease.class, "invoke", void.class, MemorySegment.class, MemorySegment.class);
//    private static final MethodHandle IMKFrameMergerCallBack = createInvokeHandle(IMKFrameMergerCallBack.class, "invoke", void.class, MemorySegment.class, long.class, long.class, MemorySegment.class, int.class);
//    private static final MethodHandle IMKFrameOutCallBack = createInvokeHandle(IMKFrameOutCallBack.class, "invoke", void.class, MemorySegment.class, MemorySegment.class);
//    private static final MethodHandle IMKFreeUserDataCallBack = createInvokeHandle(IMKFreeUserDataCallBack.class, "invoke", void.class, MemorySegment.class);
//    private static final MethodHandle IMKGetStatisticCallBack = createInvokeHandle(IMKGetStatisticCallBack.class, "invoke", void.class, MemorySegment.class, MemorySegment.class);
//    private static final MethodHandle IMKH264SplitterFrame = createInvokeHandle(IMKH264SplitterFrame.class, "invoke", void.class, MemorySegment.class, MemorySegment.class, MemorySegment.class, int.class);
//    private static final MethodHandle IMKHttpAccessCallBack = createInvokeHandle(IMKHttpAccessCallBack.class, "invoke", void.class, MemorySegment.class, String.class, int.class, MemorySegment.class, MemorySegment.class);
//    private static final MethodHandle IMKHttpBeforeAccessCallBack = createInvokeHandle(IMKHttpBeforeAccessCallBack.class, "invoke", void.class, MemorySegment.class, String.class, MemorySegment.class);
//    private static final MethodHandle IMKHttpRequestCallBack = createInvokeHandle(IMKHttpRequestCallBack.class, "invoke", void.class, MemorySegment.class, MemorySegment.class, MemorySegment.class, MemorySegment.class);
//    private static final MethodHandle IMKLogCallBack = createInvokeHandle(IMKLogCallBack.class, "invoke", void.class, int.class, String.class, int.class, String.class, String.class);
//    private static final MethodHandle IMKMediaCloseCallBack = createInvokeHandle(IMKMediaCloseCallBack.class, "invoke", void.class, MemorySegment.class);
//    private static final MethodHandle IMKMpegMuxerFrameCallBack = createInvokeHandle(IMKMpegMuxerFrameCallBack.class, "invoke", void.class, MemorySegment.class, MemorySegment.class, MemorySegment.class, long.class, long.class, int.class);
//    private static final MethodHandle IMKNoFoundCallBack = createInvokeHandle(IMKNoFoundCallBack.class, "invoke", int.class, MemorySegment.class, MemorySegment.class);
//    private static final MethodHandle IMKNoReaderCallBack = createInvokeHandle(IMKNoReaderCallBack.class, "invoke", void.class, MemorySegment.class);
//    private static final MethodHandle IMKParserHeaderCallBack = createInvokeHandle(IMKParserHeaderCallBack.class, "invoke", void.class, MemorySegment.class, MemorySegment.class);
//    private static final MethodHandle IMKPauseEventCallBack = createInvokeHandle(IMKPauseEventCallBack.class, "invoke", void.class, MemorySegment.class, int.class);
//    private static final MethodHandle IMKPlayCallBack = createInvokeHandle(IMKPlayCallBack.class, "invoke", void.class, MemorySegment.class, MemorySegment.class, MemorySegment.class);
//    private static final MethodHandle IMKPlayEventCallBack = createInvokeHandle(IMKPlayEventCallBack.class, "invoke", void.class, MemorySegment.class, int.class, String.class, MemorySegment.class, int.class);
//    private static final MethodHandle IMKProxyPlayerCallBack = createInvokeHandle(IMKProxyPlayerCallBack.class, "invoke", void.class, MemorySegment.class, int.class, MemorySegment.class, int.class);
//    private static final MethodHandle IMKPsDecoderFrameCallBack = createInvokeHandle(IMKPsDecoderFrameCallBack.class, "invoke", void.class, MemorySegment.class, int.class, int.class, int.class, long.class, long.class, MemorySegment.class, long.class);
//    private static final MethodHandle IMKPsDecoderStreamCallBack = createInvokeHandle(IMKPsDecoderStreamCallBack.class, "invoke", void.class, MemorySegment.class, int.class, int.class, MemorySegment.class, long.class, int.class);
//    private static final MethodHandle IMKPublishCallBack = createInvokeHandle(IMKPublishCallBack.class, "invoke", void.class, MemorySegment.class, MemorySegment.class, MemorySegment.class);
//    private static final MethodHandle IMKPushEventCallBack = createInvokeHandle(IMKPushEventCallBack.class, "invoke", void.class, MemorySegment.class, int.class, String.class);
//    private static final MethodHandle IMKRecordMp4CallBack = createInvokeHandle(IMKRecordMp4CallBack.class, "invoke", void.class, MemorySegment.class);
//    private static final MethodHandle IMKRecordTsCallBack = createInvokeHandle(IMKRecordTsCallBack.class, "invoke", void.class, MemorySegment.class);
//    private static final MethodHandle IMKRtcSctpClosed = createInvokeHandle(IMKRtcSctpClosed.class, "invoke", void.class, MemorySegment.class);
//    private static final MethodHandle IMKRtcSctpConnected = createInvokeHandle(IMKRtcSctpConnected.class, "invoke", void.class, MemorySegment.class);
//    private static final MethodHandle IMKRtcSctpConnecting = createInvokeHandle(IMKRtcSctpConnecting.class, "invoke", void.class, MemorySegment.class);
//    private static final MethodHandle IMKRtcSctpFailed = createInvokeHandle(IMKRtcSctpFailed.class, "invoke", void.class, MemorySegment.class);
//    private static final MethodHandle IMKRtcSctpReceived = createInvokeHandle(IMKRtcSctpReceived.class, "invoke", void.class, MemorySegment.class, short.class, int.class, byte.class, long.class);
//    private static final MethodHandle IMKRtcSctpSend = createInvokeHandle(IMKRtcSctpSend.class, "invoke", void.class, MemorySegment.class, byte.class, long.class);
//    private static final MethodHandle IMKRtpGetInfoCallBack = createInvokeHandle(IMKRtpGetInfoCallBack.class, "invoke", void.class, int.class, String.class, short.class, String.class, short.class, String.class);
//    private static final MethodHandle IMKRtpServerConnectedCallBack = createInvokeHandle(IMKRtpServerConnectedCallBack.class, "invoke", void.class, MemorySegment.class, int.class, String.class, int.class);
//    private static final MethodHandle IMKRtpServerDetachCallBack = createInvokeHandle(IMKRtpServerDetachCallBack.class, "invoke", void.class, MemorySegment.class);
//    private static final MethodHandle IMKRtspAuthCallBack = createInvokeHandle(IMKRtspAuthCallBack.class, "invoke", void.class, MemorySegment.class, String.class, String.class, int.class, MemorySegment.class, MemorySegment.class);
//    private static final MethodHandle IMKRtspGetRealmCallBack = createInvokeHandle(IMKRtspGetRealmCallBack.class, "invoke", void.class, MemorySegment.class, String.class, String.class, int.class, MemorySegment.class, MemorySegment.class);
//    private static final MethodHandle IMKSeekEventCallBack = createInvokeHandle(IMKSeekEventCallBack.class, "invoke", int.class, MemorySegment.class, int.class);
//    private static final MethodHandle IMKSendRtpStopCallBack = createInvokeHandle(IMKSendRtpStopCallBack.class, "invoke", void.class, String.class, String.class, String.class, String.class, int.class, String.class);
//    private static final MethodHandle IMKShellLoginCallBack = createInvokeHandle(IMKShellLoginCallBack.class, "invoke", void.class, String.class, String.class, MemorySegment.class, MemorySegment.class);
//    private static final MethodHandle IMKSourceFindCallBack = createInvokeHandle(IMKSourceFindCallBack.class, "invoke", void.class, MemorySegment.class, MemorySegment.class);
//    private static final MethodHandle IMKSourceRegisterEventCallBack = createInvokeHandle(IMKSourceRegisterEventCallBack.class, "invoke", void.class, MemorySegment.class, MemorySegment.class, int.class);
//    private static final MethodHandle IMKSourceSendRtpResultCallBack = createInvokeHandle(IMKSourceSendRtpResultCallBack.class, "invoke", void.class, MemorySegment.class, short.class, int.class, String.class);
//    private static final MethodHandle IMKSpeedEventCallBack = createInvokeHandle(IMKSpeedEventCallBack.class, "invoke", void.class, MemorySegment.class, float.class);
//    private static final MethodHandle IMKStreamChangeCallBack = createInvokeHandle(IMKStreamChangeCallBack.class, "invoke", void.class, int.class, MemorySegment.class);
//    private static final MethodHandle IMKWebRtcGetAnwerSdpCallBack = createInvokeHandle(IMKWebRtcGetAnwerSdpCallBack.class, "invoke", void.class, MemorySegment.class, String.class, String.class);
//    private static final MethodHandle IMKWebRtcGetProxyPlayerInfoCallBack = createInvokeHandle(IMKWebRtcGetProxyPlayerInfoCallBack.class, "invoke", void.class, String.class, String.class);
//    private static final MethodHandle IMKWebRtcRoomKeeperDataCallBack = createInvokeHandle(IMKWebRtcRoomKeeperDataCallBack.class, "invoke", void.class, String.class);
//    private static final MethodHandle IMKWebRtcRoomKeeperInfoCallBack = createInvokeHandle(IMKWebRtcRoomKeeperInfoCallBack.class, "invoke", void.class, MemorySegment.class, String.class, String.class);


}