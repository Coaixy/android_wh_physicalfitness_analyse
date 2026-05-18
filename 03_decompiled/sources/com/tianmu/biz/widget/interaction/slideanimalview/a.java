package com.tianmu.biz.widget.interaction.slideanimalview;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.opos.acs.st.STManager;
import com.tianmu.biz.utils.i0;
import com.tianmu.biz.utils.k;
import com.tianmu.biz.widget.t.a;
import com.tianmu.c.g.s0;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends com.tianmu.biz.widget.t.a implements View.OnTouchListener {
    private View A;
    private int B;
    private int C;
    private com.tianmu.biz.widget.interaction.slideanimalview.b.a D;
    private ValueAnimator E;
    private View F;
    private View G;
    private ValueAnimator.AnimatorUpdateListener H;
    private int i;
    private Handler j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private String r;
    HashMap<String, Float> s;
    private FrameLayout t;
    private DottedLineView u;
    private ImageView v;
    private TextView w;
    private boolean x;
    protected float y;
    private boolean z;

    /* renamed from: com.tianmu.biz.widget.interaction.slideanimalview.a$a, reason: collision with other inner class name */
    public class C1052a implements TypeEvaluator {

        /* renamed from: a, reason: collision with root package name */
        final a f10439a;

        public C1052a(a aVar) {
            this.f10439a = aVar;
        }

        @Override // android.animation.TypeEvaluator
        public Object evaluate(float f, Object obj, Object obj2) {
            PointF pointF;
            PointF pointF2;
            PointF pointF3;
            if (this.f10439a.D == null) {
                pointF = new PointF(this.f10439a.k, this.f10439a.l);
                pointF2 = new PointF(this.f10439a.m, this.f10439a.n);
                pointF3 = new PointF(this.f10439a.o, this.f10439a.p);
            } else {
                pointF = new PointF(this.f10439a.k - this.f10439a.D.c(), this.f10439a.l + this.f10439a.D.d());
                pointF2 = new PointF(this.f10439a.m - this.f10439a.D.c(), this.f10439a.n + this.f10439a.D.d());
                pointF3 = new PointF(this.f10439a.o - this.f10439a.D.c(), this.f10439a.p + this.f10439a.D.d());
            }
            return k.a(f, pointF, pointF2, pointF3);
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        final a f10440a;

        public b(a aVar) {
            this.f10440a = aVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (this.f10440a.v != null) {
                PointF pointF = (PointF) valueAnimator.getAnimatedValue();
                this.f10440a.v.setX(pointF.x);
                this.f10440a.v.setY(pointF.y);
            }
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final a f10441a;

        public c(a aVar) {
            this.f10441a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((com.tianmu.biz.widget.t.a) this.f10441a).c != null) {
                ((com.tianmu.biz.widget.t.a) this.f10441a).c.a(this.f10441a, 2, null);
            }
        }
    }

    public a(Context context, int i, int i2, int i3, int i4, View view, boolean z, com.tianmu.biz.widget.interaction.slideanimalview.b.a aVar, String str) {
        super(context, z);
        this.j = new Handler(Looper.getMainLooper());
        this.q = 23;
        this.s = new HashMap<>();
        this.y = com.tianmu.c.a.f10490a;
        this.H = new b(this);
        setCoordinate(i);
        setSlideType(i2);
        String a2 = a(2, 22, str, i3);
        this.r = a2;
        setInteractionTips(a2);
        this.B = i4;
        this.A = view;
        this.D = aVar;
        this.g = str;
        e();
    }

    private boolean m() {
        return true;
    }

    private void n() {
        int i;
        int height;
        ViewGroup.LayoutParams layoutParams = this.t.getLayoutParams();
        layoutParams.width = this.i;
        com.tianmu.biz.widget.interaction.slideanimalview.b.a aVar = this.D;
        if (aVar != null) {
            i = aVar.i();
            height = this.D.f();
        } else {
            i = this.B;
            height = this.w.getHeight();
        }
        layoutParams.height = i + height;
        this.t.setLayoutParams(layoutParams);
        View findViewById = this.F.findViewById(s0.f);
        ViewGroup.LayoutParams layoutParams2 = findViewById.getLayoutParams();
        com.tianmu.biz.widget.interaction.slideanimalview.b.a aVar2 = this.D;
        if (aVar2 == null || !aVar2.j()) {
            return;
        }
        layoutParams2.width = layoutParams.width - (this.D.e() * 2);
        layoutParams2.height = layoutParams.height;
        findViewById.setLayoutParams(layoutParams2);
        findViewById.setVisibility(0);
    }

    private void o() {
        this.C = this.q == 23 ? 70 : 0;
    }

    private void setCoordinate(int i) {
        com.tianmu.biz.widget.interaction.slideanimalview.b.a aVar = this.D;
        if (aVar != null) {
            this.i = aVar.g() + i + this.D.h();
        } else {
            this.i = i;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && m()) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void k() {
        if (this.z) {
            l();
            this.z = false;
        }
    }

    public void l() {
        try {
            ValueAnimator valueAnimator = this.E;
            if (valueAnimator != null) {
                valueAnimator.pause();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.s.put(STManager.KEY_DOWN_X, Float.valueOf(x));
            this.s.put(STManager.KEY_DOWN_Y, Float.valueOf(y));
            if (m() && getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        } else if (action != 1) {
            if (action == 2) {
                float floatValue = this.s.get(STManager.KEY_DOWN_X).floatValue();
                float floatValue2 = this.s.get(STManager.KEY_DOWN_Y).floatValue();
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                int i = this.q;
                if ((i == 22 || i == 23) && x2 - floatValue > this.y) {
                    this.x = true;
                } else {
                    a(floatValue2, y2);
                    this.x = false;
                }
            }
        } else if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(false);
            float floatValue3 = this.s.get(STManager.KEY_DOWN_X).floatValue();
            float floatValue4 = this.s.get(STManager.KEY_DOWN_Y).floatValue();
            if (Math.abs(floatValue3 - motionEvent.getX()) <= 10.0f && Math.abs(floatValue4 - motionEvent.getY()) <= 10.0f) {
                if (this.F == null || motionEvent.getX() < this.F.getLeft() || motionEvent.getX() > this.F.getRight() || motionEvent.getY() < this.F.getTop() || motionEvent.getY() > this.F.getBottom()) {
                    this.x = true;
                } else if (this.G != null) {
                    i0.a((int) floatValue3, (int) floatValue4, (int) motionEvent.getX(), (int) motionEvent.getY(), this.G, true);
                } else {
                    a.InterfaceC1059a interfaceC1059a = this.c;
                    if (interfaceC1059a != null) {
                        interfaceC1059a.a(this, 0, null);
                    }
                }
            }
            if (this.x && this.c != null) {
                this.j.post(new c(this));
            }
            this.x = false;
            this.s.clear();
        }
        return true;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 8) {
            k();
        } else if (this.i > 0) {
            i();
        }
    }

    public void setClickView(View view) {
        this.G = view;
    }

    public void setSlideTouchListener(View view) {
        if (view != null) {
            view.setOnTouchListener(this);
        } else {
            setOnTouchListener(this);
        }
    }

    public void setSlideType(int i) {
        if (i != 23 && i != 22) {
            i = 22;
        }
        this.q = i;
        o();
    }

    public void setTipsColor(String str) {
        TextView textView = this.w;
        if (textView != null) {
            textView.setTextColor(Color.parseColor(str));
        }
    }

    public void setTransverseStrikeDistance(float f) {
        this.y = f;
    }

    @Override // com.tianmu.biz.widget.t.a
    public void a() {
        l();
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.E = null;
        }
        this.H = null;
        HashMap<String, Float> hashMap = this.s;
        if (hashMap != null) {
            hashMap.clear();
            this.s = null;
        }
        DottedLineView dottedLineView = this.u;
        if (dottedLineView != null) {
            dottedLineView.a();
            this.u = null;
        }
        Handler handler = this.j;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.j = null;
        }
    }

    public void d() {
        View view = this.A;
        if (view != null) {
            view.setOnTouchListener(null);
        } else {
            setOnTouchListener(null);
        }
    }

    public void e() {
        TextView textView;
        int i;
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(s0.f10618a, (ViewGroup) this, true);
        this.F = inflate;
        this.t = (FrameLayout) inflate.findViewById(s0.b);
        ImageView imageView = (ImageView) this.F.findViewById(s0.c);
        this.v = imageView;
        if (this.D != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.width = this.D.b();
            layoutParams.height = this.D.a();
            this.v.setLayoutParams(layoutParams);
        }
        this.u = (DottedLineView) this.F.findViewById(s0.d);
        TextView textView2 = (TextView) this.F.findViewById(s0.e);
        this.w = textView2;
        textView2.setText(TextUtils.isEmpty(this.r) ? "滑动了解更多" : this.r);
        if (this.e) {
            textView = this.w;
            i = 0;
        } else {
            textView = this.w;
            i = 8;
        }
        textView.setVisibility(i);
        setSlideTouchListener(this.A);
        f();
        h();
        n();
    }

    public void f() {
        com.tianmu.biz.widget.interaction.slideanimalview.b.a aVar = this.D;
        if (aVar != null) {
            this.k = aVar.g();
            this.l = this.D.i();
            this.o = this.i - this.D.h();
            this.p = this.D.i();
            int i = this.o;
            int i2 = this.k;
            this.m = ((i - i2) / 2) + i2;
            this.n = this.C + this.D.i();
        }
        DottedLineView dottedLineView = this.u;
        if (dottedLineView != null) {
            dottedLineView.a(this.q, this.k, this.l, this.m, this.n, this.o, this.p);
        }
        if (this.E == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.E = valueAnimator;
            valueAnimator.setDuration(1500L);
            this.E.setObjectValues(new PointF(0.0f, 0.0f));
            this.E.setRepeatCount(-1);
            this.E.setInterpolator(new AccelerateDecelerateInterpolator());
            this.E.addUpdateListener(this.H);
            this.E.setEvaluator(new C1052a(this));
            this.E.start();
        }
    }

    public void g() {
        View view = this.A;
        if (view != null) {
            view.setOnTouchListener(this);
        } else {
            setOnTouchListener(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        r3.B = r2 + r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0031, code lost:
    
        if (r1 != null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        if (r1 != null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        r2 = r1.i();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h() {
        /*
            r3 = this;
            android.widget.TextView r0 = r3.w
            if (r0 == 0) goto L3c
            int r0 = r3.q
            r1 = 23
            r2 = 0
            if (r0 != r1) goto L21
            int r0 = r3.B
            if (r0 != 0) goto L34
            r0 = 30
            int r0 = com.tianmu.biz.utils.z.a(r0)
            com.tianmu.biz.widget.interaction.slideanimalview.b.a r1 = r3.D
            if (r1 == 0) goto L1d
        L19:
            int r2 = r1.i()
        L1d:
            int r2 = r2 + r0
            r3.B = r2
            goto L34
        L21:
            r1 = 22
            if (r0 != r1) goto L34
            int r0 = r3.B
            if (r0 != 0) goto L34
            r0 = 18
            int r0 = com.tianmu.biz.utils.z.a(r0)
            com.tianmu.biz.widget.interaction.slideanimalview.b.a r1 = r3.D
            if (r1 == 0) goto L1d
            goto L19
        L34:
            android.widget.TextView r0 = r3.w
            int r1 = r3.B
            float r1 = (float) r1
            r0.setY(r1)
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.biz.widget.interaction.slideanimalview.a.h():void");
    }

    public void i() {
        if (this.z) {
            return;
        }
        ImageView imageView = this.v;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        j();
        this.z = true;
    }

    public void j() {
        try {
            ValueAnimator valueAnimator = this.E;
            if (valueAnimator != null) {
                valueAnimator.resume();
            }
        } catch (Exception unused) {
        }
    }

    private void a(float f, float f2) {
        if (f - f2 > 80.0f) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        if (f2 - f > 80.0f) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
    }
}
