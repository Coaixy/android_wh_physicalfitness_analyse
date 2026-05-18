package com.byazt.iv;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static volatile long eb = 0;
    public static long ix = 60000;
    public static volatile long k = 0;
    public static volatile l l = null;
    public static long st = 1800000;

    @com.byazt.od.st(st = {0, 1, 111, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR})
    public static class ix implements Callable<Location> {
        public String ix;
        public LocationManager st;

        public ix(LocationManager locationManager, String str) {
            this.st = locationManager;
            this.ix = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Location call() throws Exception {
            System.currentTimeMillis();
            Location lastKnownLocation = this.st.getLastKnownLocation(this.ix);
            System.currentTimeMillis();
            return lastKnownLocation;
        }
    }

    @com.byazt.od.st(st = {0, 1, 111, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st implements Callable<com.byazt.cy.l> {
        private st() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public com.byazt.cy.l call() throws Exception {
            return com.byazt.hv.dm.iy().f().lg();
        }
    }

    private static LocationManager eb(Context context) {
        try {
            return (LocationManager) context.getSystemService("location");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static l k(final Context context) {
        l lVar = null;
        if (!com.byazt.hv.dm.iy().f().st()) {
            try {
                com.byazt.cy.l l2 = l();
                if (l2 != null) {
                    return new l(Double.valueOf(l2.st()).floatValue(), Double.valueOf(l2.ix()).floatValue(), System.currentTimeMillis());
                }
            } catch (Throwable unused) {
            }
            return null;
        }
        final LocationManager eb2 = eb(context);
        if (eb2 != null) {
            try {
                Location st2 = st(eb2);
                if (st2 != null && ix(st2)) {
                    lVar = new l((float) st2.getLatitude(), (float) st2.getLongitude(), System.currentTimeMillis());
                }
                com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.iv.k.2
                    @Override // java.lang.Runnable
                    public void run() {
                        k.ix(context, eb2);
                    }
                });
            } catch (Throwable th) {
                if (com.byazt.hd.ax.l()) {
                    com.byazt.hd.ax.st(th);
                }
            }
        }
        return lVar;
    }

    private static void l(final Context context) {
        com.byazt.id.mi.ix(new com.byazt.id.lg("getLocation c") { // from class: com.byazt.iv.k.1
            @Override // java.lang.Runnable
            public void run() {
                Context context2 = context;
                l k2 = k.k(context2 == null ? com.byazt.hv.jf.getContext() : context2.getApplicationContext());
                long unused = k.k = 0L;
                if (k2 != null) {
                    l unused2 = k.l = k2;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("latitude", Float.toString(k2.st));
                        jSONObject.put("longitude", Float.toString(k2.ix));
                        jSONObject.put("lbstime", k2.l);
                        String jSONObject2 = jSONObject.toString();
                        String ix2 = com.byazt.hd.st.ix(jSONObject2);
                        com.byazt.eb.k.st().k("sdk_ad_location", jSONObject2);
                        com.byazt.eb.k.st().k("new_sdk_ad_location", ix2);
                    } catch (JSONException e) {
                        com.byazt.hd.ax.st(e);
                    }
                }
            }
        });
    }

    private static boolean ix() {
        return System.currentTimeMillis() - k > ix;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static com.byazt.cy.l l() {
        try {
            final com.byazt.id.dm dmVar = new com.byazt.id.dm(new st(), 1, 2);
            com.byazt.id.mi.ix(new com.byazt.id.lg("getLastKnownLocation") { // from class: com.byazt.iv.k.4
                @Override // java.lang.Runnable
                public void run() {
                    dmVar.run();
                }
            });
            return (com.byazt.cy.l) dmVar.get(1L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
            return null;
        }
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

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(Context context, final LocationManager locationManager) {
        if (context == null || locationManager == null) {
            return;
        }
        final LocationListener locationListener = new LocationListener() { // from class: com.byazt.iv.k.5
            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                if (location != null) {
                    k.ix(location);
                }
                k.ix(locationManager, this);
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
            locationManager.requestSingleUpdate(ix2, locationListener, Looper.myLooper());
            com.byazt.hd.lg.st().postDelayed(new Runnable() { // from class: com.byazt.iv.k.6
                @Override // java.lang.Runnable
                public void run() {
                    k.ix(locationManager, locationListener);
                }
            }, 30000L);
        } catch (Throwable th) {
            if (com.byazt.hd.ax.l()) {
                com.byazt.hd.ax.st(th);
            }
            ix(locationManager, locationListener);
        }
    }

    public static com.byazt.fz.l st(Context context) {
        return st(context, !com.byazt.eb.st.ix());
    }

    public static l st(Context context, boolean z) {
        if ((l != null && !st()) || !ix()) {
            return l;
        }
        String l2 = com.byazt.hd.st.l(com.byazt.eb.k.st().k("new_sdk_ad_location", 2147483647L));
        if (l2 != null) {
            try {
                JSONObject jSONObject = new JSONObject(l2);
                String optString = jSONObject.optString("latitude");
                String optString2 = jSONObject.optString("longitude");
                long optLong = jSONObject.optLong("lbstime");
                if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                    l = new l(Float.valueOf(optString).floatValue(), Float.valueOf(optString2).floatValue(), optLong);
                    eb = optLong;
                }
            } catch (Throwable th) {
                com.byazt.hd.ax.st(th);
            }
            if (z) {
                return l;
            }
        }
        if (l != null && !st()) {
            return l;
        }
        com.byazt.cy.k f = com.byazt.hv.dm.iy().f();
        if (!f.st()) {
            com.byazt.cy.l lg = f.lg();
            if (lg != null) {
                eb = System.currentTimeMillis();
                l = new l((float) lg.st(), (float) lg.ix(), System.currentTimeMillis());
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                if (l != null) {
                    jSONObject2.put("latitude", Float.toString(l.st));
                    jSONObject2.put("longitude", Float.toString(l.ix));
                    jSONObject2.put("lbstime", l.l);
                }
                String jSONObject3 = jSONObject2.toString();
                String ix2 = com.byazt.hd.st.ix(jSONObject3);
                com.byazt.eb.k.st().k("sdk_ad_location", jSONObject3);
                com.byazt.eb.k.st().k("new_sdk_ad_location", ix2);
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
            }
            return l;
        }
        eb = System.currentTimeMillis();
        k = System.currentTimeMillis();
        l(context);
        return l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(LocationManager locationManager, LocationListener locationListener) {
        if (locationManager == null || locationListener == null) {
            return;
        }
        try {
            locationManager.removeUpdates(locationListener);
        } catch (Throwable th) {
            if (com.byazt.hd.ax.l()) {
                com.byazt.hd.ax.st(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean ix(Location location) {
        return (location.getLatitude() == 0.0d || location.getLongitude() == 0.0d) ? false : true;
    }

    private static boolean st() {
        return System.currentTimeMillis() - eb > st;
    }

    private static Location st(LocationManager locationManager) {
        Location st2 = st(locationManager, GeocodeSearch.GPS);
        if (st2 == null) {
            st2 = st(locationManager, "network");
        }
        return st2 == null ? st(locationManager, "passive") : st2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Location st(LocationManager locationManager, String str) {
        try {
            final com.byazt.id.dm dmVar = new com.byazt.id.dm(new ix(locationManager, str), 1, 2);
            com.byazt.id.mi.ix(new com.byazt.id.lg("getLastKnownLocation") { // from class: com.byazt.iv.k.3
                @Override // java.lang.Runnable
                public void run() {
                    dmVar.run();
                }
            });
            return (Location) dmVar.get(1L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
            return null;
        }
    }
}
