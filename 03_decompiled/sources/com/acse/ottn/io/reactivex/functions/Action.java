package com.acse.ottn.io.reactivex.functions;

import rx.functions.Action0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface Action extends Action0 {
    @Override // rx.functions.Action0
    default void call() {
        run();
    }

    void run();
}
