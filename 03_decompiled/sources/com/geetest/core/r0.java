package com.geetest.core;

import java.io.IOException;
import java.util.Iterator;
import okhttp3.HttpUrl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class r0 extends o0 implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public u[] f4366a;

    public class a implements s0 {

        /* renamed from: a, reason: collision with root package name */
        public int f4367a = 0;
        public final /* synthetic */ int b;

        public a(int i) {
            this.b = i;
        }

        @Override // com.geetest.core.a3
        public o0 b() {
            return r0.this;
        }

        @Override // com.geetest.core.u
        public o0 d() {
            return r0.this;
        }

        public u f() throws IOException {
            int i = this.b;
            int i2 = this.f4367a;
            if (i == i2) {
                return null;
            }
            u[] uVarArr = r0.this.f4366a;
            this.f4367a = i2 + 1;
            u uVar = uVarArr[i2];
            if (uVar instanceof r0) {
                r0 r0Var = (r0) uVar;
                return r0Var.new a(r0Var.m());
            }
            if (!(uVar instanceof v0)) {
                return uVar;
            }
            v0 v0Var = (v0) uVar;
            return new u0(v0Var, v0Var.f4382a.length);
        }
    }

    public r0() {
        this.f4366a = v.d;
    }

    public u a(int i) {
        return this.f4366a[i];
    }

    @Override // com.geetest.core.o0
    public boolean g() {
        return true;
    }

    @Override // com.geetest.core.o0
    public o0 h() {
        return new g2(this.f4366a, false);
    }

    @Override // com.geetest.core.h0
    public int hashCode() {
        int length = this.f4366a.length;
        int i = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i;
            }
            i = (i * 257) ^ this.f4366a[length].d().hashCode();
        }
    }

    @Override // com.geetest.core.o0
    public o0 i() {
        return new t2(this.f4366a, false);
    }

    public Iterator<u> iterator() {
        return new e3(this.f4366a);
    }

    public AbstractC1259r[] j() {
        u uVar;
        int m = m();
        AbstractC1259r[] abstractC1259rArr = new AbstractC1259r[m];
        for (int i = 0; i < m; i++) {
            u uVar2 = this.f4366a[i];
            if (uVar2 == null || (uVar2 instanceof AbstractC1259r)) {
                uVar = uVar2;
            } else {
                uVar = uVar2.d();
                if (!(uVar instanceof AbstractC1259r)) {
                    throw new IllegalArgumentException("illegal object in getInstance: " + uVar2.getClass().getName());
                }
            }
            abstractC1259rArr[i] = (AbstractC1259r) uVar;
        }
        return abstractC1259rArr;
    }

    public k0[] k() {
        u uVar;
        int m = m();
        k0[] k0VarArr = new k0[m];
        for (int i = 0; i < m; i++) {
            u uVar2 = this.f4366a[i];
            if (uVar2 == null || (uVar2 instanceof k0)) {
                uVar = uVar2;
            } else {
                uVar = uVar2.d();
                if (!(uVar instanceof k0)) {
                    throw new IllegalArgumentException("illegal object in getInstance: " + uVar2.getClass().getName());
                }
            }
            k0VarArr[i] = (k0) uVar;
        }
        return k0VarArr;
    }

    public s0 l() {
        return new a(m());
    }

    public int m() {
        return this.f4366a.length;
    }

    public abstract AbstractC1259r n();

    public abstract k0 o();

    public String toString() {
        int m = m();
        if (m == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('[');
        int i = 0;
        while (true) {
            stringBuffer.append(this.f4366a[i]);
            i++;
            if (i >= m) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    @Override // com.geetest.core.o0
    public boolean a(o0 o0Var) {
        if (!(o0Var instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) o0Var;
        int m = m();
        if (r0Var.m() != m) {
            return false;
        }
        for (int i = 0; i < m; i++) {
            o0 d = this.f4366a[i].d();
            o0 d2 = r0Var.f4366a[i].d();
            if (d != d2 && !d.a(d2)) {
                return false;
            }
        }
        return true;
    }

    public r0(u uVar) {
        if (uVar != null) {
            this.f4366a = new u[]{uVar};
            return;
        }
        throw new NullPointerException("'element' cannot be null");
    }

    public r0(v vVar) {
        if (vVar != null) {
            this.f4366a = vVar.c();
            return;
        }
        throw new NullPointerException("'elementVector' cannot be null");
    }

    public r0(u[] uVarArr, boolean z) {
        this.f4366a = z ? v.a(uVarArr) : uVarArr;
    }
}
