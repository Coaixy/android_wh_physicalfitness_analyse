package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class t extends o0 {
    public static final t b = new t((byte) 0);
    public static final t c = new t((byte) -1);

    /* renamed from: a, reason: collision with root package name */
    public final byte f4373a;

    public t(byte b2) {
        this.f4373a = b2;
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) {
        return m0.a(z, 1);
    }

    @Override // com.geetest.core.o0
    public boolean g() {
        return false;
    }

    @Override // com.geetest.core.o0
    public o0 h() {
        return j() ? c : b;
    }

    @Override // com.geetest.core.h0
    public int hashCode() {
        return j() ? 1 : 0;
    }

    public boolean j() {
        return this.f4373a != 0;
    }

    public String toString() {
        return j() ? "TRUE" : "FALSE";
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        byte b2 = this.f4373a;
        m0Var.b(z, 1);
        m0Var.c(1);
        m0Var.f4343a.write(b2);
    }

    @Override // com.geetest.core.o0
    public boolean a(o0 o0Var) {
        return (o0Var instanceof t) && j() == ((t) o0Var).j();
    }

    public static t a(byte[] bArr) {
        if (bArr.length == 1) {
            byte b2 = bArr[0];
            if (b2 == -1) {
                return c;
            }
            if (b2 != 0) {
                return new t(b2);
            }
            return b;
        }
        throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
    }
}
