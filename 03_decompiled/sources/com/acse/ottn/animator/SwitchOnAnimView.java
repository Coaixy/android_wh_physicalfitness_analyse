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
public class SwitchOnAnimView extends FrameLayout {
    public static final int g = 300;
    public static final int h = 500;

    /* renamed from: a, reason: collision with root package name */
    public Handler f1858a;
    public ImageView b;
    public ImageView c;
    public float d;
    public float e;
    public boolean f;

    public class a extends b0 {

        /* renamed from: com.acse.ottn.animator.SwitchOnAnimView$a$a, reason: collision with other inner class name */
        public class RunnableC0050a implements Runnable {

            /* renamed from: com.acse.ottn.animator.SwitchOnAnimView$a$a$a, reason: collision with other inner class name */
            public class RunnableC0051a implements Runnable {
                public RunnableC0051a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (SwitchOnAnimView.this.c != null) {
                        SwitchOnAnimView.this.c.setBackgroundResource(R.mipmap.finger_normal);
                    }
                    SwitchOnAnimView.this.d();
                }
            }

            public RunnableC0050a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (SwitchOnAnimView.this.b == null || SwitchOnAnimView.this.f1858a == null) {
                    return;
                }
                SwitchOnAnimView.this.b.setBackgroundResource(R.mipmap.switch_on_circle_point);
                SwitchOnAnimView.this.c();
                SwitchOnAnimView.this.f1858a.postDelayed(new RunnableC0051a(), 100L);
            }
        }

        public a() {
        }

        @Override // com.acse.ottn.b0, com.acse.ottn.j.a
        public void b(j jVar) {
            if (SwitchOnAnimView.this.c == null || SwitchOnAnimView.this.f1858a == null) {
                return;
            }
            SwitchOnAnimView.this.c.setBackgroundResource(R.mipmap.finger_click);
            SwitchOnAnimView.this.f1858a.postDelayed(new RunnableC0050a(), 200L);
        }
    }

    public class b extends b0 {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (SwitchOnAnimView.this.f) {
                    return;
                }
                SwitchOnAnimView.this.b();
            }
        }

        public b() {
        }

        @Override // com.acse.ottn.b0, com.acse.ottn.j.a
        public void b(j jVar) {
            SwitchOnAnimView.this.f1858a.postDelayed(new a(), 1000L);
        }
    }

    public SwitchOnAnimView(Context context) {
        this(context, null);
    }

    public void setFingerVisible(boolean z) {
        if (z) {
            this.c.setVisibility(0);
        } else {
            this.c.setVisibility(8);
        }
    }

    public SwitchOnAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1858a = new Handler();
        this.f = false;
        LayoutInflater.from(context).inflate(R.layout.finger_switch_on_guide_layout, (ViewGroup) this, true);
        a();
    }

    public final void a() {
        this.b = (ImageView) findViewById(R.id.switch_anim_circle_point);
        this.c = (ImageView) findViewById(R.id.finger_switch);
        this.d = y4.a(getContext(), 20.0f);
        this.e = y4.a(getContext(), 17.5f);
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
