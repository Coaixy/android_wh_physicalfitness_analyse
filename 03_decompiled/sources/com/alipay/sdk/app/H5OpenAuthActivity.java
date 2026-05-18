package com.alipay.sdk.app;

import android.content.Intent;
import android.net.Uri;
import com.alipay.sdk.sys.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class H5OpenAuthActivity extends H5PayActivity {

    /* renamed from: a, reason: collision with root package name */
    private boolean f2348a = false;

    @Override // com.alipay.sdk.app.H5PayActivity
    public void a() {
    }

    @Override // com.alipay.sdk.app.H5PayActivity, android.app.Activity
    public void onDestroy() {
        if (this.f2348a) {
            try {
                com.alipay.sdk.sys.a a2 = a.C0076a.a(getIntent());
                if (a2 != null) {
                    com.alipay.sdk.app.statistic.a.b(this, a2, "", a2.q);
                }
            } catch (Throwable unused) {
            }
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        try {
            com.alipay.sdk.sys.a a2 = a.C0076a.a(intent);
            if (a2 == null) {
                finish();
                return;
            }
            try {
                super.startActivity(intent);
                Uri data = intent != null ? intent.getData() : null;
                if (data == null || !data.toString().startsWith("alipays://platformapi/startapp")) {
                    return;
                }
                finish();
            } catch (Throwable th) {
                com.alipay.sdk.app.statistic.a.a(a2, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.ak, th, (intent == null || intent.getData() == null) ? com.igexin.push.core.b.m : intent.getData().toString());
                this.f2348a = true;
                throw th;
            }
        } catch (Throwable unused) {
            finish();
        }
    }
}
