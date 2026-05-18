package com.byazt.lv;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import androidx.annotation.NonNull;
import com.byazt.eg.re;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 982, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static volatile st st;
    public TelephonyManager eb;
    public volatile int ix;
    public volatile int k = -1;
    public ConnectivityManager l;

    public st() {
        this.l = null;
        this.eb = null;
        Context l = re.l();
        if (l != null) {
            this.l = (ConnectivityManager) l.getSystemService("connectivity");
            this.eb = (TelephonyManager) l.getSystemService("phone");
        }
        st((int) (((eb.st().l() / 1000) / 60) / 60));
    }

    private int re() {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManager = this.l;
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable() || (activeNetwork = this.l.getActiveNetwork()) == null || (networkCapabilities = this.l.getNetworkCapabilities(activeNetwork)) == null) {
                return 0;
            }
            boolean hasTransport = networkCapabilities.hasTransport(0);
            boolean hasTransport2 = networkCapabilities.hasTransport(1);
            if (st(this.l) && hasTransport2) {
                return 3;
            }
            if (hasTransport2) {
                return 1;
            }
            return hasTransport ? 2 : 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static st st() {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public int eb() {
        TelephonyManager telephonyManager = this.eb;
        if (telephonyManager != null) {
            return telephonyManager.getSimState();
        }
        return -1;
    }

    @NonNull
    public int[] ix() {
        int[] iArr = new int[this.ix];
        LinkedList<JSONObject> st2 = ix.st().st("sp_net");
        if (st2 != null && !st2.isEmpty()) {
            int optLong = (int) (((st2.get(st2.size() - 1).optLong("t", 0L) / 1000) / 60) / 60);
            Iterator<JSONObject> it = st2.iterator();
            while (it.hasNext()) {
                JSONObject next = it.next();
                long optLong2 = next.optLong("t", 0L);
                int optInt = next.optInt("val", 0);
                int i = optLong - ((int) (((optLong2 / 1000) / 60) / 60));
                if (i >= 0 && i < this.ix) {
                    iArr[i] = optInt;
                }
            }
        }
        return iArr;
    }

    public int k() {
        this.k = re();
        return this.k;
    }

    @NonNull
    public int[] l() {
        int[] iArr = new int[this.ix];
        LinkedList<JSONObject> st2 = ix.st().st("sp_screen");
        if (st2 != null && st2.size() > 0) {
            int currentTimeMillis = (int) (((System.currentTimeMillis() / 1000) / 60) / 60);
            Iterator<JSONObject> it = st2.iterator();
            while (it.hasNext()) {
                JSONObject next = it.next();
                long optLong = next.optLong("t", 0L);
                int optInt = next.optInt("val", 0);
                int i = currentTimeMillis - ((int) (((optLong / 1000) / 60) / 60));
                if (i >= 0 && i < this.ix) {
                    iArr[i] = optInt;
                }
            }
        }
        return iArr;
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

    public void st(int i) {
        if (i <= 0) {
            this.ix = 1;
        } else if (i > 168) {
            this.ix = 168;
        } else {
            this.ix = i;
        }
    }
}
