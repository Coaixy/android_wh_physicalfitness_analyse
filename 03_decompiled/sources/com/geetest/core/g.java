package com.geetest.core;

import java.io.IOException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class g extends h {
    public int h;

    public g(X509Certificate x509Certificate) throws CertificateParsingException {
        super(x509Certificate);
        r0 c = c(x509Certificate);
        this.f4310a = c.c(c.a(0));
        this.h = c.c(c.a(1));
        this.b = c.c(c.a(2));
        this.c = c.c(c.a(3));
        this.d = c.b(c.a(4));
        this.e = c.b(c.a(5));
        this.f = new n(c.a(6));
        this.g = new n(c.a(7));
    }

    @Override // com.geetest.core.h
    public int a() {
        return this.h;
    }

    @Override // com.geetest.core.h
    public p b() {
        p pVar = this.g.s;
        return pVar != null ? pVar : this.f.s;
    }

    public r0 c(X509Certificate x509Certificate) throws CertificateParsingException {
        byte[] extensionValue = x509Certificate.getExtensionValue("1.3.6.1.4.1.11129.2.1.17");
        if (extensionValue == null || extensionValue.length == 0) {
            throw new CertificateParsingException("Did not find extension with OID 1.3.6.1.4.1.11129.2.1.17");
        }
        try {
            d0 d0Var = new d0(extensionValue);
            try {
                r0 a2 = c.a(d0Var);
                d0Var.close();
                return a2;
            } finally {
            }
        } catch (IOException e) {
            throw new CertificateParsingException("Failed to parse SEQUENCE", e);
        }
    }
}
