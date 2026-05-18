package com.acse.ottn.io.reactivex;

import com.acse.ottn.io.reactivex.annotations.NonNull;
import rx.Observable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface ObservableTransformer<Upstream, Downstream> extends Observable.Transformer<Upstream, Downstream> {
    @NonNull
    Observable<Downstream> apply(@NonNull Observable<Upstream> observable);

    @Override // rx.functions.Func1
    default Observable<Downstream> call(Observable<Upstream> observable) {
        return apply(observable);
    }
}
