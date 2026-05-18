package cn.fly.tools.utils;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.text.TextUtils;
import cn.fly.commons.C1257r;
import cn.fly.commons.CSCenter;
import cn.fly.commons.x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.PublicMemberKeeper;
import cn.fly.tools.utils.DH;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class NtFetcher implements PublicMemberKeeper {

    /* renamed from: a, reason: collision with root package name */
    private static NtFetcher f1524a;
    private Context b;
    private BroadcastReceiver c;
    private String d;
    private Integer e;

    public NtFetcher(Context context) {
        this.b = context;
        a();
    }

    private boolean b(int i) {
        return i == 20;
    }

    private boolean c(int i) {
        return i == 13;
    }

    private boolean d(int i) {
        switch (i) {
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
            case 14:
            case 15:
                return true;
            case 4:
            case 7:
            case 11:
            default:
                return false;
        }
    }

    private void e() {
        this.c = new BroadcastReceiver() { // from class: cn.fly.tools.utils.NtFetcher.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                try {
                    if (intent.getAction().equalsIgnoreCase(x.b("036cd,cbcicjchcbck6deh[ck-b)cjPdd2ckdcfgdfdffhdcebddfjddebhkcgdcejecdfhcfh"))) {
                        NtFetcher.this.c();
                    }
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(x.b("036cd6cbcicjchcbckOdeh*ckFb-cjHddMckdcfgdfdffhdcebddfjddebhkcgdcejecdfhcfh"));
        C1257r.a(this.c, intentFilter);
    }

    private void f() {
        BroadcastReceiver broadcastReceiver = this.c;
        if (broadcastReceiver != null) {
            C1257r.a(broadcastReceiver);
            this.c = null;
        }
    }

    private String g() {
        return (DH.SyncMtd.checkPermission(x.b("035cdQcbcicjchcbck$ie0cicechehehchcj'dNckfifhecekcgfkejfgdffhcgdkebecebfh")) && CSCenter.getInstance().isPhoneStateDataEnable()) ? h() : getNetworkTypeDesensitized();
    }

    public static NtFetcher getInstance(Context context) {
        if (f1524a == null) {
            synchronized (NtFetcher.class) {
                try {
                    if (f1524a == null) {
                        f1524a = new NtFetcher(context);
                    }
                } finally {
                }
            }
        }
        return f1524a;
    }

    private String h() {
        Object systemServiceSafe;
        NetworkInfo activeNetworkInfo;
        try {
            if (DH.SyncMtd.checkPermission(x.b("039cdCcbcicjchcbck?ie^cicechehehchcj!d0ckecdcdcfhdkdkcgdffhebfefgfihbcgdkebecebfh")) && (systemServiceSafe = DH.SyncMtd.getSystemServiceSafe("connectivity")) != null && (activeNetworkInfo = ((ConnectivityManager) systemServiceSafe).getActiveNetworkInfo()) != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (type == 0) {
                    int b = cn.fly.tools.b.e.a(this.b).b();
                    if (a(b)) {
                        return x.b("002Kghhc");
                    }
                    if (c(b)) {
                        return x.b("002Ggkhc");
                    }
                    return x.b(d(b) ? "002Giehc" : "002<gdhc");
                }
                if (type == 1) {
                    return x.b("004Zefchdech");
                }
                switch (type) {
                    case 6:
                        return x.b("005;efchceWcDdh");
                    case 7:
                        return x.b("009Lee=fHcfEeh1cjcj_hg");
                    case 8:
                        return x.b("0052cbcfcecedb");
                    case 9:
                        return x.b("008ehgeCciPdeh");
                    default:
                        return String.valueOf(type);
                }
            }
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
        }
        return x.b("004d.cjXde");
    }

    public synchronized int getDtNtType() {
        try {
            if (this.e == null) {
                this.e = Integer.valueOf(d());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.e.intValue();
    }

    @SuppressLint({"MissingPermission"})
    public String getNetworkTypeDesensitized() {
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfo = null;
        try {
            if (DH.SyncMtd.checkPermission(x.b("039cd_cbcicjchcbckMie5cicechehehchcj3dGckecdcdcfhdkdkcgdffhebfefgfihbcgdkebecebfh")) && (connectivityManager = (ConnectivityManager) DH.SyncMtd.getSystemServiceSafe("connectivity")) != null) {
                NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(1);
                if (networkInfo2 != null && networkInfo2.getState() == NetworkInfo.State.CONNECTED) {
                    String b = x.b("004Gefchdech");
                    FlyLog.getInstance().d("networkInfo: " + networkInfo2, new Object[0]);
                    return b;
                }
                NetworkInfo networkInfo3 = connectivityManager.getNetworkInfo(0);
                if (networkInfo3 != null && networkInfo3.getState() == NetworkInfo.State.CONNECTED) {
                    String subtypeName = networkInfo3.getSubtypeName();
                    if (x.b("002Sdffi").equalsIgnoreCase(subtypeName)) {
                        String b2 = x.b("002Yghhc");
                        FlyLog.getInstance().d("networkInfo: " + networkInfo3, new Object[0]);
                        return b2;
                    }
                    if (x.b("003%edebfh").equalsIgnoreCase(subtypeName)) {
                        String b3 = x.b("002@gkhc");
                        FlyLog.getInstance().d("networkInfo: " + networkInfo3, new Object[0]);
                        return b3;
                    }
                    if (a(subtypeName)) {
                        String b4 = x.b("0023iehc");
                        FlyLog.getInstance().d("networkInfo: " + networkInfo3, new Object[0]);
                        return b4;
                    }
                    if (!b(subtypeName)) {
                        FlyLog.getInstance().d("networkInfo: " + networkInfo3, new Object[0]);
                        return subtypeName;
                    }
                    String b5 = x.b("002Wgdhc");
                    FlyLog.getInstance().d("networkInfo: " + networkInfo3, new Object[0]);
                    return b5;
                }
                NetworkInfo networkInfo4 = connectivityManager.getNetworkInfo(7);
                if (networkInfo4 != null && networkInfo4.getState() == NetworkInfo.State.CONNECTED) {
                    String b6 = x.b("009:eeJfJcfPeh;cjcj7hg");
                    FlyLog.getInstance().d("networkInfo: " + networkInfo4, new Object[0]);
                    return b6;
                }
                NetworkInfo networkInfo5 = connectivityManager.getNetworkInfo(8);
                if (networkInfo5 != null && networkInfo5.getState() == NetworkInfo.State.CONNECTED) {
                    String b7 = x.b("005Pcbcfcecedb");
                    FlyLog.getInstance().d("networkInfo: " + networkInfo5, new Object[0]);
                    return b7;
                }
                NetworkInfo networkInfo6 = connectivityManager.getNetworkInfo(9);
                if (networkInfo6 != null && networkInfo6.getState() == NetworkInfo.State.CONNECTED) {
                    String b8 = x.b("008ehge5ci+deh");
                    FlyLog.getInstance().d("networkInfo: " + networkInfo6, new Object[0]);
                    return b8;
                }
                networkInfo = connectivityManager.getNetworkInfo(6);
                if (networkInfo != null && networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                    String b9 = x.b("005;efchce]c>dh");
                    FlyLog.getInstance().d("networkInfo: " + networkInfo, new Object[0]);
                    return b9;
                }
            }
            FlyLog.getInstance().d("networkInfo: " + networkInfo, new Object[0]);
        } catch (Throwable th) {
            try {
                FlyLog.getInstance().e(th);
                FlyLog.getInstance().d("networkInfo: " + ((Object) null), new Object[0]);
            } catch (Throwable th2) {
                FlyLog.getInstance().d("networkInfo: " + ((Object) null), new Object[0]);
                throw th2;
            }
        }
        return x.b("004d'cjNde");
    }

    public synchronized String getNtType(boolean z) {
        if (TextUtils.isEmpty(this.d) || z) {
            this.d = g();
        }
        return this.d;
    }

    public void recycle() {
        f();
    }

    @SuppressLint({"MissingPermission"})
    private void a() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) DH.SyncMtd.getSystemServiceSafe("connectivity");
            if (DH.SyncMtd.getOSVersionIntForFly() >= 26 && DH.SyncMtd.checkPermission(x.b("039cdYcbcicjchcbck<ie:cicechehehchcj8dFckecdcdcfhdkdkcgdffhebfefgfihbcgdkebecebfh"))) {
                connectivityManager.registerDefaultNetworkCallback(b());
            } else if (DH.SyncMtd.getOSVersionIntForFly() < 21 || !DH.SyncMtd.checkPermission(x.b("039cd+cbcicjchcbck$ie4cicechehehchcjVd-ckecdcdcfhdkdkcgdffhebfefgfihbcgdkebecebfh"))) {
                e();
            } else {
                connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().build(), b());
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    @TargetApi(21)
    private ConnectivityManager.NetworkCallback b() {
        return new ConnectivityManager.NetworkCallback() { // from class: cn.fly.tools.utils.NtFetcher.1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                super.onAvailable(network);
                NtFetcher.this.c();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                super.onCapabilitiesChanged(network, networkCapabilities);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
                super.onLinkPropertiesChanged(network, linkProperties);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLosing(Network network, int i) {
                super.onLosing(network, i);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                super.onLost(network);
                NtFetcher.this.c();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                super.onUnavailable();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.d = g();
        this.e = Integer.valueOf(d());
    }

    private int d() {
        if (DH.SyncMtd.getSystemServiceSafe("phone") != null && DH.SyncMtd.checkPermission(x.b("035cd>cbcicjchcbckVie_cicechehehchcj!d+ckfifhecekcgfkejfgdffhcgdkebecebfh"))) {
            return DH.SyncMtd.getOSVersionIntForFly() >= 24 ? cn.fly.tools.b.e.a(this.b).c() : cn.fly.tools.b.e.a(this.b).b();
        }
        return -1;
    }

    private boolean b(Object obj) {
        Object serviceState;
        if (obj != null && DH.SyncMtd.checkPermission(x.b("035cd-cbcicjchcbck)ieAcicechehehchcjHdCckfifhecekcgfkejfgdffhcgdkebecebfh")) && DH.SyncMtd.getOSVersionIntForFly() >= 26) {
            if (CSCenter.getInstance().isPhoneStateDataEnable()) {
                serviceState = ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("0154di^eh4dkSe(ciccch9bePdkZhche"), null, new Object[0]);
            } else {
                serviceState = CSCenter.getInstance().getServiceState();
            }
            if (serviceState != null && ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(serviceState, x.b("0105diXehUdfcidkIhche"), 0, new Object[0])).intValue() == 3) {
                return true;
            }
        }
        return false;
    }

    private boolean b(String str) {
        return x.b("004'ddekfhdf").equalsIgnoreCase(str) | ((x.b("004[dcekgbec").equalsIgnoreCase(str) | x.b("0049fhekhcfh").equalsIgnoreCase(str)) | x.b("004@hcfkfidk").equalsIgnoreCase(str));
    }

    private boolean a(int i) {
        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe("phone");
        if (systemServiceSafe == null) {
            return false;
        }
        if (a(systemServiceSafe) || b(systemServiceSafe)) {
            return true;
        }
        return b(i);
    }

    private boolean a(Object obj) {
        Object serviceState;
        if (obj != null && DH.SyncMtd.checkPermission(x.b("035cdBcbcicjchcbckNieRcicechehehchcj8d$ckfifhecekcgfkejfgdffhcgdkebecebfh"))) {
            if (CSCenter.getInstance().isPhoneStateDataEnable()) {
                String manufacturerForFly = DH.SyncMtd.getManufacturerForFly();
                serviceState = null;
                if (!TextUtils.isEmpty(manufacturerForFly) && ((manufacturerForFly.contains(x.b("006gGcf%c8ef7eKch")) || manufacturerForFly.contains(x.b("006Xejcf*c]efTe0ch")) || manufacturerForFly.contains(x.b("006Gejdjecfefhdd"))) && DH.SyncMtd.getOSVersionIntForFly() >= 29)) {
                    serviceState = ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("015'di:eh4dkJe%ciccch_bePdkKhche"), null, new Object[0]);
                }
            } else {
                serviceState = CSCenter.getInstance().getServiceState();
            }
            if (serviceState != null && ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(serviceState, x.b("016>di eh4ejefdf,ehOefcjcidgebdb4ie"), 0, new Object[0])).intValue() == 20) {
                return true;
            }
        }
        return false;
    }

    private boolean a(String str) {
        return x.b("005%ejdkfkecfk").equalsIgnoreCase(str) | (((((((x.b("0063fhfjekfgcgeg").equalsIgnoreCase(str) | x.b("006)fhfjekfgcgec").equalsIgnoreCase(str)) | x.b("005[ejdkekfkec").equalsIgnoreCase(str)) | x.b("004^ejdkfkec").equalsIgnoreCase(str)) | x.b("005*ejdkdjfkec").equalsIgnoreCase(str)) | x.b("004Sdjgbebdk").equalsIgnoreCase(str)) | x.b("005Tfhejfifkek").equalsIgnoreCase(str)) | x.b("006Xfhfjekfgcgei").equalsIgnoreCase(str));
    }
}
