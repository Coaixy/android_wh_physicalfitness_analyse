package com.byazt.wt;

import android.net.ssl.SSLSockets;
import android.os.Build;
import android.util.Log;
import com.acse.ottn.p3;
import com.byazt.gq.x;
import com.byazt.hd.ax;
import com.byazt.wd.re;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SNIHostName;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

@com.byazt.od.st(st = {0, 1, 916, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends eb {
    public final k<Socket> eb;
    public final k<Socket> ix;
    public final k<Socket> k;
    public final k<Socket> l;
    public final l re = l.st();
    public final Class<?> st;

    @com.byazt.od.st(st = {0, 1, 916, 100})
    public static final class ix implements re {
        public final Method ix;
        public final X509TrustManager st;

        public ix(X509TrustManager x509TrustManager, Method method) {
            this.ix = method;
            this.st = x509TrustManager;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ix)) {
                return false;
            }
            ix ixVar = (ix) obj;
            return this.st.equals(ixVar.st) && this.ix.equals(ixVar.ix);
        }

        public int hashCode() {
            return this.st.hashCode() + (this.ix.hashCode() * 31);
        }

        @Override // com.byazt.wd.re
        public X509Certificate st(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.ix.invoke(this.st, x509Certificate);
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
            } catch (IllegalAccessException e) {
                throw com.byazt.jj.l.st("unable to get issues and signature", (Exception) e);
            } catch (InvocationTargetException unused) {
            }
            return null;
        }
    }

    @com.byazt.od.st(st = {0, 1, 916, 230})
    /* renamed from: com.byazt.wt.st$st, reason: collision with other inner class name */
    public static final class C0305st extends com.byazt.wd.l {
        public final Method ix;
        public final Object st;

        public C0305st(Object obj, Method method) {
            this.st = obj;
            this.ix = method;
        }

        public boolean equals(Object obj) {
            return obj instanceof C0305st;
        }

        public int hashCode() {
            return 0;
        }

        @Override // com.byazt.wd.l
        public List<Certificate> st(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
            try {
                return (List) this.ix.invoke(this.st, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
                sSLPeerUnverifiedException.initCause(e2);
                throw sSLPeerUnverifiedException;
            }
        }
    }

    public st(Class<?> cls, k<Socket> kVar, k<Socket> kVar2, k<Socket> kVar3, k<Socket> kVar4) {
        this.st = cls;
        this.ix = kVar;
        this.l = kVar2;
        this.k = kVar3;
        this.eb = kVar4;
    }

    private static boolean k() {
        if (Security.getProvider("GMSCore_OpenSSL") != null) {
            return true;
        }
        try {
            Class.forName("android.net.Network");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // com.byazt.wt.eb
    public boolean ix(String str) {
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return st(str, cls, cls.getMethod("getInstance", null).invoke(null, null));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.ix(str);
        } catch (IllegalAccessException e) {
            e = e;
            throw com.byazt.jj.l.st("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e2) {
            e = e2;
            throw com.byazt.jj.l.st("unable to determine cleartext support", e);
        } catch (NoClassDefFoundError unused2) {
            return false;
        } catch (InvocationTargetException e3) {
            e = e3;
            throw com.byazt.jj.l.st("unable to determine cleartext support", e);
        }
    }

    @Override // com.byazt.wt.eb
    public void st(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (AssertionError e) {
            if (!com.byazt.jj.l.st(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e2;
            }
            IOException iOException = new IOException("Exception in connect");
            iOException.initCause(e2);
            throw iOException;
        } catch (SecurityException e3) {
            IOException iOException2 = new IOException("Exception in connect");
            iOException2.initCause(e3);
            throw iOException2;
        } catch (Exception unused) {
        }
    }

    @com.byazt.od.st(st = {0, 1, 916, 69})
    public static final class l {
        public final Method ix;
        public final Method l;
        public final Method st;

        public l(Method method, Method method2, Method method3) {
            this.st = method;
            this.ix = method2;
            this.l = method3;
        }

        public Object st(String str) {
            Method method = this.st;
            if (method != null) {
                try {
                    Object invoke = method.invoke(null, null);
                    this.ix.invoke(invoke, str);
                    return invoke;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        public boolean st(Object obj) {
            if (obj != null) {
                try {
                    this.l.invoke(obj, null);
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }

        public static l st() {
            Method method;
            Method method2;
            Method method3 = null;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                Method method4 = cls.getMethod(p3.f, null);
                method2 = cls.getMethod("open", String.class);
                method = cls.getMethod("warnIfOpen", null);
                method3 = method4;
            } catch (Exception unused) {
                method = null;
                method2 = null;
            }
            return new l(method3, method2, method);
        }
    }

    private boolean ix(String str, Class<?> cls, Object obj) throws InvocationTargetException, IllegalAccessException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", null).invoke(obj, null)).booleanValue();
        } catch (NoSuchMethodException unused) {
            return super.ix(str);
        }
    }

    @Override // com.byazt.wt.eb
    public re ix(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new ix(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.ix(x509TrustManager);
        }
    }

    @Override // com.byazt.wt.eb
    public void st(SSLSocket sSLSocket, String str, List<x> list) {
        if (str != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                try {
                    SSLSockets.setUseSessionTickets(sSLSocket, true);
                    SNIHostName sNIHostName = new SNIHostName(str);
                    SSLParameters sSLParameters = sSLSocket.getSSLParameters();
                    sSLParameters.setServerNames(Collections.singletonList(sNIHostName));
                    sSLSocket.setSSLParameters(sSLParameters);
                } catch (Throwable unused) {
                }
            } else {
                this.ix.ix(sSLSocket, Boolean.TRUE);
                this.l.ix(sSLSocket, str);
            }
        }
        k<Socket> kVar = this.eb;
        if (kVar == null || !kVar.st((k<Socket>) sSLSocket)) {
            return;
        }
        this.eb.k(sSLSocket, eb.ix(list));
    }

    @Override // com.byazt.wt.eb
    public String st(SSLSocket sSLSocket) {
        byte[] bArr;
        k<Socket> kVar = this.k;
        if (kVar == null || !kVar.st((k<Socket>) sSLSocket) || (bArr = (byte[]) this.k.k(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, com.byazt.jj.l.eb);
    }

    @Override // com.byazt.wt.eb
    public void st(int i, String str, Throwable th) {
        int min;
        int i2 = i != 5 ? 3 : 5;
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            int indexOf = str.indexOf(10, i3);
            if (indexOf == -1) {
                indexOf = length;
            }
            while (true) {
                min = Math.min(indexOf, i3 + 4000);
                ax.st(i2, "OkHttp", str.substring(i3, min));
                if (min >= indexOf) {
                    break;
                } else {
                    i3 = min;
                }
            }
            i3 = min + 1;
        }
    }

    @Override // com.byazt.wt.eb
    public Object st(String str) {
        return this.re.st(str);
    }

    @Override // com.byazt.wt.eb
    public void st(String str, Object obj) {
        if (this.re.st(obj)) {
            return;
        }
        st(5, str, (Throwable) null);
    }

    private boolean st(String str, Class<?> cls, Object obj) throws InvocationTargetException, IllegalAccessException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
        } catch (NoSuchMethodException unused) {
            return ix(str, cls, obj);
        }
    }

    @Override // com.byazt.wt.eb
    public com.byazt.wd.l st(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new C0305st(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.st(x509TrustManager);
        }
    }

    public static eb st() {
        Class<?> cls;
        k kVar;
        k kVar2;
        try {
            try {
                cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            } catch (ClassNotFoundException unused) {
                cls = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
            }
            Class<?> cls2 = cls;
            k kVar3 = new k(null, "setUseSessionTickets", Boolean.TYPE);
            k kVar4 = new k(null, "setHostname", String.class);
            if (k()) {
                kVar = new k(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
                kVar2 = new k(null, "setAlpnProtocols", byte[].class);
            } else {
                kVar = null;
                kVar2 = null;
            }
            return new st(cls2, kVar3, kVar4, kVar, kVar2);
        } catch (ClassNotFoundException unused2) {
            return null;
        }
    }
}
