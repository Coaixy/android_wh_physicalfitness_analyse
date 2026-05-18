package com.geetest.core;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class c3 extends r0 {
    public byte[] b;

    public c3(byte[] bArr) throws IOException {
        this.b = bArr;
    }

    @Override // com.geetest.core.r0
    public u a(int i) {
        p();
        return this.f4366a[i];
    }

    @Override // com.geetest.core.r0, com.geetest.core.o0
    public o0 h() {
        p();
        return super.h();
    }

    @Override // com.geetest.core.r0, com.geetest.core.h0
    public int hashCode() {
        p();
        return super.hashCode();
    }

    @Override // com.geetest.core.r0, com.geetest.core.o0
    public o0 i() {
        p();
        return super.i();
    }

    @Override // com.geetest.core.r0, java.lang.Iterable
    public Iterator<u> iterator() {
        p();
        return super.iterator();
    }

    @Override // com.geetest.core.r0
    public int m() {
        p();
        return this.f4366a.length;
    }

    @Override // com.geetest.core.r0
    public AbstractC1259r n() {
        p();
        return ((r0) super.i()).n();
    }

    @Override // com.geetest.core.r0
    public k0 o() {
        p();
        return ((r0) super.i()).o();
    }

    public final synchronized void p() {
        if (this.b != null) {
            byte[] bArr = this.b;
            d0 d0Var = new d0(new ByteArrayInputStream(bArr), bArr.length, true);
            try {
                v b = d0Var.b();
                d0Var.close();
                this.f4366a = b.c();
                this.b = null;
            } catch (IOException e) {
                throw new n0("malformed ASN.1: " + e, e);
            }
        }
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        byte[] bArr;
        synchronized (this) {
            bArr = this.b;
        }
        if (bArr != null) {
            m0Var.a(z, 48, bArr);
        } else {
            super.i().a(m0Var, z);
        }
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) throws IOException {
        byte[] bArr;
        synchronized (this) {
            bArr = this.b;
        }
        if (bArr != null) {
            return m0.a(z, bArr.length);
        }
        return m0.a(z, ((t2) super.i()).p());
    }
}
