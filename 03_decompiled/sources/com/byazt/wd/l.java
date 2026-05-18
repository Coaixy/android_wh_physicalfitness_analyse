package com.byazt.wd;

import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

@com.byazt.od.st(st = {0, 1, 960, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class l {
    public static l st(X509TrustManager x509TrustManager) {
        return com.byazt.wt.eb.ix().st(x509TrustManager);
    }

    public abstract List<Certificate> st(List<Certificate> list, String str) throws SSLPeerUnverifiedException;
}
