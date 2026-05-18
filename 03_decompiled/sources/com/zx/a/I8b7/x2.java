package com.zx.a.I8b7;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class x2 {

    @SuppressLint({"NewApi"})
    public class a extends ConnectivityManager.NetworkCallback {

        /* renamed from: a, reason: collision with root package name */
        public ConnectivityManager f12729a;
        public b b;
        public TimerTask d;
        public final AtomicBoolean e = new AtomicBoolean(false);
        public Timer c = new Timer();

        /* renamed from: com.zx.a.I8b7.x2$a$a, reason: collision with other inner class name */
        public class C1223a extends TimerTask {
            public C1223a(x2 x2Var) {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    b bVar = a.this.b;
                    if (bVar != null) {
                        bVar.a(1, "time out 7s!");
                    }
                } catch (Throwable th) {
                    c3.a(th);
                }
            }
        }

        public a(x2 x2Var, ConnectivityManager connectivityManager, b bVar) {
            this.f12729a = connectivityManager;
            this.b = bVar;
            C1223a c1223a = new C1223a(x2Var);
            this.d = c1223a;
            this.c.schedule(c1223a, 7000L);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            try {
                if (this.e.getAndSet(true)) {
                    return;
                }
                this.d.cancel();
                this.c.cancel();
                this.b.a(network);
                this.f12729a.unregisterNetworkCallback(this);
            } catch (Throwable th) {
                c3.a(th);
                b bVar = this.b;
                if (bVar != null) {
                    try {
                        bVar.a(1, th.getMessage());
                        this.f12729a.unregisterNetworkCallback(this);
                    } catch (Throwable th2) {
                        c3.a(th2);
                    }
                }
            }
        }
    }

    public interface b {
        void a();

        void a(int i, String str);

        void a(Network network);
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final x2 f12731a = new x2();
    }

    public void a(b bVar) throws Throwable {
        boolean a2 = j4.a(x3.f12732a, com.kuaishou.weapon.p0.g.d, false);
        boolean a3 = j4.a(x3.f12732a, "android.permission.CHANGE_NETWORK_STATE", false);
        if (a2 && a3 && a(x3.f12732a)) {
            if (!b(x3.f12732a)) {
                bVar.a();
                return;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) x3.f12732a.getSystemService("connectivity");
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addCapability(12);
            builder.addTransportType(0);
            connectivityManager.requestNetwork(builder.build(), new a(this, connectivityManager, bVar));
        }
    }

    public boolean b(Context context) {
        if (!((WifiManager) context.getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)).isWifiEnabled()) {
            return false;
        }
        WifiManager wifiManager = (WifiManager) context.getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
        return wifiManager.isWifiEnabled() && (connectionInfo == null ? 0 : connectionInfo.getIpAddress()) != 0;
    }

    public boolean a(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return ((Boolean) telephonyManager.getClass().getDeclaredMethod("getDataEnabled", null).invoke(telephonyManager, null)).booleanValue();
        } catch (Exception unused) {
            return true;
        }
    }
}
