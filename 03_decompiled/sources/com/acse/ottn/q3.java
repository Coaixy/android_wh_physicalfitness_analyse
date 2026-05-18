package com.acse.ottn;

import com.amap.api.col.p0003nsl.nt;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.umeng.analytics.pro.bm;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava.RxJavaCallAdapterFactory;
import rx.schedulers.Schedulers;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class q3 {
    public static final String e = "RetrofitServiceManager";
    public static final String f = "";

    /* renamed from: a, reason: collision with root package name */
    public String[] f2113a = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "0", "a", "b", "c", com.kuaishou.weapon.p0.t.t, nt.h, nt.i, "g", "h", "i", nt.j, "k", "l", "m", "n", "o", "p", "q", com.kuaishou.weapon.p0.t.k, "s", "t", "u", "v", IAdInterListener.AdReqParam.WIDTH, "x", "y", bm.aH};
    public final HttpLoggingInterceptor b;
    public final Interceptor c;
    public final OkHttpClient d;

    public class a implements HttpLoggingInterceptor.Logger {
        public a() {
        }

        @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
        public void log(String str) {
            if (str.contains("http://118.89.189.246")) {
                return;
            }
            h2.a(q3.e, str);
        }
    }

    public class b implements Interceptor {
        public b() {
        }

        @Override // okhttp3.Interceptor
        public Response intercept(Interceptor.Chain chain) throws IOException {
            Request.Builder newBuilder = chain.request().newBuilder();
            newBuilder.addHeader("Accept", "application/json");
            newBuilder.addHeader("Content-Type", "application/json;utf-8");
            return chain.proceed(newBuilder.build());
        }
    }

    public class c implements HostnameVerifier {
        public c() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    public q3() {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new a());
        this.b = httpLoggingInterceptor;
        b bVar = new b();
        this.c = bVar;
        OkHttpClient.Builder addInterceptor = new OkHttpClient.Builder().addInterceptor(bVar).addInterceptor(httpLoggingInterceptor);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.d = addInterceptor.connectTimeout(10L, timeUnit).readTimeout(20L, timeUnit).retryOnConnectionFailure(true).sslSocketFactory(x3.b(), x3.d()).hostnameVerifier(new c()).build();
    }

    public Retrofit a() {
        this.b.setLevel(HttpLoggingInterceptor.Level.BODY);
        return new Retrofit.Builder().client(this.d).addConverterFactory(d1.a()).addCallAdapterFactory(RxJavaCallAdapterFactory.createWithScheduler(Schedulers.io())).baseUrl(c() == null ? "" : c()).build();
    }

    public Retrofit b() {
        return new Retrofit.Builder().client(this.d).addConverterFactory(c1.a()).addCallAdapterFactory(RxJavaCallAdapterFactory.createWithScheduler(Schedulers.io())).baseUrl(c() == null ? "" : c()).build();
    }

    public abstract String c();
}
