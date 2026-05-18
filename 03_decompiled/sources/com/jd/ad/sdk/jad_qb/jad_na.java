package com.jd.ad.sdk.jad_qb;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface jad_na<Model, Data> {

    public static class jad_an<Data> {
        public final com.jd.ad.sdk.jad_ju.jad_hu jad_an;
        public final List<com.jd.ad.sdk.jad_ju.jad_hu> jad_bo;
        public final com.jd.ad.sdk.jad_kv.jad_dq<Data> jad_cp;

        public jad_an(@NonNull com.jd.ad.sdk.jad_ju.jad_hu jad_huVar, @NonNull List<com.jd.ad.sdk.jad_ju.jad_hu> list, @NonNull com.jd.ad.sdk.jad_kv.jad_dq<Data> jad_dqVar) {
            this.jad_an = (com.jd.ad.sdk.jad_ju.jad_hu) com.jd.ad.sdk.jad_ir.jad_kx.jad_an(jad_huVar);
            this.jad_bo = (List) com.jd.ad.sdk.jad_ir.jad_kx.jad_an(list);
            this.jad_cp = (com.jd.ad.sdk.jad_kv.jad_dq) com.jd.ad.sdk.jad_ir.jad_kx.jad_an(jad_dqVar);
        }
    }

    @Nullable
    jad_an<Data> jad_an(@NonNull Model model, int i, int i2, @NonNull com.jd.ad.sdk.jad_ju.jad_jw jad_jwVar);

    boolean jad_an(@NonNull Model model);
}
