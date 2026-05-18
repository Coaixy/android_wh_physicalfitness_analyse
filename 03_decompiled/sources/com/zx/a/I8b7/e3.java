package com.zx.a.I8b7;

import android.content.Context;
import android.text.TextUtils;
import com.zx.a.I8b7.w2;
import com.zx.sdk.api.Callback;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class e3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f12632a;
    public final /* synthetic */ Callback b;

    public e3(i3 i3Var, Context context, Callback callback) {
        this.f12632a = context;
        this.b = callback;
    }

    @Override // java.lang.Runnable
    public void run() {
        String a2;
        try {
            Context context = this.f12632a;
            if (TextUtils.isEmpty(x3.k) || "{}".equals(x3.k)) {
                x3.f12732a = context.getApplicationContext();
                w2 w2Var = w2.a.f12724a;
                x3.a(w2Var.f12723a);
                a2 = w2Var.f12723a.a(16);
                x3.k = a2;
            } else {
                a2 = x3.k;
            }
            try {
                if (TextUtils.isEmpty(a2)) {
                    String a3 = j4.a("62");
                    Callback callback = this.b;
                    if (j4.d.get(a3) == Boolean.TRUE) {
                        a3 = "";
                    }
                    callback.onSuccess(a3);
                    return;
                }
                String optString = new JSONObject(a2).optString("openid");
                if ("OPENID_CLOSED".equals(optString)) {
                    this.b.onFailed(10001, "未开通");
                    return;
                }
                String a4 = j4.a("62");
                if (j4.d.get(a4) != Boolean.TRUE) {
                    optString = a4;
                }
                this.b.onSuccess(optString);
            } catch (Throwable th) {
                this.b.onFailed(10000, th.getMessage());
            }
        } catch (Throwable th2) {
            Callback callback2 = this.b;
            if (callback2 != null) {
                callback2.onFailed(10000, th2.getMessage());
            }
            r3.a(th2, q3.a("ZXManager.getZXID(zxidListener) failed: "));
        }
    }
}
