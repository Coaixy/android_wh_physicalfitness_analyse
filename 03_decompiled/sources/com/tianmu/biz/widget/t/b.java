package com.tianmu.biz.widget.t;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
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
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tianmu.biz.bean.InterstitialStyleBean;
import com.tianmu.biz.utils.v0;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.t.a;
import com.tianmu.c.g.i1;
import com.tianmu.c.g.q0;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b extends com.tianmu.biz.widget.t.a {
    private ImageView i;
    private ObjectAnimator j;
    private v0 k;
    private double l;
    private Handler m;

    public class a extends Handler {

        /* renamed from: a, reason: collision with root package name */
        final b f10474a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(b bVar, Looper looper) {
            super(looper);
            this.f10474a = bVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            b bVar;
            a.InterfaceC1059a interfaceC1059a;
            if (message.what == 2 && (interfaceC1059a = (bVar = this.f10474a).c) != null) {
                Object obj = message.obj;
                if (obj instanceof com.tianmu.c.q.e.a) {
                    interfaceC1059a.a(bVar, 1, (com.tianmu.c.q.e.a) obj);
                }
            }
            super.handleMessage(message);
        }
    }

    /* renamed from: com.tianmu.biz.widget.t.b$b, reason: collision with other inner class name */
    public class C1060b implements v0.b {

        /* renamed from: a, reason: collision with root package name */
        final b f10475a;

        public C1060b(b bVar) {
            this.f10475a = bVar;
        }

        @Override // com.tianmu.biz.utils.v0.b
        public void a(com.tianmu.c.q.e.a aVar) {
            this.f10475a.a(aVar);
        }
    }

    public b(Context context, boolean z, String str, int i) {
        super(context, z);
        this.l = 0.0d;
        this.m = new a(this, Looper.getMainLooper());
        this.f = 150;
        this.g = str;
        this.h = i;
        d();
    }

    private void e() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.i, (Property<ImageView, Float>) View.ROTATION, 12.0f, -12.0f, 12.0f);
        this.j = ofFloat;
        ofFloat.setInterpolator(new LinearInterpolator());
        this.j.setRepeatCount(-1);
        this.j.setDuration(400L);
        this.j.start();
    }

    private void f() {
        if (this.k == null) {
            this.k = new v0(getContext(), this.l, new C1060b(this));
        }
        this.k.c();
        e();
    }

    @Override // com.tianmu.biz.widget.t.a
    public void a() {
        super.a();
        Handler handler = this.m;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.m = null;
        }
        v0 v0Var = this.k;
        if (v0Var != null) {
            v0Var.a();
            this.k = null;
        }
        c();
    }

    @Override // com.tianmu.biz.widget.t.a
    public void b() {
        try {
            this.f = 95;
            ImageView imageView = this.i;
            if (imageView != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
                layoutParams.width = z.a(80);
                layoutParams.height = z.a(80);
                this.i.setLayoutParams(layoutParams);
                this.i.setPadding(z.a(10), z.a(10), z.a(10), 0);
                this.i.setBackground(null);
            }
            TextView textView = this.d;
            if (textView != null) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView.getLayoutParams();
                layoutParams2.topMargin = z.a(2);
                this.d.setLayoutParams(layoutParams2);
                this.d.setTextSize(14.0f);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.tianmu.biz.widget.t.a
    public void c() {
        ObjectAnimator objectAnimator = this.j;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.j.end();
        }
        this.j = null;
    }

    public void d() {
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
        if (this.h == InterstitialStyleBean.INTERACTION_VIEW_STYLE_SECOND_JUMP) {
            this.f10473a = layoutInflater.inflate(q0.b, (ViewGroup) this, true);
            a("跳转详情页或第三方应用", 0, 12, "#CFCFCF");
            a(com.tianmu.c.g.b.y, 16, 5, 16, 5);
        } else {
            this.f10473a = layoutInflater.inflate(q0.f10614a, (ViewGroup) this, true);
        }
        this.i = (ImageView) this.f10473a.findViewById(q0.c);
        setInteractionTips(a(1, 0, this.g, i1.f10593a));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        f();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        v0 v0Var = this.k;
        if (v0Var != null) {
            if (z) {
                v0Var.b();
            } else {
                v0Var.e();
            }
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        v0 v0Var = this.k;
        if (v0Var != null) {
            if (i == 8) {
                v0Var.e();
            } else {
                v0Var.b();
            }
        }
    }

    @Override // com.tianmu.biz.widget.t.a
    public void setConfigRaft(double d) {
        this.l = v0.a(d);
    }

    @Override // com.tianmu.biz.widget.t.a
    public void setShowActionBarUi(boolean z) {
        this.f = z ? 150 : 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.tianmu.c.q.e.a aVar) {
        if (this.m != null) {
            Message obtain = Message.obtain();
            obtain.what = 2;
            obtain.obj = aVar;
            this.m.sendMessageDelayed(obtain, 100L);
            v0 v0Var = this.k;
            if (v0Var != null) {
                v0Var.d();
            }
        }
    }
}
