package com.heytap.nearx.a.a.a;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
final class c<T> extends AbstractList<T> implements Serializable, RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    List<T> f4920a;
    private final List<T> b;

    public c(List<T> list) {
        this.b = list;
        this.f4920a = list;
    }

    private Object writeReplace() throws ObjectStreamException {
        return new ArrayList(this.f4920a);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, T t) {
        if (this.f4920a == this.b) {
            this.f4920a = new ArrayList(this.b);
        }
        this.f4920a.add(i, t);
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i) {
        return this.f4920a.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public T remove(int i) {
        if (this.f4920a == this.b) {
            this.f4920a = new ArrayList(this.b);
        }
        return this.f4920a.remove(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public T set(int i, T t) {
        if (this.f4920a == this.b) {
            this.f4920a = new ArrayList(this.b);
        }
        return this.f4920a.set(i, t);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f4920a.size();
    }
}
