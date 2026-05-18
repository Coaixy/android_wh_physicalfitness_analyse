package com.byazt.ue;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import com.byazt.hd.ax;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 1589, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static volatile l st;
    public boolean eb;
    public ConnectivityManager ix;
    public ix k;
    public Network l;

    @com.byazt.od.st(st = {0, 1, 1589, 877})
    public static class ix extends ConnectivityManager.NetworkCallback {
        public final l ix;
        public AtomicBoolean l = new AtomicBoolean(false);
        public st st;

        public ix(st stVar, l lVar) {
            this.st = stVar;
            this.ix = lVar;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            if (this.l.compareAndSet(false, true)) {
                try {
                    this.ix.l = network;
                    this.st.st(network);
                    this.ix.eb = false;
                } catch (Exception unused) {
                    this.ix.l = null;
                    this.st.st(null);
                }
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            this.ix.eb = true;
        }

        public void st(st stVar) {
            this.st = stVar;
        }
    }

    public interface st {
        void st(Network network);
    }

    private l(Context context) {
        try {
            this.ix = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Exception e) {
            ax.st(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void ix() {
        ConnectivityManager connectivityManager = this.ix;
        if (connectivityManager == null) {
            return;
        }
        try {
            try {
                ix ixVar = this.k;
                if (ixVar == null) {
                    return;
                }
                connectivityManager.unregisterNetworkCallback(ixVar);
            } catch (Exception unused) {
            }
        } finally {
            this.k = null;
            this.l = null;
        }
    }

    public static l st(Context context) {
        if (st == null) {
            synchronized (l.class) {
                try {
                    if (st == null) {
                        st = new l(context);
                    }
                } finally {
                }
            }
        }
        return st;
    }

    private static boolean st(ConnectivityManager connectivityManager) {
        try {
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", null);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(connectivityManager, null)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public int st() {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManager = this.ix;
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable() || (activeNetwork = this.ix.getActiveNetwork()) == null || (networkCapabilities = this.ix.getNetworkCapabilities(activeNetwork)) == null) {
                return 0;
            }
            boolean hasTransport = networkCapabilities.hasTransport(4);
            boolean hasTransport2 = networkCapabilities.hasTransport(0);
            boolean hasTransport3 = networkCapabilities.hasTransport(1);
            if (hasTransport) {
                return 4;
            }
            if (st(this.ix) && hasTransport3) {
                return 3;
            }
            if (hasTransport3) {
                return 1;
            }
            return hasTransport2 ? 2 : 5;
        } catch (Exception unused) {
            return 0;
        }
    }

    public void st(st stVar) {
        NetworkInfo networkInfo;
        ConnectivityManager connectivityManager = this.ix;
        if (connectivityManager == null) {
            stVar.st(null);
            return;
        }
        Network network = this.l;
        if (network != null && !this.eb && (networkInfo = connectivityManager.getNetworkInfo(network)) != null && networkInfo.isAvailable()) {
            stVar.st(this.l);
            return;
        }
        ix ixVar = this.k;
        if (ixVar != null) {
            ixVar.st(stVar);
            return;
        }
        NetworkRequest build = new NetworkRequest.Builder().addCapability(12).addTransportType(0).build();
        ix ixVar2 = new ix(stVar, st);
        this.k = ixVar2;
        try {
            this.ix.requestNetwork(build, ixVar2);
        } catch (Exception unused) {
            stVar.st(null);
        }
    }
}
