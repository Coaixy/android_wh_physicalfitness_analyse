package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.maps.AMapException;
import com.efs.sdk.base.Constants;
import com.igexin.push.g.s;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class lx<T, V> extends dc {

    /* renamed from: a, reason: collision with root package name */
    protected T f2893a;
    protected Context c;
    protected String d;
    protected int b = 1;
    protected boolean e = false;

    public lx(Context context, T t) {
        a(context, t);
    }

    private V b(byte[] bArr) throws lw {
        return a(bArr);
    }

    private V e() throws lw {
        V v = null;
        int i = 0;
        while (i < this.b) {
            try {
                setProxy(mq.a(this.c));
                v = this.e ? b(makeHttpRequestNeedHeader()) : b(makeHttpRequest());
                i = this.b;
            } catch (lw e) {
                i++;
                if (i >= this.b) {
                    throw new lw(e.a());
                }
            } catch (me e2) {
                i++;
                if (i >= this.b) {
                    if (AMapException.ERROR_CONNECTION.equals(e2.getMessage()) || AMapException.ERROR_SOCKET.equals(e2.getMessage()) || AMapException.ERROR_UNKNOWN.equals(e2.a()) || AMapException.ERROR_UNKNOW_SERVICE.equals(e2.getMessage())) {
                        throw new lw(com.amap.api.services.core.AMapException.AMAP_CLIENT_NETWORK_EXCEPTION);
                    }
                    throw new lw(e2.a());
                }
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused) {
                    if (AMapException.ERROR_CONNECTION.equals(e2.getMessage()) || AMapException.ERROR_SOCKET.equals(e2.getMessage()) || AMapException.ERROR_UNKNOW_SERVICE.equals(e2.getMessage())) {
                        throw new lw(com.amap.api.services.core.AMapException.AMAP_CLIENT_NETWORK_EXCEPTION);
                    }
                    throw new lw(e2.a());
                }
            }
        }
        return v;
    }

    public V a(pb pbVar) throws lw {
        return null;
    }

    public abstract V a(String str) throws lw;

    public abstract String c();

    public final V d() throws lw {
        if (this.f2893a == null) {
            return null;
        }
        try {
            return e();
        } catch (lw e) {
            dy.a(e);
            throw e;
        }
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public Map<String, String> getRequestHead() {
        mr a2 = dy.a();
        String b = a2 != null ? a2.b() : null;
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("User-Agent", x.c);
        hashtable.put("Accept-Encoding", Constants.CP_GZIP);
        hashtable.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", b, "3dmap"));
        hashtable.put("X-INFO", mi.b(this.c));
        hashtable.put("key", mf.f(this.c));
        hashtable.put("logversion", "2.1");
        return hashtable;
    }

    private void a(Context context, T t) {
        this.c = context;
        this.f2893a = t;
        this.b = 1;
        setSoTimeout(30000);
        setConnectionTimeout(30000);
    }

    private V b(pb pbVar) throws lw {
        return a(pbVar);
    }

    public V a(byte[] bArr) throws lw {
        String str;
        try {
            str = new String(bArr, s.b);
        } catch (Exception e) {
            e.printStackTrace();
            str = null;
        }
        if (str == null || "".equals(str)) {
            return null;
        }
        lz.a(str);
        return a(str);
    }
}
