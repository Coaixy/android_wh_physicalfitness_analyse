package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.maps.AMapException;
import com.amap.api.navi.core.network.b;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.igexin.push.g.s;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class fr<T, V> extends mm {

    /* renamed from: a, reason: collision with root package name */
    protected T f2627a;
    protected int b = 1;
    protected Context c;

    public fr(Context context, T t) {
        a(context, t);
    }

    private void a(Context context, T t) {
        this.c = context;
        this.f2627a = t;
        this.b = 1;
    }

    public static String b(String str) {
        String[] split = str.split("&");
        Arrays.sort(split);
        StringBuilder sb = new StringBuilder();
        for (String str2 : split) {
            sb.append(d(str2));
            sb.append("&");
        }
        String sb2 = sb.toString();
        return sb2.length() > 1 ? (String) sb2.subSequence(0, sb2.length() - 1) : str;
    }

    private static String d(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URLDecoder.decode(str, s.b);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public abstract V a(String str) throws fi;

    public final V c() throws fi {
        if (this.f2627a == null) {
            return null;
        }
        int i = 0;
        V v = null;
        while (i < this.b) {
            try {
                setProxy(mq.a(this.c));
                pb a2 = b.a(true, this);
                v = a(a2 != null ? a2.f3083a : null);
                i = this.b;
            } catch (fi e) {
                i++;
                if (i >= this.b) {
                    throw e;
                }
            } catch (me e2) {
                i++;
                if (i >= this.b) {
                    if (AMapException.ERROR_CONNECTION.equals(e2.getMessage()) || AMapException.ERROR_SOCKET.equals(e2.getMessage()) || AMapException.ERROR_UNKNOWN.equals(e2.a()) || AMapException.ERROR_UNKNOW_SERVICE.equals(e2.getMessage())) {
                        throw new fi(com.amap.api.services.core.AMapException.AMAP_CLIENT_NETWORK_EXCEPTION);
                    }
                    throw new fi(e2.a());
                }
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused) {
                    if (AMapException.ERROR_CONNECTION.equals(e2.getMessage()) || AMapException.ERROR_SOCKET.equals(e2.getMessage()) || AMapException.ERROR_UNKNOW_SERVICE.equals(e2.getMessage())) {
                        throw new fi(com.amap.api.services.core.AMapException.AMAP_CLIENT_NETWORK_EXCEPTION);
                    }
                    throw new fi(e2.a());
                }
            }
        }
        return v;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public Map<String, String> getParams() {
        return null;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public Map<String, String> getRequestHead() {
        return null;
    }

    private V a(byte[] bArr) throws fi {
        String str;
        try {
            str = new String(bArr, s.b);
        } catch (Exception e) {
            e.printStackTrace();
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        c(str);
        return a(str);
    }

    private static void c(String str) throws fi {
        int i;
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() != 0) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    if (jSONObject.has(TtmlNode.TAG_BODY) && (i = jSONObject.getJSONObject(TtmlNode.TAG_BODY).getInt("infocode")) != 10000) {
                        fw.a(i);
                    }
                }
                return;
            }
            throw new fi(com.amap.api.services.core.AMapException.AMAP_ENGINE_RESPONSE_DATA_ERROR);
        } catch (JSONException unused) {
            throw new fi("协议解析错误 - ProtocolException");
        }
    }
}
