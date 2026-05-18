package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class z0 extends w0 {
    public AdMarkICP p;

    public z0(Context context) {
        super(context);
    }

    @Override // com.miui.zeus.mimo.sdk.w0, com.miui.zeus.mimo.sdk.j0
    public void a(View view) {
        super.a(view);
        this.p = (AdMarkICP) view.findViewById(a0.y3);
        this.b.setPicStartCountDown(false);
        this.b.setLooping(true);
        this.b.setBackgroundScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    @Override // com.miui.zeus.mimo.sdk.w0
    public void b(String str) {
        this.h.bringToFront();
        this.p.bringToFront();
        this.h.bringToFront();
    }

    @Override // com.miui.zeus.mimo.sdk.w0, com.miui.zeus.mimo.sdk.j0
    public int getLayoutId() {
        return a0.T0;
    }

    @Override // com.miui.zeus.mimo.sdk.w0, com.miui.zeus.mimo.sdk.j0, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        super.setAdInfo(activity, mimoAdInfo, r3Var);
        AdMarkICP adMarkICP = this.p;
        z7 z7Var = this.j;
        adMarkICP.f6948a.setText(mimoAdInfo.a());
        adMarkICP.setOnClickListener(adMarkICP.new a(mimoAdInfo, z7Var));
    }
}
