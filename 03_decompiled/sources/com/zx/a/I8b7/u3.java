package com.zx.a.I8b7;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.zx.sdk.api.PermissionCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class u3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f12714a;
    public final /* synthetic */ PermissionCallback b;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ w3 f12715a;

        public a(w3 w3Var) {
            this.f12715a = w3Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f12715a.dismiss();
            u3.this.b.onAuthorized();
        }
    }

    public class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ w3 f12716a;

        public b(w3 w3Var) {
            this.f12716a = w3Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f12716a.dismiss();
            u3.this.b.onUnauthorized();
        }
    }

    public class c implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ w3 f12717a;

        public c(w3 w3Var) {
            this.f12717a = w3Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f12717a.dismiss();
            c3.a("用户点击了解更多");
            u3.this.f12714a.startActivity(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse("https://zxid.mobileservice.cn/privacy")));
        }
    }

    public u3(v3 v3Var, Activity activity, PermissionCallback permissionCallback) {
        this.f12714a = activity;
        this.b = permissionCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            w3 w3Var = new w3(this.f12714a);
            w3Var.b = new a(w3Var);
            w3Var.f12725a = new b(w3Var);
            w3Var.c = new c(w3Var);
            w3Var.show();
        } catch (Throwable th) {
            r3.a(th, q3.a("卓信ID授权弹窗异常: "));
        }
    }
}
