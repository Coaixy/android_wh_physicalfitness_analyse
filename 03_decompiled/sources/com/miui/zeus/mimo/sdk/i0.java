package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.view.IBindDataView;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP.a;
import com.miui.zeus.mimo.sdk.view.component.BrandICP;
import com.miui.zeus.mimo.sdk.view.component.DownloadButtonICP;
import com.miui.zeus.mimo.sdk.view.component.RootICP;
import com.miui.zeus.mimo.sdk.view.component.SummaryICP;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class i0 extends RootICP implements IBindDataView {

    /* renamed from: a, reason: collision with root package name */
    public DownloadButtonICP f6734a;
    public BrandICP b;
    public AdMarkICP c;
    public SummaryICP d;
    public MimoAdInfo e;
    public Activity f;
    public boolean g;
    public z7 h;

    public i0(@NonNull Context context) {
        this(context, null);
    }

    public void a(View view) {
        this.f6734a = (DownloadButtonICP) view.findViewById(a0.m5);
        this.b = (BrandICP) view.findViewById(a0.r1);
        this.c = (AdMarkICP) view.findViewById(a0.y3);
        this.d = (SummaryICP) view.findViewById(a0.v);
    }

    public void destroy() {
        DownloadButtonICP downloadButtonICP = this.f6734a;
        if (downloadButtonICP != null) {
            downloadButtonICP.a();
        }
    }

    public DownloadButtonICP getDownloadBtn() {
        return this.f6734a;
    }

    public abstract int getLayoutId();

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public boolean onBackPressed() {
        return true;
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void pause() {
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void resume() {
    }

    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        this.e = mimoAdInfo;
        if (this.g) {
            setCLickAreaListener(this.h);
        }
        this.f = activity;
        this.f6734a.a(mimoAdInfo, false, a(), this.h);
        this.b.setVisibility(b.h(mimoAdInfo.n()) ? 0 : 8);
        this.b.a(mimoAdInfo.n(), this.h);
        AdMarkICP adMarkICP = this.c;
        z7 z7Var = this.h;
        adMarkICP.f6948a.setText(mimoAdInfo.a());
        adMarkICP.setOnClickListener(adMarkICP.new a(mimoAdInfo, z7Var));
        this.d.setVisibility(b.h(mimoAdInfo.l()) ? 0 : 8);
        this.d.a(mimoAdInfo.l(), this.h);
        LinearLayout linearLayout = (LinearLayout) findViewById(a0.N2);
        if (linearLayout != null) {
            b.a(linearLayout, this.c, this.b);
        }
    }

    public void setIClickAreaListener(z7 z7Var) {
        this.h = z7Var;
    }

    public i0(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public boolean a() {
        return false;
    }

    public i0(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = true;
        a(LayoutInflater.from(context).inflate(getLayoutId(), (ViewGroup) this, true));
    }
}
