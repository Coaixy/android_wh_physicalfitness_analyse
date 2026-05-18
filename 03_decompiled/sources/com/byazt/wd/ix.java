package com.byazt.wd;

import java.security.cert.X509Certificate;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

@com.byazt.od.st(st = {0, 1, 960, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class ix implements re {
    public final Map<X500Principal, Set<X509Certificate>> st = new LinkedHashMap();

    public ix(X509Certificate... x509CertificateArr) {
        for (X509Certificate x509Certificate : x509CertificateArr) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            Set<X509Certificate> set = this.st.get(subjectX500Principal);
            if (set == null) {
                set = new LinkedHashSet<>(1);
                this.st.put(subjectX500Principal, set);
            }
            set.add(x509Certificate);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof ix) && ((ix) obj).st.equals(this.st);
    }

    public int hashCode() {
        return this.st.hashCode();
    }

    @Override // com.byazt.wd.re
    public X509Certificate st(X509Certificate x509Certificate) {
        Set<X509Certificate> set = this.st.get(x509Certificate.getIssuerX500Principal());
        if (set == null) {
            return null;
        }
        for (X509Certificate x509Certificate2 : set) {
            try {
                x509Certificate.verify(x509Certificate2.getPublicKey());
                return x509Certificate2;
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
