package com.yfanads.android.model;

import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;
import com.yfanads.android.db.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class YFAdError {
    public static final String ERROR_ADX_EXPOSURE = "9926";
    public static final String ERROR_ADX_REPLENISH_EXPOSURE = "15007";

    @Deprecated
    public static final String ERROR_BD_FAILED = "9911";

    @Deprecated
    public static final String ERROR_BD_NO_TYPE = "99142";
    public static final String ERROR_CSJ_CONTEXT = "9924";
    public static final String ERROR_DATA_NULL = "9901";
    public static final String ERROR_DEFAULT = "99";
    public static final String ERROR_EMPTY = "1006";
    public static final String ERROR_EXCEPTION_LOAD = "9902";
    public static final String ERROR_EXCEPTION_RENDER = "9904";
    public static final String ERROR_EXCEPTION_SHOW = "9903";
    public static final String ERROR_INIT_FAILED = "9916";
    public static final String ERROR_INTER_SHOW_FAILED = "9908";

    @Deprecated
    public static final String ERROR_KS_NO_TYPE = "99141";

    @Deprecated
    public static final String ERROR_NATIVE = "9920";
    public static final String ERROR_NET_ERROR = "1001";
    public static final String ERROR_NET_TIMEOUT = "1004";
    public static final String ERROR_NONE_SDK = "9905";

    @Deprecated
    public static final String ERROR_NONE_STRATEGY = "9907";
    public static final String ERROR_OPPO_CONTEXT = "9922";
    public static final String ERROR_OVER_DAY = "1008";
    public static final String ERROR_OVER_HOUR = "1007";
    public static final String ERROR_OVER_NUM = "1009";

    @Deprecated
    public static final String ERROR_RENDER_FAILED = "9915";
    public static final String ERROR_SHOP_MALL_SHOW_FAILED = "9909";
    public static final String ERROR_SUPPLIER_SELECT = "9906";
    public static final String ERROR_TANX_CONTEXT = "9925";
    public static final String ERROR_TOTAL_TIMEOUT = "1005";
    public static final String ERROR_VIVO_CONTEXT = "9923";
    public static final String ERROR_YLH_CONTEXT = "9921";
    public static final String REWARD_SERVER_FAIL = "9927";
    public String code;
    public String msg;

    public YFAdError(String str, String str2) {
        this.code = str;
        this.msg = str2;
    }

    public static YFAdError parseErr(int i) {
        return parseErr(i + "");
    }

    public String toString() {
        return "eCode = " + this.code + " , msg = " + this.msg;
    }

    public static YFAdError parseErr(String str) {
        return parseErr(str, "");
    }

    public static YFAdError parseErr(int i, String str) {
        return parseErr(i + "", str);
    }

    public static YFAdError parseErr(String str, String str2) {
        str.getClass();
        switch (str) {
            case "1001":
                return new YFAdError(str, e.a("亿帆_网络请求失败_", str2));
            case "1004":
                return new YFAdError(str, e.a("亿帆_广告单层超时_", str2));
            case "1005":
                return new YFAdError(str, e.a("亿帆_广告瀑布流超时_", str2));
            case "1006":
                return new YFAdError(str, e.a("亿帆_广告策略为空_", str2));
            case "1007":
                return new YFAdError(str, e.a("亿帆_广告超过限制_时_", str2));
            case "1008":
                return new YFAdError(str, e.a("亿帆_广告超过限制_天_", str2));
            case "1009":
                return new YFAdError(str, e.a("亿帆_广告超过间隔_次_", str2));
            case "9901":
                return new YFAdError(str, e.a("亿帆_广告返回的数据为空_", str2));
            case "9902":
                return new YFAdError(str, e.a("亿帆_", str2));
            case "9903":
                return new YFAdError(str, e.a("亿帆_广告展示异常_", str2));
            case "9904":
                return new YFAdError(str, e.a("亿帆_广告渲染异常_", str2));
            case "9905":
                return new YFAdError(str, e.a("亿帆_未接入广告源或适配器_", str2));
            case "9906":
                return new YFAdError(str, e.a("亿帆_广告策略调度异常_", str2));
            case "9907":
                return new YFAdError(str, e.a("亿帆_没有找到执行策略_", str2));
            case "9911":
                return new YFAdError(str, e.a("亿帆_百度广告加载失败_", str2));
            case "9915":
                return new YFAdError(str, e.a("亿帆_广告渲染失败_", str2));
            case "9916":
                return new YFAdError(str, e.a("亿帆_广告源初始化失败_", str2));
            case "9920":
                return new YFAdError(str, e.a("亿帆_自渲染失败_", str2));
            case "9921":
                return new YFAdError(str, e.a("亿帆_优量汇模板广告请求非activity上下文_", str2));
            case "9922":
                return new YFAdError(str, e.a("亿帆_OPPO广告请求非activity上下文_", str2));
            case "9923":
                return new YFAdError(str, e.a("亿帆_VIVO广告请求非activity上下文_", str2));
            case "9924":
                return new YFAdError(str, e.a("亿帆_穿山甲GroMore广告请求非activity上下文_", str2));
            case "9925":
                return new YFAdError(str, e.a("亿帆_TanX请求非activity上下文_", str2));
            case "99141":
                return new YFAdError(str, e.a("亿帆_没有快手类型_", str2));
            case "99142":
                return new YFAdError(str, e.a("亿帆_没有百度类型_", str2));
            default:
                try {
                    if (str.equals("20001") && !TextUtils.isEmpty(str2) && str2.contains("reason:")) {
                        String[] split = str2.split("reason:");
                        if (split.length > 1 && !TextUtils.isEmpty(split[1])) {
                            String trim = split[1].trim();
                            if (trim.contains("message")) {
                                return new YFAdError("99_" + str + BundleUtil.UNDERLINE_TAG + trim.split("message")[0], "亿帆_广告源_".concat(str2));
                            }
                            return new YFAdError("99_" + str + BundleUtil.UNDERLINE_TAG + trim, "亿帆_广告源_".concat(str2));
                        }
                        return new YFAdError("99_".concat(str), "亿帆_广告源_".concat(str2));
                    }
                    return new YFAdError("99_".concat(str), "亿帆_广告源_" + str2);
                } catch (Exception unused) {
                    return new YFAdError("99_".concat(str), e.a("亿帆_广告源_", str2));
                }
        }
    }
}
