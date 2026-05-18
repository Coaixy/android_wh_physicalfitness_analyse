package com.miui.zeus.mimo.sdk;

import android.app.Dialog;
import android.view.View;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class u3 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MimoAdInfo f6898a;
    public final /* synthetic */ ClickAreaType b;
    public final /* synthetic */ q3 c;
    public final /* synthetic */ v3 d;

    public u3(v3 v3Var, MimoAdInfo mimoAdInfo, ClickAreaType clickAreaType, q3 q3Var) {
        this.d = v3Var;
        this.f6898a = mimoAdInfo;
        this.b = clickAreaType;
        this.c = q3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Dialog dialog = this.d.c;
        if (dialog != null) {
            dialog.dismiss();
            this.d.c = null;
        }
        p3 p3Var = this.d.f6831a;
        if (p3Var != null) {
            p3Var.a(this.f6898a, this.b, this.c, true);
        }
    }
}
