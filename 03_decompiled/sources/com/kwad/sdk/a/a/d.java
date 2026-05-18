package com.kwad.sdk.a.a;

import android.text.TextUtils;
import com.kwad.sdk.core.response.model.AdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    public static String H(AdInfo adInfo) {
        return com.kwad.sdk.core.config.e.Ko().replace("[appname]", adInfo.adBaseInfo.appName).replace("[appsize]", com.kwad.components.core.t.e.a(adInfo.adBaseInfo.packageSize, true)).replace("[appver]", adInfo.adBaseInfo.appVersion);
    }

    public static String Hn() {
        String Kp = com.kwad.sdk.core.config.e.Kp();
        return TextUtils.isEmpty(Kp) ? "安装" : Kp;
    }

    public static String Ho() {
        String Kq = com.kwad.sdk.core.config.e.Kq();
        return TextUtils.isEmpty(Kq) ? "取消" : Kq;
    }
}
