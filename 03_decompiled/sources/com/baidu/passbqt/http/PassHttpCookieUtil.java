package com.baidu.passbqt.http;

import android.annotation.TargetApi;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.alibaba.idst.nui.FileUtil;
import com.huawei.hms.framework.common.ContainerUtils;
import java.net.HttpCookie;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SimpleTimeZone;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class PassHttpCookieUtil {

    /* renamed from: a, reason: collision with root package name */
    private static final String f3733a = "PassHttpCookieUtil";
    private static final String b = "Set-Cookie";
    private static final String c = "EEE, dd-MMM-yyyy HH:mm:ss 'GMT'";
    private static final String d = "Cookie";
    private static final String e = "https://";

    @TargetApi(9)
    public static void a(Context context, HttpURLConnection httpURLConnection, PassHttpParamDTO passHttpParamDTO) {
        HttpCookie httpCookie;
        try {
            CookieSyncManager.createInstance(context);
            String cookie = CookieManager.getInstance().getCookie("https://" + new URI(passHttpParamDTO.f3734a).getHost());
            String str = f3733a;
            PassHttpUtils.a(str, "asyncCookie" + passHttpParamDTO.f);
            PassHttpUtils.a(str, "webviewCookies" + cookie);
            if (!passHttpParamDTO.f) {
                cookie = null;
            }
            List<HttpCookie> list = passHttpParamDTO.b;
            if (!TextUtils.isEmpty(cookie) || (list != null && !list.isEmpty())) {
                String str2 = "";
                String[] split = TextUtils.isEmpty(cookie) ? null : cookie.split(";");
                if (split != null && split.length > 0) {
                    for (String str3 : split) {
                        if (!TextUtils.isEmpty(str3)) {
                            List<HttpCookie> parse = HttpCookie.parse(str3);
                            if (!parse.isEmpty() && (httpCookie = parse.get(0)) != null && !httpCookie.hasExpired()) {
                                if (list != null) {
                                    for (HttpCookie httpCookie2 : list) {
                                        if (httpCookie.getName().equals(httpCookie2.getName()) && a(passHttpParamDTO.f3734a, httpCookie)) {
                                            httpCookie = httpCookie2;
                                        }
                                    }
                                }
                                if (!httpCookie.hasExpired()) {
                                    str2 = str2 + httpCookie.getName() + ContainerUtils.KEY_VALUE_DELIMITER + httpCookie.getValue() + ";";
                                }
                                PassHttpUtils.a(f3733a, "httpCookie webview item name:" + httpCookie.getName() + ",value:" + httpCookie.getValue());
                            }
                        }
                    }
                }
                if (list != null) {
                    for (HttpCookie httpCookie3 : list) {
                        if (a(passHttpParamDTO.f3734a, httpCookie3)) {
                            str2 = str2 + httpCookie3.getName() + ContainerUtils.KEY_VALUE_DELIMITER + httpCookie3.getValue() + ";";
                        }
                    }
                }
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                String substring = str2.substring(0, str2.length() - 1);
                PassHttpUtils.a(f3733a, "cookieStr" + substring);
                httpURLConnection.setRequestProperty("Cookie", substring);
            }
        } catch (Exception e2) {
            PassHttpUtils.a(f3733a, "asyncWebviewCookie2NA:" + e2.toString());
        }
    }

    @TargetApi(9)
    public static void b(Context context, HttpURLConnection httpURLConnection, PassHttpParamDTO passHttpParamDTO) {
        Map<String, List<String>> headerFields;
        List<String> list;
        try {
            PassHttpUtils.a(f3733a, "asyncCookie" + passHttpParamDTO.f);
            if (passHttpParamDTO.f && (headerFields = httpURLConnection.getHeaderFields()) != null && !headerFields.isEmpty() && (list = headerFields.get("Set-Cookie")) != null && !list.isEmpty()) {
                CookieSyncManager.createInstance(context);
                CookieManager cookieManager = CookieManager.getInstance();
                cookieManager.setAcceptCookie(true);
                if (cookieManager.acceptCookie()) {
                    for (String str : list) {
                        if (!TextUtils.isEmpty(str)) {
                            List<HttpCookie> parse = HttpCookie.parse(str);
                            if (!parse.isEmpty()) {
                                HttpCookie httpCookie = parse.get(0);
                                if (a(passHttpParamDTO.f3734a, httpCookie)) {
                                    String str2 = f3733a;
                                    Log.e(str2, "httpcookie:" + httpCookie.toString());
                                    String a2 = a(httpCookie.getDomain(), httpCookie.getName(), httpCookie.getValue(), System.currentTimeMillis() + (httpCookie.getMaxAge() * 1000), httpCookie.getSecure());
                                    Log.e(str2, "httpcookie build:" + a2);
                                    cookieManager.setCookie("https://" + httpCookie.getDomain(), a2);
                                }
                            }
                        }
                    }
                    cookieManager.flush();
                }
            }
        } catch (Exception e2) {
            PassHttpUtils.a(f3733a, "asyncNaCookie2Webview:" + e2.toString());
        }
    }

    private static boolean b(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        if (str.startsWith(str2)) {
            return str2.endsWith("/") || str.charAt(str2.length()) == '/';
        }
        return false;
    }

    public static String a(String str, String str2, String str3, long j, boolean z) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(c, Locale.US);
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "GMT"));
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
        sb.append(str3);
        sb.append(";domain=");
        sb.append(str);
        sb.append(";path=/;expires=");
        sb.append(simpleDateFormat.format(calendar.getTime()));
        sb.append(";httponly");
        sb.append(z ? ";secure" : "");
        return sb.toString();
    }

    @TargetApi(9)
    private static boolean a(String str, HttpCookie httpCookie) {
        try {
            URL url = new URL(str);
            if (!httpCookie.getDiscard() && !httpCookie.hasExpired() && a(url.getHost(), httpCookie.getDomain()) && b(url.getPath(), httpCookie.getPath())) {
                if (a(str, httpCookie.getSecure())) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    private static boolean a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return !z || str.startsWith("https://");
    }

    private static boolean a(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return (str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !PassHttpUtils.b(str)) || str.endsWith(str2) || str2.startsWith(FileUtil.FILE_EXTENSION_SEPARATOR) || !PassHttpUtils.b(str);
    }
}
