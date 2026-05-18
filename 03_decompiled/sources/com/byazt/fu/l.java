package com.byazt.fu;

import java.util.Arrays;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 2349, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l extends ax<com.byazt.kx.k, com.byazt.kx.k> {
    public l(List<com.byazt.zja.st<com.byazt.kx.k>> list) {
        super(st(list));
    }

    private static List<com.byazt.zja.st<com.byazt.kx.k>> st(List<com.byazt.zja.st<com.byazt.kx.k>> list) {
        for (int i = 0; i < list.size(); i++) {
            list.set(i, st(list.get(i)));
        }
        return list;
    }

    @Override // com.byazt.fu.ax, com.byazt.fu.t
    public /* bridge */ /* synthetic */ boolean ix() {
        return super.ix();
    }

    @Override // com.byazt.fu.ax, com.byazt.fu.t
    public /* bridge */ /* synthetic */ List l() {
        return super.l();
    }

    @Override // com.byazt.fu.ax
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    private static com.byazt.zja.st<com.byazt.kx.k> st(com.byazt.zja.st<com.byazt.kx.k> stVar) {
        com.byazt.kx.k kVar = stVar.st;
        com.byazt.kx.k kVar2 = stVar.ix;
        if (kVar == null || kVar2 == null || kVar.st().length == kVar2.st().length) {
            return stVar;
        }
        float[] st = st(kVar.st(), kVar2.st());
        return stVar.st(kVar.st(st), kVar2.st(st));
    }

    public static float[] st(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f = Float.NaN;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            float f2 = fArr3[i2];
            if (f2 != f) {
                fArr3[i] = f2;
                i++;
                f = fArr3[i2];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i);
    }

    @Override // com.byazt.fu.t
    public com.byazt.pva.st<com.byazt.kx.k, com.byazt.kx.k> st() {
        return new com.byazt.pva.eb(this.st);
    }
}
