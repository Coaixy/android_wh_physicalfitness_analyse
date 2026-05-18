package com.alipay.sdk.app;

import com.baidu.oauth.sdkbqt.result.OauthResult;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public enum c {
    SUCCEEDED(9000, "处理成功"),
    FAILED(4000, "系统繁忙，请稍后再试"),
    CANCELED(6001, OauthResult.RESULT_MSG_USER_CANCEL),
    NETWORK_ERROR(6002, "网络连接异常"),
    PARAMS_ERROR(4001, OauthResult.RESULT_MSG_PARAMS_INVALID),
    DOUBLE_REQUEST(5000, "重复请求"),
    PAY_WAITTING(8000, "支付结果确认中");

    private int h;
    private String i;

    c(int i, String str) {
        this.h = i;
        this.i = str;
    }

    public void a(int i) {
        this.h = i;
    }

    public String b() {
        return this.i;
    }

    public static c b(int i) {
        return i != 4001 ? i != 5000 ? i != 8000 ? i != 9000 ? i != 6001 ? i != 6002 ? FAILED : NETWORK_ERROR : CANCELED : SUCCEEDED : PAY_WAITTING : DOUBLE_REQUEST : PARAMS_ERROR;
    }

    public int a() {
        return this.h;
    }

    public void a(String str) {
        this.i = str;
    }
}
