package com.geetest.gtc4;

import java.io.UnsupportedEncodingException;
import java.security.cert.CertificateParsingException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class y0 implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final String f4544a;
    public final long b;

    public y0(f fVar) {
        if (!(fVar instanceof z)) {
            throw new CertificateParsingException("Expected sequence for AttestationPackageInfo, found ".concat(fVar.getClass().getName()));
        }
        z zVar = (z) fVar;
        try {
            this.f4544a = q0.d(zVar.a(0));
            this.b = q0.c(zVar.a(1)).longValue();
        } catch (UnsupportedEncodingException e) {
            throw new CertificateParsingException("Converting octet stream to String triggered an UnsupportedEncodingException", e);
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        y0 y0Var = (y0) obj;
        int compareTo = this.f4544a.compareTo(y0Var.f4544a);
        return compareTo != 0 ? compareTo : Long.compare(this.b, y0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y0) {
            y0 y0Var = (y0) obj;
            int compareTo = this.f4544a.compareTo(y0Var.f4544a);
            if (compareTo == 0) {
                compareTo = Long.compare(this.b, y0Var.b);
            }
            if (compareTo == 0) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return this.f4544a + " (version code " + this.b + ")\n";
    }
}
