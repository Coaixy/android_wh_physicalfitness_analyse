package com.opos.mobad.template.a;

import android.animation.FloatEvaluator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e implements TypeEvaluator<Float> {

    /* renamed from: a, reason: collision with root package name */
    private TimeInterpolator f8739a;
    private FloatEvaluator b = new FloatEvaluator();
    private float c;
    private float d;

    public e(TimeInterpolator timeInterpolator, float f, float f2) {
        this.f8739a = timeInterpolator;
        this.c = f;
        this.d = f2;
    }

    @Override // android.animation.TypeEvaluator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float evaluate(float f, Float f2, Float f3) {
        return this.b.evaluate(this.f8739a.getInterpolation(f), (Number) Float.valueOf(this.c), (Number) Float.valueOf(this.d));
    }
}
