package com.tianmu.biz.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.opos.acs.st.STManager;
import com.tianmu.biz.utils.c0;
import com.tianmu.biz.utils.f0;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.t.a;
import com.tianmu.c.g.i1;
import com.tianmu.c.g.w0;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class p extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private View f10452a;
    private ObjectAnimator b;
    private long c;
    private long d;
    private Handler e;
    private ImageView f;
    private TextView g;
    HashMap<String, Float> h;
    private float i;
    protected a.InterfaceC1059a j;

    public class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final p f10453a;

        /* renamed from: com.tianmu.biz.widget.p$a$a, reason: collision with other inner class name */
        public class RunnableC1053a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final a f10454a;

            public RunnableC1053a(a aVar) {
                this.f10454a = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f10454a.f10453a.b == null || this.f10454a.f10453a.b.isRunning()) {
                    return;
                }
                this.f10454a.f10453a.b.start();
            }
        }

        public a(p pVar) {
            this.f10453a = pVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            this.f10453a.e.postDelayed(new RunnableC1053a(this), 500L);
        }
    }

    public class b implements View.OnTouchListener {

        /* renamed from: a, reason: collision with root package name */
        final boolean f10455a;
        final p b;

        public b(p pVar, boolean z) {
            this.b = pVar;
            this.f10455a = z;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.b.h.put(STManager.KEY_DOWN_X, Float.valueOf(x));
                this.b.h.put(STManager.KEY_DOWN_Y, Float.valueOf(y));
            }
            if (motionEvent.getAction() != 1) {
                return false;
            }
            float floatValue = this.b.h.get(STManager.KEY_DOWN_X).floatValue();
            float floatValue2 = this.b.h.get(STManager.KEY_DOWN_Y).floatValue();
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (floatValue2 - y2 >= this.b.i) {
                this.b.d();
            }
            if (!this.f10455a || floatValue != x2 || floatValue2 != y2) {
                return false;
            }
            this.b.d();
            return false;
        }
    }

    public p(Context context) {
        super(context);
        this.c = 800L;
        this.e = new Handler(Looper.getMainLooper());
        this.h = new HashMap<>();
        this.i = com.tianmu.c.a.f10490a;
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        a.InterfaceC1059a interfaceC1059a = this.j;
        if (interfaceC1059a != null) {
            interfaceC1059a.a(this, 2, null);
        }
        e();
    }

    private void e() {
        ObjectAnimator objectAnimator = this.b;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.b = null;
        }
    }

    public void setAnimTransDistancePx(long j) {
        this.d = j;
    }

    public void setInteractionListener(a.InterfaceC1059a interfaceC1059a) {
        this.j = interfaceC1059a;
    }

    public void setSlideActionVisibility(int i) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(i);
        }
        TextView textView = this.g;
        if (textView != null) {
            textView.setVisibility(i);
        }
    }

    public void a() {
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(w0.f10626a, (ViewGroup) this, false);
        this.f10452a = inflate;
        this.f = (ImageView) inflate.findViewById(w0.b);
        addView(this.f10452a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.topMargin = z.a(104);
        TextView textView = new TextView(getContext());
        this.g = textView;
        textView.setTextColor(-1);
        this.g.setTextSize(14.0f);
        this.g.setLayoutParams(layoutParams);
        this.g.setText(c0.a(getContext(), 2, 21, "splash", i1.b));
        this.g.setVisibility(8);
        addView(this.g);
    }

    public void b() {
        f0.d("splash arc view release");
        e();
        Handler handler = this.e;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.e = null;
        }
    }

    public void c() {
        if (this.b != null) {
            b();
        }
        View view = this.f10452a;
        if (view == null) {
            return;
        }
        view.setTranslationY(this.d);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f10452a, (Property<View, Float>) View.TRANSLATION_Y, 0.0f, this.d, 0.0f);
        this.b = ofFloat;
        ofFloat.setDuration(this.c);
        this.b.setInterpolator(new LinearInterpolator());
        this.b.addListener(new a(this));
        this.b.start();
    }

    public void a(ViewGroup viewGroup, boolean z) {
        if (viewGroup == null) {
            return;
        }
        viewGroup.setClickable(true);
        viewGroup.setOnTouchListener(new b(this, z));
    }
}
