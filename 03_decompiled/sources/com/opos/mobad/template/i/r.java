package com.opos.mobad.template.i;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Paint;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.heytap.msp.mobad.api.R;
import com.opos.mobad.template.cmn.ae;
import com.umeng.analytics.pro.bm;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class r implements SensorEventListener, d {

    /* renamed from: a, reason: collision with root package name */
    private Context f9533a;
    private RelativeLayout b;
    private ImageView c;
    private TextView d;
    private com.opos.mobad.template.c e;
    private Animator f;
    private Animator g;
    private Animator h;
    private com.opos.mobad.template.cmn.l i;
    private SensorManager j;
    private int k;
    private float o;
    private float p;
    private float q;
    private boolean l = false;
    private int m = 1000;
    private int n = 13000;
    private long r = 0;
    private boolean s = false;

    public r(Context context, int i) {
        this.f9533a = context;
        this.k = i;
        g();
        this.g = ae.d(this.c);
    }

    private int a(int i) {
        switch (i) {
            case 0:
            case 1:
            case 5:
            case 6:
            case 9:
            case 10:
                return 2;
            case 2:
            case 7:
            case 8:
            default:
                return 0;
            case 3:
            case 4:
            case 11:
            case 12:
                return 18;
        }
    }

    private void g() {
        RelativeLayout relativeLayout = new RelativeLayout(this.f9533a);
        this.b = relativeLayout;
        relativeLayout.setPadding(0, 0, 0, com.opos.cmn.an.h.f.a.a(this.f9533a, a(this.k)));
        RelativeLayout relativeLayout2 = new RelativeLayout(this.f9533a);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.f9533a, 110.0f), com.opos.cmn.an.h.f.a.a(this.f9533a, 110.0f));
        layoutParams.addRule(14);
        this.b.addView(relativeLayout2, layoutParams);
        relativeLayout2.setId(View.generateViewId());
        ImageView imageView = new ImageView(this.f9533a);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.f9533a, 84.0f), com.opos.cmn.an.h.f.a.a(this.f9533a, 84.0f));
        layoutParams2.addRule(13);
        imageView.setBackgroundResource(R.drawable.opos_mobad_bg_cricle_black);
        relativeLayout2.addView(imageView, layoutParams2);
        this.i = new com.opos.mobad.template.cmn.l(this.f9533a);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.f9533a, 110.0f), com.opos.cmn.an.h.f.a.a(this.f9533a, 110.0f));
        layoutParams3.addRule(13);
        this.i.setScaleType(ImageView.ScaleType.FIT_XY);
        this.i.setImageResource(R.drawable.opos_mobad_bg_circle_light);
        this.i.a(com.opos.cmn.an.h.f.a.a(this.f9533a, 28.0f));
        this.i.b(com.opos.cmn.an.h.f.a.a(this.f9533a, 110.0f));
        relativeLayout2.addView(this.i, layoutParams3);
        ImageView imageView2 = new ImageView(this.f9533a);
        this.c = imageView2;
        imageView2.setImageResource(R.drawable.opos_mobad_icon_hand);
        this.c.setScaleType(ImageView.ScaleType.CENTER);
        relativeLayout2.addView(this.c, layoutParams2);
        TextView textView = new TextView(this.f9533a);
        textView.setTextSize(1, 18.0f);
        textView.setText("摇动手机");
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, com.opos.cmn.an.h.f.a.a(this.f9533a, 26.0f));
        layoutParams4.addRule(14);
        layoutParams4.addRule(3, relativeLayout2.getId());
        textView.setId(View.generateViewId());
        textView.setTextColor(-1);
        a(textView);
        this.b.addView(textView, layoutParams4);
        TextView textView2 = new TextView(this.f9533a);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        this.d.setTextColor(-1);
        a(this.d);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, com.opos.cmn.an.h.f.a.a(this.f9533a, 20.0f));
        layoutParams5.addRule(14);
        layoutParams5.addRule(3, textView.getId());
        this.b.addView(this.d, layoutParams5);
        this.b.setVisibility(4);
    }

    private void h() {
        SensorManager sensorManager = this.j;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
            this.j = null;
        }
        this.q = 0.0f;
        this.p = 0.0f;
        this.o = 0.0f;
        this.r = 0L;
    }

    private void i() {
        if (this.j != null) {
            return;
        }
        SensorManager sensorManager = (SensorManager) this.f9533a.getSystemService(bm.ac);
        this.j = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(1);
        if (defaultSensor == null) {
            return;
        }
        this.j.registerListener(this, defaultSensor, 1);
    }

    @Override // com.opos.mobad.template.i.d
    public void b() {
        if (this.h == null) {
            this.h = ae.b(this.i);
        }
        this.h.start();
    }

    @Override // com.opos.mobad.template.i.d
    public void c() {
        if (this.l) {
            return;
        }
        this.l = true;
        Animator b = ae.b((View) this.b);
        this.f = b;
        b.addListener(new Animator.AnimatorListener() { // from class: com.opos.mobad.template.i.r.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                r.this.g.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        this.f.start();
        i();
    }

    @Override // com.opos.mobad.template.i.d
    public void d() {
        h();
    }

    @Override // com.opos.mobad.template.i.d
    public void e() {
        i();
    }

    @Override // com.opos.mobad.template.i.d
    public void f() {
        Animator animator = this.h;
        if (animator != null) {
            animator.end();
        }
        Animator animator2 = this.f;
        if (animator2 != null) {
            animator2.end();
        }
        Animator animator3 = this.g;
        if (animator3 != null) {
            animator3.end();
        }
        h();
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        a(sensorEvent);
    }

    private void b(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        this.o = fArr[0];
        this.p = fArr[1];
        this.q = fArr[2];
        this.r = SystemClock.elapsedRealtime();
    }

    @Override // com.opos.mobad.template.i.d
    public View a() {
        return this.b;
    }

    private void a(SensorEvent sensorEvent) {
        float[] fArr;
        if (this.s || sensorEvent == null || (fArr = sensorEvent.values) == null || fArr.length < 3) {
            return;
        }
        if (this.r <= 0) {
            b(sensorEvent);
            return;
        }
        double sqrt = Math.sqrt(Math.pow(fArr[0] - this.o, 2.0d) + Math.pow(sensorEvent.values[1] - this.p, 2.0d) + Math.pow(sensorEvent.values[2] - this.q, 2.0d));
        float f = this.o;
        float f2 = this.p;
        float f3 = this.q;
        if (sqrt * 1000.0d < this.n) {
            if (SystemClock.elapsedRealtime() - this.r >= this.m) {
                b(sensorEvent);
                return;
            }
            return;
        }
        this.s = true;
        com.opos.mobad.template.c cVar = this.e;
        if (cVar != null) {
            float[] fArr2 = sensorEvent.values;
            cVar.b(new int[]{(int) ((fArr2[0] - f) * 100.0f), (int) ((fArr2[1] - f2) * 100.0f), (int) ((fArr2[2] - f3) * 100.0f)});
            com.opos.cmn.an.f.a.b("SplashShakeView2", "xacc2:" + sensorEvent.values[0] + ",yacc2:" + sensorEvent.values[1] + ",zacc2:" + sensorEvent.values[2] + ",xacc1:" + f + ",yacc1:" + f2 + ",zacc1:" + f3);
        }
        h();
    }

    private void a(TextView textView) {
        if (textView != null) {
            TextPaint paint = textView.getPaint();
            paint.setStrokeWidth(0.8f);
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
        }
    }

    @Override // com.opos.mobad.template.i.d
    public void a(com.opos.mobad.template.cmn.baseview.f fVar) {
    }

    @Override // com.opos.mobad.template.i.d
    public void a(c cVar) {
        this.e = cVar;
    }

    @Override // com.opos.mobad.template.i.d
    public void a(String str, int i, int i2, Map<String, String> map) {
        this.d.setText(str);
        if (i > 0) {
            this.m = i;
        }
        if (i2 > 0) {
            this.n = i2;
        }
    }
}
