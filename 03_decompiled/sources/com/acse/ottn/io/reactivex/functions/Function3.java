package com.acse.ottn.io.reactivex.functions;

import com.acse.ottn.io.reactivex.annotations.NonNull;
import rx.functions.Func3;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface Function3<T1, T2, T3, R> extends Func3<T1, T2, T3, R> {
    @NonNull
    R apply(@NonNull T1 t1, @NonNull T2 t2, @NonNull T3 t3) throws Exception;

    @Override // rx.functions.Func3
    default R call(T1 t1, T2 t2, T3 t3) {
        try {
            return apply(t1, t2, t3);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
