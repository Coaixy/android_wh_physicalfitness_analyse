package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.view.IBindDataView;
import com.miui.zeus.mimo.sdk.view.component.RootICP;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class s0 extends RootICP implements IBindDataView, i7 {

    /* renamed from: a, reason: collision with root package name */
    public FrameLayout f6862a;
    public FrameLayout b;
    public a1 c;
    public r0 d;
    public boolean e;
    public Activity f;

    public s0(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, null, 0);
    }

    public final r0 a() {
        return new r0(getContext(), null);
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        Activity activity;
        a1 a1Var = this.c;
        if (a1Var != null) {
            a1Var.destroy();
        }
        r0 r0Var = this.d;
        if (r0Var != null) {
            r0Var.destroy();
        }
        if (!this.e || (activity = this.f) == null) {
            return;
        }
        activity.getWindow().clearFlags(1024);
    }

    @Override // android.view.View, com.miui.zeus.mimo.sdk.view.IBindDataView
    public View getRootView() {
        return this;
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.miui.zeus.mimo.sdk.i7
    public void onNeedEndPage() {
        this.f6862a.removeAllViews();
        this.c.setVisibility(8);
        this.b.removeAllViews();
        this.b.addView(this.d);
        this.b.setVisibility(0);
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void pause() {
        a1 a1Var = this.c;
        if (a1Var != null) {
            a1Var.pause();
        }
        r0 r0Var = this.d;
        if (r0Var != null) {
            r0Var.pause();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void resume() {
        a1 a1Var = this.c;
        if (a1Var != null) {
            a1Var.resume();
        }
        r0 r0Var = this.d;
        if (r0Var != null) {
            r0Var.resume();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        this.f = activity;
        if (activity == null || (activity.getWindow().getAttributes().flags & 1024) != 1024) {
            this.e = true;
            activity.getWindow().setFlags(1024, 1024);
        }
        removeAllViews();
        View inflate = LayoutInflater.from(getContext()).inflate(a0.s1, (ViewGroup) this, false);
        addView(inflate, new FrameLayout.LayoutParams(activity.getResources().getDisplayMetrics().widthPixels, -2));
        setBackgroundColor(-16777216);
        this.f6862a = (FrameLayout) inflate.findViewById(a0.k1);
        this.b = (FrameLayout) inflate.findViewById(a0.o2);
        a1 y0Var = mimoAdInfo.p0.trim().toLowerCase().contains(ijiami_1011.s.s.s.d(new byte[]{84, 11, 87, 94, 92, 84, 19, 14}, "6d8515")) ? new y0(getContext()) : new a1(getContext());
        this.c = y0Var;
        y0Var.setAdInfo(activity, mimoAdInfo, r3Var);
        this.f6862a.removeAllViews();
        this.f6862a.addView(this.c);
        r0 a2 = a();
        this.d = a2;
        a2.setAdInfo(activity, mimoAdInfo, r3Var);
        this.c.setOnNeedEndPageListener(this);
    }

    public s0(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = false;
    }
}
