package com.byazt.dl;

import com.tencent.smtt.sdk.TbsListener;
import java.util.ConcurrentModificationException;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 244, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb<K, V> {
    public static int ix;
    public static int k;
    public static Object[] l;
    public static Object[] st;
    public int[] eb = ix.st;
    public Object[] re = ix.l;
    public int mi = 0;

    private void k(int i) {
        if (i == 8) {
            synchronized (st.class) {
                try {
                    Object[] objArr = l;
                    if (objArr != null) {
                        this.re = objArr;
                        l = (Object[]) objArr[0];
                        this.eb = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        k--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i == 4) {
            synchronized (st.class) {
                try {
                    Object[] objArr2 = st;
                    if (objArr2 != null) {
                        this.re = objArr2;
                        st = (Object[]) objArr2[0];
                        this.eb = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        ix--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.eb = new int[i];
        this.re = new Object[i << 1];
    }

    private static int st(int[] iArr, int i, int i2) {
        try {
            return ix.st(iArr, i, i2);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        int i = this.mi;
        if (i > 0) {
            int[] iArr = this.eb;
            Object[] objArr = this.re;
            this.eb = ix.st;
            this.re = ix.l;
            this.mi = 0;
            st(iArr, objArr, i);
        }
        if (this.mi > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return st(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return ix(obj) >= 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof eb) {
            eb ebVar = (eb) obj;
            if (size() != ebVar.size()) {
                return false;
            }
            for (int i = 0; i < this.mi; i++) {
                try {
                    K st2 = st(i);
                    V ix2 = ix(i);
                    Object obj2 = ebVar.get(st2);
                    if (ix2 == null) {
                        if (obj2 != null || !ebVar.containsKey(st2)) {
                            return false;
                        }
                    } else if (!ix2.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (size() != map.size()) {
            return false;
        }
        for (int i2 = 0; i2 < this.mi; i2++) {
            try {
                K st3 = st(i2);
                V ix3 = ix(i2);
                Object obj3 = map.get(st3);
                if (ix3 == null) {
                    if (obj3 != null || !map.containsKey(st3)) {
                        return false;
                    }
                } else if (!ix3.equals(obj3)) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused2) {
                return false;
            }
        }
        return true;
    }

    public V get(Object obj) {
        int st2 = st(obj);
        if (st2 >= 0) {
            return (V) this.re[(st2 << 1) + 1];
        }
        return null;
    }

    public int hashCode() {
        int[] iArr = this.eb;
        Object[] objArr = this.re;
        int i = this.mi;
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            i4 += (obj == null ? 0 : obj.hashCode()) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return i4;
    }

    public boolean isEmpty() {
        return this.mi <= 0;
    }

    public int ix(Object obj) {
        int i = this.mi * 2;
        Object[] objArr = this.re;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public V l(int i) {
        Object[] objArr = this.re;
        int i2 = i << 1;
        V v = (V) objArr[i2 + 1];
        int i3 = this.mi;
        int i4 = 0;
        if (i3 <= 1) {
            st(this.eb, objArr, i3);
            this.eb = ix.st;
            this.re = ix.l;
        } else {
            int i5 = i3 - 1;
            int[] iArr = this.eb;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i < i5) {
                    int i6 = i + 1;
                    int i7 = i5 - i;
                    System.arraycopy(iArr, i6, iArr, i, i7);
                    Object[] objArr2 = this.re;
                    System.arraycopy(objArr2, i6 << 1, objArr2, i2, i7 << 1);
                }
                Object[] objArr3 = this.re;
                int i8 = i5 << 1;
                objArr3[i8] = null;
                objArr3[i8 + 1] = null;
            } else {
                k(i3 > 8 ? i3 + (i3 >> 1) : 8);
                if (i3 != this.mi) {
                    throw new ConcurrentModificationException();
                }
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.eb, 0, i);
                    System.arraycopy(objArr, 0, this.re, 0, i2);
                }
                if (i < i5) {
                    int i9 = i + 1;
                    int i10 = i5 - i;
                    System.arraycopy(iArr, i9, this.eb, i, i10);
                    System.arraycopy(objArr, i9 << 1, this.re, i2, i10 << 1);
                }
            }
            i4 = i5;
        }
        if (i3 != this.mi) {
            throw new ConcurrentModificationException();
        }
        this.mi = i4;
        return v;
    }

    public V put(K k2, V v) {
        int i;
        int st2;
        int i2 = this.mi;
        if (k2 == null) {
            st2 = st();
            i = 0;
        } else {
            int hashCode = k2.hashCode();
            i = hashCode;
            st2 = st(k2, hashCode);
        }
        if (st2 >= 0) {
            int i3 = (st2 << 1) + 1;
            Object[] objArr = this.re;
            V v2 = (V) objArr[i3];
            objArr[i3] = v;
            return v2;
        }
        int i4 = ~st2;
        int[] iArr = this.eb;
        if (i2 >= iArr.length) {
            int i5 = 8;
            if (i2 >= 8) {
                i5 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i5 = 4;
            }
            Object[] objArr2 = this.re;
            k(i5);
            if (i2 != this.mi) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.eb;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.re, 0, objArr2.length);
            }
            st(iArr, objArr2, i2);
        }
        if (i4 < i2) {
            int[] iArr3 = this.eb;
            int i6 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i6, i2 - i4);
            Object[] objArr3 = this.re;
            System.arraycopy(objArr3, i4 << 1, objArr3, i6 << 1, (this.mi - i4) << 1);
        }
        int i7 = this.mi;
        if (i2 == i7) {
            int[] iArr4 = this.eb;
            if (i4 < iArr4.length) {
                iArr4[i4] = i;
                Object[] objArr4 = this.re;
                int i8 = i4 << 1;
                objArr4[i8] = k2;
                objArr4[i8 + 1] = v;
                this.mi = i7 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public V remove(Object obj) {
        int st2 = st(obj);
        if (st2 >= 0) {
            return l(st2);
        }
        return null;
    }

    public int size() {
        return this.mi;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.mi * 28);
        sb.append('{');
        for (int i = 0; i < this.mi; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K st2 = st(i);
            if (st2 != this) {
                sb.append(st2);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V ix2 = ix(i);
            if (ix2 != this) {
                sb.append(ix2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public int st(Object obj, int i) {
        int i2 = this.mi;
        if (i2 == 0) {
            return -1;
        }
        int st2 = st(this.eb, i2, i);
        if (st2 < 0 || obj.equals(this.re[st2 << 1])) {
            return st2;
        }
        int i3 = st2 + 1;
        while (i3 < i2 && this.eb[i3] == i) {
            if (obj.equals(this.re[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = st2 - 1; i4 >= 0 && this.eb[i4] == i; i4--) {
            if (obj.equals(this.re[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public V ix(int i) {
        return (V) this.re[(i << 1) + 1];
    }

    public int st() {
        int i = this.mi;
        if (i == 0) {
            return -1;
        }
        int st2 = st(this.eb, i, 0);
        if (st2 < 0 || this.re[st2 << 1] == null) {
            return st2;
        }
        int i2 = st2 + 1;
        while (i2 < i && this.eb[i2] == 0) {
            if (this.re[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = st2 - 1; i3 >= 0 && this.eb[i3] == 0; i3--) {
            if (this.re[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    private static void st(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (st.class) {
                try {
                    if (k < 10) {
                        objArr[0] = l;
                        objArr[1] = iArr;
                        for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                            objArr[i2] = null;
                        }
                        l = objArr;
                        k++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (st.class) {
                try {
                    if (ix < 10) {
                        objArr[0] = st;
                        objArr[1] = iArr;
                        for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        st = objArr;
                        ix++;
                    }
                } finally {
                }
            }
        }
    }

    public int st(Object obj) {
        return obj == null ? st() : st(obj, obj.hashCode());
    }

    public K st(int i) {
        return (K) this.re[i << 1];
    }
}
