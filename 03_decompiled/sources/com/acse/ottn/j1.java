package com.acse.ottn;

import android.view.animation.Interpolator;
import com.acse.ottn.b2;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class j1 extends c2 {
    public float g;
    public float h;
    public float i;
    public boolean j;

    public j1(b2.a... aVarArr) {
        super(aVarArr);
        this.j = true;
    }

    @Override // com.acse.ottn.c2
    /* renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public j1 clone() {
        ArrayList<b2> arrayList = this.e;
        int size = arrayList.size();
        b2.a[] aVarArr = new b2.a[size];
        for (int i = 0; i < size; i++) {
            aVarArr[i] = (b2.a) arrayList.get(i).clone();
        }
        return new j1(aVarArr);
    }

    @Override // com.acse.ottn.c2
    public Object a(float f) {
        return Float.valueOf(b(f));
    }

    public float b(float f) {
        int i = this.f1892a;
        if (i == 2) {
            if (this.j) {
                this.j = false;
                this.g = ((b2.a) this.e.get(0)).h();
                float h = ((b2.a) this.e.get(1)).h();
                this.h = h;
                this.i = h - this.g;
            }
            Interpolator interpolator = this.d;
            if (interpolator != null) {
                f = interpolator.getInterpolation(f);
            }
            q4 q4Var = this.f;
            if (q4Var == null) {
                return this.g + (f * this.i);
            }
            return ((Number) q4Var.evaluate(f, Float.valueOf(this.g), Float.valueOf(this.h))).floatValue();
        }
        if (f <= 0.0f) {
            b2.a aVar = (b2.a) this.e.get(0);
            b2.a aVar2 = (b2.a) this.e.get(1);
            float h2 = aVar.h();
            float h3 = aVar2.h();
            float b = aVar.b();
            float b2 = aVar2.b();
            Interpolator c = aVar2.c();
            if (c != null) {
                f = c.getInterpolation(f);
            }
            float f2 = (f - b) / (b2 - b);
            q4 q4Var2 = this.f;
            return q4Var2 == null ? h2 + (f2 * (h3 - h2)) : ((Number) q4Var2.evaluate(f2, Float.valueOf(h2), Float.valueOf(h3))).floatValue();
        }
        if (f >= 1.0f) {
            b2.a aVar3 = (b2.a) this.e.get(i - 2);
            b2.a aVar4 = (b2.a) this.e.get(this.f1892a - 1);
            float h4 = aVar3.h();
            float h5 = aVar4.h();
            float b3 = aVar3.b();
            float b4 = aVar4.b();
            Interpolator c2 = aVar4.c();
            if (c2 != null) {
                f = c2.getInterpolation(f);
            }
            float f3 = (f - b3) / (b4 - b3);
            q4 q4Var3 = this.f;
            return q4Var3 == null ? h4 + (f3 * (h5 - h4)) : ((Number) q4Var3.evaluate(f3, Float.valueOf(h4), Float.valueOf(h5))).floatValue();
        }
        b2.a aVar5 = (b2.a) this.e.get(0);
        int i2 = 1;
        while (true) {
            int i3 = this.f1892a;
            if (i2 < i3) {
                b2.a aVar6 = (b2.a) this.e.get(i2);
                if (f < aVar6.b()) {
                    Interpolator c3 = aVar6.c();
                    if (c3 != null) {
                        f = c3.getInterpolation(f);
                    }
                    float b5 = (f - aVar5.b()) / (aVar6.b() - aVar5.b());
                    float h6 = aVar5.h();
                    float h7 = aVar6.h();
                    q4 q4Var4 = this.f;
                    return q4Var4 == null ? h6 + (b5 * (h7 - h6)) : ((Number) q4Var4.evaluate(b5, Float.valueOf(h6), Float.valueOf(h7))).floatValue();
                }
                i2++;
                aVar5 = aVar6;
            } else {
                return ((Number) this.e.get(i3 - 1).e()).floatValue();
            }
        }
    }
}
