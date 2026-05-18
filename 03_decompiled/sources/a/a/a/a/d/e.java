package a.a.a.a.d;

import a.a.a.a.b.c;
import android.os.Handler;
import android.os.Looper;
import com.google.gson.Gson;
import com.lufunds.sdk.asset.http.LuAssetJson;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public static final OkHttpClient f1100a;
    public static e b;
    public String c = "https://mp.lufunds.com";
    public final Handler d = new Handler(Looper.getMainLooper());

    public class a implements Callback {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Request f1101a;
        public final /* synthetic */ a.a.a.a.d.a b;

        public a(Request request, a.a.a.a.d.a aVar) {
            this.f1101a = request;
            this.b = aVar;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            e eVar = e.this;
            Request request = this.f1101a;
            a.a.a.a.d.a aVar = this.b;
            eVar.getClass();
            if (aVar != null) {
                eVar.d.post(new f(eVar, aVar, request, iOException));
            }
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Object] */
        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            int i;
            e eVar = e.this;
            a.a.a.a.d.a aVar = this.b;
            eVar.getClass();
            if (response.isSuccessful()) {
                try {
                    String trim = response.body().string().trim();
                    if (aVar != null) {
                        LuAssetJson luAssetJson = (LuAssetJson) new Gson().fromJson(trim, LuAssetJson.class);
                        luAssetJson.result = new Gson().fromJson(new Gson().toJson(luAssetJson.result), aVar.f1096a);
                        if ("0000".equals(luAssetJson.code)) {
                            eVar.d.post(new g(eVar, aVar, response, luAssetJson));
                        } else {
                            eVar.a(response, Integer.valueOf(luAssetJson.code).intValue(), aVar);
                        }
                    }
                    return;
                } catch (Exception unused) {
                    i = -1;
                }
            } else {
                i = response.code();
            }
            eVar.a(response, i, aVar);
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a.a.a.a.d.a f1102a;
        public final /* synthetic */ Response b;
        public final /* synthetic */ int c;

        public b(e eVar, a.a.a.a.d.a aVar, Response response, int i) {
            this.f1102a = aVar;
            this.b = response;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a.a.a.d.a aVar = this.f1102a;
            int i = this.c;
            Exception exc = new Exception(this.b.body().toString());
            ((c.a) aVar).getClass();
            a.a.a.a.b.d.a("onError", i + "   " + exc.toString());
        }
    }

    static {
        SSLContext sSLContext;
        k kVar;
        List<TrustManager> list;
        OkHttpClient.Builder newBuilder = new OkHttpClient().newBuilder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder cookieJar = newBuilder.callTimeout(15L, timeUnit).readTimeout(15L, timeUnit).addInterceptor(new a.a.a.a.d.l.a()).cookieJar(new i());
        k kVar2 = k.b;
        X509TrustManager x509TrustManager = null;
        try {
            sSLContext = SSLContext.getInstance("TLS");
        } catch (Exception e) {
            e = e;
            sSLContext = null;
        }
        try {
            sSLContext.init(null, new TrustManager[]{new j(kVar2)}, new SecureRandom());
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
            SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
            kVar = k.b;
            list = kVar.d;
            if (list != null) {
                x509TrustManager = (X509TrustManager) kVar.d.get(0);
            }
            f1100a = cookieJar.sslSocketFactory(socketFactory, x509TrustManager).hostnameVerifier(new h()).build();
        }
        SSLSocketFactory socketFactory2 = sSLContext.getSocketFactory();
        kVar = k.b;
        list = kVar.d;
        if (list != null && list.size() > 0) {
            x509TrustManager = (X509TrustManager) kVar.d.get(0);
        }
        f1100a = cookieJar.sslSocketFactory(socketFactory2, x509TrustManager).hostnameVerifier(new h()).build();
    }

    public static e a() {
        if (b == null) {
            b = new e();
        }
        return b;
    }

    public void a(String str, Map<String, String> map, a.a.a.a.d.a aVar) {
        FormBody.Builder builder = new FormBody.Builder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builder.add(entry.getKey(), entry.getValue());
        }
        Request build = new Request.Builder().url(this.c + str).post(builder.build()).build();
        f1100a.newCall(build).enqueue(new a(build, aVar));
    }

    public final void a(Response response, int i, a.a.a.a.d.a aVar) {
        if (aVar != null) {
            this.d.post(new b(this, aVar, response, i));
        }
    }

    public static void a(e eVar, a.a.a.a.d.b bVar) {
        eVar.getClass();
        if (bVar != null) {
            eVar.d.post(new d(eVar, bVar));
        }
    }
}
