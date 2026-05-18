package com.byazt.alo;

import android.content.pm.Signature;
import android.util.ArraySet;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.util.Arrays;

@com.byazt.od.st(st = {0, 1, 212, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ek {
    public static final ek st = new ek(null, 0, null, null, null);

    @Nullable
    public final Signature[] eb;

    @Nullable
    public final Signature[] ix;

    @Nullable
    public final ArraySet<PublicKey> k;
    public final int l;

    @Nullable
    public final int[] re;

    public ek(Signature[] signatureArr, int i, ArraySet<PublicKey> arraySet, Signature[] signatureArr2, int[] iArr) {
        this.ix = signatureArr;
        this.l = i;
        this.k = arraySet;
        this.eb = signatureArr2;
        this.re = iArr;
    }

    public static ArraySet<PublicKey> st(Signature[] signatureArr) throws CertificateException {
        Method method;
        ArraySet<PublicKey> arraySet = new ArraySet<>(signatureArr.length);
        for (Signature signature : signatureArr) {
            try {
                method = Signature.class.getMethod("getPublicKey", null);
            } catch (NoSuchMethodException e) {
                com.byazt.ip.re.st(e);
                method = null;
            }
            if (method != null && method.isAccessible()) {
                try {
                    arraySet.add((PublicKey) method.invoke(signature, null));
                } catch (IllegalAccessException e2) {
                    com.byazt.ip.re.st(e2);
                } catch (InvocationTargetException e3) {
                    com.byazt.ip.re.st(e3);
                } catch (Exception e4) {
                    com.byazt.ip.re.st(e4);
                }
            }
        }
        return arraySet;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ek)) {
            return false;
        }
        ek ekVar = (ek) obj;
        if (this.l != ekVar.l || !st(this.ix, ekVar.ix)) {
            return false;
        }
        ArraySet<PublicKey> arraySet = this.k;
        if (arraySet != null) {
            if (!arraySet.equals(ekVar.k)) {
                return false;
            }
        } else if (ekVar.k != null) {
            return false;
        }
        return Arrays.equals(this.eb, ekVar.eb) && Arrays.equals(this.re, ekVar.re);
    }

    public int hashCode() {
        int hashCode = ((Arrays.hashCode(this.ix) * 31) + this.l) * 31;
        ArraySet<PublicKey> arraySet = this.k;
        return ((((hashCode + (arraySet != null ? arraySet.hashCode() : 0)) * 31) + Arrays.hashCode(this.eb)) * 31) + Arrays.hashCode(this.re);
    }

    public ek(Signature[] signatureArr, int i, Signature[] signatureArr2, int[] iArr) throws CertificateException {
        this(signatureArr, i, st(signatureArr), signatureArr2, iArr);
    }

    public ek(Signature[] signatureArr, int i) throws CertificateException {
        this(signatureArr, i, null, null);
    }

    public static boolean st(Signature[] signatureArr, Signature[] signatureArr2) {
        return signatureArr.length == signatureArr2.length && com.byazt.qi.k.st((Object[]) signatureArr, (Object[]) signatureArr2) && com.byazt.qi.k.st((Object[]) signatureArr2, (Object[]) signatureArr);
    }

    public static boolean st(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return false;
        }
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }
}
