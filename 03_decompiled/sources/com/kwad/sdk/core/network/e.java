package com.kwad.sdk.core.network;

import com.hihonor.adsdk.base.ErrorCode;
import com.igexin.sdk.PushConsts;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    public final int errorCode;
    public final String msg;
    public static e aSl = new e(-1, "请求超时事件");
    public static e aSm = new e(-2, "请求异常");
    public static e aSn = new e(-1000, "该业务组件未加载");
    public static e aSo = new e(PushConsts.SET_FENCE_LABELS_ERROR_NULL, "网络错误");
    public static e aSp = new e(PushConsts.SET_FENCE_LABELS_ERROR_FREQUENCY, "数据解析错误");
    public static e aSq = new e(40003, "数据为空");
    public static e aSr = new e(40004, "视频资源缓存失败");
    public static e aSs = new e(PushConsts.SET_FENCE_LABELS_ERROR_EXCEPTION, "网络超时");
    public static e aSt = new e(40007, "图片下载失败");
    public static e aSu = new e(PushConsts.SET_FENCE_LABELS_NOTONLINE, "广告场景不匹配");
    public static e aSv = new e(PushConsts.SET_FENCE_LABELS_RESULT, "广告加载异常");
    public static e aSw = new e(40010, "activity场景不匹配");
    public static e aSx = new e(PushConsts.SET_FENCE_LABELS_TAG_ILLEGAL, "sdk初始化失败");
    public static e aSy = new e(40012, "权限未开启");
    public static e aSz = new e(40013, "SDK未调用start方法");
    public static e aSA = new e(ErrorCode.d.hnadsj, "更多视频请前往快手App查看");
    public static e aSB = new e(ErrorCode.d.hnadsk, "复制链接失败，请稍后重试");
    public static e aSC = new e(100008, "内容有点敏感，不可以发送哦");
    public static e aSD = new e(130001, "数据不存在");
    public static e aSE = new e(0, "网络超时");

    private e(int i, String str) {
        this.errorCode = i;
        this.msg = str;
    }
}
