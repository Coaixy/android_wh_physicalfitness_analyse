package com.miui.zeus.mimo.sdk;

import android.text.TextUtils;
import android.util.Pair;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.server.http.HttpRequest;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.Socket;
import java.net.URL;
import java.net.URLEncoder;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class i5 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f6739a = ijiami_1011.s.s.s.d(new byte[]{80, 2}, "97dbf4");
    public static final int b;

    public class a extends SSLSocketFactory {

        /* renamed from: a, reason: collision with root package name */
        public SSLSocketFactory f6740a;

        public a() {
            SSLContext sSLContext = SSLContext.getInstance(ijiami_1011.s.s.s.d(new byte[]{103, 46, 106}, "3b98d3"));
            sSLContext.init(null, null, null);
            this.f6740a = sSLContext.getSocketFactory();
        }

        public final Socket a(Socket socket) {
            if (socket instanceof SSLSocket) {
                ((SSLSocket) socket).setEnabledProtocols(new String[]{ijiami_1011.s.s.s.d(new byte[]{102, 46, 49, Ascii.ETB, 7, 72, 80}, "2bba6f"), ijiami_1011.s.s.s.d(new byte[]{53, 41, 55, Ascii.NAK, 85, 75, 83}, "aedcde")});
            }
            return socket;
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String str, int i) {
            return a(this.f6740a.createSocket(str, i));
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public String[] getDefaultCipherSuites() {
            return this.f6740a.getDefaultCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public String[] getSupportedCipherSuites() {
            return this.f6740a.getSupportedCipherSuites();
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) {
            return a(this.f6740a.createSocket(str, i, inetAddress, i2));
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress, int i) {
            return a(this.f6740a.createSocket(inetAddress, i));
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) {
            return a(this.f6740a.createSocket(inetAddress, i, inetAddress2, i2));
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public Socket createSocket(Socket socket, String str, int i, boolean z) {
            return a(this.f6740a.createSocket(socket, str, i, z));
        }
    }

    static {
        int i = v8.f6910a;
        b = 3000;
        try {
            HttpsURLConnection.setDefaultSSLSocketFactory(new a());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x009d A[Catch: Exception -> 0x00b8, TryCatch #0 {Exception -> 0x00b8, blocks: (B:3:0x0007, B:9:0x0097, B:11:0x009d, B:12:0x00e8, B:14:0x00f3, B:16:0x0106, B:18:0x0118, B:21:0x0109, B:22:0x0138, B:24:0x0146, B:26:0x0158, B:28:0x016a, B:29:0x0173, B:31:0x00bb, B:32:0x0023), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00f3 A[Catch: Exception -> 0x00b8, TryCatch #0 {Exception -> 0x00b8, blocks: (B:3:0x0007, B:9:0x0097, B:11:0x009d, B:12:0x00e8, B:14:0x00f3, B:16:0x0106, B:18:0x0118, B:21:0x0109, B:22:0x0138, B:24:0x0146, B:26:0x0158, B:28:0x016a, B:29:0x0173, B:31:0x00bb, B:32:0x0023), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0138 A[Catch: Exception -> 0x00b8, TryCatch #0 {Exception -> 0x00b8, blocks: (B:3:0x0007, B:9:0x0097, B:11:0x009d, B:12:0x00e8, B:14:0x00f3, B:16:0x0106, B:18:0x0118, B:21:0x0109, B:22:0x0138, B:24:0x0146, B:26:0x0158, B:28:0x016a, B:29:0x0173, B:31:0x00bb, B:32:0x0023), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bb A[Catch: Exception -> 0x00b8, TryCatch #0 {Exception -> 0x00b8, blocks: (B:3:0x0007, B:9:0x0097, B:11:0x009d, B:12:0x00e8, B:14:0x00f3, B:16:0x0106, B:18:0x0118, B:21:0x0109, B:22:0x0138, B:24:0x0146, B:26:0x0158, B:28:0x016a, B:29:0x0173, B:31:0x00bb, B:32:0x0023), top: B:2:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.miui.zeus.mimo.sdk.g5<com.miui.zeus.mimo.sdk.e5> a(com.miui.zeus.mimo.sdk.server.http.HttpRequest r12, int r13) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.i5.a(com.miui.zeus.mimo.sdk.server.http.HttpRequest, int):com.miui.zeus.mimo.sdk.g5");
    }

    public final HttpURLConnection a(String str, HttpRequest httpRequest, int i) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        List<f5> list = httpRequest.g;
        if (list != null) {
            for (f5 f5Var : list) {
                httpURLConnection.setRequestProperty((String) ((Pair) f5Var).first, (String) ((Pair) f5Var).second);
            }
        }
        httpURLConnection.setRequestMethod(httpRequest.f6879a == HttpRequest.Method.GET ? ijiami_1011.s.s.s.d(new byte[]{33, 125, 109}, "f89c22") : ijiami_1011.s.s.s.d(new byte[]{102, 46, 48, 109}, "6ac9db"));
        if (httpRequest.f6879a == HttpRequest.Method.POST) {
            OutputStreamWriter outputStreamWriter = null;
            try {
                httpURLConnection.setDoOutput(true);
                List<f5> list2 = httpRequest.f;
                if (list2 != null && !list2.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < list2.size(); i2++) {
                        f5 f5Var2 = list2.get(i2);
                        if (f5Var2 != null && !TextUtils.isEmpty((String) ((Pair) f5Var2).first) && !TextUtils.isEmpty((String) ((Pair) f5Var2).second)) {
                            sb.append(URLEncoder.encode((String) ((Pair) f5Var2).first, ijiami_1011.s.s.s.d(new byte[]{99, 55, Byte.MAX_VALUE, 91}, "6c9c84")));
                            sb.append(ijiami_1011.s.s.s.d(new byte[]{15}, "20cb20"));
                            sb.append(URLEncoder.encode((String) ((Pair) f5Var2).second, ijiami_1011.s.s.s.d(new byte[]{97, 101, 119, 91}, "411c4e")));
                            sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB}, "1ddab9"));
                        }
                    }
                    if (sb.length() > 0) {
                        sb = sb.deleteCharAt(sb.length() - 1);
                    }
                    OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(httpURLConnection.getOutputStream());
                    try {
                        outputStreamWriter2.write(sb.toString());
                        outputStreamWriter2.flush();
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        th = th;
                        outputStreamWriter = outputStreamWriter2;
                        b.a(outputStreamWriter);
                        throw th;
                    }
                    outputStreamWriter = outputStreamWriter2;
                }
            } catch (Exception unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
            b.a(outputStreamWriter);
        }
        httpURLConnection.setConnectTimeout(i);
        httpURLConnection.setReadTimeout(i);
        httpURLConnection.connect();
        return httpURLConnection;
    }
}
