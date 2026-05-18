package com.byazt.iv;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrength;
import android.telephony.CellSignalStrengthTdscdma;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.acse.ottn.n4;
import com.byazt.hd.gi;
import com.byazt.qj.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.igexin.sdk.PushConsts;
import com.umeng.ccg.a;
import defpackage.em1;
import defpackage.gt1;
import defpackage.ht1;
import defpackage.xl1;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl {
    public static volatile ix c = null;
    public static volatile com.byazt.qj.st dw = null;
    public static volatile long e = 0;
    public static volatile boolean eb = false;
    public static volatile long ek = 0;
    public static volatile long f = 0;
    public static volatile long g = 0;
    public static volatile boolean k = false;
    public static String l = null;
    public static volatile boolean re = false;
    public static volatile k x;
    public static AtomicBoolean mi = new AtomicBoolean(false);
    public static AtomicInteger dm = new AtomicInteger(-1);
    public static volatile boolean lg = true;
    public static long m = 0;
    public static volatile int v = -1;
    public static volatile int sl = -1;
    public static volatile String t = null;
    public static volatile String ax = null;
    public static volatile float iy = -2.0f;
    public static volatile int q = -1;
    public static volatile long jf = -1;
    public static volatile long i = System.currentTimeMillis();
    public static final AtomicLong st = new AtomicLong();
    public static volatile int p = -1;
    public static int ix = -1;
    public static long gi = 0;
    public static long qj = 0;

    @com.byazt.od.st(st = {0, 1, 111, 1999})
    public static class ix extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            if (intent == null) {
                return;
            }
            com.byazt.hd.lg.l().post(new Runnable() { // from class: com.byazt.iv.sl.ix.1
                @Override // java.lang.Runnable
                public void run() {
                    ix.this.st(intent);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void st(Intent intent) {
            int i = -1;
            if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                boolean booleanExtra = intent.getBooleanExtra("present", false);
                if (booleanExtra) {
                    int intExtra = intent.getIntExtra("status", -1);
                    if (intExtra == -1) {
                        st.st = intExtra;
                    } else if (intExtra == 2) {
                        st.st = 1;
                    } else {
                        st.st = 0;
                    }
                } else {
                    st.st = 2;
                }
                st.ix = (intent.getIntExtra("level", -1) * 100) / intent.getIntExtra("scale", -1);
                if (!com.byazt.hv.dm.iy().wy()) {
                    com.byazt.zy.ix.st(booleanExtra);
                }
            }
            try {
                i = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1);
            } catch (Exception unused) {
            }
            if (com.huawei.openalliance.ad.constant.x.co.equals(intent.getAction()) && i == 3) {
                com.byazt.hd.lg.st().post(new com.byazt.id.lg("tt_vol") { // from class: com.byazt.iv.sl.ix.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AudioManager audioManager = (AudioManager) com.byazt.hv.jf.getContext().getSystemService("audio");
                            if (audioManager == null) {
                                return;
                            }
                            int streamVolume = audioManager.getStreamVolume(3);
                            if (streamVolume != sl.p) {
                                com.byazt.yg.l.st().st(streamVolume);
                            }
                            if (sl.p != -1) {
                                int i2 = streamVolume == 0 ? 0 : streamVolume - sl.p > 0 ? 2 : 1;
                                long currentTimeMillis = System.currentTimeMillis();
                                if (currentTimeMillis - sl.qj > 1000) {
                                    com.byazt.vl.ax.st(i2, -1);
                                }
                                long unused2 = sl.qj = currentTimeMillis;
                            }
                            int unused3 = sl.p = streamVolume;
                        } catch (Exception unused4) {
                        }
                    }
                });
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, 111, 1500})
    public static class k extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            com.byazt.hd.lg.ix().post(new Runnable() { // from class: com.byazt.iv.sl.k.1
                @Override // java.lang.Runnable
                public void run() {
                    k.this.st(intent);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void st(final Intent intent) {
            if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                boolean unused = sl.lg = true;
                com.byazt.hd.ax.st("DeviceUtils", a.f);
            } else if (!"android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                if (PushConsts.ACTION_BROADCAST_USER_PRESENT.equals(intent.getAction())) {
                    long unused2 = sl.i = System.currentTimeMillis();
                }
            } else {
                boolean unused3 = sl.lg = false;
                com.byazt.hd.ax.st("DeviceUtils", a.g);
                if (com.byazt.hv.dm.iy().wy()) {
                    return;
                }
                com.byazt.nf.mi.st(new com.byazt.id.lg("updateScreenStatus") { // from class: com.byazt.iv.sl.k.2
                    @Override // java.lang.Runnable
                    public void run() {
                        com.byazt.ze.st ix = dw.ix();
                        if (ix != null) {
                            ix.updateScreenStatus(intent.getAction());
                        }
                    }
                });
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, 111, 1499})
    public static class l implements gi.st {
        @Override // com.byazt.hd.gi.st
        public void st(Context context, Intent intent, boolean z, int i) {
            if (sl.dm.get() == i) {
                return;
            }
            sl.dm.set(i);
            q.st.set(true);
            q.ix.set(true);
            sl.mi.set(true);
            com.byazt.ze.st ix = dw.ix();
            if (com.byazt.hv.dm.iy().wy() || ix == null) {
                return;
            }
            ix.updateNetworkStatus(i);
        }
    }

    @com.byazt.od.st(st = {0, 1, 111, 1132})
    public static class st {
        public static float ix = 0.0f;
        public static int st = -1;

        public static float ix(Context context) {
            com.byazt.zy.ix.ix(context);
            return ix;
        }

        public static int st(Context context) {
            com.byazt.zy.ix.st(context);
            return st;
        }
    }

    public static int ax() {
        if (p >= 0) {
            return p;
        }
        try {
            AudioManager audioManager = (AudioManager) com.byazt.hv.jf.getContext().getSystemService("audio");
            if (audioManager == null) {
                return 0;
            }
            int streamVolume = audioManager.getStreamVolume(3);
            com.byazt.yg.l.st().ix(streamVolume);
            p = streamVolume;
            return p;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static void dm() {
        if (re && dw != null) {
            dw.ix();
        }
    }

    public static void eb() {
        try {
            if (k && x != null) {
                com.byazt.hv.jf.getContext().getApplicationContext().unregisterReceiver(x);
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public static void lg() {
        try {
            if (eb && c != null) {
                com.byazt.hv.jf.getContext().getApplicationContext().unregisterReceiver(c);
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public static int m() {
        if (q != -1 && !st(g, 60000L)) {
            return q;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) com.byazt.hv.jf.getContext().getSystemService("accessibility");
        if (accessibilityManager == null) {
            return -1;
        }
        q = accessibilityManager.isEnabled() ? 1 : 0;
        g = System.currentTimeMillis();
        return q;
    }

    public static float mi() {
        if (iy != -2.0f && !st(f, 30000L)) {
            return iy;
        }
        int i2 = -1;
        try {
            Context context = com.byazt.hv.jf.getContext();
            if (context != null) {
                i2 = Settings.System.getInt(context.getContentResolver(), "screen_brightness", -1);
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.k("DeviceUtils", th.getMessage());
        }
        if (i2 < 0) {
            iy = -1.0f;
        } else {
            iy = Math.round((i2 / 255.0f) * 10.0f) / 10.0f;
        }
        f = System.currentTimeMillis();
        return iy;
    }

    public static String re() {
        String languageTag = Locale.getDefault().toLanguageTag();
        return !TextUtils.isEmpty(languageTag) ? languageTag : "";
    }

    public static int sl() {
        return (int) (com.byazt.hv.jf.getContext().getResources().getConfiguration().fontScale * 16.0f);
    }

    public static long t() {
        return jf != -1 ? jf : com.byazt.eb.k.st().ix("dev19", -1L);
    }

    public static void v() {
        if (com.byazt.hv.jf.getContext() != null) {
            int ax2 = uh.ax();
            com.byazt.eb.k.st().st("cpu_cnt", ax2);
            uh.st = ax2;
            int l2 = uh.l(uh.ax());
            com.byazt.eb.k.st().st("cpu_max_freq", l2);
            uh.ix = l2;
            int k2 = uh.k(uh.ax());
            com.byazt.eb.k.st().st("cpu_min_freq", k2);
            uh.l = k2;
            String dm2 = uh.dm("MemTotal");
            if (dm2 != null) {
                com.byazt.eb.k.st().ix("total_memory", dm2);
                uh.k = dm2;
            }
            long q2 = uh.q();
            com.byazt.eb.k.st().st("internal_storage", q2);
            uh.eb = q2;
            long st2 = com.byazt.hd.ek.st();
            com.byazt.eb.k.st().st("free_storage", st2);
            uh.re = st2;
            long i2 = uh.i();
            com.byazt.eb.k.st().st("sdcard_storage", i2);
            uh.mi = i2;
            boolean x2 = uh.x();
            com.byazt.eb.k.st().st("is_root", x2 ? 1 : 0);
            uh.dm = x2 ? 1 : 0;
        }
    }

    public static int k() {
        if (v == -1 || mi.getAndSet(false)) {
            v = com.byazt.hd.e.ix(com.byazt.hv.jf.getContext());
        }
        return v;
    }

    public static void l() {
        dm.set(com.byazt.hd.e.l(com.byazt.hv.jf.getContext()));
        k();
        mi();
        m();
        st(0);
        st(1);
        v.ix(false);
        q.st((String) null);
    }

    public static boolean st() {
        if (!lg && SystemClock.elapsedRealtime() - m >= 10000) {
            m = SystemClock.elapsedRealtime();
            try {
                PowerManager powerManager = (PowerManager) com.byazt.hv.jf.getContext().getSystemService("power");
                if (powerManager != null) {
                    lg = powerManager.isInteractive();
                }
            } catch (Throwable th) {
                com.byazt.hd.ax.st(th);
            }
        }
        return lg;
    }

    public static long ix() {
        return i;
    }

    public static boolean ix(Context context) {
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void re(Context context) {
        com.byazt.hd.gi.st(new l(), context);
    }

    public static boolean eb(Context context) {
        try {
            return Settings.System.getInt(context.getContentResolver(), "screen_brightness_mode") == 1;
        } catch (Settings.SettingNotFoundException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    private static void ix(JSONObject jSONObject) {
        try {
            jSONObject.put("package_name", uh.m());
            jSONObject.put("version_code", uh.v());
            jSONObject.put("version", uh.sl());
        } catch (Exception unused) {
        }
    }

    public static void k(Context context) {
        if (!eb) {
            try {
                c = new ix();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
                intentFilter.addAction(com.huawei.openalliance.ad.constant.x.co);
                context.getApplicationContext().registerReceiver(c, intentFilter);
                eb = true;
            } catch (Throwable unused) {
            }
        }
        if (re) {
            return;
        }
        com.byazt.qj.st stVar = new com.byazt.qj.st(com.byazt.hv.jf.getContext(), com.byazt.hd.lg.ix(), new st.InterfaceC0260st() { // from class: com.byazt.iv.sl.1
            @Override // com.byazt.qj.st.InterfaceC0260st
            public void st(int i2) {
                boolean eb2 = sl.eb(com.byazt.hv.jf.getContext());
                int i3 = sl.ix;
                if (i3 == -1) {
                    sl.ix = i2;
                    return;
                }
                int i4 = i3 - i2;
                sl.ix = i2;
                if (!eb2) {
                    if (i2 != -1) {
                        com.byazt.vl.ax.st(-1, i4 > 0 ? 1 : 2);
                    }
                    com.byazt.yg.l.st().st(true);
                } else if (Math.abs(i4) > 20) {
                    int i5 = i4 > 0 ? 1 : 2;
                    com.byazt.yg.l.st().st(true);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - sl.gi > 1000) {
                        com.byazt.vl.ax.st(-1, i5);
                    }
                    long unused2 = sl.gi = currentTimeMillis;
                }
            }
        });
        dw = stVar;
        stVar.st();
        re = true;
    }

    public static void st(Context context) {
        if (k) {
            return;
        }
        try {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (powerManager != null) {
                lg = powerManager.isScreenOn();
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
        try {
            x = new k();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction(PushConsts.ACTION_BROADCAST_USER_PRESENT);
            context.getApplicationContext().registerReceiver(x, intentFilter);
            k = true;
        } catch (Throwable th2) {
            com.byazt.hd.ax.st(th2);
        }
    }

    public static boolean l(Context context) {
        try {
            return (context.getResources().getConfiguration().uiMode & 15) == 4;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static String l(int i2) {
        List<CellInfo> allCellInfo;
        CellSignalStrengthTdscdma cellSignalStrength;
        int dbm;
        CellSignalStrength cellSignalStrength2;
        WifiInfo ix2;
        int l2 = com.byazt.hd.e.l(com.byazt.hv.jf.getContext());
        com.byazt.cy.k f2 = com.byazt.hv.dm.iy().f();
        if (l2 == 4) {
            if (i2 == 0) {
                try {
                    if (!f2.k() || (ix2 = com.byazt.hv.f.ix()) == null) {
                        return "unknown";
                    }
                    return ix2.getRssi() + "dBm";
                } catch (Throwable unused) {
                }
            }
            return "unknown";
        }
        if (f2.l() && f2.st() && i2 == 1) {
            try {
                if (com.byazt.hv.f.sl()) {
                    TelephonyManager st2 = com.byazt.hv.f.st();
                    int i3 = Build.VERSION.SDK_INT;
                    if (st2 == null || (allCellInfo = st2.getAllCellInfo()) == null) {
                        return "unknown";
                    }
                    CellInfo cellInfo = allCellInfo.get(0);
                    if (cellInfo instanceof CellInfoGsm) {
                        dbm = ((CellInfoGsm) cellInfo).getCellSignalStrength().getDbm();
                    } else if (cellInfo instanceof CellInfoCdma) {
                        dbm = ((CellInfoCdma) cellInfo).getCellSignalStrength().getDbm();
                    } else if (cellInfo instanceof CellInfoLte) {
                        dbm = ((CellInfoLte) cellInfo).getCellSignalStrength().getDbm();
                    } else if (cellInfo instanceof CellInfoWcdma) {
                        dbm = ((CellInfoWcdma) cellInfo).getCellSignalStrength().getDbm();
                    } else if (i3 >= 29 && xl1.OooO00o(cellInfo)) {
                        cellSignalStrength2 = em1.OooO00o(cellInfo).getCellSignalStrength();
                        dbm = cellSignalStrength2.getDbm();
                    } else if (i3 >= 29 && gt1.OooO00o(cellInfo)) {
                        cellSignalStrength = ht1.OooO00o(cellInfo).getCellSignalStrength();
                        dbm = cellSignalStrength.getDbm();
                    }
                    if (Integer.MIN_VALUE == dbm) {
                        return "unknown";
                    }
                    return dbm + "dBm";
                }
            } catch (Throwable unused2) {
            }
        }
        return "unknown";
    }

    public static int st(Context context, boolean z) {
        if (sl != -1) {
            return sl;
        }
        if (z) {
            String l2 = com.byazt.eb.k.st().l("dev06", 2592000000L);
            try {
                if (!TextUtils.isEmpty(l2)) {
                    sl = Integer.parseInt(l2);
                }
            } catch (Exception unused) {
            }
            if (sl != -1) {
                return sl;
            }
        }
        if (l(context)) {
            sl = 3;
        } else if (ix(context)) {
            sl = 2;
        } else {
            sl = 1;
        }
        if (z) {
            com.byazt.eb.k.st().k("dev06", String.valueOf(sl));
        }
        return sl;
    }

    public static void st(JSONObject jSONObject) throws JSONException {
        if (ek.ix()) {
            jSONObject.putOpt("os_new", n4.f2076a);
            jSONObject.putOpt("harmonyos_api", ek.eb());
            jSONObject.putOpt("harmonyos_version", ek.re());
            jSONObject.putOpt("harmonyos_release_type", ek.mi());
            jSONObject.putOpt("harmonyos_build_version", ek.dm());
            jSONObject.putOpt("pure_mode", Integer.valueOf(ek.st(com.byazt.hv.jf.getContext()) ? 1 : 2));
        } else {
            jSONObject.putOpt("os_new", "android");
        }
        jSONObject.putOpt("rom_name", Build.BRAND);
    }

    public static String st(int i2) {
        if (i2 == 0 && !TextUtils.isEmpty(t) && !st(ek, 60000L)) {
            return t;
        }
        if (i2 == 1 && !TextUtils.isEmpty(ax) && !st(e, 60000L)) {
            return ax;
        }
        String l2 = l(i2);
        if (i2 == 0) {
            t = l2;
            ek = System.currentTimeMillis();
        } else if (i2 == 1) {
            ax = l2;
            e = System.currentTimeMillis();
        }
        return l2;
    }

    public static boolean st(long j, long j2) {
        return System.currentTimeMillis() - j > j2;
    }

    public static JSONObject st(int i2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", com.byazt.hv.dm.iy().i());
            jSONObject.put("name", com.byazt.hv.dm.iy().p());
            ix(jSONObject);
            com.byazt.hmk.ix.st(jSONObject, i2);
            jSONObject.put("is_paid_app", com.byazt.hv.dm.iy().x());
            if (!com.byazt.eb.k.st().mi(i2)) {
                jSONObject.put("network_speed", com.byazt.xn.st.st());
            }
            jSONObject.put("apk_sign", com.byazt.pv.st.lg());
            jSONObject.put("useful_open_sdk", com.byazt.nc.k.l().ix());
            jSONObject.put("real_app_name", com.byazt.pv.st.ix(com.byazt.hv.jf.getContext()));
            jSONObject.put("app_cold_startup_time", com.byazt.ox.l.eb().l());
            jSONObject.put("sdk_init_timestamp", com.byazt.ox.l.eb().k());
            if (z) {
                jSONObject.put("session_ad_index", st.addAndGet(1L));
                if (com.byazt.hv.jf.ix().ps()) {
                    long l2 = com.byazt.ox.st.l();
                    jSONObject.put("app_total_7_duration", com.byazt.ox.st.k() + l2);
                    jSONObject.put("app_use_7_duration", l2);
                    jSONObject.put("start_session", com.byazt.ox.st.eb());
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static void st(long j) {
        if (j == -1 || jf == j) {
            return;
        }
        jf = j;
        com.byazt.eb.k.st().st("dev19", j);
    }
}
