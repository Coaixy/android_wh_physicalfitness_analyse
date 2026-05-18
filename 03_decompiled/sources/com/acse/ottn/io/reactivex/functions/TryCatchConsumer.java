package com.acse.ottn.io.reactivex.functions;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class TryCatchConsumer<T> implements Consumer<T> {
    Consumer<T> consumer;

    public TryCatchConsumer(Consumer<T> consumer) {
        this.consumer = consumer;
    }

    @Override // com.acse.ottn.io.reactivex.functions.Consumer
    public void accept(T t) throws Exception {
        this.consumer.accept(t);
    }
}
