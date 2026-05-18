package com.byazt.gq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

@com.byazt.od.st(st = {0, 1, 277, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class mi {
    public static final mi st = new st().st();
    public final Set<ix> ix;
    public final com.byazt.wd.l l;

    @com.byazt.od.st(st = {0, 1, 277, 875})
    public static final class ix {
        public final String ix;
        public final com.byazt.iq.re k;
        public final String l;
        public final String st;

        public boolean equals(Object obj) {
            if (!(obj instanceof ix)) {
                return false;
            }
            ix ixVar = (ix) obj;
            return this.st.equals(ixVar.st) && this.l.equals(ixVar.l) && this.k.equals(ixVar.k);
        }

        public int hashCode() {
            return ((((this.st.hashCode() + 527) * 31) + this.l.hashCode()) * 31) + this.k.hashCode();
        }

        public boolean st(String str) {
            if (!this.st.startsWith("*.")) {
                return str.equals(this.ix);
            }
            int indexOf = str.indexOf(46);
            if ((str.length() - indexOf) - 1 != this.ix.length()) {
                return false;
            }
            String str2 = this.ix;
            return str.regionMatches(false, indexOf + 1, str2, 0, str2.length());
        }

        public String toString() {
            return this.l + this.k.ix();
        }
    }

    @com.byazt.od.st(st = {0, 1, 277, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE})
    public static final class st {
        public final List<ix> st = new ArrayList();

        public mi st() {
            return new mi(new LinkedHashSet(this.st), null);
        }
    }

    public mi(Set<ix> set, com.byazt.wd.l lVar) {
        this.ix = set;
        this.l = lVar;
    }

    public static com.byazt.iq.re ix(X509Certificate x509Certificate) {
        return com.byazt.iq.re.st(x509Certificate.getPublicKey().getEncoded()).k();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mi)) {
            return false;
        }
        mi miVar = (mi) obj;
        return com.byazt.jj.l.st(this.l, miVar.l) && this.ix.equals(miVar.ix);
    }

    public int hashCode() {
        com.byazt.wd.l lVar = this.l;
        return ((lVar != null ? lVar.hashCode() : 0) * 31) + this.ix.hashCode();
    }

    public void st(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List<ix> st2 = st(str);
        if (st2.isEmpty()) {
            return;
        }
        com.byazt.wd.l lVar = this.l;
        if (lVar != null) {
            list = lVar.st(list, str);
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i);
            int size2 = st2.size();
            com.byazt.iq.re reVar = null;
            com.byazt.iq.re reVar2 = null;
            for (int i2 = 0; i2 < size2; i2++) {
                ix ixVar = st2.get(i2);
                if (ixVar.l.equals("sha256/")) {
                    if (reVar == null) {
                        reVar = ix(x509Certificate);
                    }
                    if (ixVar.k.equals(reVar)) {
                        return;
                    }
                } else {
                    if (!ixVar.l.equals("sha1/")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + ixVar.l);
                    }
                    if (reVar2 == null) {
                        reVar2 = st(x509Certificate);
                    }
                    if (ixVar.k.equals(reVar2)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        int size3 = list.size();
        for (int i3 = 0; i3 < size3; i3++) {
            X509Certificate x509Certificate2 = (X509Certificate) list.get(i3);
            sb.append("\n    ");
            sb.append(st((Certificate) x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        int size4 = st2.size();
        for (int i4 = 0; i4 < size4; i4++) {
            ix ixVar2 = st2.get(i4);
            sb.append("\n    ");
            sb.append(ixVar2);
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    public List<ix> st(String str) {
        List<ix> emptyList = Collections.emptyList();
        for (ix ixVar : this.ix) {
            if (ixVar.st(str)) {
                if (emptyList.isEmpty()) {
                    emptyList = new ArrayList<>();
                }
                emptyList.add(ixVar);
            }
        }
        return emptyList;
    }

    public mi st(com.byazt.wd.l lVar) {
        return com.byazt.jj.l.st(this.l, lVar) ? this : new mi(this.ix, lVar);
    }

    public static String st(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return "sha256/" + ix((X509Certificate) certificate).ix();
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }

    public static com.byazt.iq.re st(X509Certificate x509Certificate) {
        return com.byazt.iq.re.st(x509Certificate.getPublicKey().getEncoded()).l();
    }
}
