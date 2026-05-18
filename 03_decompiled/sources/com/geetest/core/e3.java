package com.geetest.core;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class e3<T> implements Iterator<T> {

    /* renamed from: a, reason: collision with root package name */
    public final T[] f4293a;
    public int b = 0;

    public e3(T[] tArr) {
        this.f4293a = tArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.b < this.f4293a.length;
    }

    @Override // java.util.Iterator
    public T next() {
        int i = this.b;
        T[] tArr = this.f4293a;
        if (i != tArr.length) {
            this.b = i + 1;
            return tArr[i];
        }
        throw new NoSuchElementException("Out of elements: " + this.b);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Cannot remove element from an Array.");
    }
}
