package com.tianmu.c.l.g;

import android.os.Handler;
import com.huawei.openalliance.ad.constant.ba;
import com.tianmu.biz.utils.k0;
import com.tianmu.biz.utils.s;
import com.tianmu.config.ErrorConfig;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class b extends d {
    private Handler b;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final int f10694a;
        final String b;
        final b c;

        public a(b bVar, int i, String str) {
            this.c = bVar;
            this.f10694a = i;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.a(this.f10694a, this.b);
        }
    }

    /* renamed from: com.tianmu.c.l.g.b$b, reason: collision with other inner class name */
    public class RunnableC1091b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final com.tianmu.c.j.b f10695a;
        final b b;

        public RunnableC1091b(b bVar, com.tianmu.c.j.b bVar2) {
            this.b = bVar;
            this.f10695a = bVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.a(this.f10695a);
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final b f10696a;

        public c(b bVar) {
            this.f10696a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10696a.a();
        }
    }

    public b(Handler handler) {
        this.b = handler;
    }

    private void b() {
        Handler handler = this.b;
        if (handler != null) {
            handler.post(new c(this));
        }
    }

    public abstract void a();

    public abstract void a(int i, String str);

    public abstract void a(com.tianmu.c.j.b bVar);

    @Override // com.tianmu.c.l.g.d
    public void a(String str, String str2, Map<String, List<String>> map) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("code");
            String optString = jSONObject.optString("message");
            if (200 != optInt) {
                com.tianmu.biz.utils.b.b(null);
                onRequestFailed(optInt, optString);
            } else {
                JSONObject optJSONObject = jSONObject.optJSONObject("data");
                if (optJSONObject == null) {
                    onRequestFailed(ErrorConfig.AD_FAILED_AD_IS_EMPTY, "返回的广告数据为空");
                } else {
                    boolean optBoolean = optJSONObject.optBoolean("updated");
                    String optString2 = optJSONObject.optString("tag");
                    JSONObject optJSONObject2 = optJSONObject.optJSONObject(ba.as);
                    if (optBoolean) {
                        com.tianmu.c.j.b f = s.f(optJSONObject2);
                        if (f != null) {
                            b(f);
                            com.tianmu.biz.utils.b.a(optString2);
                            com.tianmu.biz.utils.b.a(optJSONObject2, str2);
                        } else {
                            com.tianmu.biz.utils.b.a();
                            onRequestFailed(ErrorConfig.AD_RESULT_PARSE_FAILED, ErrorConfig.MSG_AD_RESULT_PARSE_FAILED);
                        }
                    } else {
                        b();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            com.tianmu.biz.utils.b.a();
            onRequestFailed(ErrorConfig.AD_FAILED_GET_AD_EXCEPTION, ErrorConfig.MSG_AD_FAILED_GET_AD_EXCEPTION);
        }
    }

    @Override // com.tianmu.http.listener.SimpleHttpListener, com.tianmu.http.listener.HttpListener
    public final void onRequestFailed(int i, String str) {
        if (k0.e()) {
            a(i, str);
            return;
        }
        Handler handler = this.b;
        if (handler != null) {
            handler.post(new a(this, i, str));
        }
    }

    private void b(com.tianmu.c.j.b bVar) {
        Handler handler = this.b;
        if (handler == null || bVar == null) {
            return;
        }
        handler.post(new RunnableC1091b(this, bVar));
    }
}
