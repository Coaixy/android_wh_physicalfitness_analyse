package com.miui.zeus.mimo.sdk.view.component;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.C1261r;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.click.ClickEventType;
import com.miui.zeus.mimo.sdk.download.AutoDownloadController;
import com.miui.zeus.mimo.sdk.n;
import com.miui.zeus.mimo.sdk.o;
import com.miui.zeus.mimo.sdk.p8;
import com.miui.zeus.mimo.sdk.u7;
import com.miui.zeus.mimo.sdk.utils.ApkTools;
import com.miui.zeus.mimo.sdk.v7;
import com.miui.zeus.mimo.sdk.view.LightningView;
import com.miui.zeus.mimo.sdk.w7;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.x7;
import com.miui.zeus.mimo.sdk.y7;
import com.miui.zeus.mimo.sdk.z7;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class DownloadButtonICP extends FrameLayout implements y7, View.OnClickListener, n, Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    public ProgressBar f6953a;
    public TextView b;
    public ImageView c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public float i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;
    public MimoAdInfo o;
    public boolean p;
    public AutoDownloadController q;
    public C1261r r;
    public boolean s;
    public z7 t;
    public ClickAreaType u;
    public ValueAnimator v;
    public LightningView w;
    public int x;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DownloadButtonICP.this.q.a();
            DownloadButtonICP.this.o.S = false;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextView textView;
            int i;
            DownloadButtonICP.this.setEnabled(false);
            DownloadButtonICP.this.f6953a.setVisibility(0);
            DownloadButtonICP.this.b.setText(s.d(new byte[]{-42, -55, -59, -36, -7, -54, -124, -53, ByteSourceJsonBootstrapper.UTF8_BOM_2, -40, -108, -29}, "0df9eb"));
            DownloadButtonICP downloadButtonICP = DownloadButtonICP.this;
            if (downloadButtonICP.j) {
                textView = downloadButtonICP.b;
                i = downloadButtonICP.g;
            } else {
                textView = downloadButtonICP.b;
                i = downloadButtonICP.h;
            }
            textView.setTextColor(i);
            DownloadButtonICP.this.c.setVisibility(8);
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f6956a;

        public c(int i) {
            this.f6956a = i;
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SetTextI18n"})
        public void run() {
            TextView textView;
            int i;
            DownloadButtonICP.this.setEnabled(true);
            DownloadButtonICP.this.b.setText(this.f6956a + s.d(new byte[]{Ascii.NAK}, "0ba769"));
            DownloadButtonICP downloadButtonICP = DownloadButtonICP.this;
            downloadButtonICP.b.setTextColor(downloadButtonICP.h);
            DownloadButtonICP downloadButtonICP2 = DownloadButtonICP.this;
            if (downloadButtonICP2.j) {
                if (this.f6956a >= downloadButtonICP2.l) {
                    textView = downloadButtonICP2.b;
                    i = downloadButtonICP2.g;
                } else {
                    textView = downloadButtonICP2.b;
                    i = downloadButtonICP2.h;
                }
                textView.setTextColor(i);
            }
            DownloadButtonICP.this.f6953a.setProgress(this.f6956a);
            DownloadButtonICP.this.f6953a.setVisibility(0);
            DownloadButtonICP.this.c.setVisibility(8);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DownloadButtonICP downloadButtonICP = DownloadButtonICP.this;
            downloadButtonICP.o.S = false;
            downloadButtonICP.setEnabled(true);
            DownloadButtonICP downloadButtonICP2 = DownloadButtonICP.this;
            downloadButtonICP2.b.setText(downloadButtonICP2.p ? downloadButtonICP2.o.m() : downloadButtonICP2.o.g());
            DownloadButtonICP downloadButtonICP3 = DownloadButtonICP.this;
            downloadButtonICP3.b.setTextColor(downloadButtonICP3.g);
            DownloadButtonICP.this.c.setVisibility(8);
            DownloadButtonICP.this.f6953a.setVisibility(8);
            DownloadButtonICP.this.e();
        }
    }

    public DownloadButtonICP(@NonNull Context context) {
        this(context, null);
    }

    public void a(MimoAdInfo mimoAdInfo, z7 z7Var) {
        a(mimoAdInfo, false, false, z7Var);
    }

    public final void b() {
        p8.b.post(new b());
    }

    public final boolean c() {
        return com.miui.zeus.mimo.sdk.b.g(this.o.b1) || com.miui.zeus.mimo.sdk.b.a(this.o.b1, s.d(new byte[]{82, 92, 2, 0, Ascii.DC4, 10, Ascii.NAK}, "69daaf"));
    }

    public final void d() {
        com.miui.zeus.mimo.sdk.s a2 = com.miui.zeus.mimo.sdk.s.a();
        a2.b.remove(this.o.C);
        p8.b.post(new d());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 && ApkTools.b()) {
            this.k = motionEvent.getAction();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        ValueAnimator valueAnimator;
        if (c()) {
            return;
        }
        ValueAnimator valueAnimator2 = this.v;
        if (valueAnimator2 != null) {
            valueAnimator2.start();
        }
        LightningView lightningView = this.w;
        if (lightningView != null) {
            if (!lightningView.g && (valueAnimator = lightningView.l) != null) {
                lightningView.g = true;
                valueAnimator.setRepeatMode(1);
                lightningView.l.setRepeatCount(-1);
                lightningView.l.start();
            }
            this.w.setVisibility(0);
        }
    }

    public final void f() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.v;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        LightningView lightningView = this.w;
        if (lightningView != null) {
            if (lightningView.g && (valueAnimator = lightningView.l) != null) {
                lightningView.g = false;
                valueAnimator.cancel();
                lightningView.invalidate();
            }
            this.w.setVisibility(8);
        }
    }

    public ClickAreaType getClickAreaType() {
        return this.u;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
        MimoAdInfo mimoAdInfo = this.o;
        if (mimoAdInfo == null || !mimoAdInfo.o()) {
            return;
        }
        MimoAdInfo mimoAdInfo2 = this.o;
        if (mimoAdInfo2.S) {
            return;
        }
        this.b.setText(this.p ? mimoAdInfo2.m() : mimoAdInfo2.g());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onCancelDownload(String str) {
        MimoAdInfo mimoAdInfo = this.o;
        if (mimoAdInfo == null || !com.miui.zeus.mimo.sdk.b.a(mimoAdInfo.C, str)) {
            return;
        }
        if (this.o.S || this.s) {
            d();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MimoAdInfo mimoAdInfo;
        z7 z7Var;
        if (this.k == 0 || (mimoAdInfo = this.o) == null) {
            return;
        }
        this.k = 0;
        ClickEventType a2 = mimoAdInfo.a(getClickAreaType());
        if (a2 != ClickEventType.CLICK_DISABLE && ApkTools.a()) {
            if ((a2 != ClickEventType.CLICK_AUTO_DOWNLOAD || this.q.a(view, this.o, this.s, this)) && (z7Var = this.t) != null) {
                z7Var.onClick(view, getClickAreaType());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadFailed(String str, int i) {
        MimoAdInfo mimoAdInfo = this.o;
        if (mimoAdInfo == null || !com.miui.zeus.mimo.sdk.b.a(mimoAdInfo.C, str)) {
            return;
        }
        if (this.o.S || this.s) {
            d();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadFinished(String str) {
        MimoAdInfo mimoAdInfo = this.o;
        if (mimoAdInfo == null || !com.miui.zeus.mimo.sdk.b.a(mimoAdInfo.C, str)) {
            return;
        }
        if (this.o.S || this.s) {
            b();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadPaused(String str) {
        MimoAdInfo mimoAdInfo = this.o;
        if (mimoAdInfo == null || !com.miui.zeus.mimo.sdk.b.a(mimoAdInfo.C, str)) {
            return;
        }
        if ((this.o.S || this.s) && com.miui.zeus.mimo.sdk.s.a().b(this.o.C) != null) {
            p8.b.post(new v7(this));
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadProgressUpdated(String str, int i) {
        MimoAdInfo mimoAdInfo = this.o;
        if (mimoAdInfo == null || !com.miui.zeus.mimo.sdk.b.a(mimoAdInfo.C, str)) {
            return;
        }
        if ((this.o.S || this.s) && com.miui.zeus.mimo.sdk.s.a().b(this.o.C) != null) {
            a(i);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadStarted(String str) {
        MimoAdInfo mimoAdInfo = this.o;
        if (mimoAdInfo == null || !com.miui.zeus.mimo.sdk.b.a(mimoAdInfo.C, str)) {
            return;
        }
        if ((this.o.S || this.s) && com.miui.zeus.mimo.sdk.s.a().b(this.o.C) != null) {
            p8.b.post(new u7(this));
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onExistDownload(String str) {
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onInstallFailed(String str, int i) {
        MimoAdInfo mimoAdInfo = this.o;
        if (mimoAdInfo == null || !com.miui.zeus.mimo.sdk.b.a(mimoAdInfo.C, str)) {
            return;
        }
        if (this.o.S || this.s) {
            d();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onInstallStart(String str) {
        MimoAdInfo mimoAdInfo = this.o;
        if (mimoAdInfo == null || !com.miui.zeus.mimo.sdk.b.a(mimoAdInfo.C, str)) {
            return;
        }
        if (this.o.S || this.s) {
            b();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onInstallSuccess(String str) {
        MimoAdInfo mimoAdInfo = this.o;
        if (mimoAdInfo == null || !com.miui.zeus.mimo.sdk.b.a(mimoAdInfo.C, str)) {
            return;
        }
        d();
    }

    public void setBackgroundDrawable(@DrawableRes int i) {
        this.d = i;
        setBackgroundResource(i);
    }

    public void setClickAreaType(ClickAreaType clickAreaType) {
        this.u = clickAreaType;
    }

    public void setCloseDrawable(@DrawableRes int i) {
        this.f = i;
        this.c.setImageResource(i);
    }

    public void setDownloadTextColor(int i) {
        this.h = i;
    }

    public void setProgressDrawable(@DrawableRes int i) {
        this.e = i;
        this.f6953a.setProgressDrawable(getContext().getResources().getDrawable(this.e));
    }

    public void setText(CharSequence charSequence) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setTextColor(int i) {
        this.g = i;
        this.b.setTextColor(i);
    }

    public DownloadButtonICP(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a() {
        ValueAnimator valueAnimator;
        try {
            this.q.c();
            C1261r c1261r = this.r;
            if (c1261r != null) {
                c1261r.a();
            }
            f();
            ValueAnimator valueAnimator2 = this.v;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllListeners();
                this.v.removeAllUpdateListeners();
            }
            LightningView lightningView = this.w;
            if (lightningView != null) {
                if (lightningView.g && (valueAnimator = lightningView.l) != null) {
                    lightningView.g = false;
                    valueAnimator.cancel();
                    lightningView.invalidate();
                }
                this.w.setVisibility(8);
            }
            Context context = p8.f6839a;
            if (context != null) {
                ((Application) context).unregisterActivityLifecycleCallbacks(this);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public DownloadButtonICP(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = a0.z2;
        this.e = a0.C;
        this.f = a0.L3;
        this.g = -1;
        this.h = -15891201;
        this.i = 14.0f;
        this.j = true;
        this.k = 0;
        this.l = 38;
        this.m = 22;
        this.n = 0;
        this.s = false;
        this.u = ClickAreaType.TYPE_BUTTON;
        a(context, attributeSet);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            try {
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.D3);
                this.d = obtainStyledAttributes.getResourceId(a0.o3, a0.z2);
                this.e = obtainStyledAttributes.getResourceId(a0.o4, a0.C);
                this.g = obtainStyledAttributes.getColor(a0.X2, this.g);
                this.h = obtainStyledAttributes.getColor(a0.s4, this.h);
                this.f = obtainStyledAttributes.getResourceId(a0.R3, a0.L3);
                this.j = obtainStyledAttributes.getBoolean(a0.O3, this.j);
                this.l = obtainStyledAttributes.getInt(a0.X4, this.l);
                this.m = obtainStyledAttributes.getInt(a0.g1, this.m);
                this.i = obtainStyledAttributes.getDimension(a0.E, w8.a(getContext(), 14.0f));
                this.n = obtainStyledAttributes.getInt(a0.i0, 0);
                obtainStyledAttributes.recycle();
            } catch (Exception unused) {
            }
        }
        int i = w8.f6983a;
        this.x = Math.round(context.getResources().getDisplayMetrics().density * 72.5f);
        this.q = new AutoDownloadController(context);
        LayoutInflater.from(getContext()).inflate(a0.x2, (ViewGroup) this, true);
        this.f6953a = (ProgressBar) findViewById(a0.u0);
        this.b = (TextView) findViewById(a0.u);
        this.c = (ImageView) findViewById(a0.T2);
        this.w = (LightningView) findViewById(a0.g0);
        setBackgroundResource(this.d);
        this.f6953a.setProgressDrawable(getContext().getResources().getDrawable(this.e));
        this.b.setTextColor(this.g);
        this.b.setTextSize(0, this.i);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(w8.a(getContext(), this.m), w8.a(getContext(), this.m));
        layoutParams.addRule(15);
        layoutParams.addRule(11);
        layoutParams.setMargins(0, 0, w8.a(getContext(), 6.0f), 0);
        this.c.setLayoutParams(layoutParams);
        int a2 = w8.a(getContext(), 4.0f);
        this.c.setPadding(a2, a2, a2, a2);
        this.c.setImageResource(this.f);
        this.f6953a.setMax(100);
        this.c.setOnClickListener(new a());
        if (this.d == a0.x) {
            this.x = 0;
        }
        this.w.setCornerRadius(this.x);
    }

    public void a(MimoAdInfo mimoAdInfo, boolean z, boolean z2, z7 z7Var) {
        if (mimoAdInfo == null) {
            return;
        }
        this.p = z;
        this.o = mimoAdInfo;
        this.t = z7Var;
        this.b.setText(z ? mimoAdInfo.m() : mimoAdInfo.g());
        this.b.setTextColor(this.g);
        setEnabled(true);
        this.c.setVisibility(8);
        this.f6953a.setVisibility(8);
        setOnClickListener(this);
        if (z2 && com.miui.zeus.mimo.sdk.s.a().b(this.o.C) == null) {
            this.s = true;
        }
        if (this.r == null) {
            this.r = new C1261r(getContext());
        }
        this.r.a(this.o.C, this);
        if (!c()) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.v = ofFloat;
            ofFloat.setDuration(500L);
            this.v.addUpdateListener(new w7(this));
            this.v.addListener(new x7(this));
            this.v.setRepeatMode(2);
            this.v.setRepeatCount(-1);
            e();
        }
        Context context = p8.f6839a;
        if (context != null) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
        o b2 = com.miui.zeus.mimo.sdk.s.a().b(this.o.C);
        if (!mimoAdInfo.S || b2 == null) {
            return;
        }
        int i = b2.b;
        if (2 == i) {
            a(b2.f6816a);
            p8.b.post(new v7(this));
        } else {
            if (4 != i) {
                if (3 == i || i == 1) {
                    p8.b.post(new u7(this));
                    a(b2.f6816a);
                    f();
                    return;
                }
                return;
            }
            b();
        }
        f();
    }

    public final void a(int i) {
        p8.b.post(new c(i));
    }
}
