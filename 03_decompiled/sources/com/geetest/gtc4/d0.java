package com.geetest.gtc4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class d0 extends w implements i5 {

    /* renamed from: a, reason: collision with root package name */
    public final int f4442a;
    public final int b;
    public final int c;
    public final f d;

    public d0(boolean z, int i, f fVar) {
        this(z ? 1 : 2, 128, i, fVar);
    }

    @Override // com.geetest.gtc4.w
    public final boolean a(w wVar) {
        if (!(wVar instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) wVar;
        if (this.c != d0Var.c || this.b != d0Var.b) {
            return false;
        }
        if (this.f4442a != d0Var.f4442a && i() != d0Var.i()) {
            return false;
        }
        w d = this.d.d();
        w d2 = d0Var.d.d();
        if (d == d2) {
            return true;
        }
        if (i()) {
            return d.a(d2);
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            a(new u(byteArrayOutputStream), true);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            d0Var.a(new u(byteArrayOutputStream2), true);
            return Arrays.equals(byteArray, byteArrayOutputStream2.toByteArray());
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // com.geetest.gtc4.i5
    public final w b() {
        return this;
    }

    public abstract z c(w wVar);

    @Override // com.geetest.gtc4.w
    public w g() {
        return new p2(this.f4442a, this.b, this.c, this.d);
    }

    @Override // com.geetest.gtc4.w
    public w h() {
        return new d3(this.f4442a, this.b, this.c, this.d);
    }

    @Override // com.geetest.gtc4.w
    public final int hashCode() {
        return (((this.b * 7919) ^ this.c) ^ (i() ? 15 : 240)) ^ this.d.d().hashCode();
    }

    public final boolean i() {
        int i = this.f4442a;
        return i == 1 || i == 3;
    }

    public final String toString() {
        return g0.a(this.b, this.c) + this.d;
    }

    public d0(int i, int i2, int i3, f fVar) {
        if (fVar == null) {
            throw new NullPointerException("'obj' cannot be null");
        }
        if (i2 == 0 || (i2 & 192) != i2) {
            throw new IllegalArgumentException("invalid tag class: " + i2);
        }
        this.f4442a = i;
        this.b = i2;
        this.c = i3;
        this.d = fVar;
    }
}
