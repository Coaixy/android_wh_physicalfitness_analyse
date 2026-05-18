package com.kwad.sdk.core.network;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ai;
import java.net.HttpURLConnection;
import java.net.URLEncoder;

@Deprecated
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class p {
    private static String aTj = "";
    private static String aTk = "";

    public static String Mb() {
        try {
            if (!TextUtils.isEmpty(aTj)) {
                return aTj;
            }
            String property = System.getProperty("http.agent");
            aTj = property;
            if (TextUtils.isEmpty(property)) {
                return aTj;
            }
            StringBuffer stringBuffer = new StringBuffer();
            int length = aTj.length();
            for (int i = 0; i < length; i++) {
                char charAt = aTj.charAt(i);
                if (charAt > 31 && charAt < 127) {
                    stringBuffer.append(charAt);
                }
                stringBuffer.append(String.format("\\u%04x", Integer.valueOf(charAt)));
            }
            String stringBuffer2 = stringBuffer.toString();
            aTj = stringBuffer2;
            return stringBuffer2;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String Mc() {
        String du;
        if (!TextUtils.isEmpty(aTk)) {
            return aTk;
        }
        Context context = ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getContext();
        if (context == null) {
            return "";
        }
        try {
            du = ai.du(context);
            aTk = du;
        } catch (Exception unused) {
        }
        if (!TextUtils.isEmpty(du)) {
            return aTk;
        }
        String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
        aTk = defaultUserAgent;
        String encode = URLEncoder.encode(defaultUserAgent, "UTF-8");
        aTk = encode;
        ai.ar(context, encode);
        return aTk;
    }

    public static void b(HttpURLConnection httpURLConnection) {
        httpURLConnection.setRequestProperty("User-Agent", getUserAgent());
        httpURLConnection.setRequestProperty("BrowserUa", Mc());
        httpURLConnection.setRequestProperty("SystemUa", Mb());
    }

    private static String getDefaultUserAgent() {
        return Mb() + "-ksad-android-5.1.20.1";
    }

    public static String getUserAgent() {
        String userAgent = ((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).getUserAgent();
        return TextUtils.isEmpty(userAgent) ? getDefaultUserAgent() : userAgent;
    }
}
