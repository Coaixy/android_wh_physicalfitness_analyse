package com.kwad.components.core.innerEc.live.widget;

import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a<T> extends Observable {
    private T XA;
    private final CopyOnWriteArrayList<Observer> XB = new CopyOnWriteArrayList<>();
    private boolean XC = false;
    private Throwable XD = null;

    private a(T t) {
        this.XA = t;
    }

    public static <T> a<T> h(T t) {
        return new a<>(null);
    }

    @Override // java.util.Observable
    public final void addObserver(Observer observer) {
        if (!this.XC && this.XD == null) {
            this.XB.add(observer);
            super.addObserver(observer);
            observer.update(this, this.XA);
        }
    }

    public final void onNext(T t) {
        if (this.XC || this.XD != null) {
            return;
        }
        this.XA = t;
        setChanged();
        notifyObservers(t);
    }
}
