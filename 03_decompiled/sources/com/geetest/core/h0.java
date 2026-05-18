package com.geetest.core;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class h0 implements u {
    public byte[] a(String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        o0 d = d();
        d.getClass();
        (str.equals("DER") ? new e2(byteArrayOutputStream) : str.equals("DL") ? new s2(byteArrayOutputStream) : new m0(byteArrayOutputStream)).a(d, true);
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.geetest.core.u
    public abstract o0 d();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            return d().b(((u) obj).d());
        }
        return false;
    }

    public byte[] f() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((o0) this).a(new m0(byteArrayOutputStream), true);
        return byteArrayOutputStream.toByteArray();
    }

    public int hashCode() {
        return d().hashCode();
    }
}
