package com.yfanads.android.adx.service;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.yfanads.android.adx.service.b;
import com.yfanads.android.utils.YFLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public Location f12502a;
    public LocationManager b;
    public volatile boolean c = false;
    public final a d;

    public class a implements LocationListener {
        @Override // android.location.LocationListener
        public final void onLocationChanged(@NonNull Location location) {
            C1183b.f12503a.f12502a = location;
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(@NonNull String str) {
            YFLog.high("onProviderDisabled");
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(@NonNull String str) {
            YFLog.high("onProviderEnabled");
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i, Bundle bundle) {
            YFLog.high("onStatusChanged");
        }
    }

    /* renamed from: com.yfanads.android.adx.service.b$b, reason: collision with other inner class name */
    public static final class C1183b {

        /* renamed from: a, reason: collision with root package name */
        public static final b f12503a = new b();
    }

    public b() {
        try {
            this.d = new a();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Context context, String str) {
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            this.b.requestLocationUpdates(str, 1000L, 10.0f, this.d);
        }
    }

    public final void b(final Context context, final String str) {
        try {
            if (this.c) {
                com.yfanads.android.adx.utils.a.c("requestLocationUpdates isUpdLocation is starting, return.");
                return;
            }
            com.yfanads.android.adx.utils.a.c("requestLocationUpdates isUpdLocation start." + this.d);
            this.c = true;
            if (this.d != null) {
                com.yfanads.android.adx.utils.b.b.post(new Runnable() { // from class: dg1
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.this.a(context, str);
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
