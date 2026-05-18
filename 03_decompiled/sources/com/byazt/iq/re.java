package com.byazt.iq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements Serializable, Comparable<re> {
    public transient String eb;
    public transient int k;
    public final byte[] l;
    public static final char[] st = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final re ix = st(new byte[0]);

    public re(byte[] bArr) {
        this.l = bArr;
    }

    public static re st(byte... bArr) {
        if (bArr != null) {
            return new re((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public byte[] dm() {
        return (byte[]) this.l.clone();
    }

    public String eb() {
        byte[] bArr = this.l;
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

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof re) {
            re reVar = (re) obj;
            int mi = reVar.mi();
            byte[] bArr = this.l;
            if (mi == bArr.length && reVar.st(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.k;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.l);
        this.k = hashCode;
        return hashCode;
    }

    public String ix() {
        return ix.st(this.l);
    }

    public re k() {
        return l("SHA-256");
    }

    public re l() {
        return l(MessageDigestAlgorithms.SHA_1);
    }

    public int mi() {
        return this.l.length;
    }

    public re re() {
        int i = 0;
        while (true) {
            byte[] bArr = this.l;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArr2[i2] = (byte) (b2 + 32);
                    }
                }
                return new re(bArr2);
            }
            i++;
        }
    }

    public String toString() {
        if (this.l.length == 0) {
            return "[size=0]";
        }
        String st2 = st();
        int st3 = st(st2, 64);
        if (st3 == -1) {
            if (this.l.length <= 64) {
                return "[hex=" + eb() + "]";
            }
            return "[size=" + this.l.length + " hex=" + st(0, 64).eb() + "…]";
        }
        String replace = st2.substring(0, st3).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (st3 >= st2.length()) {
            return "[text=" + replace + "]";
        }
        return "[size=" + this.l.length + " text=" + replace + "…]";
    }

    public static re ix(String str) {
        if (str == null) {
            throw new IllegalArgumentException("hex == null");
        }
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str));
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) ((st(str.charAt(i2)) << 4) + st(str.charAt(i2 + 1)));
        }
        return st(bArr);
    }

    private re l(String str) {
        try {
            return st(MessageDigest.getInstance(str).digest(this.l));
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    public static re st(String str) {
        if (str != null) {
            re reVar = new re(str.getBytes(jf.st));
            reVar.eb = str;
            return reVar;
        }
        throw new IllegalArgumentException("s == null");
    }

    public String st() {
        String str = this.eb;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.l, jf.st);
        this.eb = str2;
        return str2;
    }

    private static int st(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c < 'A' || c > 'F') {
            throw new IllegalArgumentException("Unexpected hex digit: ".concat(String.valueOf(c)));
        }
        return c - '7';
    }

    public re st(int i, int i2) {
        if (i >= 0) {
            byte[] bArr = this.l;
            if (i2 > bArr.length) {
                throw new IllegalArgumentException("endIndex > length(" + this.l.length + ")");
            }
            int i3 = i2 - i;
            if (i3 >= 0) {
                if (i == 0 && i2 == bArr.length) {
                    return this;
                }
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i, bArr2, 0, i3);
                return new re(bArr2);
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    @Override // java.lang.Comparable
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public int compareTo(re reVar) {
        int mi = mi();
        int mi2 = reVar.mi();
        int min = Math.min(mi, mi2);
        for (int i = 0; i < min; i++) {
            int st2 = st(i) & 255;
            int st3 = reVar.st(i) & 255;
            if (st2 != st3) {
                return st2 < st3 ? -1 : 1;
            }
        }
        if (mi == mi2) {
            return 0;
        }
        return mi < mi2 ? -1 : 1;
    }

    public byte st(int i) {
        return this.l[i];
    }

    public void st(l lVar) {
        byte[] bArr = this.l;
        lVar.l(bArr, 0, bArr.length);
    }

    public boolean st(int i, re reVar, int i2, int i3) {
        return reVar.st(i2, this.l, i, i3);
    }

    public boolean st(int i, byte[] bArr, int i2, int i3) {
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.l;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && jf.st(bArr2, i, bArr, i2, i3);
    }

    public final boolean st(re reVar) {
        return st(0, reVar, 0, reVar.mi());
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
