package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.efs.sdk.base.Constants;
import com.igexin.push.g.s;
import com.tianmu.http.constant.HttpConstant;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import okhttp3.HttpUrl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class ft<T, V> extends fs<T, V> {
    public ft(Context context, T t) {
        super(context, t);
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URLEncoder.encode(str, s.b);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean c(String str) {
        return str == null || "".equals(str) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(str);
    }

    private static String d(String str) {
        String[] split = str.split("&");
        Arrays.sort(split);
        StringBuffer stringBuffer = new StringBuffer();
        for (String str2 : split) {
            stringBuffer.append(e(str2));
            stringBuffer.append("&");
        }
        String stringBuffer2 = stringBuffer.toString();
        return stringBuffer2.length() > 1 ? (String) stringBuffer2.subSequence(0, stringBuffer2.length() - 1) : str;
    }

    private static String e(String str) {
        if (str == null) {
            return str;
        }
        try {
            return URLDecoder.decode(str, s.b);
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.amap.api.col.p0003nsl.fs
    public abstract V a(String str) throws fi;

    @Override // com.amap.api.col.p0003nsl.fs
    public abstract String c();

    @Override // com.amap.api.col.p0003nsl.pa
    public byte[] getEntityBytes() {
        try {
            String c = c();
            String d = d(c);
            StringBuilder sb = new StringBuilder();
            sb.append(c);
            String a2 = mi.a();
            sb.append("&ts=".concat(String.valueOf(a2)));
            sb.append("&scode=" + mi.a(((fs) this).c, a2, d));
            return sb.toString().getBytes(s.b);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.amap.api.col.p0003nsl.fs, com.amap.api.col.p0003nsl.pa
    public Map<String, String> getParams() {
        return null;
    }

    @Override // com.amap.api.col.p0003nsl.fs, com.amap.api.col.p0003nsl.pa
    public Map<String, String> getRequestHead() {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", HttpConstant.DEFAULT_CONTENT_TYPE);
        hashMap.put("Accept-Encoding", Constants.CP_GZIP);
        hashMap.put("User-Agent", "AMAP_SDK_Android_NAVI_10.0.700");
        hashMap.put("X-INFO", mi.a(((fs) this).c, true));
        hashMap.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "10.0.700", "navi"));
        hashMap.put("logversion", "2.1");
        return hashMap;
    }
}
