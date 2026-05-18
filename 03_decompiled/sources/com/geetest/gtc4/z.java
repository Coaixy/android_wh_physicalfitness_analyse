package com.geetest.gtc4;

import java.util.Iterator;
import okhttp3.HttpUrl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class z extends w implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public f[] f4548a;

    public z() {
        this.f4548a = g.d;
    }

    public f a(int i) {
        return this.f4548a[i];
    }

    @Override // com.geetest.gtc4.w
    public final boolean f() {
        return true;
    }

    @Override // com.geetest.gtc4.w
    public w g() {
        return new m2(this.f4548a);
    }

    @Override // com.geetest.gtc4.w
    public w h() {
        return new z2(this.f4548a);
    }

    @Override // com.geetest.gtc4.w
    public int hashCode() {
        int length = this.f4548a.length;
        int i = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i;
            }
            i = (i * 257) ^ this.f4548a[length].d().hashCode();
        }
    }

    public final b[] i() {
        f fVar;
        int k = k();
        b[] bVarArr = new b[k];
        for (int i = 0; i < k; i++) {
            f fVar2 = this.f4548a[i];
            if (fVar2 == null || (fVar2 instanceof b)) {
                fVar = fVar2;
            } else {
                fVar = fVar2.d();
                if (!(fVar instanceof b)) {
                    throw new IllegalArgumentException("illegal object in getInstance: ".concat(fVar2.getClass().getName()));
                }
            }
            bVarArr[i] = (b) fVar;
        }
        return bVarArr;
    }

    public Iterator iterator() {
        return new n0(this.f4548a);
    }

    public final s[] j() {
        f fVar;
        int k = k();
        s[] sVarArr = new s[k];
        for (int i = 0; i < k; i++) {
            f fVar2 = this.f4548a[i];
            if (fVar2 == null || (fVar2 instanceof s)) {
                fVar = fVar2;
            } else {
                fVar = fVar2.d();
                if (!(fVar instanceof s)) {
                    throw new IllegalArgumentException("illegal object in getInstance: ".concat(fVar2.getClass().getName()));
                }
            }
            sVarArr[i] = (s) fVar;
        }
        return sVarArr;
    }

    public int k() {
        return this.f4548a.length;
    }

    public abstract b l();

    public abstract s m();

    public final String toString() {
        int k = k();
        if (k == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuffer stringBuffer = new StringBuffer("[");
        int i = 0;
        while (true) {
            stringBuffer.append(this.f4548a[i]);
            i++;
            if (i >= k) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    @Override // com.geetest.gtc4.w
    public final boolean a(w wVar) {
        if (!(wVar instanceof z)) {
            return false;
        }
        z zVar = (z) wVar;
        int k = k();
        if (zVar.k() != k) {
            return false;
        }
        for (int i = 0; i < k; i++) {
            w d = this.f4548a[i].d();
            w d2 = zVar.f4548a[i].d();
            if (d != d2 && !d.a(d2)) {
                return false;
            }
        }
        return true;
    }

    public z(w wVar) {
        if (wVar != null) {
            this.f4548a = new f[]{wVar};
            return;
        }
        throw new NullPointerException("'element' cannot be null");
    }

    public z(g gVar) {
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
            this.f4548a = fVarArr;
            return;
        }
        throw new NullPointerException("'elementVector' cannot be null");
    }

    public z(f[] fVarArr) {
        this.f4548a = fVarArr;
    }
}
