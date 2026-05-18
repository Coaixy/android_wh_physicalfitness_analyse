package com.tianmu.biz.widget.t;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.utils.z0;
import com.tianmu.biz.widget.t.a;
import com.tianmu.c.g.f1;
import com.tianmu.c.g.i1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d extends com.tianmu.biz.widget.t.a {
    private RelativeLayout i;
    private ImageView j;
    private ObjectAnimator k;
    private ObjectAnimator l;
    private ObjectAnimator m;
    private int n;
    private int o;
    private int p;
    private boolean q;
    private z0 r;
    private double s;
    private Handler t;

    public class a extends Handler {

        /* renamed from: a, reason: collision with root package name */
        final d f10478a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar, Looper looper) {
            super(looper);
            this.f10478a = dVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            d dVar;
            a.InterfaceC1059a interfaceC1059a;
            if (message.what == 2 && (interfaceC1059a = (dVar = this.f10478a).c) != null) {
                Object obj = message.obj;
                if (obj instanceof com.tianmu.c.q.e.a) {
                    interfaceC1059a.a(dVar, 5, (com.tianmu.c.q.e.a) obj);
                }
            }
            super.handleMessage(message);
        }
    }

    public class b implements z0.b {

        /* renamed from: a, reason: collision with root package name */
        final d f10479a;

        public b(d dVar) {
            this.f10479a = dVar;
        }

        @Override // com.tianmu.biz.utils.z0.b
        public void a(float f) {
            this.f10479a.a(f);
        }

        @Override // com.tianmu.biz.utils.z0.b
        public void a(com.tianmu.c.q.e.a aVar) {
            this.f10479a.a(aVar);
        }
    }

    public d(Context context, boolean z, boolean z2, String str) {
        super(context, z2);
        this.n = 102;
        this.o = 64;
        this.p = 102;
        this.q = true;
        this.s = 0.0d;
        this.t = new a(this, Looper.getMainLooper());
        this.f = 150;
        this.g = str;
        this.q = z;
        this.p = z ? this.n : this.o;
        d();
    }

    private void e() {
        c();
        RelativeLayout relativeLayout = this.i;
        if (relativeLayout != null) {
            relativeLayout.setRotation(0.0f);
        }
        ImageView imageView = this.j;
        if (imageView != null) {
            imageView.setRotation(0.0f);
            this.j.setTranslationX(0.0f);
        }
    }

    private void f() {
        if (this.r == null) {
            this.r = new z0(getContext(), this.s, new b(this));
        }
        this.r.d();
    }

    private float getMaxAngle() {
        double d = this.s;
        if (d > 0.0d) {
            return (float) d;
        }
        return 24.0f;
    }

    @Override // com.tianmu.biz.widget.t.a
    public void a() {
        super.a();
        Handler handler = this.t;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.t = null;
        }
        z0 z0Var = this.r;
        if (z0Var != null) {
            z0Var.b();
            this.r = null;
        }
        c();
    }

    @Override // com.tianmu.biz.widget.t.a
    public void b() {
        try {
            this.f = 90;
            TextView textView = this.d;
            if (textView != null) {
                textView.setTextSize(17.0f);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.tianmu.biz.widget.t.a
    public void c() {
        ObjectAnimator objectAnimator = this.k;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.k.end();
        }
        ObjectAnimator objectAnimator2 = this.l;
        if (objectAnimator2 != null && objectAnimator2.isRunning()) {
            this.l.end();
        }
        ObjectAnimator objectAnimator3 = this.m;
        if (objectAnimator3 != null && objectAnimator3.isRunning()) {
            this.m.end();
        }
        this.i.clearAnimation();
        this.j.clearAnimation();
        this.k = null;
        this.l = null;
        this.m = null;
    }

    public void d() {
        this.f10473a = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(this.q ? f1.f10584a : f1.b, (ViewGroup) this, true);
        this.i = (RelativeLayout) this.f10473a.findViewById(f1.c);
        this.j = (ImageView) this.f10473a.findViewById(f1.d);
        setInteractionTips(a(5, 0, this.g, i1.c));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        f();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        z0 z0Var = this.r;
        if (z0Var != null) {
            if (z) {
                e();
            } else {
                z0Var.f();
            }
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        z0 z0Var = this.r;
        if (z0Var != null) {
            if (i == 8) {
                z0Var.f();
            } else {
                e();
            }
        }
    }

    @Override // com.tianmu.biz.widget.t.a
    public void setConfigRaft(double d) {
        double d2 = (d / 13.0d) * 24.0d;
        if (d2 < 12.0d || d2 > 48.0d) {
            this.s = 24.0d;
        } else {
            this.s = d2;
        }
    }

    @Override // com.tianmu.biz.widget.t.a
    public void setShowActionBarUi(boolean z) {
        this.f = z ? 150 : 130;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f) {
        if (Math.abs(f) <= 0.8d) {
            return;
        }
        float abs = Math.abs(f) / getMaxAngle();
        float f2 = 12.0f * abs;
        float a2 = z.a(this.p) * abs;
        float f3 = abs * 360.0f;
        if (!(f > 0.0f)) {
            f2 = -f2;
            a2 = -a2;
            f3 = -f3;
        }
        ObjectAnimator objectAnimator = this.k;
        if (objectAnimator == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.i, (Property<RelativeLayout, Float>) View.ROTATION, 0.0f, f2);
            this.k = ofFloat;
            ofFloat.setInterpolator(new LinearInterpolator());
            this.k.setDuration(200L);
        } else {
            objectAnimator.setFloatValues(((Float) objectAnimator.getAnimatedValue()).floatValue(), f2);
        }
        this.k.start();
        ObjectAnimator objectAnimator2 = this.l;
        if (objectAnimator2 == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.j, (Property<ImageView, Float>) View.TRANSLATION_X, 0.0f, a2);
            this.l = ofFloat2;
            ofFloat2.setInterpolator(new LinearInterpolator());
            this.l.setDuration(200L);
        } else {
            objectAnimator2.setFloatValues(((Float) objectAnimator2.getAnimatedValue()).floatValue(), a2);
        }
        this.l.start();
        ObjectAnimator objectAnimator3 = this.m;
        if (objectAnimator3 == null) {
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.j, (Property<ImageView, Float>) View.ROTATION, 0.0f, f3);
            this.m = ofFloat3;
            ofFloat3.setInterpolator(new LinearInterpolator());
            this.m.setDuration(200L);
        } else {
            objectAnimator3.setFloatValues(((Float) objectAnimator3.getAnimatedValue()).floatValue(), f3);
        }
        this.m.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.tianmu.c.q.e.a aVar) {
        if (this.t != null) {
            Message obtain = Message.obtain();
            obtain.what = 2;
            obtain.obj = aVar;
            this.t.sendMessageDelayed(obtain, 100L);
            z0 z0Var = this.r;
            if (z0Var != null) {
                z0Var.e();
            }
        }
    }
}
