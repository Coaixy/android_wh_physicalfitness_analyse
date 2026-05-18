package com.geetest.core;

import android.text.TextUtils;
import com.geetest.core.q6;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class r6 implements HostnameVerifier {
    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
        boolean verify = defaultHostnameVerifier != null ? defaultHostnameVerifier.verify(str, sSLSession) : true;
        q6 q6Var = q6.a.f4364a;
        q6Var.getClass();
        return (TextUtils.isEmpty(str) ? false : q6Var.f4363a.contains(str)) && verify;
    }
}
