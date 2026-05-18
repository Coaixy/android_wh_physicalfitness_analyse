package com.byazt.jg;

import com.byazt.gq.v;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;

@com.byazt.od.st(st = {0, 1, 742, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class ix {
    public int ix = 0;
    public boolean k;
    public boolean l;
    public final List<v> st;

    public ix(List<v> list) {
        this.st = list;
    }

    private boolean ix(SSLSocket sSLSocket) {
        for (int i = this.ix; i < this.st.size(); i++) {
            if (this.st.get(i).st(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public v st(SSLSocket sSLSocket) throws IOException {
        v vVar;
        int i = this.ix;
        int size = this.st.size();
        while (true) {
            if (i >= size) {
                vVar = null;
                break;
            }
            vVar = this.st.get(i);
            if (vVar.st(sSLSocket)) {
                this.ix = i + 1;
                break;
            }
            i++;
        }
        if (vVar != null) {
            this.l = ix(sSLSocket);
            com.byazt.jj.st.st.st(vVar, sSLSocket, this.k);
            return vVar;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.k + ", modes=" + this.st + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    public boolean st(IOException iOException) {
        this.k = true;
        if (!this.l || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        boolean z = iOException instanceof SSLHandshakeException;
        if ((z && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        return z || (iOException instanceof SSLProtocolException);
    }
}
