package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.navi.core.network.a;
import com.amap.api.navi.core.network.b;
import com.amap.api.navi.core.network.c;
import com.amap.api.navi.core.network.d;
import com.autonavi.ae.guide.NaviNetworkRequest;
import com.obs.services.internal.utils.Mimetypes;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class hr {
    public static byte[] a(String str, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            try {
                dataOutputStream.write(2);
                dataOutputStream.writeShort(str.length());
                dataOutputStream.write(str.getBytes("UTF-8"));
                dataOutputStream.writeShort(bArr.length);
                dataOutputStream.write(bArr);
                return byteArrayOutputStream.toByteArray();
            } catch (IOException e) {
                e.printStackTrace();
                try {
                    dataOutputStream.close();
                    byteArrayOutputStream.close();
                    return null;
                } catch (IOException e2) {
                    e2.printStackTrace();
                    return null;
                }
            }
        } finally {
            try {
                dataOutputStream.close();
                byteArrayOutputStream.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
    }

    public static pb b(Context context, NaviNetworkRequest naviNetworkRequest) {
        pa aVar;
        pa paVar;
        try {
            Map<String, String> a2 = a(naviNetworkRequest.requestHeader);
            a2.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", "10.0.700", "navi"));
            int i = naviNetworkRequest.serverType;
            if (i != 2 && i != 4 && i != 6 && 8 != i) {
                if (i == 7) {
                    paVar = new d(naviNetworkRequest.url, null, null, null);
                    return b.a(naviNetworkRequest.isPostMethod, paVar);
                }
                aVar = new c(context, naviNetworkRequest.url, naviNetworkRequest.data, a2, null);
                paVar = aVar;
                return b.a(naviNetworkRequest.isPostMethod, paVar);
            }
            Map<String, String> a3 = a(naviNetworkRequest.requestParameters);
            a3.put("key", mf.f(context));
            String a4 = mi.a();
            String a5 = mi.a(context, a4, ms.b(a3));
            a3.put("ts", a4);
            a3.put("scode", a5);
            aVar = new a(context, naviNetworkRequest.url, naviNetworkRequest.data, a2, a3);
            paVar = aVar;
            return b.a(naviNetworkRequest.isPostMethod, paVar);
        } catch (me e) {
            e.printStackTrace();
            nv.c(e, "Ae8Utils", "getServerData");
            nv.a(hx.a(), naviNetworkRequest.url.replace("http://restsdk.amap.com", ""), e);
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "Ae8Utils", "getServerData2");
            return null;
        }
    }

    public static String a(pb pbVar) {
        if (pbVar == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("gsid", pbVar.d);
            jSONObject.put("csid", pbVar.c);
            return jSONObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static pb a(Context context, NaviNetworkRequest naviNetworkRequest) {
        pa aVar;
        try {
            Map<String, String> a2 = a(naviNetworkRequest.requestHeader);
            a2.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", "10.0.700", "navi"));
            int i = naviNetworkRequest.serverType;
            if (2 != i && 8 != i) {
                a2.put("Content-Type", Mimetypes.MIMETYPE_OCTET_STREAM);
                Map<String, String> a3 = a(naviNetworkRequest.requestParameters);
                String a4 = mi.a();
                String a5 = mi.a(context, a4, ms.b(a3));
                a3.put("ts", a4);
                a3.put("scode", a5);
                aVar = new c(context, naviNetworkRequest.url, naviNetworkRequest.data, a2, a3);
            } else {
                a2.put("X-INFO", mi.a(context, true));
                a2.put("logversion", "2.1");
                if (2 == naviNetworkRequest.serverType) {
                    a2.put("Accept-Encoding", "gzip,deflate");
                    a2.put("User-Agent", "AMAP_SDK_Android_NAVI_10.0.700");
                }
                Map<String, String> a6 = a(naviNetworkRequest.requestParameters);
                String a7 = mi.a();
                String a8 = mi.a(context, a7, ms.b(a6));
                a6.put("ts", a7);
                a6.put("scode", a8);
                aVar = new a(context, naviNetworkRequest.url, naviNetworkRequest.data, a2, a6);
            }
            aVar.setConnectionTimeout(30000);
            return b.a(naviNetworkRequest.isPostMethod, aVar);
        } catch (me e) {
            e.printStackTrace();
            nv.c(e, "Ae8Utils", "getRouteData");
            nv.a(hx.a(), naviNetworkRequest.url.replace("http://restsdk.amap.com", ""), e);
            return null;
        }
    }

    private static Map<String, String> a(String str) {
        HashMap hashMap = new HashMap();
        try {
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (TextUtils.isEmpty(str)) {
            return hashMap;
        }
        JSONObject jSONObject = new JSONObject(str);
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            hashMap.put(next, jSONObject.getString(next));
        }
        return hashMap;
    }
}
