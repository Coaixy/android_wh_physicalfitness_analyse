package com.byazt.hd;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.igexin.sdk.PushConsts;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 874, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class gi {
    public static final Object st = new Object();
    public static final Map<st, Object> ix = new ConcurrentHashMap();
    public static AtomicBoolean l = new AtomicBoolean(false);
    public static volatile int k = -1;
    public static volatile long eb = 0;
    public static volatile int re = 60000;
    public static iy mi = null;
    public static final AtomicBoolean dm = new AtomicBoolean(false);

    @com.byazt.od.st(st = {0, 1, 874, 1930})
    public static class ix extends BroadcastReceiver {
        private ix() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z = false;
            boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
            if (gi.ix != null && gi.ix.size() > 0) {
                z = true;
            }
            gi.ix(context, intent, z, booleanExtra);
        }
    }

    public interface st {
        void st(Context context, Intent intent, boolean z, int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(final Context context, final Intent intent, final boolean z, final boolean z2) {
        if (!z && z2) {
            k = 0;
        } else if (dm.compareAndSet(false, true)) {
            com.byazt.id.mi.ix(new com.byazt.id.lg("getNetworkType") { // from class: com.byazt.hd.gi.1
                @Override // java.lang.Runnable
                public void run() {
                    int unused = gi.k = z2 ? 0 : gi.ix(context);
                    if (z) {
                        gi.ix(context, intent, gi.k, z2);
                    }
                    gi.dm.set(false);
                }
            });
        }
    }

    private static int l(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    return type != 1 ? 1 : 4;
                }
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return 2;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        return 3;
                    case 13:
                    case 18:
                    case 19:
                        iy iyVar = mi;
                        return (iyVar == null || !iyVar.st(context, telephonyManager)) ? 5 : 6;
                    case 20:
                        return 6;
                    default:
                        String subtypeName = activeNetworkInfo.getSubtypeName();
                        return (TextUtils.isEmpty(subtypeName) || !(subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000"))) ? 1 : 3;
                }
            }
            return 0;
        } catch (Throwable unused) {
            return 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(Context context, Intent intent, int i, boolean z) {
        Map<st, Object> map = ix;
        if (map == null || map.size() <= 0) {
            return;
        }
        for (st stVar : map.keySet()) {
            if (stVar != null) {
                stVar.st(context, intent, !z, i);
            }
        }
    }

    public static void st(iy iyVar) {
        mi = iyVar;
    }

    public static int st(Context context, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (eb + j <= elapsedRealtime) {
            return ix(context);
        }
        if (k == -1) {
            return ix(context);
        }
        if (elapsedRealtime - eb >= re) {
            ix(context, (Intent) null, false, false);
        }
        return k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int ix(Context context) {
        k = l(context);
        eb = SystemClock.elapsedRealtime();
        return k;
    }

    public static void st(st stVar, Context context) {
        if (stVar == null) {
            return;
        }
        if (!l.get()) {
            try {
                context.registerReceiver(new ix(), new IntentFilter(PushConsts.ACTION_BROADCAST_NETWORK_CHANGE));
                l.set(true);
            } catch (Throwable unused) {
            }
        }
        ix.put(stVar, st);
    }

    public static void st(st stVar) {
        if (stVar == null) {
            return;
        }
        ix.remove(stVar);
    }
}
