package com.tianmu.biz.widget.s;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tianmu.biz.utils.c0;
import com.tianmu.biz.utils.h1;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.s.a;
import com.tianmu.c.g.i1;
import com.tianmu.c.g.w;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    private int f10463a;
    private int b;
    private FrameLayout c;
    private RelativeLayout d;
    private ImageView e;
    private TextView f;
    private Bitmap g;
    private boolean h;
    private boolean i;
    private String j;
    private com.tianmu.biz.widget.s.a k;
    private ObjectAnimator l;
    private ObjectAnimator m;
    private AnimatorSet n;
    private InterfaceC1057b o;
    private float[] p;
    private float[] q;

    public class a implements a.InterfaceC1055a {

        /* renamed from: a, reason: collision with root package name */
        final b f10464a;

        /* renamed from: com.tianmu.biz.widget.s.b$a$a, reason: collision with other inner class name */
        public class RunnableC1056a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final a f10465a;

            public RunnableC1056a(a aVar) {
                this.f10465a = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f10465a.f10464a.i = true;
                this.f10465a.f10464a.c();
                if (this.f10465a.f10464a.k != null) {
                    this.f10465a.f10464a.k.c();
                    this.f10465a.f10464a.k = null;
                }
            }
        }

        public a(b bVar) {
            this.f10464a = bVar;
        }

        @Override // com.tianmu.biz.widget.s.a.InterfaceC1055a
        public void a() {
        }

        @Override // com.tianmu.biz.widget.s.a.InterfaceC1055a
        public void b() {
            if (this.f10464a.o != null) {
                this.f10464a.o.a(this.f10464a);
            }
            new Handler(Looper.getMainLooper()).postDelayed(new RunnableC1056a(this), 1000L);
        }

        @Override // com.tianmu.biz.widget.s.a.InterfaceC1055a
        public void c() {
        }
    }

    /* renamed from: com.tianmu.biz.widget.s.b$b, reason: collision with other inner class name */
    public interface InterfaceC1057b {
        void a(ViewGroup viewGroup);
    }

    public b(Context context, String str) {
        super(context);
        this.p = new float[0];
        this.q = new float[0];
        this.j = str;
        d();
    }

    private void b() {
        this.h = false;
        com.tianmu.biz.widget.s.a aVar = this.k;
        if (aVar != null) {
            aVar.c();
            this.k = null;
        }
    }

    private void d() {
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(w.f10625a, (ViewGroup) this, true);
        this.c = (FrameLayout) inflate.findViewById(w.b);
        this.d = (RelativeLayout) inflate.findViewById(w.c);
        this.e = (ImageView) inflate.findViewById(w.d);
        this.f = (TextView) inflate.findViewById(w.e);
        this.f.setText(a(4, i1.l));
    }

    private void e() {
        if (this.i || this.g == null || this.h) {
            return;
        }
        this.h = true;
        com.tianmu.biz.widget.s.a aVar = new com.tianmu.biz.widget.s.a(getContext());
        this.k = aVar;
        aVar.a(this.g, this.b, this.f10463a);
        this.k.setErasureListener(new a(this));
        this.c.addView(this.k, new FrameLayout.LayoutParams(-1, -1));
    }

    private void f() {
        g();
        RelativeLayout relativeLayout = this.d;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        this.l = ObjectAnimator.ofFloat(this.e, "translationX", getAnimTranslationX());
        this.m = ObjectAnimator.ofFloat(this.e, "translationY", getAnimTranslationY());
        this.l.setRepeatCount(-1);
        this.m.setRepeatCount(-1);
        this.l.setDuration(3500L);
        this.m.setDuration(3500L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.n = animatorSet;
        animatorSet.playTogether(this.l, this.m);
        this.n.start();
    }

    private void g() {
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public float[] getAnimTranslationX() {
        if (this.p.length == 0) {
            float a2 = z.a(150);
            this.p = new float[]{(57.0f * a2) / 100.0f, (12.0f * a2) / 100.0f, (61.0f * a2) / 100.0f, (10.0f * a2) / 100.0f, (66.0f * a2) / 100.0f, (a2 * 28.0f) / 100.0f};
        }
        return this.p;
    }

    public float[] getAnimTranslationY() {
        if (this.q.length == 0) {
            float a2 = z.a(146);
            this.q = new float[]{(1.0f * a2) / 100.0f, (14.0f * a2) / 100.0f, (10.0f * a2) / 100.0f, (29.0f * a2) / 100.0f, (17.0f * a2) / 100.0f, (a2 * 35.0f) / 100.0f};
        }
        return this.q;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 8) {
            g();
            b();
        } else if (this.f10463a > 0 || this.b > 0) {
            f();
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        g();
        RelativeLayout relativeLayout = this.d;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
            h1.a(this.d);
            this.d = null;
        }
    }

    private String a(int i, int i2) {
        return c0.a(getContext(), i, 0, this.j, i2);
    }

    public void a() {
        g();
        com.tianmu.biz.widget.s.a aVar = this.k;
        if (aVar != null) {
            aVar.c();
            this.k = null;
        }
        h1.a(this);
    }

    public void a(Bitmap bitmap, int i, int i2, InterfaceC1057b interfaceC1057b) {
        if (i <= 0) {
            i = z.d();
        }
        this.b = i;
        if (i2 <= 0) {
            i2 = (z.d() * 9) / 16;
        }
        this.f10463a = i2;
        this.g = bitmap;
        this.o = interfaceC1057b;
        if (this.c == null) {
            return;
        }
        f();
        e();
    }
}
