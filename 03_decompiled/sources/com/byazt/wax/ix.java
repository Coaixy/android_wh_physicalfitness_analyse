package com.byazt.wax;

@com.byazt.od.st(st = {0, 1, 201, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix<T> {
    public volatile T st;

    public final T ix(Object... objArr) {
        if (this.st == null) {
            synchronized (this) {
                try {
                    if (this.st == null) {
                        this.st = st(objArr);
                    }
                } finally {
                }
            }
        }
        return this.st;
    }

    public abstract T st(Object... objArr);
}
