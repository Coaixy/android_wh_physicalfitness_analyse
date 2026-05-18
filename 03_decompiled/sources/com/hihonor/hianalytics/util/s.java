package com.hihonor.hianalytics.util;

import android.annotation.TargetApi;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.alibaba.idst.nui.FileUtil;
import com.hihonor.hianalytics.hnha.j2;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    private static final String[] f5160a = {"4e48ff7f9b45b65bffd4e273652c864f458cc756f28895c17658144b7324f68e"};

    @TargetApi(9)
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            j2.c("UriUtil", "url is null");
            return str;
        }
        try {
            if (URLUtil.isNetworkUrl(str) && !str.toLowerCase(Locale.US).startsWith("http:")) {
                return new URI(str).getHost();
            }
            j2.b("UriUtil", "url don't starts with https");
            return null;
        } catch (URISyntaxException e) {
            j2.b("UriUtil", "getHostByURI error : " + SystemUtils.getDesensitizedException(e));
            return null;
        }
    }

    public static boolean b(String str) {
        for (String str2 : f5160a) {
            if (a(str, str2, 2)) {
                return true;
            }
        }
        return false;
    }

    private static String a(String str, int i) {
        if (TextUtils.isEmpty(str) || i <= 0) {
            j2.c("UriUtil", "url is null");
            return str;
        }
        String[] split = str.split("\\.");
        if (split.length < i) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(split[split.length - i]);
        for (int i2 = 1; i2 < i; i2++) {
            stringBuffer.append(FileUtil.FILE_EXTENSION_SEPARATOR);
            stringBuffer.append(split[(split.length - i) + i2]);
        }
        return stringBuffer.toString();
    }

    public static boolean a(String str, String str2, int i) {
        String str3;
        StringBuilder sb;
        String str4;
        String a2 = a(str);
        if (TextUtils.isEmpty(a2) || TextUtils.isEmpty(str2)) {
            str3 = "url or whitelistHash is null";
        } else {
            String a3 = a(a2, i);
            if (!TextUtils.isEmpty(a3)) {
                if (str2.equals(i.a(a2))) {
                    return true;
                }
                if (!str2.equals(i.a(a3))) {
                    return false;
                }
                try {
                    String substring = a2.substring(0, a2.length() - a3.length());
                    if (substring.endsWith(FileUtil.FILE_EXTENSION_SEPARATOR)) {
                        return substring.matches("^[A-Za-z0-9.-]+$");
                    }
                    return false;
                } catch (IndexOutOfBoundsException e) {
                    e = e;
                    sb = new StringBuilder();
                    str4 = "IndexOutOfBoundsException";
                    sb.append(str4);
                    sb.append(SystemUtils.getDesensitizedException(e));
                    str3 = sb.toString();
                    j2.b("UriUtil", str3);
                    return false;
                } catch (Exception e2) {
                    e = e2;
                    sb = new StringBuilder();
                    str4 = "Exception : ";
                    sb.append(str4);
                    sb.append(SystemUtils.getDesensitizedException(e));
                    str3 = sb.toString();
                    j2.b("UriUtil", str3);
                    return false;
                }
            }
            str3 = "get urlLastNStr is null";
        }
        j2.b("UriUtil", str3);
        return false;
    }
}
