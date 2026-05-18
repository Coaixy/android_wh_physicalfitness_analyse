package com.jd.ad.sdk.jad_qz;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;
import com.alipay.sdk.util.f;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.jd.ad.sdk.jad_lu.jad_zm;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_iv<T> {

    @Nullable
    public T jad_an;

    @Nullable
    public T jad_bo;

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        F f = pair.first;
        Object obj2 = this.jad_an;
        if (f != obj2 && (f == 0 || !f.equals(obj2))) {
            return false;
        }
        S s = pair.second;
        Object obj3 = this.jad_bo;
        return s == obj3 || (s != 0 && s.equals(obj3));
    }

    public int hashCode() {
        T t = this.jad_an;
        int hashCode = t == null ? 0 : t.hashCode();
        T t2 = this.jad_bo;
        return hashCode ^ (t2 != null ? t2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder jad_an = jad_zm.jad_an("Pair{");
        jad_an.append(this.jad_an);
        jad_an.append(PPSLabelView.Code);
        jad_an.append(this.jad_bo);
        jad_an.append(f.d);
        return jad_an.toString();
    }
}
