package com.geetest.core;

import java.io.IOException;
import java.util.Iterator;
import okhttp3.HttpUrl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class v0 extends o0 implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public final u[] f4382a;
    public u[] b;

    public v0() {
        u[] uVarArr = v.d;
        this.f4382a = uVarArr;
        this.b = uVarArr;
    }

    @Override // com.geetest.core.o0
    public boolean a(o0 o0Var) {
        if (!(o0Var instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) o0Var;
        int length = this.f4382a.length;
        if (v0Var.f4382a.length != length) {
            return false;
        }
        h2 h2Var = (h2) h();
        h2 h2Var2 = (h2) v0Var.h();
        for (int i = 0; i < length; i++) {
            o0 d = h2Var.f4382a[i].d();
            o0 d2 = h2Var2.f4382a[i].d();
            if (d != d2 && !d.a(d2)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.geetest.core.o0
    public boolean g() {
        return true;
    }

    @Override // com.geetest.core.o0
    public o0 h() {
        if (this.b == null) {
            u[] uVarArr = (u[]) this.f4382a.clone();
            this.b = uVarArr;
            a(uVarArr);
        }
        return new h2(true, this.b);
    }

    @Override // com.geetest.core.h0
    public int hashCode() {
        int length = this.f4382a.length;
        int i = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i;
            }
            i += this.f4382a[length].d().hashCode();
        }
    }

    @Override // com.geetest.core.o0
    public o0 i() {
        return new v2(this.f4382a, this.b);
    }

    @Override // java.lang.Iterable
    public Iterator<u> iterator() {
        u[] uVarArr = this.f4382a;
        return new e3(uVarArr.length < 1 ? v.d : (u[]) uVarArr.clone());
    }

    public String toString() {
        int length = this.f4382a.length;
        if (length == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('[');
        int i = 0;
        while (true) {
            stringBuffer.append(this.f4382a[i]);
            i++;
            if (i >= length) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    public v0(v vVar, boolean z) {
        u[] c;
        if (vVar != null) {
            if (z && vVar.b() >= 2) {
                c = vVar.a();
                a(c);
            } else {
                c = vVar.c();
            }
            this.f4382a = c;
            if (!z && c.length >= 2) {
                c = null;
            }
            this.b = c;
            return;
        }
        throw new NullPointerException("'elementVector' cannot be null");
    }

    public static byte[] a(u uVar) {
        try {
            return uVar.d().a("DER");
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    public v0(boolean z, u[] uVarArr) {
        this.f4382a = uVarArr;
        if (!z && uVarArr.length >= 2) {
            uVarArr = null;
        }
        this.b = uVarArr;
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

    public v0(u[] uVarArr, u[] uVarArr2) {
        this.f4382a = uVarArr;
        this.b = uVarArr2;
    }

    public static void a(u[] uVarArr) {
        int i;
        int length = uVarArr.length;
        if (length < 2) {
            return;
        }
        u uVar = uVarArr[0];
        u uVar2 = uVarArr[1];
        byte[] a2 = a(uVar);
        byte[] a3 = a(uVar2);
        if (!a(a3, a2)) {
            uVar2 = uVar;
            uVar = uVar2;
            a3 = a2;
            a2 = a3;
        }
        for (int i2 = 2; i2 < length; i2++) {
            u uVar3 = uVarArr[i2];
            byte[] a4 = a(uVar3);
            if (a(a2, a4)) {
                uVarArr[i2 - 2] = uVar2;
                uVar2 = uVar;
                a3 = a2;
                uVar = uVar3;
                a2 = a4;
            } else if (a(a3, a4)) {
                uVarArr[i2 - 2] = uVar2;
                uVar2 = uVar3;
                a3 = a4;
            } else {
                int i3 = i2 - 1;
                while (true) {
                    i = i3 - 1;
                    if (i <= 0) {
                        break;
                    }
                    u uVar4 = uVarArr[i3 - 2];
                    if (a(a(uVar4), a4)) {
                        break;
                    }
                    uVarArr[i] = uVar4;
                    i3 = i;
                }
                uVarArr[i] = uVar3;
            }
        }
        uVarArr[length - 2] = uVar2;
        uVarArr[length - 1] = uVar;
    }
}
