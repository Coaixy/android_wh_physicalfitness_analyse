package com.cmic.promopush.utils;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import com.cmic.tyrz_android_common.utils.RzLogUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class c {
    private static volatile c e;

    /* renamed from: a, reason: collision with root package name */
    private ConnectivityManager f4026a;
    private Network b;
    private ConnectivityManager.NetworkCallback c;
    private boolean d;

    public class a extends ConnectivityManager.NetworkCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f4027a;

        public a(b bVar) {
            this.f4027a = bVar;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            try {
                if (c.this.f4026a.getNetworkCapabilities(network).hasTransport(0)) {
                    c.this.b = network;
                    this.f4027a.a(network);
                    c.this.d = false;
                } else {
                    RzLogUtils.e("WifiNetworkUtils", "切换失败，未开启数据网络");
                    c.this.b = null;
                    this.f4027a.a(null);
                    c.this.f4026a.unregisterNetworkCallback(c.this.c);
                }
            } catch (Exception e) {
                RzLogUtils.e("WifiNetworkUtils", e);
                c.this.b = null;
                this.f4027a.a(null);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            c.this.d = true;
        }
    }

    public interface b {
        void a(Network network);
    }

    private c(Context context) {
        try {
            this.f4026a = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Exception e2) {
            RzLogUtils.e("WifiNetworkUtils", e2);
        }
    }

    public static c a(Context context) {
        if (e == null) {
            synchronized (c.class) {
                try {
                    if (e == null) {
                        e = new c(context);
                    }
                } finally {
                }
            }
        }
        return e;
    }

    @TargetApi(21)
    public synchronized void a(b bVar) {
        NetworkInfo networkInfo;
        ConnectivityManager connectivityManager = this.f4026a;
        if (connectivityManager == null) {
            RzLogUtils.e("WifiNetworkUtils", "mConnectivityManager 为空");
            bVar.a(null);
            return;
        }
        Network network = this.b;
        if (network != null && !this.d && (networkInfo = connectivityManager.getNetworkInfo(network)) != null && networkInfo.isAvailable()) {
            RzLogUtils.e("HttpUtils", "reuse network: ");
            bVar.a(this.b);
            return;
        }
        ConnectivityManager.NetworkCallback networkCallback = this.c;
        if (networkCallback != null) {
            try {
                this.f4026a.unregisterNetworkCallback(networkCallback);
            } catch (Exception e2) {
                RzLogUtils.e("WifiNetworkUtils", e2);
                this.c = null;
            }
            RzLogUtils.e("HttpUtils", "clear: ");
        }
        NetworkRequest build = new NetworkRequest.Builder().addCapability(12).addTransportType(0).build();
        a aVar = new a(bVar);
        this.c = aVar;
        try {
            this.f4026a.requestNetwork(build, aVar);
        } catch (Exception e3) {
            RzLogUtils.e("WifiNetworkUtils", e3);
            bVar.a(null);
        }
    }

    public synchronized void a() {
        if (this.f4026a == null) {
            return;
        }
        try {
        } catch (Exception e2) {
            RzLogUtils.e("WifiNetworkUtils", e2);
        }
        if (this.c == null) {
            return;
        }
        RzLogUtils.d("WifiNetworkUtils", "unregisterNetwork");
        this.f4026a.unregisterNetworkCallback(this.c);
        this.c = null;
        this.b = null;
    }
}
