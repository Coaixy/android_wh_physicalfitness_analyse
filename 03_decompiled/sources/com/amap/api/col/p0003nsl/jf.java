package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.col.p0003nsl.kn;
import com.amap.api.col.p0003nsl.pa;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.ServiceSettings;
import com.igexin.push.g.s;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class jf<T, V> extends mm {
    protected T b;
    protected Context e;

    /* renamed from: a, reason: collision with root package name */
    protected boolean f2796a = true;
    protected int c = 1;
    protected String d = "";
    private int g = 1;
    protected String f = "";

    public jf(Context context, T t) {
        a(context, t);
    }

    private void a(Context context, T t) {
        this.e = context;
        this.b = t;
        this.c = 1;
        setSoTimeout(ServiceSettings.getInstance().getSoTimeOut());
        setConnectionTimeout(ServiceSettings.getInstance().getConnectionTimeOut());
    }

    private V b(byte[] bArr) throws AMapException {
        return a(bArr);
    }

    private String f() {
        return this.f;
    }

    private String g() {
        String ipv6url = getIPV6URL();
        if (ipv6url == null) {
            return null;
        }
        try {
            int indexOf = ipv6url.indexOf(".com/");
            int indexOf2 = ipv6url.indexOf("?");
            return indexOf2 == -1 ? ipv6url.substring(indexOf + 5) : ipv6url.substring(indexOf + 5, indexOf2);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V h() throws AMapException {
        V v;
        kn knVar;
        kn.c a2;
        Object obj;
        try {
            kn.b e = e();
            boolean b = kn.a().b(e);
            boolean z = false;
            int i = 0;
            boolean z2 = false;
            V v2 = null;
            while (i < this.c) {
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    try {
                        try {
                            int protocol = ServiceSettings.getInstance().getProtocol();
                            ml.a().a(this.e);
                            oz c = oz.c();
                            if (b && (a2 = kn.a().a(e)) != null && (obj = a2.f2830a) != 0) {
                                try {
                                    kx.a(this.e, e.f2829a, a2.b);
                                    z2 = true;
                                    v2 = obj;
                                } catch (me e2) {
                                    e = e2;
                                    z2 = true;
                                    v2 = obj;
                                    kx.a(this.e, g(), System.currentTimeMillis() - currentTimeMillis, z);
                                    i++;
                                    if (i >= this.c) {
                                        if (!com.amap.api.maps.AMapException.ERROR_CONNECTION.equals(e.getMessage()) && !com.amap.api.maps.AMapException.ERROR_SOCKET.equals(e.getMessage()) && !com.amap.api.maps.AMapException.ERROR_UNKNOWN.equals(e.a()) && !com.amap.api.maps.AMapException.ERROR_UNKNOW_SERVICE.equals(e.getMessage())) {
                                            throw new AMapException(e.a(), 1, e.c());
                                        }
                                        throw new AMapException(AMapException.AMAP_CLIENT_NETWORK_EXCEPTION, 1, e.c());
                                    }
                                    try {
                                        Thread.sleep(this.g * 1000);
                                        if (b && !z2) {
                                            kn.a().a(e, v2);
                                        }
                                        z = false;
                                    } catch (InterruptedException unused) {
                                        if (!com.amap.api.maps.AMapException.ERROR_CONNECTION.equals(e.getMessage()) && !com.amap.api.maps.AMapException.ERROR_SOCKET.equals(e.getMessage()) && !com.amap.api.maps.AMapException.ERROR_UNKNOW_SERVICE.equals(e.getMessage())) {
                                            throw new AMapException(e.a(), 1, e.c());
                                        }
                                        throw new AMapException(AMapException.AMAP_CLIENT_NETWORK_EXCEPTION, 1, e.c());
                                    }
                                } catch (AMapException e3) {
                                    e = e3;
                                    z2 = true;
                                    v2 = obj;
                                    kx.a(this.e, g(), System.currentTimeMillis() - currentTimeMillis, z);
                                    i++;
                                    if (i >= this.c) {
                                        throw e;
                                    }
                                    if (b && !z2) {
                                        knVar = kn.a();
                                        knVar.a(e, v2);
                                    }
                                    z = false;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = true;
                                    v = obj;
                                    if (b) {
                                        kn.a().a(e, v);
                                    }
                                    throw th;
                                }
                            }
                            if (v2 == null) {
                                byte[] a3 = a(protocol, c, this);
                                long currentTimeMillis2 = System.currentTimeMillis();
                                v2 = b(a3);
                                kx.a(this.e, g(), currentTimeMillis2 - currentTimeMillis, true);
                            }
                            i = this.c;
                        } catch (Throwable th2) {
                            th = th2;
                            v = v2;
                            if (b && !z2) {
                                kn.a().a(e, v);
                            }
                            throw th;
                        }
                    } catch (me e4) {
                        e = e4;
                    } catch (AMapException e5) {
                        e = e5;
                    }
                    if (b && !z2) {
                        knVar = kn.a();
                        knVar.a(e, v2);
                    }
                    z = false;
                } catch (Throwable th3) {
                    th = th3;
                    v = null;
                }
            }
            return v2;
        } catch (AMapException e6) {
            throw e6;
        } catch (Throwable th4) {
            th4.printStackTrace();
            throw new AMapException(AMapException.AMAP_CLIENT_UNKNOWN_ERROR);
        }
    }

    public abstract V a(String str) throws AMapException;

    public abstract String c();

    public final V d() throws AMapException {
        if (this.b == null) {
            return null;
        }
        try {
            return h();
        } catch (AMapException e) {
            kx.a(g(), f(), e);
            throw e;
        }
    }

    public kn.b e() {
        return null;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public Map<String, String> getParams() {
        return null;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public Map<String, String> getRequestHead() {
        return null;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public String getSDKName() {
        return "sea";
    }

    public V a(byte[] bArr) throws AMapException {
        String str;
        try {
            str = new String(bArr, s.b);
        } catch (Exception e) {
            jo.a(e, "ProtocalHandler", "loadData");
            str = null;
        }
        if (str == null || str.equals("")) {
            return null;
        }
        jo.b(str);
        return a(str);
    }

    private byte[] a(int i, oz ozVar, mm mmVar) throws me {
        pb e;
        setHttpProtocol(i == 1 ? pa.c.HTTP : pa.c.HTTPS);
        if (this.f2796a) {
            e = ot.a(mmVar);
        } else {
            e = oz.e(mmVar);
        }
        if (e == null) {
            return null;
        }
        byte[] bArr = e.f3083a;
        this.f = e.d;
        return bArr;
    }
}
