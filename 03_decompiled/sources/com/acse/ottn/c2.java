package com.acse.ottn;

import android.view.animation.Interpolator;
import com.acse.ottn.b2;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class c2 {

    /* renamed from: a, reason: collision with root package name */
    public int f1892a;
    public b2 b;
    public b2 c;
    public Interpolator d;
    public ArrayList<b2> e;
    public q4 f;

    public c2(b2... b2VarArr) {
        this.f1892a = b2VarArr.length;
        ArrayList<b2> arrayList = new ArrayList<>();
        this.e = arrayList;
        arrayList.addAll(Arrays.asList(b2VarArr));
        this.b = this.e.get(0);
        b2 b2Var = this.e.get(this.f1892a - 1);
        this.c = b2Var;
        this.d = b2Var.c();
    }

    public static c2 a(int... iArr) {
        int length = iArr.length;
        b2.b[] bVarArr = new b2.b[Math.max(length, 2)];
        if (length == 1) {
            bVarArr[0] = (b2.b) b2.b(0.0f);
            bVarArr[1] = (b2.b) b2.a(1.0f, iArr[0]);
        } else {
            bVarArr[0] = (b2.b) b2.a(0.0f, iArr[0]);
            for (int i = 1; i < length; i++) {
                bVarArr[i] = (b2.b) b2.a(i / (length - 1), iArr[i]);
            }
        }
        return new y1(bVarArr);
    }

    public String toString() {
        String str = PPSLabelView.Code;
        for (int i = 0; i < this.f1892a; i++) {
            str = str + this.e.get(i).e() + "  ";
        }
        return str;
    }

    public static c2 a(float... fArr) {
        int length = fArr.length;
        b2.a[] aVarArr = new b2.a[Math.max(length, 2)];
        if (length == 1) {
            aVarArr[0] = (b2.a) b2.a(0.0f);
            aVarArr[1] = (b2.a) b2.a(1.0f, fArr[0]);
        } else {
            aVarArr[0] = (b2.a) b2.a(0.0f, fArr[0]);
            for (int i = 1; i < length; i++) {
                aVarArr[i] = (b2.a) b2.a(i / (length - 1), fArr[i]);
            }
        }
        return new j1(aVarArr);
    }

    public static c2 a(b2... b2VarArr) {
        int length = b2VarArr.length;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        for (b2 b2Var : b2VarArr) {
            if (b2Var instanceof b2.a) {
                z = true;
            } else if (b2Var instanceof b2.b) {
                z2 = true;
            } else {
                z3 = true;
            }
        }
        if (z && !z2 && !z3) {
            b2.a[] aVarArr = new b2.a[length];
            while (i < length) {
                aVarArr[i] = (b2.a) b2VarArr[i];
                i++;
            }
            return new j1(aVarArr);
        }
        if (z2 && !z && !z3) {
            b2.b[] bVarArr = new b2.b[length];
            while (i < length) {
                bVarArr[i] = (b2.b) b2VarArr[i];
                i++;
            }
            return new y1(bVarArr);
        }
        return new c2(b2VarArr);
    }

    public static c2 a(Object... objArr) {
        int length = objArr.length;
        b2.c[] cVarArr = new b2.c[Math.max(length, 2)];
        if (length == 1) {
            cVarArr[0] = (b2.c) b2.c(0.0f);
            cVarArr[1] = (b2.c) b2.a(1.0f, objArr[0]);
        } else {
            cVarArr[0] = (b2.c) b2.a(0.0f, objArr[0]);
            for (int i = 1; i < length; i++) {
                cVarArr[i] = (b2.c) b2.a(i / (length - 1), objArr[i]);
            }
        }
        return new c2(cVarArr);
    }

    public void a(q4 q4Var) {
        this.f = q4Var;
    }

    @Override // 
    /* renamed from: a */
    public c2 clone() {
        ArrayList<b2> arrayList = this.e;
        int size = arrayList.size();
        b2[] b2VarArr = new b2[size];
        for (int i = 0; i < size; i++) {
            b2VarArr[i] = arrayList.get(i).clone();
        }
        return new c2(b2VarArr);
    }

    public Object a(float f) {
        int i = this.f1892a;
        if (i == 2) {
            Interpolator interpolator = this.d;
            if (interpolator != null) {
                f = interpolator.getInterpolation(f);
            }
            return this.f.evaluate(f, this.b.e(), this.c.e());
        }
        int i2 = 1;
        if (f <= 0.0f) {
            b2 b2Var = this.e.get(1);
            Interpolator c = b2Var.c();
            if (c != null) {
                f = c.getInterpolation(f);
            }
            float b = this.b.b();
            return this.f.evaluate((f - b) / (b2Var.b() - b), this.b.e(), b2Var.e());
        }
        if (f >= 1.0f) {
            b2 b2Var2 = this.e.get(i - 2);
            Interpolator c2 = this.c.c();
            if (c2 != null) {
                f = c2.getInterpolation(f);
            }
            float b2 = b2Var2.b();
            return this.f.evaluate((f - b2) / (this.c.b() - b2), b2Var2.e(), this.c.e());
        }
        b2 b2Var3 = this.b;
        while (i2 < this.f1892a) {
            b2 b2Var4 = this.e.get(i2);
            if (f < b2Var4.b()) {
                Interpolator c3 = b2Var4.c();
                if (c3 != null) {
                    f = c3.getInterpolation(f);
                }
                float b3 = b2Var3.b();
                return this.f.evaluate((f - b3) / (b2Var4.b() - b3), b2Var3.e(), b2Var4.e());
            }
            i2++;
            b2Var3 = b2Var4;
        }
        return this.c.e();
    }
}
