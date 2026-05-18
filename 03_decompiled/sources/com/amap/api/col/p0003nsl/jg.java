package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.ServiceSettings;
import com.efs.sdk.base.Constants;
import com.igexin.push.g.s;
import com.tianmu.http.constant.HttpConstant;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class jg<T, V> extends jf<T, V> {
    public jg(Context context, T t) {
        super(context, t);
    }

    public static String b(String str) {
        if (str == null) {
            return str;
        }
        try {
            return URLEncoder.encode(str, s.b);
        } catch (UnsupportedEncodingException e) {
            jo.a(e, "ProtocalHandler", "strEncoderUnsupportedEncodingException");
            return "";
        } catch (Exception e2) {
            jo.a(e2, "ProtocalHandler", "strEncoderException");
            return "";
        }
    }

    private static String c(String str) {
        String[] split = str.split("&");
        Arrays.sort(split);
        StringBuffer stringBuffer = new StringBuffer();
        for (String str2 : split) {
            stringBuffer.append(d(str2));
            stringBuffer.append("&");
        }
        String stringBuffer2 = stringBuffer.toString();
        return stringBuffer2.length() > 1 ? (String) stringBuffer2.subSequence(0, stringBuffer2.length() - 1) : str;
    }

    private static String d(String str) {
        if (str == null) {
            return str;
        }
        try {
            return URLDecoder.decode(str, s.b);
        } catch (UnsupportedEncodingException e) {
            jo.a(e, "ProtocalHandler", "strReEncoder");
            return "";
        } catch (Exception e2) {
            jo.a(e2, "ProtocalHandler", "strReEncoderException");
            return "";
        }
    }

    @Override // com.amap.api.col.p0003nsl.jf
    public abstract V a(String str) throws AMapException;

    @Override // com.amap.api.col.p0003nsl.jf
    public abstract String c();

    @Override // com.amap.api.col.p0003nsl.pa
    public byte[] getEntityBytes() {
        try {
            String c = c();
            StringBuffer stringBuffer = new StringBuffer();
            if (c != null) {
                stringBuffer.append(c);
                stringBuffer.append("&");
            }
            stringBuffer.append("language=");
            stringBuffer.append(ServiceSettings.getInstance().getLanguage());
            String stringBuffer2 = stringBuffer.toString();
            String c2 = c(stringBuffer2);
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(stringBuffer2);
            String a2 = mi.a();
            stringBuffer3.append("&ts=".concat(String.valueOf(a2)));
            stringBuffer3.append("&scode=" + mi.a(((jf) this).e, a2, c2));
            return stringBuffer3.toString().getBytes(s.b);
        } catch (Throwable th) {
            jo.a(th, "ProtocalHandler", "getEntity");
            return null;
        }
    }

    @Override // com.amap.api.col.p0003nsl.jf, com.amap.api.col.p0003nsl.pa
    public Map<String, String> getParams() {
        return null;
    }

    @Override // com.amap.api.col.p0003nsl.jf, com.amap.api.col.p0003nsl.pa
    public Map<String, String> getRequestHead() {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", HttpConstant.DEFAULT_CONTENT_TYPE);
        hashMap.put("Accept-Encoding", Constants.CP_GZIP);
        hashMap.put("User-Agent", "AMAP SDK Android Search 9.7.2");
        hashMap.put("X-INFO", mi.b(((jf) this).e));
        hashMap.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "9.7.2", "sea"));
        hashMap.put("logversion", "2.1");
        return hashMap;
    }
}
