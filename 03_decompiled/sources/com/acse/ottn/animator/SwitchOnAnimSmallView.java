package com.acse.ottn.animator;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.acse.ottn.R;
import com.acse.ottn.b0;
import com.acse.ottn.j;
import com.acse.ottn.t4;
import com.acse.ottn.y4;
import com.acse.ottn.z2;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class SwitchOnAnimSmallView extends FrameLayout {
    public static final int g = 300;
    public static final int h = 500;

    /* renamed from: a, reason: collision with root package name */
    public Handler f1852a;
    public ImageView b;
    public ImageView c;
    public float d;
    public float e;
    public boolean f;

    public class a extends b0 {

        /* renamed from: com.acse.ottn.animator.SwitchOnAnimSmallView$a$a, reason: collision with other inner class name */
        public class RunnableC0048a implements Runnable {

            /* renamed from: com.acse.ottn.animator.SwitchOnAnimSmallView$a$a$a, reason: collision with other inner class name */
            public class RunnableC0049a implements Runnable {
                public RunnableC0049a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (SwitchOnAnimSmallView.this.c != null) {
                        SwitchOnAnimSmallView.this.c.setBackgroundResource(R.mipmap.finger_normal);
                    }
                    SwitchOnAnimSmallView.this.d();
                }
            }

            public RunnableC0048a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (SwitchOnAnimSmallView.this.b == null || SwitchOnAnimSmallView.this.f1852a == null) {
                    return;
                }
                SwitchOnAnimSmallView.this.b.setBackgroundResource(R.mipmap.switch_on_circle_point);
                SwitchOnAnimSmallView.this.c();
                SwitchOnAnimSmallView.this.f1852a.postDelayed(new RunnableC0049a(), 100L);
            }
        }

        public a() {
        }

        @Override // com.acse.ottn.b0, com.acse.ottn.j.a
        public void b(j jVar) {
            if (SwitchOnAnimSmallView.this.c == null || SwitchOnAnimSmallView.this.f1852a == null) {
                return;
            }
            SwitchOnAnimSmallView.this.c.setBackgroundResource(R.mipmap.finger_click);
            SwitchOnAnimSmallView.this.f1852a.postDelayed(new RunnableC0048a(), 200L);
        }
    }

    public class b extends b0 {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (SwitchOnAnimSmallView.this.f) {
                    return;
                }
                SwitchOnAnimSmallView.this.b();
            }
        }

        public b() {
        }

        @Override // com.acse.ottn.b0, com.acse.ottn.j.a
        public void b(j jVar) {
            SwitchOnAnimSmallView.this.f1852a.postDelayed(new a(), 1000L);
        }
    }

    public SwitchOnAnimSmallView(Context context) {
        this(context, null);
    }

    public void setFingerVisible(boolean z) {
        if (z) {
            this.c.setVisibility(0);
        } else {
            this.c.setVisibility(8);
        }
    }

    public SwitchOnAnimSmallView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1852a = new Handler();
        this.f = false;
        LayoutInflater.from(context).inflate(R.layout.finger_switch_on_guide_small_layout, (ViewGroup) this, true);
        a();
    }

    public final void a() {
        this.b = (ImageView) findViewById(R.id.switch_anim_circle_point);
        this.c = (ImageView) findViewById(R.id.finger_switch);
        this.d = y4.a(getContext(), 8.0f);
        this.e = y4.a(getContext(), 5.0f);
    }

    public void b() {
        this.f = false;
        t4.i(this.b, 0.0f);
        this.b.setBackgroundResource(R.mipmap.switch_off_circle_point);
        this.c.setBackgroundResource(R.mipmap.finger_normal);
        e();
    }

    public final void c() {
        ImageView imageView = this.b;
        if (imageView == null) {
            return;
        }
        z2 a2 = z2.a(imageView, "translationX", 0.0f, this.e);
        a2.a(500L);
        a2.k();
    }

    public final void d() {
        ImageView imageView = this.c;
        if (imageView == null) {
            return;
        }
        z2 a2 = z2.a(imageView, "translationY", -this.d, 0.0f);
        a2.a(300L);
        a2.a((j.a) new b());
        a2.k();
    }

    public final void e() {
        z2 a2 = z2.a(this.c, "translationY", 0.0f, -this.d);
        a2.a(300L);
        a2.a((j.a) new a());
        a2.k();
    }

    public void f() {
        this.f = true;
    }
}
