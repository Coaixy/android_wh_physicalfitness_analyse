package com.geetest.deepknow;

import android.os.Handler;
import android.os.Looper;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class d implements DPListener {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f4408a = new Handler(Looper.getMainLooper());
    private DPListener b;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f4409a;

        public a(JSONObject jSONObject) {
            this.f4409a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                d.this.b.onSessionResult(this.f4409a);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f4410a;

        public b(JSONObject jSONObject) {
            this.f4410a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                d.this.b.onSessionResult(this.f4410a);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public d(DPListener dPListener) {
        this.b = dPListener;
    }

    @Override // com.geetest.deepknow.DPListener
    public void onSessionResult(JSONObject jSONObject) {
        if (this.b == null) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            a(jSONObject);
            return;
        }
        try {
            this.b.onSessionResult(jSONObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.geetest.deepknow.DPListener
    public void onSessionStatus(boolean z) {
    }

    public static d a(DPListener dPListener) {
        return new d(dPListener);
    }

    private void a(JSONObject jSONObject) {
        Handler handler = this.f4408a;
        if (handler != null) {
            handler.post(new a(jSONObject));
        } else {
            new Handler(Looper.getMainLooper()).post(new b(jSONObject));
        }
    }
}
