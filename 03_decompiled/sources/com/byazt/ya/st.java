package com.byazt.ya;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 50, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class st<E> implements Collection<E>, Set<E> {
    public static int dm;
    public static Object[] eb;
    public static Object[] mi;
    public static int re;
    public int ix;
    public int[] lg;
    public ek<E, E> m;
    public Object[] st;
    public static final int[] l = new int[0];
    public static final Object[] k = new Object[0];

    public st() {
        this(0);
    }

    private void k(int i) {
        if (i == 8) {
            synchronized (st.class) {
                try {
                    Object[] objArr = mi;
                    if (objArr != null) {
                        this.st = objArr;
                        mi = (Object[]) objArr[0];
                        this.lg = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        dm--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i == 4) {
            synchronized (st.class) {
                try {
                    Object[] objArr2 = eb;
                    if (objArr2 != null) {
                        this.st = objArr2;
                        eb = (Object[]) objArr2[0];
                        this.lg = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        re--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.lg = new int[i];
        this.st = new Object[i];
    }

    private int st(Object obj, int i) {
        int i2 = this.ix;
        if (i2 == 0) {
            return -1;
        }
        int st = ix.st(this.lg, i2, i);
        if (st < 0 || obj.equals(this.st[st])) {
            return st;
        }
        int i3 = st + 1;
        while (i3 < i2 && this.lg[i3] == i) {
            if (obj.equals(this.st[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = st - 1; i4 >= 0 && this.lg[i4] == i; i4--) {
            if (obj.equals(this.st[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e) {
        int i;
        int st;
        if (e == null) {
            st = st();
            i = 0;
        } else {
            int hashCode = e.hashCode();
            i = hashCode;
            st = st(e, hashCode);
        }
        if (st >= 0) {
            return false;
        }
        int i2 = ~st;
        int i3 = this.ix;
        int[] iArr = this.lg;
        if (i3 >= iArr.length) {
            int i4 = 8;
            if (i3 >= 8) {
                i4 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.st;
            k(i4);
            int[] iArr2 = this.lg;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.st, 0, objArr.length);
            }
            st(iArr, objArr, this.ix);
        }
        int i5 = this.ix;
        if (i2 < i5) {
            int[] iArr3 = this.lg;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr2 = this.st;
            System.arraycopy(objArr2, i2, objArr2, i6, this.ix - i2);
        }
        this.lg[i2] = i;
        this.st[i2] = e;
        this.ix++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        st(this.ix + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= add(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.ix;
        if (i != 0) {
            st(this.lg, this.st, i);
            this.lg = l;
            this.st = k;
            this.ix = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return st(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i = 0; i < this.ix; i++) {
                try {
                    if (!set.contains(ix(i))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.lg;
        int i = this.ix;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.ix <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return ix().k().iterator();
    }

    public E ix(int i) {
        return (E) this.st[i];
    }

    public E l(int i) {
        Object[] objArr = this.st;
        E e = (E) objArr[i];
        int i2 = this.ix;
        if (i2 <= 1) {
            st(this.lg, objArr, i2);
            this.lg = l;
            this.st = k;
            this.ix = 0;
        } else {
            int[] iArr = this.lg;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                int i3 = i2 - 1;
                this.ix = i3;
                if (i < i3) {
                    int i4 = i + 1;
                    System.arraycopy(iArr, i4, iArr, i, i3 - i);
                    Object[] objArr2 = this.st;
                    System.arraycopy(objArr2, i4, objArr2, i, this.ix - i);
                }
                this.st[this.ix] = null;
            } else {
                k(i2 > 8 ? i2 + (i2 >> 1) : 8);
                this.ix--;
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.lg, 0, i);
                    System.arraycopy(objArr, 0, this.st, 0, i);
                }
                int i5 = this.ix;
                if (i < i5) {
                    int i6 = i + 1;
                    System.arraycopy(iArr, i6, this.lg, i, i5 - i);
                    System.arraycopy(objArr, i6, this.st, i, this.ix - i);
                }
            }
        }
        return e;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int st = st(obj);
        if (st < 0) {
            return false;
        }
        l(st);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= remove(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int i = this.ix - 1; i >= 0; i--) {
            if (!collection.contains(this.st[i])) {
                l(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.ix;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i = this.ix;
        Object[] objArr = new Object[i];
        System.arraycopy(this.st, 0, objArr, 0, i);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.ix * 14);
        sb.append('{');
        for (int i = 0; i < this.ix; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E ix = ix(i);
            if (ix != this) {
                sb.append(ix);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public st(int i) {
        if (i == 0) {
            this.lg = l;
            this.st = k;
        } else {
            k(i);
        }
        this.ix = 0;
    }

    private ek<E, E> ix() {
        if (this.m == null) {
            this.m = new ek<E, E>() { // from class: com.byazt.ya.st.1
                @Override // com.byazt.ya.ek
                public Map<E, E> ix() {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // com.byazt.ya.ek
                public void l() {
                    st.this.clear();
                }

                @Override // com.byazt.ya.ek
                public int st() {
                    return st.this.ix;
                }

                @Override // com.byazt.ya.ek
                public Object st(int i, int i2) {
                    return st.this.st[i];
                }

                @Override // com.byazt.ya.ek
                public int st(Object obj) {
                    return st.this.st(obj);
                }

                @Override // com.byazt.ya.ek
                public void st(int i) {
                    st.this.l(i);
                }
            };
        }
        return this.m;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.ix) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.ix));
        }
        System.arraycopy(this.st, 0, tArr, 0, this.ix);
        int length = tArr.length;
        int i = this.ix;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    private int st() {
        int i = this.ix;
        if (i == 0) {
            return -1;
        }
        int st = ix.st(this.lg, i, 0);
        if (st < 0 || this.st[st] == null) {
            return st;
        }
        int i2 = st + 1;
        while (i2 < i && this.lg[i2] == 0) {
            if (this.st[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = st - 1; i3 >= 0 && this.lg[i3] == 0; i3--) {
            if (this.st[i3] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    private static void st(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (st.class) {
                try {
                    if (dm < 10) {
                        objArr[0] = mi;
                        objArr[1] = iArr;
                        for (int i2 = i - 1; i2 >= 2; i2--) {
                            objArr[i2] = null;
                        }
                        mi = objArr;
                        dm++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (st.class) {
                try {
                    if (re < 10) {
                        objArr[0] = eb;
                        objArr[1] = iArr;
                        for (int i3 = i - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        eb = objArr;
                        re++;
                    }
                } finally {
                }
            }
        }
    }

    public void st(int i) {
        int[] iArr = this.lg;
        if (iArr.length < i) {
            Object[] objArr = this.st;
            k(i);
            int i2 = this.ix;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.lg, 0, i2);
                System.arraycopy(objArr, 0, this.st, 0, this.ix);
            }
            st(iArr, objArr, this.ix);
        }
    }

    public int st(Object obj) {
        return obj == null ? st() : st(obj, obj.hashCode());
    }
}
