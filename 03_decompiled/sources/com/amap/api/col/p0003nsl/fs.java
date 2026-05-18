package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.maps.AMapException;
import com.amap.api.navi.core.network.b;
import com.igexin.push.g.s;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class fs<T, V> extends mm {

    /* renamed from: a, reason: collision with root package name */
    protected T f2628a;
    protected int b = 1;
    protected Context c;

    public fs(Context context, T t) {
        a(context, t);
    }

    private void a(Context context, T t) {
        this.c = context;
        this.f2628a = t;
        this.b = 1;
    }

    private static void b(String str) throws fi {
        fw.a(str);
    }

    public abstract V a(String str) throws fi;

    public abstract String c();

    public final V d() throws fi {
        if (this.f2628a == null) {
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
                    throw new fi(e.a());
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
        b(str);
        return a(str);
    }
}
