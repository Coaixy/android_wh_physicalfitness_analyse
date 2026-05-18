package com.byazt.dl;

@com.byazt.od.st(st = {0, 1, 244, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l<E> implements Cloneable {
    public static final Object st = new Object();
    public int eb;
    public boolean ix;
    public Object[] k;
    public long[] l;

    public l() {
        this(10);
    }

    private void k() {
        int i = this.eb;
        long[] jArr = this.l;
        Object[] objArr = this.k;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != st) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.ix = false;
        this.eb = i2;
    }

    public void delete(long j) {
        int st2 = ix.st(this.l, this.eb, j);
        if (st2 >= 0) {
            Object[] objArr = this.k;
            Object obj = objArr[st2];
            Object obj2 = st;
            if (obj != obj2) {
                objArr[st2] = obj2;
                this.ix = true;
            }
        }
    }

    public void ix(long j, E e) {
        int st2 = ix.st(this.l, this.eb, j);
        if (st2 >= 0) {
            this.k[st2] = e;
            return;
        }
        int i = ~st2;
        int i2 = this.eb;
        if (i < i2) {
            Object[] objArr = this.k;
            if (objArr[i] == st) {
                this.l[i] = j;
                objArr[i] = e;
                return;
            }
        }
        if (this.ix && i2 >= this.l.length) {
            k();
            i = ~ix.st(this.l, this.eb, j);
        }
        int i3 = this.eb;
        if (i3 >= this.l.length) {
            int st3 = ix.st(i3 + 1);
            long[] jArr = new long[st3];
            Object[] objArr2 = new Object[st3];
            long[] jArr2 = this.l;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.k;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.l = jArr;
            this.k = objArr2;
        }
        int i4 = this.eb;
        if (i4 - i != 0) {
            long[] jArr3 = this.l;
            int i5 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i5, i4 - i);
            Object[] objArr4 = this.k;
            System.arraycopy(objArr4, i, objArr4, i5, this.eb - i);
        }
        this.l[i] = j;
        this.k[i] = e;
        this.eb++;
    }

    public E l(int i) {
        if (this.ix) {
            k();
        }
        return (E) this.k[i];
    }

    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public l<E> clone() {
        try {
            l<E> lVar = (l) super.clone();
            lVar.l = (long[]) this.l.clone();
            lVar.k = (Object[]) this.k.clone();
            return lVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public String toString() {
        if (ix() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.eb * 28);
        sb.append('{');
        for (int i = 0; i < this.eb; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(ix(i));
            sb.append('=');
            E l = l(i);
            if (l != this) {
                sb.append(l);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public l(int i) {
        this.ix = false;
        if (i == 0) {
            this.l = ix.ix;
            this.k = ix.l;
        } else {
            int st2 = ix.st(i);
            this.l = new long[st2];
            this.k = new Object[st2];
        }
        this.eb = 0;
    }

    public void l() {
        int i = this.eb;
        Object[] objArr = this.k;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.eb = 0;
        this.ix = false;
    }

    public E st(long j) {
        return st(j, null);
    }

    public E st(long j, E e) {
        E e2;
        int st2 = ix.st(this.l, this.eb, j);
        return (st2 < 0 || (e2 = (E) this.k[st2]) == st) ? e : e2;
    }

    public void st(int i) {
        Object[] objArr = this.k;
        Object obj = objArr[i];
        Object obj2 = st;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.ix = true;
        }
    }

    public int ix() {
        if (this.ix) {
            k();
        }
        return this.eb;
    }

    public long ix(int i) {
        if (this.ix) {
            k();
        }
        return this.l[i];
    }
}
