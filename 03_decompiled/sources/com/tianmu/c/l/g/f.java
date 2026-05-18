package com.tianmu.c.l.g;

import android.os.Handler;
import com.huawei.openalliance.ad.constant.ba;
import com.tianmu.biz.utils.b0;
import com.tianmu.biz.utils.k0;
import com.tianmu.biz.utils.s;
import com.tianmu.c.j.m;
import com.tianmu.config.ErrorConfig;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class f extends d {
    private boolean b;
    private Handler c;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final int f10702a;
        final String b;
        final f c;

        public a(f fVar, int i, String str) {
            this.c = fVar;
            this.f10702a = i;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = this.c;
            fVar.a(fVar.b, this.f10702a, this.b);
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final m f10703a;
        final f b;

        public b(f fVar, m mVar) {
            this.b = fVar;
            this.f10703a = mVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.a(this.f10703a);
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final f f10704a;

        public c(f fVar) {
            this.f10704a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10704a.a();
        }
    }

    public f(Handler handler) {
        this.c = handler;
    }

    private void b() {
        Handler handler = this.c;
        if (handler != null) {
            handler.post(new c(this));
        }
    }

    public abstract void a();

    public abstract void a(m mVar);

    @Override // com.tianmu.c.l.g.d
    public void a(String str, String str2, Map<String, List<String>> map) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("code");
            String optString = jSONObject.optString("message");
            if (200 != optInt) {
                this.b = true;
                b0.b(null);
                onRequestFailed(optInt, optString);
            } else {
                JSONObject optJSONObject = jSONObject.optJSONObject("data");
                if (optJSONObject == null) {
                    onRequestFailed(ErrorConfig.INIT_DATA_IS_NULL, ErrorConfig.MSG_INIT_DATA_IS_NULL);
                } else {
                    boolean optBoolean = optJSONObject.optBoolean("updated");
                    String optString2 = optJSONObject.optString("tag");
                    JSONObject optJSONObject2 = optJSONObject.optJSONObject(ba.as);
                    if (optBoolean) {
                        m a2 = s.a(optJSONObject2, false);
                        if (a2 != null) {
                            b0.a(optString2);
                            b(a2);
                            b0.a(optJSONObject2, str2);
                        } else {
                            b0.a();
                            onRequestFailed(ErrorConfig.INIT_RESULT_PARSE_FAILED, ErrorConfig.MSG_INIT_RESULT_PARSE_FAILED);
                        }
                    } else {
                        b();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            b0.a();
            onRequestFailed(ErrorConfig.INIT_RESULT_PARSE_FAILED, ErrorConfig.MSG_INIT_RESULT_PARSE_FAILED);
        }
    }

    public abstract void a(boolean z, int i, String str);

    @Override // com.tianmu.http.listener.SimpleHttpListener, com.tianmu.http.listener.HttpListener
    public final void onRequestFailed(int i, String str) {
        if (k0.e()) {
            a(this.b, i, str);
            return;
        }
        Handler handler = this.c;
        if (handler != null) {
            handler.post(new a(this, i, str));
        }
    }

    private void b(m mVar) {
        Handler handler = this.c;
        if (handler == null || mVar == null) {
            return;
        }
        handler.post(new b(this, mVar));
    }

    @Override // com.tianmu.http.listener.SimpleHttpListener, com.tianmu.http.listener.HttpListener
    public void onRequestFailed(int i, String str, String str2) {
        onRequestFailed(i, str);
    }
}
