package com.byazt.gq;

import com.tencent.smtt.sdk.TbsListener;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

@com.byazt.od.st(st = {0, 1, 277, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class iy {
    public final dm ix;
    public final List<Certificate> k;
    public final List<Certificate> l;
    public final mp st;

    private iy(mp mpVar, dm dmVar, List<Certificate> list, List<Certificate> list2) {
        this.st = mpVar;
        this.ix = dmVar;
        this.l = list;
        this.k = list2;
    }

    public static iy st(SSLSession sSLSession) {
        String str;
        Certificate[] certificateArr = null;
        try {
            str = sSLSession.getCipherSuite();
        } catch (Exception unused) {
            str = null;
        }
        if (str == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        dm st = dm.st(str);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        mp st2 = mp.st(protocol);
        try {
            certificateArr = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused2) {
        }
        List st3 = certificateArr != null ? com.byazt.jj.l.st(certificateArr) : Collections.emptyList();
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new iy(st2, st, st3, localCertificates != null ? com.byazt.jj.l.st(localCertificates) : Collections.emptyList());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof iy)) {
            return false;
        }
        iy iyVar = (iy) obj;
        return this.st.equals(iyVar.st) && this.ix.equals(iyVar.ix) && this.l.equals(iyVar.l) && this.k.equals(iyVar.k);
    }

    public int hashCode() {
        return ((((((this.st.hashCode() + 527) * 31) + this.ix.hashCode()) * 31) + this.l.hashCode()) * 31) + this.k.hashCode();
    }

    public dm ix() {
        return this.ix;
    }

    public List<Certificate> k() {
        return this.k;
    }

    public List<Certificate> l() {
        return this.l;
    }

    public mp st() {
        return this.st;
    }
}
