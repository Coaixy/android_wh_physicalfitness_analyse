package com.zx.a.I8b7;

import com.zx.a.I8b7.a4;
import com.zx.a.I8b7.w2;
import com.zx.module.base.Callback;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class m implements Runnable {

    public class a implements Callback {
        public a(m mVar) {
        }

        @Override // com.zx.module.base.Callback
        public void callback(String str) {
            try {
                w2 w2Var = w2.a.f12724a;
                w2Var.f12723a.getClass();
                w2Var.f12723a.a(322, str, true);
                c3.a("isp net Err had changed refresh: value");
                c3.a("n x 1 x d n1");
            } catch (Throwable th) {
                c3.a(th);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            a4.c.f12609a.e(new JSONObject(), new a(this), 2);
        } catch (Throwable unused) {
        }
    }
}
