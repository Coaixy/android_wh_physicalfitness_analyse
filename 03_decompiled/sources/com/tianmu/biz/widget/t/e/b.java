package com.tianmu.biz.widget.t.e;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.exoplayer2.ExoPlayer;
import com.opos.acs.st.STManager;
import com.tianmu.biz.utils.v0;
import com.tianmu.biz.utils.z;
import com.tianmu.c.g.u0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b extends com.tianmu.biz.widget.t.e.c {
    private Handler A;
    private boolean B;
    private ImageView s;
    private ImageView t;
    private int u;
    private int v;
    private int w;
    private int x;
    private AnimatorSet y;
    private v0 z;

    public class a extends Handler {

        /* renamed from: a, reason: collision with root package name */
        final b f10480a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(b bVar, Looper looper) {
            super(looper);
            this.f10480a = bVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 2 && ((com.tianmu.biz.widget.t.a) this.f10480a).c != null && (message.obj instanceof com.tianmu.c.q.e.a)) {
                ((com.tianmu.biz.widget.t.a) this.f10480a).c.a(this.f10480a, 1, (com.tianmu.c.q.e.a) message.obj);
            }
            super.handleMessage(message);
        }
    }

    /* renamed from: com.tianmu.biz.widget.t.e.b$b, reason: collision with other inner class name */
    public class ViewOnTouchListenerC1061b implements View.OnTouchListener {

        /* renamed from: a, reason: collision with root package name */
        final boolean f10481a;
        final b b;

        public ViewOnTouchListenerC1061b(b bVar, boolean z) {
            this.b = bVar;
            this.f10481a = z;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (this.b.p != null) {
                if (motionEvent.getAction() == 0) {
                    if (this.b.g() && this.b.getParent() != null) {
                        this.b.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    this.b.p.put(STManager.KEY_DOWN_X, Float.valueOf(x));
                    this.b.p.put(STManager.KEY_DOWN_Y, Float.valueOf(y));
                }
                if (motionEvent.getAction() == 1) {
                    if (this.b.getParent() != null) {
                        this.b.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    float floatValue = this.b.p.get(STManager.KEY_DOWN_X).floatValue();
                    float floatValue2 = this.b.p.get(STManager.KEY_DOWN_Y).floatValue();
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    if (Math.abs(floatValue2 - y2) >= this.b.l || Math.abs(floatValue - x2) >= this.b.l) {
                        this.b.e();
                    }
                    if (this.f10481a && floatValue == x2 && floatValue2 == y2) {
                        this.b.e();
                    }
                }
            }
            return false;
        }
    }

    public class c implements v0.b {

        /* renamed from: a, reason: collision with root package name */
        final b f10482a;

        public c(b bVar) {
            this.f10482a = bVar;
        }

        @Override // com.tianmu.biz.utils.v0.b
        public void a(com.tianmu.c.q.e.a aVar) {
            this.f10482a.a(2, aVar);
        }
    }

    public b(Context context, boolean z, String str) {
        super(context, false, z);
        this.u = z.a(147);
        this.v = z.a(147);
        this.w = z.a(27);
        this.x = z.a(27);
        this.A = new a(this, Looper.getMainLooper());
        this.g = str;
        setSwipeDirection(5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        return this.B;
    }

    @Override // com.tianmu.biz.widget.t.e.c, com.tianmu.biz.widget.t.a
    public void c() {
        super.c();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    @Override // com.tianmu.biz.widget.t.e.c
    public void d() {
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(u0.f10622a, (ViewGroup) this, true);
        this.f10473a = inflate;
        this.s = (ImageView) inflate.findViewById(u0.b);
        this.t = (ImageView) this.f10473a.findViewById(u0.c);
    }

    @Override // com.tianmu.biz.widget.t.e.c
    public void f() {
        if (this.y == null) {
            ImageView imageView = this.t;
            float f = this.u / 2;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "translationX", f, f, r5 - this.w);
            ImageView imageView2 = this.t;
            float f2 = this.x / 2;
            float f3 = this.v / 2;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, "translationY", f2, f3, f3);
            ofFloat.setRepeatCount(-1);
            ofFloat2.setRepeatCount(-1);
            ofFloat.setRepeatMode(2);
            ofFloat2.setRepeatMode(2);
            AnimatorSet animatorSet = new AnimatorSet();
            this.y = animatorSet;
            animatorSet.playTogether(ofFloat, ofFloat2);
            this.y.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
        this.y.start();
    }

    @Override // com.tianmu.biz.widget.t.e.c, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        v0 v0Var = this.z;
        if (v0Var != null) {
            if (z) {
                v0Var.b();
            } else {
                v0Var.e();
            }
        }
    }

    @Override // com.tianmu.biz.widget.t.e.c, android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        v0 v0Var = this.z;
        if (v0Var != null) {
            if (i == 8) {
                v0Var.e();
            } else {
                v0Var.b();
            }
        }
    }

    public void setInterceptScroll(boolean z) {
        this.B = z;
    }

    public void setSensitivity(double d) {
        v0 v0Var = new v0(getContext(), v0.a(d), new c(this));
        this.z = v0Var;
        v0Var.c();
    }

    public void setTips(String str) {
        if (str != null) {
            setInteractionTips(str);
        }
    }

    public void setTipsLogo(int i) {
        if (i > 0) {
            TextView textView = (TextView) this.f10473a.findViewById(u0.d);
            Drawable drawable = getResources().getDrawable(i);
            drawable.setBounds(0, 0, z.a(20), z.a(20));
            textView.setCompoundDrawables(drawable, null, null, null);
            textView.setCompoundDrawablePadding(z.a(10));
        }
    }

    @Override // com.tianmu.biz.widget.t.e.c, com.tianmu.biz.widget.t.a
    public void a() {
        super.a();
        ImageView imageView = this.t;
        if (imageView != null) {
            imageView.clearAnimation();
            this.t = null;
        }
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.y = null;
        }
        v0 v0Var = this.z;
        if (v0Var != null) {
            v0Var.a();
            this.z = null;
        }
    }

    public void b(int i, int i2) {
        this.w = i;
        this.x = i2;
        ImageView imageView = this.t;
        if (imageView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.width = this.w;
            layoutParams.height = this.x;
            this.t.setLayoutParams(layoutParams);
        }
    }

    public void a(int i, int i2) {
        this.u = i;
        this.v = i2;
        ImageView imageView = this.s;
        if (imageView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.width = this.u;
            layoutParams.height = this.v;
            this.s.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, com.tianmu.c.q.e.a aVar) {
        if (this.A != null) {
            Message obtain = Message.obtain();
            obtain.what = i;
            obtain.obj = aVar;
            this.A.sendMessageDelayed(obtain, 100L);
            v0 v0Var = this.z;
            if (v0Var != null) {
                v0Var.d();
            }
        }
    }

    @Override // com.tianmu.biz.widget.t.e.c
    public void a(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.setClickable(true);
        view.setOnTouchListener(new ViewOnTouchListenerC1061b(this, z));
    }
}
