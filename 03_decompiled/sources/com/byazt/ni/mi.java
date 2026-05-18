package com.byazt.ni;

import android.util.Pair;
import com.alipay.sdk.util.f;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.huawei.openalliance.ad.views.PPSLabelView;

@com.byazt.od.st(st = {0, 1, 1383, 75})
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi<T> {
    public T ix;
    public T st;

    private static boolean ix(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return ix(pair.first, this.st) && ix(pair.second, this.ix);
    }

    public int hashCode() {
        T t = this.st;
        int hashCode = t == null ? 0 : t.hashCode();
        T t2 = this.ix;
        return hashCode ^ (t2 != null ? t2.hashCode() : 0);
    }

    public void st(T t, T t2) {
        this.st = t;
        this.ix = t2;
    }

    public String toString() {
        return "Pair{" + this.st + PPSLabelView.Code + this.ix + f.d;
    }
}
