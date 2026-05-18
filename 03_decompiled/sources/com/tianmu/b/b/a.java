package com.tianmu.b.b;

import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.cons.c;
import com.tianmu.apilib.ad.IAdHttp;
import com.tianmu.apilib.utils.d;
import com.tianmu.b.c.b;
import com.tianmu.biz.utils.f1;
import com.tianmu.biz.utils.g0;
import com.tianmu.c.j.j;
import com.tianmu.c.p.r;
import com.tianmu.http.listener.HttpListener;
import com.tianmu.http.listener.SimpleHttpListener;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    private static a b;
    private static final HostnameVerifier c = SSLSocketFactory.STRICT_HOSTNAME_VERIFIER;
    private static final TrustManager[] d = null;

    /* renamed from: a, reason: collision with root package name */
    private javax.net.ssl.SSLSocketFactory f10334a;

    /* renamed from: com.tianmu.b.b.a$a, reason: collision with other inner class name */
    public static class C1044a implements IAdHttp {

        /* renamed from: a, reason: collision with root package name */
        private com.tianmu.f.a.a f10335a;

        public C1044a(ThreadPoolExecutor threadPoolExecutor) {
            com.tianmu.f.a.a aVar = new com.tianmu.f.a.a();
            this.f10335a = aVar;
            aVar.a(a.c().a());
            this.f10335a.a(a.c().b());
            this.f10335a.a(threadPoolExecutor);
        }

        private void a() {
            this.f10335a.a(3000L);
            String c = b.e().c();
            HashMap hashMap = new HashMap();
            if (!TextUtils.isEmpty(c)) {
                hashMap.put("User-Agent", c);
            }
            this.f10335a.a(hashMap);
        }

        @Override // com.tianmu.apilib.ad.IAdHttp
        public void get(String str, Map<String, String> map, HttpListener httpListener) {
            try {
                if (this.f10335a != null) {
                    a();
                    this.f10335a.a(str, map, httpListener);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.tianmu.apilib.ad.IAdHttp
        public void getReport(String str, Map<String, String> map, Map<String, String> map2, HttpListener httpListener) {
            try {
                if (this.f10335a != null) {
                    a(map2);
                    this.f10335a.b(str, map, httpListener);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.tianmu.apilib.ad.IAdHttp
        public void post(String str, Map<String, String> map, HttpListener httpListener) {
            try {
                if (this.f10335a != null) {
                    a();
                    this.f10335a.c(str, map, httpListener);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.tianmu.apilib.ad.IAdHttp
        public void postAd(String str, Map<String, String> map, HttpListener httpListener) {
            try {
                if (this.f10335a != null) {
                    a();
                    long currentTimeMillis = System.currentTimeMillis();
                    map.put("ts", currentTimeMillis + "");
                    j d = r.L().d();
                    if (d != null) {
                        map.put("appid", d.d());
                        map.put("sign", g0.a(currentTimeMillis + d.e()));
                    }
                    map.put("vendor", Build.MANUFACTURER);
                    String a2 = f1.a(32);
                    String a3 = d.a(a2);
                    String b = com.tianmu.c.e.a.b(new JSONObject(map).toString(), a2);
                    HashMap hashMap = new HashMap();
                    hashMap.put(c.m, "1.0");
                    hashMap.put("apiSecret", a3);
                    hashMap.put("apiInfo", b);
                    com.tianmu.f.a.a aVar = this.f10335a;
                    String jSONObject = new JSONObject(hashMap).toString();
                    if (httpListener == null) {
                        httpListener = new SimpleHttpListener();
                    }
                    aVar.a(str, jSONObject, httpListener);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.tianmu.apilib.ad.IAdHttp
        public void postJson(String str, String str2, Map<String, String> map, HttpListener httpListener) {
            try {
                if (this.f10335a != null) {
                    a(map);
                    this.f10335a.a(str, str2, httpListener);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        private void a(Map<String, String> map) {
            this.f10335a.a(3000L);
            String c = b.e().c();
            HashMap hashMap = new HashMap();
            if (!TextUtils.isEmpty(c)) {
                hashMap.put("User-Agent", c);
            }
            if (map != null) {
                for (String str : map.keySet()) {
                    hashMap.put(str, map.get(str));
                }
            }
            this.f10335a.a(hashMap);
        }

        @Override // com.tianmu.apilib.ad.IAdHttp
        public void get(String str, Map<String, String> map, Map<String, String> map2, HttpListener httpListener) {
            try {
                if (this.f10335a != null) {
                    a(map2);
                    this.f10335a.a(str, map, httpListener);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private a() {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, d, new SecureRandom());
            this.f10334a = sSLContext.getSocketFactory();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public static a c() {
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public IAdHttp a(ThreadPoolExecutor threadPoolExecutor) {
        return threadPoolExecutor == null ? new C1044a(com.tianmu.b.c.a.c().a()) : new C1044a(threadPoolExecutor);
    }

    public javax.net.ssl.SSLSocketFactory b() {
        return this.f10334a;
    }

    public HostnameVerifier a() {
        return c;
    }
}
