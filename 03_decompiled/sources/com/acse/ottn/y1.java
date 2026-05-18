package com.acse.ottn;

import android.view.animation.Interpolator;
import com.acse.ottn.b2;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class y1 extends c2 {
    public int g;
    public int h;
    public int i;
    public boolean j;

    public y1(b2.b... bVarArr) {
        super(bVarArr);
        this.j = true;
    }

    @Override // com.acse.ottn.c2
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public y1 clone() {
        ArrayList<b2> arrayList = this.e;
        int size = arrayList.size();
        b2.b[] bVarArr = new b2.b[size];
        for (int i = 0; i < size; i++) {
            bVarArr[i] = (b2.b) arrayList.get(i).clone();
        }
        return new y1(bVarArr);
    }

    @Override // com.acse.ottn.c2
    public Object a(float f) {
        return Integer.valueOf(b(f));
    }

    public int b(float f) {
        int i = this.f1892a;
        if (i == 2) {
            if (this.j) {
                this.j = false;
                this.g = ((b2.b) this.e.get(0)).h();
                int h = ((b2.b) this.e.get(1)).h();
                this.h = h;
                this.i = h - this.g;
            }
            Interpolator interpolator = this.d;
            if (interpolator != null) {
                f = interpolator.getInterpolation(f);
            }
            q4 q4Var = this.f;
            if (q4Var == null) {
                return this.g + ((int) (f * this.i));
            }
            return ((Number) q4Var.evaluate(f, Integer.valueOf(this.g), Integer.valueOf(this.h))).intValue();
        }
        if (f <= 0.0f) {
            b2.b bVar = (b2.b) this.e.get(0);
            b2.b bVar2 = (b2.b) this.e.get(1);
            int h2 = bVar.h();
            int h3 = bVar2.h();
            float b = bVar.b();
            float b2 = bVar2.b();
            Interpolator c = bVar2.c();
            if (c != null) {
                f = c.getInterpolation(f);
            }
            float f2 = (f - b) / (b2 - b);
            q4 q4Var2 = this.f;
            return q4Var2 == null ? h2 + ((int) (f2 * (h3 - h2))) : ((Number) q4Var2.evaluate(f2, Integer.valueOf(h2), Integer.valueOf(h3))).intValue();
        }
        if (f >= 1.0f) {
            b2.b bVar3 = (b2.b) this.e.get(i - 2);
            b2.b bVar4 = (b2.b) this.e.get(this.f1892a - 1);
            int h4 = bVar3.h();
            int h5 = bVar4.h();
            float b3 = bVar3.b();
            float b4 = bVar4.b();
            Interpolator c2 = bVar4.c();
            if (c2 != null) {
                f = c2.getInterpolation(f);
            }
            float f3 = (f - b3) / (b4 - b3);
            q4 q4Var3 = this.f;
            return q4Var3 == null ? h4 + ((int) (f3 * (h5 - h4))) : ((Number) q4Var3.evaluate(f3, Integer.valueOf(h4), Integer.valueOf(h5))).intValue();
        }
        b2.b bVar5 = (b2.b) this.e.get(0);
        int i2 = 1;
        while (true) {
            int i3 = this.f1892a;
            if (i2 < i3) {
                b2.b bVar6 = (b2.b) this.e.get(i2);
                if (f < bVar6.b()) {
                    Interpolator c3 = bVar6.c();
                    if (c3 != null) {
                        f = c3.getInterpolation(f);
                    }
                    float b5 = (f - bVar5.b()) / (bVar6.b() - bVar5.b());
                    int h6 = bVar5.h();
                    int h7 = bVar6.h();
                    q4 q4Var4 = this.f;
                    return q4Var4 == null ? h6 + ((int) (b5 * (h7 - h6))) : ((Number) q4Var4.evaluate(b5, Integer.valueOf(h6), Integer.valueOf(h7))).intValue();
                }
                i2++;
                bVar5 = bVar6;
            } else {
                return ((Number) this.e.get(i3 - 1).e()).intValue();
            }
        }
    }
}
