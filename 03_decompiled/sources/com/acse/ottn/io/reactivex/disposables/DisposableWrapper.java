package com.acse.ottn.io.reactivex.disposables;

import rx.Subscription;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class DisposableWrapper implements Disposable {
    Subscription subscription;

    public DisposableWrapper(Subscription subscription) {
        this.subscription = subscription;
    }

    @Override // com.acse.ottn.io.reactivex.disposables.Disposable
    public void dispose() {
        this.subscription.unsubscribe();
    }

    @Override // com.acse.ottn.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.subscription.isUnsubscribed();
    }
}
