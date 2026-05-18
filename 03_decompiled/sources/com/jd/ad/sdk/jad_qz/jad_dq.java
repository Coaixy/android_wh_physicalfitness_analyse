package com.jd.ad.sdk.jad_qz;

import androidx.annotation.RestrictTo;
import com.jd.ad.sdk.jad_sb.jad_pc;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_dq {
    public final List<jad_pc> jad_an;
    public final char jad_bo;
    public final double jad_cp;
    public final String jad_dq;
    public final String jad_er;

    public jad_dq(List<jad_pc> list, char c, double d, double d2, String str, String str2) {
        this.jad_an = list;
        this.jad_bo = c;
        this.jad_cp = d2;
        this.jad_dq = str;
        this.jad_er = str2;
    }

    public static int jad_an(char c, String str, String str2) {
        return str2.hashCode() + ((str.hashCode() + (c * 31)) * 31);
    }

    public int hashCode() {
        return jad_an(this.jad_bo, this.jad_er, this.jad_dq);
    }
}
