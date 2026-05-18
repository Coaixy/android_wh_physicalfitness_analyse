package com.jd.ad.sdk.jad_kv;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface jad_dq<T> {

    public interface jad_an<T> {
        void jad_an(@NonNull Exception exc);

        void jad_an(@Nullable T t);
    }

    @NonNull
    Class<T> jad_an();

    void jad_an(@NonNull com.jd.ad.sdk.jad_gr.jad_jt jad_jtVar, @NonNull jad_an<? super T> jad_anVar);

    void jad_bo();

    void jad_cp();

    @NonNull
    com.jd.ad.sdk.jad_ju.jad_an jad_dq();
}
