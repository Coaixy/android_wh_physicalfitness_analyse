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
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tianmu.biz.bean.InterstitialStyleBean;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.utils.z0;
import com.tianmu.biz.widget.sway.SwayProgressBar;
import com.tianmu.biz.widget.t.a;
import com.tianmu.c.g.d1;
import com.tianmu.c.g.i1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c extends com.tianmu.biz.widget.t.a {
    private ImageView i;
    private SwayProgressBar j;
    private FrameLayout k;
    private ObjectAnimator l;
    private z0 m;
    private double n;
    private Handler o;

    public class a extends Handler {

        /* renamed from: a, reason: collision with root package name */
        final c f10476a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, Looper looper) {
            super(looper);
            this.f10476a = cVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            c cVar;
            a.InterfaceC1059a interfaceC1059a;
            if (message.what == 2 && (interfaceC1059a = (cVar = this.f10476a).c) != null) {
                Object obj = message.obj;
                if (obj instanceof com.tianmu.c.q.e.a) {
                    interfaceC1059a.a(cVar, 5, (com.tianmu.c.q.e.a) obj);
                }
            }
            super.handleMessage(message);
        }
    }

    public class b implements z0.b {

        /* renamed from: a, reason: collision with root package name */
        final c f10477a;

        public b(c cVar) {
            this.f10477a = cVar;
        }

        @Override // com.tianmu.biz.utils.z0.b
        public void a(float f) {
            this.f10477a.a(f);
        }

        @Override // com.tianmu.biz.utils.z0.b
        public void a(com.tianmu.c.q.e.a aVar) {
            this.f10477a.a(aVar);
        }
    }

    public c(Context context, boolean z, String str, int i) {
        super(context, z);
        this.n = 0.0d;
        this.o = new a(this, Looper.getMainLooper());
        this.f = 150;
        this.g = str;
        this.h = i;
        d();
    }

    private void e() {
        z0 z0Var = this.m;
        if (z0Var != null) {
            z0Var.c();
        }
        SwayProgressBar swayProgressBar = this.j;
        if (swayProgressBar != null) {
            swayProgressBar.setCurrentProgress(0.0f);
            this.j.postInvalidate();
        }
    }

    private void f() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.i, (Property<ImageView, Float>) View.ROTATION, -15.0f, -25.0f, -30.0f, -30.0f, 0.0f, 3.0f, -3.0f, 2.0f, -2.0f, 1.0f, -1.0f, 0.0f, 0.0f, 5.0f, 15.0f, 25.0f, 30.0f, 30.0f, 0.0f, -3.0f, 3.0f, -2.0f, 2.0f, -1.0f, 1.0f, 0.0f, 0.0f);
        this.l = ofFloat;
        ofFloat.setInterpolator(new LinearInterpolator());
        this.l.setRepeatCount(-1);
        this.l.setDuration(3000L);
        this.l.start();
    }

    private void g() {
        if (this.m == null) {
            this.m = new z0(getContext(), this.n, new b(this));
        }
        this.m.d();
        f();
    }

    private float getMaxAngle() {
        double d = this.n;
        if (d > 0.0d) {
            return (float) d;
        }
        return 24.0f;
    }

    @Override // com.tianmu.biz.widget.t.a
    public void a() {
        super.a();
        Handler handler = this.o;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.o = null;
        }
        z0 z0Var = this.m;
        if (z0Var != null) {
            z0Var.b();
            this.m = null;
        }
        c();
    }

    @Override // com.tianmu.biz.widget.t.a
    public void b() {
        try {
            this.f = 95;
            FrameLayout frameLayout = this.k;
            if (frameLayout != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
                layoutParams.width = z.a(92);
                layoutParams.height = z.a(92);
                this.k.setLayoutParams(layoutParams);
                this.k.setBackground(null);
            }
            ImageView imageView = this.i;
            if (imageView != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
                layoutParams2.bottomMargin = z.a(10);
                this.i.setLayoutParams(layoutParams2);
            }
            TextView textView = this.d;
            if (textView != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) textView.getLayoutParams();
                layoutParams3.topMargin = 0;
                this.d.setLayoutParams(layoutParams3);
                this.d.setPadding(z.a(4), 0, z.a(4), z.a(4));
                this.d.setTextSize(14.0f);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.tianmu.biz.widget.t.a
    public void c() {
        ObjectAnimator objectAnimator = this.l;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.l.end();
        }
        this.i.clearAnimation();
        this.l = null;
    }

    public void d() {
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
        if (this.h == InterstitialStyleBean.INTERACTION_VIEW_STYLE_SECOND_JUMP) {
            this.f10473a = layoutInflater.inflate(d1.b, (ViewGroup) this, true);
            a("跳转详情页或第三方应用", 0, 12, "#CFCFCF");
            a(com.tianmu.c.g.b.y, 16, 5, 16, 5);
        } else {
            this.f10473a = layoutInflater.inflate(d1.f10578a, (ViewGroup) this, true);
        }
        this.i = (ImageView) this.f10473a.findViewById(d1.c);
        SwayProgressBar swayProgressBar = (SwayProgressBar) this.f10473a.findViewById(d1.d);
        this.j = swayProgressBar;
        swayProgressBar.setMaxProgress(getMaxAngle());
        setInteractionTips(a(5, 0, this.g, i1.c));
        this.k = (FrameLayout) this.f10473a.findViewById(d1.e);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        g();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        z0 z0Var = this.m;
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
        z0 z0Var = this.m;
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
        this.n = z0.a(d);
        SwayProgressBar swayProgressBar = this.j;
        if (swayProgressBar != null) {
            swayProgressBar.setMaxProgress(getMaxAngle());
        }
    }

    @Override // com.tianmu.biz.widget.t.a
    public void setShowActionBarUi(boolean z) {
        this.f = z ? 150 : 61;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f) {
        if (Math.abs(f) <= 0.5d) {
            return;
        }
        this.j.setCurrentProgress(Math.abs(f));
        this.j.setOrientation(f > 0.0f ? 1 : 0);
        this.j.postInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.tianmu.c.q.e.a aVar) {
        if (this.o != null) {
            Message obtain = Message.obtain();
            obtain.what = 2;
            obtain.obj = aVar;
            this.o.sendMessageDelayed(obtain, 100L);
            z0 z0Var = this.m;
            if (z0Var != null) {
                z0Var.e();
            }
        }
    }
}
