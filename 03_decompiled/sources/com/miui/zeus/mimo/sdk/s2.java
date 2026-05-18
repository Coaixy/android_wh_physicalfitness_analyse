package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import androidx.annotation.NonNull;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.view.MimoMarkView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class s2 extends d2 {
    public MimoMarkView s;

    public s2(@NonNull Context context) {
        super(context);
    }

    @Override // com.miui.zeus.mimo.sdk.d2
    public void a(View view) {
        super.a(view);
        this.o = false;
        MimoMarkView mimoMarkView = (MimoMarkView) view.findViewById(a0.s2);
        this.s = mimoMarkView;
        mimoMarkView.setGravity(17);
        this.i.setTextColor(Color.parseColor(ijiami_1011.s.s.s.d(new byte[]{70, 85, 80, 4, 6, 3, 81, 85, 2}, "ecf463")));
    }

    @Override // com.miui.zeus.mimo.sdk.d2
    public int getLayoutId() {
        Activity activity = this.j;
        return (activity == null || activity.getResources().getConfiguration().orientation != 2) ? a0.I4 : a0.k0;
    }

    @Override // com.miui.zeus.mimo.sdk.d2, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        super.setAdInfo(activity, mimoAdInfo, r3Var);
        if (mimoAdInfo.o()) {
            this.i.setGravity(17);
            this.s.setVisibility(mimoAdInfo.d().isEmpty() ? 8 : 0);
            this.s.a(mimoAdInfo.d(), this);
        } else {
            this.c.setVisibility(8);
            this.f.setVisibility(8);
            this.s.setVisibility(8);
        }
    }
}
