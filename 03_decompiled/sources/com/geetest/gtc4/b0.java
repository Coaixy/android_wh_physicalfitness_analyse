package com.geetest.gtc4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import okhttp3.HttpUrl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class b0 extends w implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public final f[] f4431a;
    public f[] b;

    public b0() {
        f[] fVarArr = g.d;
        this.f4431a = fVarArr;
        this.b = fVarArr;
    }

    @Override // com.geetest.gtc4.w
    public final boolean a(w wVar) {
        if (!(wVar instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) wVar;
        int length = this.f4431a.length;
        if (b0Var.f4431a.length != length) {
            return false;
        }
        n2 n2Var = (n2) g();
        n2 n2Var2 = (n2) b0Var.g();
        for (int i = 0; i < length; i++) {
            w d = n2Var.f4431a[i].d();
            w d2 = n2Var2.f4431a[i].d();
            if (d != d2 && !d.a(d2)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.geetest.gtc4.w
    public final boolean f() {
        return true;
    }

    @Override // com.geetest.gtc4.w
    public w g() {
        int i;
        if (this.b == null) {
            f[] fVarArr = (f[]) this.f4431a.clone();
            this.b = fVarArr;
            int length = fVarArr.length;
            if (length >= 2) {
                f fVar = fVarArr[0];
                f fVar2 = fVarArr[1];
                byte[] a2 = a(fVar);
                byte[] a3 = a(fVar2);
                if (a(a3, a2)) {
                    fVar2 = fVar;
                    fVar = fVar2;
                    a3 = a2;
                    a2 = a3;
                }
                for (int i2 = 2; i2 < length; i2++) {
                    f fVar3 = fVarArr[i2];
                    byte[] a4 = a(fVar3);
                    if (a(a3, a4)) {
                        fVarArr[i2 - 2] = fVar;
                        fVar = fVar2;
                        a2 = a3;
                        fVar2 = fVar3;
                        a3 = a4;
                    } else if (a(a2, a4)) {
                        fVarArr[i2 - 2] = fVar;
                        fVar = fVar3;
                        a2 = a4;
                    } else {
                        int i3 = i2 - 1;
                        while (true) {
                            i = i3 - 1;
                            if (i <= 0) {
                                break;
                            }
                            f fVar4 = fVarArr[i3 - 2];
                            if (a(a(fVar4), a4)) {
                                break;
                            }
                            fVarArr[i] = fVar4;
                            i3 = i;
                        }
                        fVarArr[i] = fVar3;
                    }
                }
                fVarArr[length - 2] = fVar;
                fVarArr[length - 1] = fVar2;
            }
        }
        return new n2(this.b);
    }

    @Override // com.geetest.gtc4.w
    public w h() {
        return new b3(this.f4431a, this.b);
    }

    @Override // com.geetest.gtc4.w
    public final int hashCode() {
        int length = this.f4431a.length;
        int i = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i;
            }
            i += this.f4431a[length].d().hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        f[] fVarArr = this.f4431a;
        return new n0(fVarArr.length < 1 ? g.d : (f[]) fVarArr.clone());
    }

    public final String toString() {
        int length = this.f4431a.length;
        if (length == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuffer stringBuffer = new StringBuffer("[");
        int i = 0;
        while (true) {
            stringBuffer.append(this.f4431a[i]);
            i++;
            if (i >= length) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    public b0(g gVar) {
        f[] fVarArr;
        if (gVar != null) {
            int i = gVar.b;
            if (i == 0) {
                fVarArr = g.d;
            } else {
                f[] fVarArr2 = gVar.f4458a;
                if (fVarArr2.length == i) {
                    gVar.c = true;
                    fVarArr = fVarArr2;
                } else {
                    fVarArr = new f[i];
                    System.arraycopy(fVarArr2, 0, fVarArr, 0, i);
                }
            }
            this.f4431a = fVarArr;
            this.b = fVarArr.length >= 2 ? null : fVarArr;
            return;
        }
        throw new NullPointerException("'elementVector' cannot be null");
    }

    public static byte[] a(f fVar) {
        try {
            w d = fVar.d();
            d.getClass();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            new k2(byteArrayOutputStream).a(d);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    public b0(boolean z, f[] fVarArr) {
        this.f4431a = fVarArr;
        if (!z && fVarArr.length >= 2) {
            fVarArr = null;
        }
        this.b = fVarArr;
    }

    public b0(f[] fVarArr, f[] fVarArr2) {
        this.f4431a = fVarArr;
        this.b = fVarArr2;
    }

    public static boolean a(byte[] bArr, byte[] bArr2) {
        int i = bArr[0] & 223;
        int i2 = bArr2[0] & 223;
        if (i != i2) {
            return i < i2;
        }
        int min = Math.min(bArr.length, bArr2.length) - 1;
        for (int i3 = 1; i3 < min; i3++) {
            byte b = bArr[i3];
            byte b2 = bArr2[i3];
            if (b != b2) {
                return (b & 255) < (b2 & 255);
            }
        }
        return (bArr[min] & 255) <= (bArr2[min] & 255);
    }
}
