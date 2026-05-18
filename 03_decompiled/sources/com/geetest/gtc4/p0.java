package com.geetest.gtc4;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class p0 extends t0 {
    public final int h;

    public p0(X509Certificate x509Certificate) {
        super(x509Certificate);
        byte[] extensionValue = x509Certificate.getExtensionValue("1.3.6.1.4.1.11129.2.1.17");
        if (extensionValue == null || extensionValue.length == 0) {
            throw new CertificateParsingException("Did not find extension with OID 1.3.6.1.4.1.11129.2.1.17");
        }
        z b = q0.b(extensionValue);
        this.f4519a = q0.b(b.a(0));
        this.h = q0.b(b.a(1));
        this.b = q0.b(b.a(2));
        this.c = q0.b(b.a(3));
        this.d = q0.a(b.a(4));
        this.e = q0.a(b.a(5));
        this.f = new a1(b.a(6));
        this.g = new a1(b.a(7));
    }

    @Override // com.geetest.gtc4.t0
    public final int a() {
        return this.h;
    }

    @Override // com.geetest.gtc4.t0
    public final r6 b() {
        r6 r6Var = this.g.s;
        return r6Var != null ? r6Var : this.f.s;
    }
}
