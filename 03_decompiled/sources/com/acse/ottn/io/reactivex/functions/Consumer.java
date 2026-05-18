package com.acse.ottn.io.reactivex.functions;

import rx.functions.Action1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface Consumer<T> extends Action1<T> {
    void accept(T t) throws Exception;

    @Override // rx.functions.Action1
    default void call(T t) {
        try {
            accept(t);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
