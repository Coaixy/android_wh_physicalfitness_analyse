package com.cmic.tyrz_android_common.http;

import com.baidu.oauth.sdkbqt.result.OauthResult;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private int f4031a;
    private String b;

    private d(int i, String str) {
        this.f4031a = i;
        this.b = str;
    }

    public int a() {
        return this.f4031a;
    }

    public String b() {
        return this.b;
    }

    public static d a(int i) {
        switch (i) {
            case 102102:
                return new d(102102, OauthResult.RESULT_MSG_NETWORK_EXCEPTION);
            case 102223:
                return new d(102223, "数据解析异常");
            case 102508:
                return new d(102508, "数据网络切换失败");
            case 200025:
                return new d(200025, "登录超时");
            case 200039:
                return new d(200039, "电信取号接口失败");
            case 200050:
                return new d(200050, "EOF异常");
            default:
                return new d(i, OauthResult.RESULT_MSG_NETWORK_EXCEPTION);
        }
    }
}
