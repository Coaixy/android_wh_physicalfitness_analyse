package cn.fly.verify;

import android.net.Network;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.verify.common.exception.VerifyErr;
import cn.fly.verify.common.exception.VerifyException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.HashMap;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.conn.ssl.X509HostnameVerifier;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private static i f1604a;
    private final NetCommunicator b;
    private final NetworkHelper c;

    private i(boolean z) {
        String str;
        String str2;
        if (z) {
            str = "97ef82c15a0d8f056f3eabe8e06adc47dccef8b3bc45824ebf1b0e4d04ad696ce390a719f23bfd726a709fccfbd8074cecf1cddfc5989a9c1d99ccd829d8991b";
            str2 = "1eac6c0206e34ff3d7cc558d05f657a99dc01bd75f44a72cd86a875ff8fa97e3b024627a68374ab90eddee7f182b9dcee2f64f97113e7473673e6b293d416220d725a60552c679bc37d1826982e0b9ef000c8d202126d665acf3698c1eae656eb0d06b6c0b923ff0f4194aa46634634c39c854bd75086b66eff132dc308746d3";
        } else {
            str = "d008219b14c84872559aaf9e69d1348175289c186912da64b2393bab376bb0d6b471220cb29cbc9875b148b593eb9d7c4c359549a1aff22f6de9d18d22f0b6cb";
            str2 = "1f228b2b8fbb7317674db20bab1d4b0f0ddb3e1f3a93177f1821c026ffd7c6b782be720a308ab69bf6c631c3c0c4d68bf9d92ddaaf712a032d591ba1c296df13332a23e37b281e5fd9b93ab016dd3efc5de45e264ed692ac63ac40013f507cd272b7aeeb85be9fe2f31f11b8c55d904b5331932c70c7cf3f2b05cb802f6b89a7";
        }
        this.b = new NetCommunicator(1024, str, str2);
        this.c = new NetworkHelper();
    }

    public static i a(boolean z) {
        if (f1604a == null) {
            synchronized (i.class) {
                try {
                    if (f1604a == null) {
                        f1604a = new i(z);
                    }
                } finally {
                }
            }
        }
        return f1604a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (r6 == null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        throw new cn.fly.verify.common.exception.VerifyException(cn.fly.verify.common.exception.VerifyErr.C_Init_Server_Error.getCode(), r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.HashMap b(java.lang.String r6, cn.fly.verify.d r7) throws cn.fly.verify.common.exception.VerifyException {
        /*
            r5 = this;
            r0 = 0
            byte[] r6 = android.util.Base64.decode(r6, r0)     // Catch: java.lang.Throwable -> L16
            cn.fly.verify.ah r1 = cn.fly.verify.ah.a()     // Catch: java.lang.Throwable -> L16
            java.lang.String r1 = r1.i()     // Catch: java.lang.Throwable -> L16
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L16
            if (r2 == 0) goto L18
            java.lang.String r1 = "LphSZLqaUeFdyaQq"
            goto L18
        L16:
            r6 = move-exception
            goto L6e
        L18:
            java.lang.String r6 = cn.fly.tools.utils.Data.AES128Decode(r1, r6)     // Catch: java.lang.Throwable -> L16
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L16
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L16
            java.lang.String r6 = "res"
            java.lang.String r6 = r1.optString(r6)     // Catch: java.lang.Throwable -> L16
            cn.fly.verify.e r2 = cn.fly.verify.e.a()     // Catch: java.lang.Throwable -> L16
            r2.a(r6)     // Catch: java.lang.Throwable -> L16
            r2 = 1
            java.util.HashMap r6 = cn.fly.tools.utils.HashonHelper.fromJson(r6)     // Catch: java.lang.Throwable -> L34
            goto L36
        L34:
            r6 = 0
            r0 = r2
        L36:
            java.lang.String r3 = "status"
            int r3 = r1.optInt(r3)     // Catch: java.lang.Throwable -> L16
            java.lang.String r4 = "error"
            java.lang.String r1 = r1.optString(r4)     // Catch: java.lang.Throwable -> L16
            if (r7 == 0) goto L49
            java.lang.String r4 = "config_decode"
            r7.b(r4)     // Catch: java.lang.Throwable -> L16
        L49:
            r7 = 200(0xc8, float:2.8E-43)
            if (r3 != r7) goto L51
            if (r0 == 0) goto L50
            goto L51
        L50:
            r2 = r0
        L51:
            if (r2 != 0) goto L62
            if (r6 == 0) goto L56
            return r6
        L56:
            cn.fly.verify.common.exception.VerifyException r6 = new cn.fly.verify.common.exception.VerifyException     // Catch: java.lang.Throwable -> L16
            cn.fly.verify.common.exception.VerifyErr r7 = cn.fly.verify.common.exception.VerifyErr.C_Init_Server_Error     // Catch: java.lang.Throwable -> L16
            int r7 = r7.getCode()     // Catch: java.lang.Throwable -> L16
            r6.<init>(r7, r1)     // Catch: java.lang.Throwable -> L16
            throw r6     // Catch: java.lang.Throwable -> L16
        L62:
            cn.fly.verify.common.exception.VerifyException r6 = new cn.fly.verify.common.exception.VerifyException     // Catch: java.lang.Throwable -> L16
            cn.fly.verify.common.exception.VerifyErr r7 = cn.fly.verify.common.exception.VerifyErr.C_Init_Server_Error     // Catch: java.lang.Throwable -> L16
            int r7 = r7.getCode()     // Catch: java.lang.Throwable -> L16
            r6.<init>(r7, r1)     // Catch: java.lang.Throwable -> L16
            throw r6     // Catch: java.lang.Throwable -> L16
        L6e:
            cn.fly.verify.e r7 = cn.fly.verify.e.a()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "cdn init error: "
            r0.append(r1)
            java.lang.String r1 = cn.fly.verify.util.h.b(r6)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "[FlyVerify] ==>%s"
            r7.c(r1, r0)
            boolean r7 = r6 instanceof cn.fly.verify.common.exception.VerifyException
            if (r7 == 0) goto L93
            cn.fly.verify.common.exception.VerifyException r6 = (cn.fly.verify.common.exception.VerifyException) r6
            throw r6
        L93:
            java.lang.String r6 = cn.fly.verify.util.h.b(r6)
            cn.fly.verify.common.exception.VerifyException r7 = new cn.fly.verify.common.exception.VerifyException
            cn.fly.verify.common.exception.VerifyErr r0 = cn.fly.verify.common.exception.VerifyErr.C_INIT_UNEXPECTED_ERROR
            int r0 = r0.getCode()
            r7.<init>(r0, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.verify.i.b(java.lang.String, cn.fly.verify.d):java.util.HashMap");
    }

    private HashMap a(ai aiVar, Network network, String str, d dVar, Throwable th) throws Throwable {
        SSLContext sSLContext;
        if (dVar != null) {
            try {
                dVar.a("cell_init_start", cn.fly.verify.util.h.a(th));
            } catch (Throwable th2) {
                try {
                    String b = cn.fly.verify.util.h.b(th2);
                    e.a().c("[FlyVerify] ==>%s", "cell init error: " + b);
                    if (dVar == null) {
                        throw th;
                    }
                    dVar.a("cell_init_error", b);
                    throw th;
                } finally {
                    if (aiVar != null) {
                        aiVar.c();
                    }
                }
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("appkey", cn.fly.verify.util.a.a());
        HttpURLConnection httpURLConnection = (HttpURLConnection) network.openConnection(new URL(str));
        httpURLConnection.setRequestMethod("GET");
        if (httpURLConnection instanceof HttpsURLConnection) {
            X509HostnameVerifier x509HostnameVerifier = SSLSocketFactory.STRICT_HOSTNAME_VERIFIER;
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            try {
                sSLContext = SSLContext.getInstance("TLS");
            } catch (Exception e) {
                e.a().a(e);
                sSLContext = null;
            }
            TrustManager[] trustManagerArr = new TrustManager[0];
            try {
                trustManagerArr = new TrustManager[]{(TrustManager) NetworkHelper.getTrustManager(httpsURLConnection.getURL().getHost())};
            } catch (Throwable th3) {
                e.a().a(th3);
            }
            if (sSLContext != null) {
                try {
                    sSLContext.init(null, trustManagerArr, new SecureRandom());
                    httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                    httpsURLConnection.setHostnameVerifier(x509HostnameVerifier);
                } catch (Exception e2) {
                    e.a().a(e2);
                }
            }
        }
        httpURLConnection.setConnectTimeout(3000);
        httpURLConnection.setReadTimeout(5000);
        for (String str2 : hashMap.keySet()) {
            httpURLConnection.setRequestProperty(str2, (String) hashMap.get(str2));
        }
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode != 200) {
            throw new Throwable("responseCode:" + responseCode);
        }
        StringBuilder sb = new StringBuilder();
        InputStreamReader inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream(), Charset.forName(com.igexin.push.g.s.b));
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append(readLine);
        }
        bufferedReader.close();
        inputStreamReader.close();
        httpURLConnection.disconnect();
        if (dVar != null) {
            dVar.b("cell_init_success");
        }
        HashMap b2 = b(sb.toString(), dVar);
        if (aiVar != null) {
            aiVar.c();
        }
        return b2;
    }

    public HashMap b(HashMap<String, Object> hashMap, String str) throws VerifyException {
        if (cn.fly.verify.util.a.b()) {
            throw new VerifyException(VerifyErr.C_PRIVACY_NOT_ACCEPTED_ERROR);
        }
        try {
            HashMap<String, String> hashMap2 = new HashMap<>();
            hashMap2.put("appkey", cn.fly.verify.util.a.a());
            return (HashMap) this.b.requestSynchronized(hashMap2, hashMap, str, false);
        } catch (Throwable th) {
            throw new VerifyException(VerifyErr.C_Init_Server_Error.getCode(), cn.fly.verify.util.h.b(th));
        }
    }

    public HashMap a(String str, d dVar) throws VerifyException {
        ai aiVar;
        ai aiVar2;
        if (cn.fly.verify.util.a.b()) {
            throw new VerifyException(VerifyErr.C_PRIVACY_NOT_ACCEPTED_ERROR);
        }
        Network network = null;
        try {
            HashMap<String, String> hashMap = new HashMap<>();
            hashMap.put("appkey", cn.fly.verify.util.a.a());
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.connectionTimeout = 3000;
            networkTimeOut.readTimout = 5000;
            if (dVar != null) {
                dVar.b("cdn_request");
            }
            e.a().a(str);
            String httpGetNew = this.c.httpGetNew(str, null, hashMap, networkTimeOut);
            if (dVar != null) {
                dVar.b("cdn_response");
            }
            return b(httpGetNew, dVar);
        } catch (Throwable th) {
            e.a().c("[FlyVerify] ==>%s", "cdn init error: " + cn.fly.verify.util.h.b(th));
            if (th instanceof VerifyException) {
                throw th;
            }
            if (cn.fly.verify.util.h.h() == 1) {
                try {
                    aiVar = new ai();
                    try {
                        network = aiVar.d();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    aiVar = null;
                }
                aiVar2 = aiVar;
            } else {
                aiVar2 = null;
            }
            if (network != null) {
                return a(aiVar2, network, str, dVar, th);
            }
            e.a().c("[FlyVerify] ==>%s", "cdn init error: " + cn.fly.verify.util.h.b(th));
            throw new VerifyException(VerifyErr.C_INIT_UNEXPECTED_ERROR.getCode(), cn.fly.verify.util.h.b(th));
        }
    }

    public HashMap<String, Object> a(HashMap<String, Object> hashMap, String str) throws Throwable {
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put("appkey", cn.fly.verify.util.a.a());
        return (HashMap) this.b.requestSynchronized(hashMap2, hashMap, str, false);
    }
}
