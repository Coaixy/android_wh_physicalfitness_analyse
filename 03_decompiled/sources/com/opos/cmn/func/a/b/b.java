package com.opos.cmn.func.a.b;

import android.content.Context;
import android.net.SSLSessionCache;
import android.text.TextUtils;
import com.heytap.baselib.cloudctrl.database.AreaCode;
import com.heytap.common.LogLevel;
import com.heytap.common.iinterface.IAccountCallback;
import com.heytap.httpdns.env.ApiEnv;
import com.heytap.httpdns.env.HttpDnsConfig;
import com.heytap.nearx.okhttp.extension.HeyConfig;
import com.heytap.nearx.okhttp.extension.api.IPv6Config;
import com.heytap.nearx.okhttp3.Call;
import com.heytap.nearx.okhttp3.Callback;
import com.heytap.nearx.okhttp3.Headers;
import com.heytap.nearx.okhttp3.MediaType;
import com.heytap.nearx.okhttp3.OkHttpClient;
import com.heytap.nearx.okhttp3.Request;
import com.heytap.nearx.okhttp3.RequestBody;
import com.heytap.nearx.okhttp3.Response;
import com.heytap.nearx.taphttp.statitics.HttpStatConfig;
import com.heytap.nearx.taphttp.statitics.StatisticCallback;
import com.heytap.trace.AppTraceConfig;
import com.opos.cmn.func.a.a.a.b;
import com.opos.cmn.func.a.a.a.d;
import com.opos.cmn.func.a.a.a.e;
import com.opos.cmn.func.a.a.a.g;
import com.opos.cmn.func.a.a.e;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b implements com.opos.cmn.func.a.b.f {

    /* renamed from: a, reason: collision with root package name */
    private static OkHttpClient f7414a;
    private volatile OkHttpClient b;
    private HashMap<Long, Call> c = new HashMap<>();
    private Object d = new Object();
    private Object e = new Object();

    public class a implements Callback {
    }

    /* renamed from: com.opos.cmn.func.a.b.b$b, reason: collision with other inner class name */
    public static class C0862b implements StatisticCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ e.a f7415a;

        public C0862b(e.a aVar) {
            this.f7415a = aVar;
        }
    }

    public static class c implements IAccountCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.opos.cmn.func.a.a.a.c f7416a;

        public c(com.opos.cmn.func.a.a.a.c cVar) {
            this.f7416a = cVar;
        }
    }

    public static /* synthetic */ class d {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7417a;

        static {
            int[] iArr = new int[b.a.values().length];
            f7417a = iArr;
            try {
                iArr[b.a.CN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7417a[b.a.EU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7417a[b.a.SA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7417a[b.a.SEA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static class e<K, V> extends HashMap<K, V> {

        /* renamed from: a, reason: collision with root package name */
        Headers f7418a;

        private e() {
        }

        public void a(Headers headers) {
            this.f7418a = headers;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            if (obj == null) {
                return null;
            }
            String str = (String) obj;
            Headers headers = this.f7418a;
            if (headers == null) {
                return (V) super.get(obj);
            }
            V v = (V) headers.get(str);
            if (v != null) {
                return v;
            }
            return null;
        }

        public /* synthetic */ e(a aVar) {
            this();
        }
    }

    public static class f implements com.opos.cmn.func.a.a.a {

        /* renamed from: a, reason: collision with root package name */
        private Headers f7419a;
        private Map<String, String> b;

        public f(Headers headers) {
            this.b = null;
            this.f7419a = headers;
            if (headers != null) {
                try {
                    this.b = new HashMap();
                    for (String str : this.f7419a.names()) {
                        if (str != null) {
                            this.b.put(str, this.f7419a.get(str));
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.opos.cmn.func.a.a.a
        public String a(String str) {
            Headers headers = this.f7419a;
            if (headers == null || str == null) {
                return null;
            }
            return headers.get(str);
        }
    }

    private static AreaCode a(b.a aVar, Context context) {
        if (aVar == null) {
            aVar = com.opos.cmn.func.a.b.a.c.e(context);
        }
        int i = d.f7417a[aVar.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return AreaCode.EU;
            }
            if (i == 3) {
                return AreaCode.SA;
            }
            if (i == 4) {
                return AreaCode.SEA;
            }
        }
        return AreaCode.CN;
    }

    private static ApiEnv b() {
        return com.opos.cmn.func.a.b.a.a.a() ? ApiEnv.TEST : ApiEnv.RELEASE;
    }

    private static HttpDnsConfig a(com.opos.cmn.func.a.a.a.c cVar, Context context) {
        if (cVar == null) {
            return null;
        }
        String str = cVar.b;
        String str2 = cVar.c;
        if (TextUtils.isEmpty(str)) {
            str = com.opos.cmn.func.a.b.a.c.d(context);
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = com.opos.cmn.func.a.b.a.c.c(context);
        }
        HttpDnsConfig httpDnsConfig = new HttpDnsConfig(cVar.f7395a, str, str2, cVar.d);
        List<String> list = cVar.e;
        if (list != null && !list.isEmpty()) {
            httpDnsConfig.setInnerWhiteList(cVar.e);
        }
        if (cVar.f != null) {
            httpDnsConfig.setSsoCallback(new c(cVar));
        }
        return httpDnsConfig;
    }

    private static OkHttpClient b(Context context) {
        OkHttpClient okHttpClient;
        OkHttpClient okHttpClient2 = f7414a;
        if (okHttpClient2 != null) {
            return okHttpClient2;
        }
        synchronized (b.class) {
            if (f7414a == null) {
                try {
                    g b = com.opos.cmn.func.a.b.a.c.b(context);
                    OkHttpClient.Builder a2 = a();
                    a(context, a2, b);
                    f7414a = a2.build();
                } catch (Exception e2) {
                    com.opos.cmn.an.f.a.c("HttpTapExternalHttpImpl", "init fail", e2);
                }
            }
            okHttpClient = f7414a;
        }
        return okHttpClient;
    }

    public static HeyConfig.Builder a(com.opos.cmn.func.a.a.a.d dVar, Context context) {
        IPv6Config a2;
        AppTraceConfig a3;
        e.a aVar;
        HttpDnsConfig a4;
        if (dVar == null) {
            dVar = new d.a().a();
        }
        HeyConfig.Builder builder = new HeyConfig.Builder();
        try {
            builder.allUseGlsbKey(true);
        } catch (Throwable unused) {
        }
        builder.defaultUserAgent(com.opos.cmn.func.a.b.a.f.a());
        ApiEnv b = b();
        com.opos.cmn.an.f.a.a("HttpTapExternalHttpImpl", "config set ApiEnv " + b);
        builder.setEnv(b);
        com.opos.cmn.func.a.a.a.c cVar = dVar.b;
        if (cVar != null && (a4 = a(cVar, context)) != null) {
            builder.useHttpDns(a4);
        }
        builder.setLogLevel(dVar.f ? LogLevel.LEVEL_NONE : LogLevel.LEVEL_VERBOSE);
        com.opos.cmn.func.a.a.a.e eVar = dVar.e;
        if (eVar != null && (aVar = eVar.f7399a) != null) {
            builder.useHttpStat(new HttpStatConfig(true, new C0862b(aVar), dVar.e.b));
        }
        com.opos.cmn.func.a.a.a.b bVar = dVar.f7397a;
        if (bVar != null) {
            if (!bVar.f7392a) {
                return builder;
            }
            builder.setCloudConfig(dVar.f7397a.b, a(bVar.c, context));
        }
        com.opos.cmn.func.a.a.a.a aVar2 = dVar.c;
        if (aVar2 != null && (a3 = a(aVar2)) != null) {
            builder.useAppTrace(a3);
        }
        com.opos.cmn.func.a.a.a.f fVar = dVar.d;
        if (fVar != null && (a2 = a(fVar)) != null) {
            builder.useIPv6Switch(a2);
        }
        try {
            builder.setSSLSessionCache(new SSLSessionCache(context.getDir("ads_ssl_session", 0)));
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.c("HttpTapExternalHttpImpl", "", e2);
        }
        return builder;
    }

    private static OkHttpClient b(Context context, g gVar) {
        try {
            OkHttpClient b = b(context);
            if (gVar == null) {
                return b;
            }
            if (b == null) {
                return null;
            }
            OkHttpClient.Builder newBuilder = b.newBuilder();
            a(context, newBuilder, gVar);
            return newBuilder.build();
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.c("HttpTapExternalHttpImpl", "getOkHttpClient", e2);
            return null;
        }
    }

    private static IPv6Config a(com.opos.cmn.func.a.a.a.f fVar) {
        if (fVar == null) {
            return null;
        }
        return new IPv6Config(fVar.f7400a, fVar.b, fVar.c, fVar.d);
    }

    private Request b(Context context, com.opos.cmn.func.a.a.d dVar) {
        Request.Builder url;
        if (dVar == null) {
            return null;
        }
        com.opos.cmn.func.a.a.d a2 = com.opos.cmn.func.a.b.a.c.a(context, dVar);
        Request.Builder builder = new Request.Builder();
        Map<String, String> map = a2.c;
        if (map != null) {
            for (String str : map.keySet()) {
                builder.addHeader(str, a2.c.get(str));
            }
        }
        String str2 = a2.f7405a;
        if (str2 == "GET") {
            url = builder.url(a2.b).get();
        } else {
            if (str2 == "POST") {
                byte[] bArr = a2.d;
                builder.post(bArr != null ? RequestBody.create((MediaType) null, bArr) : RequestBody.create((MediaType) null, new byte[0]));
            }
            url = builder.url(a2.b);
        }
        return url.build();
    }

    private Call a(long j) {
        try {
            synchronized (this.d) {
                try {
                    Call call = this.c.get(Long.valueOf(j));
                    if (call == null) {
                        return null;
                    }
                    this.c.remove(Long.valueOf(j));
                    return call;
                } finally {
                }
            }
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.c("HttpTapExternalHttpImpl", "removeRequestFromMap fail", e2);
            return null;
        }
    }

    private static OkHttpClient.Builder a() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builder.readTimeout(30000L, timeUnit);
        builder.connectTimeout(30000L, timeUnit);
        return builder;
    }

    private static OkHttpClient.Builder a(Context context, OkHttpClient.Builder builder, g gVar) {
        com.opos.cmn.an.f.a.a("HttpTapExternalHttpImpl", "setOkHttpClientParams initParameter:" + gVar);
        if (gVar != null) {
            SSLSocketFactory sSLSocketFactory = gVar.c;
            if (sSLSocketFactory != null) {
                X509TrustManager x509TrustManager = gVar.e;
                if (x509TrustManager != null) {
                    builder.sslSocketFactory(sSLSocketFactory, x509TrustManager);
                } else {
                    builder.sslSocketFactory(sSLSocketFactory);
                }
            }
            HostnameVerifier hostnameVerifier = gVar.d;
            if (hostnameVerifier != null) {
                builder.hostnameVerifier(hostnameVerifier);
            }
            long j = gVar.b;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            builder.readTimeout(j, timeUnit).connectTimeout(gVar.f7402a, timeUnit);
            HeyConfig.Builder a2 = a(gVar.f, context);
            if (a2 != null) {
                builder.config(a2.build(context));
            }
        }
        return builder;
    }

    private static AppTraceConfig a(com.opos.cmn.func.a.a.a.a aVar) {
        if (aVar == null) {
            return null;
        }
        return new AppTraceConfig(aVar.f7390a, aVar.b);
    }

    @Override // com.opos.cmn.func.a.b.e
    public com.opos.cmn.func.a.a.e a(Context context, com.opos.cmn.func.a.a.d dVar) {
        Request b;
        if (dVar == null || context == null) {
            return null;
        }
        try {
            try {
                Context applicationContext = context.getApplicationContext();
                a(applicationContext, (g) null);
                com.opos.cmn.an.f.a.a("HttpTapExternalHttpImpl", dVar.toString());
                if (this.b != null && (b = b(applicationContext, dVar)) != null) {
                    Call newCall = this.b.newCall(b);
                    a(dVar.e, newCall);
                    com.opos.cmn.func.a.a.e a2 = a(newCall.execute());
                    StringBuilder sb = new StringBuilder();
                    sb.append("onResponse,");
                    sb.append(a2 == null ? com.igexin.push.core.b.m : a2.toString());
                    com.opos.cmn.an.f.a.a("HttpTapExternalHttpImpl", sb.toString());
                    return a2;
                }
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.c("HttpTapExternalHttpImpl", "execSync fail", e2);
            }
            return null;
        } finally {
            a(dVar.e);
        }
    }

    private com.opos.cmn.func.a.a.e a(Response response) {
        long j;
        if (response == null) {
            return null;
        }
        int code = response.code();
        String message = response.message();
        InputStream byteStream = response.body() != null ? response.body().byteStream() : null;
        Headers build = response.headers().newBuilder().build();
        if (build != null) {
            String str = build.get("Content-Length");
            if (!TextUtils.isEmpty(str)) {
                try {
                    j = Long.parseLong(str);
                } catch (Exception unused) {
                }
                return new e.a().a(code).a(message).a(j).a(a(build)).a(new f(build)).a(byteStream).a();
            }
        }
        j = -1;
        return new e.a().a(code).a(message).a(j).a(a(build)).a(new f(build)).a(byteStream).a();
    }

    private Map<String, String> a(Headers headers) {
        a aVar = null;
        if (headers == null) {
            return null;
        }
        try {
            e eVar = new e(aVar);
            eVar.a(headers);
            for (String str : headers.names()) {
                if (str != null) {
                    eVar.put(str, headers.get(str));
                }
            }
            return eVar;
        } catch (Exception unused) {
            return null;
        }
    }

    private void a(long j, Call call) {
        if (call != null) {
            synchronized (this.d) {
                this.c.put(Long.valueOf(j), call);
            }
        }
    }

    @Override // com.opos.cmn.func.a.b.d
    public void a(Context context) {
        a(context, (g) null);
    }

    private void a(Context context, g gVar) {
        if (this.b == null) {
            synchronized (this.e) {
                try {
                    if (this.b == null) {
                        Context applicationContext = context.getApplicationContext();
                        long currentTimeMillis = System.currentTimeMillis();
                        this.b = b(applicationContext, gVar);
                        com.opos.cmn.an.f.a.a("HttpTapExternalHttpImpl", "getOkHttpClient cost time:" + (System.currentTimeMillis() - currentTimeMillis));
                    }
                } finally {
                }
            }
        }
    }
}
