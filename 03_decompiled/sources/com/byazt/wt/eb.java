package com.byazt.wt;

import com.byazt.gq.p;
import com.byazt.gq.x;
import com.byazt.hd.ax;
import com.byazt.wd.re;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

@com.byazt.od.st(st = {0, 1, 916, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static final eb st = st();
    public static final Logger ix = Logger.getLogger(p.class.getName());

    public void ix(SSLSocket sSLSocket) {
    }

    public String l() {
        return "OkHttp";
    }

    public String st(SSLSocket sSLSocket) {
        return null;
    }

    public boolean ix(String str) {
        return true;
    }

    public void st(SSLSocket sSLSocket, String str, List<x> list) {
    }

    public static eb ix() {
        return st;
    }

    public void st(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    public static byte[] ix(List<x> list) {
        com.byazt.iq.l lVar = new com.byazt.iq.l();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            x xVar = list.get(i);
            if (xVar != x.HTTP_1_0) {
                lVar.lg(xVar.toString().length());
                lVar.ix(xVar.toString());
            }
        }
        try {
            return lVar.iy();
        } catch (IOException e) {
            ax.st(e);
            return null;
        }
    }

    public void st(int i, String str, Throwable th) {
        ix.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public Object st(String str) {
        if (ix.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public void st(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        st(5, str, (Throwable) obj);
    }

    public static List<String> st(List<x> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            x xVar = list.get(i);
            if (xVar != x.HTTP_1_0) {
                arrayList.add(xVar.toString());
            }
        }
        return arrayList;
    }

    public re ix(X509TrustManager x509TrustManager) {
        return new com.byazt.wd.ix(x509TrustManager.getAcceptedIssuers());
    }

    public com.byazt.wd.l st(X509TrustManager x509TrustManager) {
        return new com.byazt.wd.st(ix(x509TrustManager));
    }

    private static eb st() {
        eb st2 = st.st();
        if (st2 != null) {
            return st2;
        }
        ix st3 = ix.st();
        if (st3 != null) {
            return st3;
        }
        eb st4 = l.st();
        return st4 != null ? st4 : new eb();
    }
}
