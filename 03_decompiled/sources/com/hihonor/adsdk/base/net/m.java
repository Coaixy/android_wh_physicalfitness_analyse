package com.hihonor.adsdk.base.net;

import androidx.annotation.NonNull;
import com.hihonor.adsdk.EnvInit;
import com.hihonor.adsdk.base.HnAds;
import com.hihonor.adsdk.base.net.q.a;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class m {
    private static final int hnadsb = 30;
    private static final int hnadsc = 10;
    private volatile com.hihonor.adsdk.base.api.a hnadsa;

    public static final class b {
        static final m hnadsa = new m();

        private b() {
        }
    }

    public static m hnadsb() {
        return b.hnadsa;
    }

    private HttpLoggingInterceptor hnadsd() {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new k());
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        return httpLoggingInterceptor;
    }

    private HttpLoggingInterceptor.Level hnadse() {
        return HttpLoggingInterceptor.Level.NONE;
    }

    public <T> T hnadsa(Class<T> cls) {
        return (T) hnadsa(com.hihonor.adsdk.base.net.p.a.hnadsa(), cls);
    }

    public com.hihonor.adsdk.base.api.a hnadsc() {
        if (this.hnadsa == null) {
            synchronized (m.class) {
                try {
                    if (this.hnadsa == null) {
                        this.hnadsa = (com.hihonor.adsdk.base.api.a) hnadsa(com.hihonor.adsdk.base.api.a.class);
                    }
                } finally {
                }
            }
        }
        return this.hnadsa;
    }

    private m() {
    }

    public <T> T hnadsa(@NonNull String str, Class<T> cls) {
        return (T) new a.b(HnAds.get().getContext()).hnadsa(str).hnadsa(new com.hihonor.adsdk.base.net.n.a()).hnadsa(hnadsa()).hnadsa(com.hihonor.adsdk.base.net.b.hnadsa()).hnadsa(hnadse()).hnadsa().hnadsb().create(cls);
    }

    @NonNull
    private OkHttpClient.Builder hnadsa() {
        OkHttpClient.Builder newBuilder = new OkHttpClient().newBuilder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder eventListener = newBuilder.readTimeout(30L, timeUnit).connectTimeout(10L, timeUnit).writeTimeout(30L, timeUnit).retryOnConnectionFailure(true).eventListener(new com.hihonor.adsdk.base.net.o.c());
        EnvInit.hnadsa(eventListener);
        return eventListener;
    }
}
