package com.acse.ottn.io.reactivex;

import com.acse.ottn.io.reactivex.annotations.NonNull;
import rx.Observable;
import rx.Subscriber;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface ObservableOnSubscribe<T> extends Observable.OnSubscribe<T> {
    void subscribe(@NonNull ObservableEmitter<T> observableEmitter) throws Exception;

    @Override // rx.functions.Action1
    default void call(Subscriber<? super T> subscriber) {
        try {
            subscribe(new SubscriberObservableEmitter(subscriber));
        } catch (Exception unused) {
        }
    }
}
