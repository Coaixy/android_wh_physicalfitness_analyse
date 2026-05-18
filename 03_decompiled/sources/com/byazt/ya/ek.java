package com.byazt.ya;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 50, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ek<K, V> {
    public ek<K, V>.ix ix;

    @com.byazt.od.st(st = {0, 1, 50, 588})
    public final class ix implements Set<K> {
        public ix() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            ek.this.l();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return ek.this.st(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return ek.st(ek.this.ix(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return ek.st(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i = 0;
            for (int st = ek.this.st() - 1; st >= 0; st--) {
                Object st2 = ek.this.st(st, 0);
                i += st2 == null ? 0 : st2.hashCode();
            }
            return i;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return ek.this.st() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new st(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int st = ek.this.st(obj);
            if (st < 0) {
                return false;
            }
            ek.this.st(st);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return ek.ix(ek.this.ix(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return ek.l(ek.this.ix(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return ek.this.st();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return ek.this.ix(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) ek.this.st(tArr, 0);
        }
    }

    @com.byazt.od.st(st = {0, 1, 50, 672})
    public final class st<T> implements Iterator<T> {
        public int ix;
        public boolean k = false;
        public int l;
        public final int st;

        public st(int i) {
            this.st = i;
            this.ix = ek.this.st();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.l < this.ix;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T t = (T) ek.this.st(this.l, this.st);
            this.l++;
            this.k = true;
            return t;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.k) {
                throw new IllegalStateException();
            }
            int i = this.l - 1;
            this.l = i;
            this.ix--;
            this.k = false;
            ek.this.st(i);
        }
    }

    public static <K, V> boolean ix(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
        return size != map.size();
    }

    public static <K, V> boolean l(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    public static <K, V> boolean st(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract Map<K, V> ix();

    public Set<K> k() {
        if (this.ix == null) {
            this.ix = new ix();
        }
        return this.ix;
    }

    public abstract void l();

    public abstract int st();

    public abstract int st(Object obj);

    public abstract Object st(int i, int i2);

    public abstract void st(int i);

    public <T> T[] st(T[] tArr, int i) {
        int st2 = st();
        if (tArr.length < st2) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), st2));
        }
        for (int i2 = 0; i2 < st2; i2++) {
            tArr[i2] = st(i2, i);
        }
        if (tArr.length > st2) {
            tArr[st2] = null;
        }
        return tArr;
    }

    public Object[] ix(int i) {
        int st2 = st();
        Object[] objArr = new Object[st2];
        for (int i2 = 0; i2 < st2; i2++) {
            objArr[i2] = st(i2, i);
        }
        return objArr;
    }

    public static <T> boolean st(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }
}
