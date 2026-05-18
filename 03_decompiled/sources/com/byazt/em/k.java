package com.byazt.em;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;

@com.byazt.od.st(st = {0, 1, 1321, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k implements Serializable, Comparable<k> {
    public transient int eb;
    public final byte[] k;
    public transient String re;
    public static final char[] st = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final Charset ix = Charset.forName("UTF-8");
    public static final k l = st(new byte[0]);

    public k(byte[] bArr) {
        this.k = bArr;
    }

    public static k st(byte... bArr) {
        if (bArr != null) {
            return new k((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            int l2 = kVar.l();
            byte[] bArr = this.k;
            if (l2 == bArr.length && kVar.st(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.eb;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.k);
        this.eb = hashCode;
        return hashCode;
    }

    public String ix() {
        byte[] bArr = this.k;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = st;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public byte[] k() {
        return (byte[]) this.k.clone();
    }

    public int l() {
        return this.k.length;
    }

    public String toString() {
        if (this.k.length == 0) {
            return "[size=0]";
        }
        String st2 = st();
        int st3 = st(st2, 64);
        if (st3 == -1) {
            if (this.k.length <= 64) {
                return "[hex=" + ix() + "]";
            }
            return "[size=" + this.k.length + " hex=" + st(0, 64).ix() + "…]";
        }
        String replace = st2.substring(0, st3).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (st3 >= st2.length()) {
            return "[text=" + replace + "]";
        }
        return "[size=" + this.k.length + " text=" + replace + "…]";
    }

    public String st() {
        String str = this.re;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.k, ix);
        this.re = str2;
        return str2;
    }

    public static k st(String str) {
        if (str != null) {
            k kVar = new k(str.getBytes(m.st));
            kVar.re = str;
            return kVar;
        }
        throw new IllegalArgumentException("s == null");
    }

    public k st(int i, int i2) {
        if (i >= 0) {
            byte[] bArr = this.k;
            if (i2 > bArr.length) {
                throw new IllegalArgumentException("endIndex > length(" + this.k.length + ")");
            }
            int i3 = i2 - i;
            if (i3 >= 0) {
                if (i == 0 && i2 == bArr.length) {
                    return this;
                }
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i, bArr2, 0, i3);
                return new k(bArr2);
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    public byte st(int i) {
        return this.k[i];
    }

    public boolean st(int i, k kVar, int i2, int i3) {
        return kVar.st(i2, this.k, i, i3);
    }

    public boolean st(int i, byte[] bArr, int i2, int i3) {
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.k;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && m.st(bArr2, i, bArr, i2, i3);
    }

    @Override // java.lang.Comparable
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public int compareTo(k kVar) {
        int l2 = l();
        int l3 = kVar.l();
        int min = Math.min(l2, l3);
        for (int i = 0; i < min; i++) {
            int st2 = st(i) & 255;
            int st3 = kVar.st(i) & 255;
            if (st2 != st3) {
                return st2 < st3 ? -1 : 1;
            }
        }
        if (l2 == l3) {
            return 0;
        }
        return l2 < l3 ? -1 : 1;
    }

    public static int st(String str, int i) {
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            if (i3 == i) {
                return i2;
            }
            int codePointAt = str.codePointAt(i2);
            if ((Character.isISOControl(codePointAt) && codePointAt != 10 && codePointAt != 13) || codePointAt == 65533) {
                return -1;
            }
            i3++;
            i2 += Character.charCount(codePointAt);
        }
        return str.length();
    }
}
