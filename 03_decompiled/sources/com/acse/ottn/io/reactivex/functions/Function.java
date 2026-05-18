package com.acse.ottn.io.reactivex.functions;

import rx.functions.Func1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface Function<T, R> extends Func1<T, R> {
    R apply(T t);

    @Override // rx.functions.Func1
    default R call(T t) {
        return apply(t);
    }
}
