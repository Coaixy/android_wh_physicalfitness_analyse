package com.miui.zeus.mimo.sdk;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.l5;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b8 extends RelativeLayout implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public ViewGroup f6642a;
    public ViewGroup b;
    public TextView c;
    public ObjectAnimator d;
    public l5 e;
    public MimoAdInfo f;
    public z7 g;
    public g6 h;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b8 b8Var = b8.this;
            z7 z7Var = b8Var.g;
            if (z7Var != null) {
                z7Var.onClick(view, b8Var.getClickAreaType());
            }
        }
    }

    public class b implements l5.b {
        public b() {
        }
    }

    public b8(Context context, AttributeSet attributeSet) {
        this(context, null, 0);
    }

    public void a() {
        this.h = null;
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.clearAnimation();
        }
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.d = null;
        }
        l5 l5Var = this.e;
        if (l5Var != null) {
            l5Var.b();
            this.e = null;
        }
    }

    public final void b() {
        View.inflate(getContext(), a0.Q3, this);
        this.c = (TextView) findViewById(a0.x1);
        this.b = (ViewGroup) findViewById(a0.O2);
        ViewGroup viewGroup = (ViewGroup) findViewById(a0.G4);
        this.f6642a = viewGroup;
        viewGroup.setOnClickListener(new a());
    }

    public void c() {
        long j;
        int i;
        int i2;
        int i3;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.b, ijiami_1011.s.s.s.d(new byte[]{19, 93, SignedBytes.MAX_POWER_OF_TWO, 5, 66, 10, 14, 11, 107}, "a24d6c"), 30.0f, -30.0f);
        this.d = ofFloat;
        ofFloat.setDuration(500L);
        this.d.setRepeatMode(2);
        this.d.setRepeatCount(-1);
        this.d.start();
        l5 l5Var = this.e;
        if (l5Var != null) {
            l5Var.b();
            this.e = null;
        }
        MimoAdInfo mimoAdInfo = this.f;
        if (mimoAdInfo != null) {
            i = mimoAdInfo.Y0;
            i2 = mimoAdInfo.X0;
            j = mimoAdInfo.Z0 * 1000;
            i3 = mimoAdInfo.n1;
        } else {
            j = 0;
            i = 0;
            i2 = 0;
            i3 = 3;
        }
        l5 l5Var2 = new l5();
        this.e = l5Var2;
        b bVar = new b();
        SensorManager sensorManager = (SensorManager) p8.f6839a.getSystemService(ijiami_1011.s.s.s.d(new byte[]{75, 0, 93, 71, 91, Ascii.SYN}, "8e344d"));
        l5Var2.f = sensorManager;
        if (sensorManager != null) {
            l5Var2.g = sensorManager.getDefaultSensor(1);
            Sensor defaultSensor = l5Var2.f.getDefaultSensor(11);
            l5Var2.m = defaultSensor;
            l5Var2.f.registerListener(l5Var2, defaultSensor, 0);
            l5Var2.f.registerListener(l5Var2, l5Var2.g, 3);
        }
        l5Var2.e = bVar;
        l5Var2.h = i;
        l5Var2.t = i2;
        l5Var2.i = j;
        l5Var2.L = i3;
        setVisibility(0);
    }

    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_NATIVE_SHAKE;
    }

    public g6 getExtShakeInfo() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
    }

    public b8(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b();
    }

    public void a(MimoAdInfo mimoAdInfo, z7 z7Var) {
        this.g = z7Var;
        this.f = mimoAdInfo;
        this.c.setText((!mimoAdInfo.o() || r6.a(getContext(), mimoAdInfo)) ? ijiami_1011.s.s.s.d(new byte[]{-122, -98, -68, -47, -66, -118, -121, -20, -95, -43, -117, -26}, "a57439") : ijiami_1011.s.s.s.d(new byte[]{-124, -109, ByteSourceJsonBootstrapper.UTF8_BOM_2, -45, -76, -117, -123, -35, -71, -40, -118, -37}, "c80698"));
    }
}
