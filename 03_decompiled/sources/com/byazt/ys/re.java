package com.byazt.ys;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 999, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public static Handler ix = new Handler(Looper.getMainLooper());
    public static long st = 1800000;

    @com.byazt.od.st(st = {0, 1, 999, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public static class st implements Callable<Location> {
        public String ix;
        public LocationManager st;

        public st(LocationManager locationManager, String str) {
            this.st = locationManager;
            this.ix = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Location call() throws Exception {
            long currentTimeMillis = System.currentTimeMillis();
            Location lastKnownLocation = this.st.getLastKnownLocation(this.ix);
            com.byazt.orw.ix.st("AdLocationUtils", "location:" + lastKnownLocation + ",getLastKnownLocation use time :" + (System.currentTimeMillis() - currentTimeMillis));
            return lastKnownLocation;
        }
    }

    private static boolean ix(Context context) {
        long ix2 = qj.st((String) null, context).ix("lbstime", -1L);
        return ix2 == -1 || System.currentTimeMillis() - ix2 > st;
    }

    private static eb k(final Context context) {
        final LocationManager locationManager = (LocationManager) context.getSystemService("location");
        eb ebVar = null;
        if (locationManager != null) {
            try {
                Location st2 = st(locationManager);
                if (st2 != null && ix(st2)) {
                    ix(context, st2);
                    ebVar = new eb((float) st2.getLatitude(), (float) st2.getLongitude());
                }
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.byazt.ys.re.1
                        @Override // java.lang.Runnable
                        public void run() {
                            re.ix(context, locationManager);
                        }
                    });
                } else {
                    ix(context, locationManager);
                }
            } catch (Throwable th) {
                if (com.byazt.orw.ix.ix()) {
                    com.byazt.hd.ax.st(th);
                }
            }
        }
        return ebVar;
    }

    @Nullable
    private static eb l(Context context) {
        qj st2 = qj.st((String) null, context);
        float ix2 = st2.ix("latitude", -1.0f);
        float ix3 = st2.ix("longitude", -1.0f);
        if (ix2 == -1.0f || ix3 == -1.0f) {
            return null;
        }
        return new eb(ix2, ix3);
    }

    private static String ix(LocationManager locationManager) {
        if (locationManager.isProviderEnabled(GeocodeSearch.GPS)) {
            return GeocodeSearch.GPS;
        }
        if (locationManager.isProviderEnabled("network")) {
            return "network";
        }
        if (locationManager.isProviderEnabled("passive")) {
            return "passive";
        }
        return null;
    }

    @Nullable
    public static eb st(Context context) {
        if (!com.byazt.cm.st.v().jf().st()) {
            return null;
        }
        Context context2 = context == null ? com.byazt.cm.ix.getContext() : context.getApplicationContext();
        if (context2 == null) {
            return null;
        }
        eb l = l(context2);
        if (!ix(context2)) {
            return l;
        }
        int st2 = com.byazt.rs.l.st(context2, "android.permission.ACCESS_FINE_LOCATION");
        int st3 = com.byazt.rs.l.st(context2, "android.permission.ACCESS_COARSE_LOCATION");
        if (st2 == 0 || st3 == 0) {
            return k(context2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(final Context context, final LocationManager locationManager) {
        if (context == null || locationManager == null) {
            return;
        }
        final LocationListener locationListener = new LocationListener() { // from class: com.byazt.ys.re.2
            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                if (location != null && re.ix(location)) {
                    re.ix(context, location);
                }
                re.ix(locationManager, this);
            }

            @Override // android.location.LocationListener
            public void onProviderDisabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onStatusChanged(String str, int i, Bundle bundle) {
            }
        };
        try {
            String ix2 = ix(locationManager);
            if (TextUtils.isEmpty(ix2)) {
                return;
            }
            locationManager.requestSingleUpdate(ix2, locationListener, Looper.getMainLooper());
            ix.postDelayed(new Runnable() { // from class: com.byazt.ys.re.3
                @Override // java.lang.Runnable
                public void run() {
                    re.ix(locationManager, locationListener);
                }
            }, 30000L);
        } catch (Throwable th) {
            if (com.byazt.orw.ix.ix()) {
                com.byazt.hd.ax.st(th);
            }
            ix(locationManager, locationListener);
        }
    }

    private static Location st(LocationManager locationManager) {
        Location st2 = st(locationManager, GeocodeSearch.GPS);
        if (st2 == null) {
            st2 = st(locationManager, "network");
        }
        return st2 == null ? st(locationManager, "passive") : st2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(LocationManager locationManager, LocationListener locationListener) {
        if (locationManager == null || locationListener == null) {
            return;
        }
        try {
            locationManager.removeUpdates(locationListener);
        } catch (Throwable th) {
            if (com.byazt.orw.ix.ix()) {
                com.byazt.hd.ax.st(th);
            }
        }
    }

    private static Location st(LocationManager locationManager, String str) {
        try {
            FutureTask futureTask = new FutureTask(new st(locationManager, str));
            com.byazt.orw.eb.k(futureTask);
            Location location = (Location) futureTask.get(1L, TimeUnit.SECONDS);
            com.byazt.orw.ix.st("AdLocationUtils", "location:".concat(String.valueOf(location)));
            return location;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(Context context, Location location) {
        if (ix(location)) {
            qj st2 = qj.st((String) null, context);
            st2.st("latitude", (float) location.getLatitude());
            st2.st("longitude", (float) location.getLongitude());
            st2.st("lbstime", System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean ix(Location location) {
        return (location.getLatitude() == 0.0d || location.getLongitude() == 0.0d) ? false : true;
    }
}
