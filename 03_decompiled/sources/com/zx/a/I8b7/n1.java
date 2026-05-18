package com.zx.a.I8b7;

import android.annotation.SuppressLint;
import android.net.ConnectivityManager;
import android.net.Network;
import android.util.Base64;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.common.base.Ascii;
import com.zx.a.I8b7.y1;
import com.zx.a.I8b7.z2;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class n1 {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f12682a = {-95, -8, -49, 34, 91, -116, -29, -2, -106, 39, -56, 39, -121, 112, -22, Ascii.NAK};
    public static final byte[] b = {-84, -2, -56, -72, -90, 65, -76, -48, -92, Ascii.RS, -27, -64, -102, 101, 95, Ascii.CAN};

    @SuppressLint({"NewApi"})
    public class a extends ConnectivityManager.NetworkCallback {

        /* renamed from: a, reason: collision with root package name */
        public ConnectivityManager f12683a;
        public TimerTask c;
        public final AtomicBoolean d = new AtomicBoolean(false);
        public Timer b = new Timer();

        /* renamed from: com.zx.a.I8b7.n1$a$a, reason: collision with other inner class name */
        public class C1220a extends TimerTask {
            public C1220a(a aVar, n1 n1Var) {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
            }
        }

        public a(ConnectivityManager connectivityManager) {
            this.f12683a = connectivityManager;
            C1220a c1220a = new C1220a(this, n1.this);
            this.c = c1220a;
            this.b.schedule(c1220a, 7000L);
        }

        public final void a(Network network) throws Exception {
            StringBuilder a2 = q3.a(n1.this.c());
            a2.append(URLEncoder.encode(x3.i, "UTF-8"));
            HttpURLConnection httpURLConnection = (HttpURLConnection) network.openConnection(new URL(a2.toString()));
            httpURLConnection.setConnectTimeout(AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND);
            httpURLConnection.setReadTimeout(AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND);
            httpURLConnection.connect();
            c2 a3 = c2.a(e1.b("text/json; charset=utf-8"), httpURLConnection.getContentLength(), httpURLConnection.getResponseCode() == 200 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream());
            StringBuilder a4 = q3.a("cmd 8 suc!");
            a4.append(a3.b());
            c3.a(a4.toString());
            httpURLConnection.disconnect();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            try {
                if (this.d.getAndSet(true)) {
                    return;
                }
                this.c.cancel();
                this.b.cancel();
                a(network);
                this.f12683a.unregisterNetworkCallback(this);
            } catch (Throwable unused) {
            }
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public static final n1 f12684a = new n1();
    }

    public n1() {
        b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006e, code lost:
    
        if ((r0.isWifiEnabled() && (r3 == null ? 0 : r3.getIpAddress()) != 0) != false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a() throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r0 = com.zx.a.I8b7.x3.i
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L9f
            android.content.Context r0 = com.zx.a.I8b7.x3.f12732a
            java.lang.String r1 = "android.permission.ACCESS_WIFI_STATE"
            r2 = 0
            boolean r0 = com.zx.a.I8b7.j4.a(r0, r1, r2)
            android.content.Context r1 = com.zx.a.I8b7.x3.f12732a
            java.lang.String r3 = "android.permission.CHANGE_NETWORK_STATE"
            boolean r1 = com.zx.a.I8b7.j4.a(r1, r3, r2)
            if (r0 == 0) goto L9c
            if (r1 == 0) goto L9c
            android.content.Context r0 = com.zx.a.I8b7.x3.f12732a
            r1 = 1
            java.lang.String r3 = "phone"
            java.lang.Object r0 = r0.getSystemService(r3)     // Catch: java.lang.Exception -> L3e
            android.telephony.TelephonyManager r0 = (android.telephony.TelephonyManager) r0     // Catch: java.lang.Exception -> L3e
            java.lang.Class r3 = r0.getClass()     // Catch: java.lang.Exception -> L3e
            java.lang.String r4 = "getDataEnabled"
            r5 = 0
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r4, r5)     // Catch: java.lang.Exception -> L3e
            java.lang.Object r0 = r3.invoke(r0, r5)     // Catch: java.lang.Exception -> L3e
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Exception -> L3e
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> L3e
            goto L3f
        L3e:
            r0 = r1
        L3f:
            if (r0 == 0) goto L9f
            android.content.Context r0 = com.zx.a.I8b7.x3.f12732a
            java.lang.String r3 = "wifi"
            java.lang.Object r4 = r0.getSystemService(r3)
            android.net.wifi.WifiManager r4 = (android.net.wifi.WifiManager) r4
            boolean r4 = r4.isWifiEnabled()
            if (r4 == 0) goto L71
            java.lang.Object r0 = r0.getSystemService(r3)
            android.net.wifi.WifiManager r0 = (android.net.wifi.WifiManager) r0
            android.net.wifi.WifiInfo r3 = r0.getConnectionInfo()
            if (r3 != 0) goto L5f
            r3 = r2
            goto L63
        L5f:
            int r3 = r3.getIpAddress()
        L63:
            boolean r0 = r0.isWifiEnabled()
            if (r0 == 0) goto L6d
            if (r3 == 0) goto L6d
            r0 = r1
            goto L6e
        L6d:
            r0 = r2
        L6e:
            if (r0 == 0) goto L71
            goto L72
        L71:
            r1 = r2
        L72:
            if (r1 == 0) goto L98
            android.content.Context r0 = com.zx.a.I8b7.x3.f12732a
            java.lang.String r1 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            android.net.NetworkRequest$Builder r1 = new android.net.NetworkRequest$Builder
            r1.<init>()
            r3 = 12
            r1.addCapability(r3)
            r1.addTransportType(r2)
            android.net.NetworkRequest r1 = r1.build()
            com.zx.a.I8b7.n1$a r2 = new com.zx.a.I8b7.n1$a
            r2.<init>(r0)
            r0.requestNetwork(r1, r2)
            goto L9f
        L98:
            r6.d()
            goto L9f
        L9c:
            r6.d()
        L9f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zx.a.I8b7.n1.a():void");
    }

    public final String[] b() {
        return new String[]{"https://nisportal.10010.com:9001", "1073741824000"};
    }

    public final String c() throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, new SecretKeySpec(f12682a, "AES"), new IvParameterSpec(b));
        return new String(cipher.doFinal(Base64.decode("xxXbFehPQ+Zs/VtAtd6DL3ogem3eY/0zoVy6qWtcMuI5NPlB0yUsMmvUu+oK7CzNKOAIJmt5N8/SdP04E4O7Tw==", 2)), "UTF-8");
    }

    public final void d() {
        try {
            z2 z2Var = new z2(new z2.a());
            y1.a aVar = new y1.a();
            y1.a a2 = aVar.a(c() + URLEncoder.encode(x3.i, "UTF-8"));
            a2.b = "GET";
            a2.e = "unicom uaid nisportal api";
            new q1(z2Var, new y1(aVar)).a();
            c3.a("l t s u c!");
        } catch (Throwable unused) {
        }
    }
}
