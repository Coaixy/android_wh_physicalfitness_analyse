package com.yfanads.android.libs;

import java.lang.ref.SoftReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class AbsCallback<T> {
    private final SoftReference<T> mSoftReference;

    public AbsCallback(T t) {
        this.mSoftReference = new SoftReference<>(t);
    }

    public T get() {
        return this.mSoftReference.get();
    }
}
