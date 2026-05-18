package com.byazt.alo;

import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Arrays;

@com.byazt.od.st(st = {0, 1, 212, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class e extends f {
    public int ix;
    public final byte[] st;

    public e(X509Certificate x509Certificate, byte[] bArr) {
        super(x509Certificate);
        this.ix = -1;
        this.st = bArr;
    }

    @Override // java.security.cert.Certificate
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        try {
            return Arrays.equals(getEncoded(), ((e) obj).getEncoded());
        } catch (CertificateEncodingException unused) {
            return false;
        }
    }

    @Override // com.byazt.alo.f, java.security.cert.Certificate
    public byte[] getEncoded() throws CertificateEncodingException {
        return this.st;
    }

    @Override // java.security.cert.Certificate
    public int hashCode() {
        if (this.ix == -1) {
            try {
                this.ix = Arrays.hashCode(getEncoded());
            } catch (CertificateEncodingException unused) {
                this.ix = 0;
            }
        }
        return this.ix;
    }
}
