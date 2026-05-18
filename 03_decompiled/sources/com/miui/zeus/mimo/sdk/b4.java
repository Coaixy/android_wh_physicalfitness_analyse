package com.miui.zeus.mimo.sdk;

import android.annotation.SuppressLint;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;

@SuppressLint({"MissingPermission"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b4 {
    public static b4 f;
    public d b;
    public final LocationListener c = new a();
    public final LocationListener d = new b();
    public final LocationListener e = new c();

    /* renamed from: a, reason: collision with root package name */
    public LocationManager f6635a = (LocationManager) p8.a().getSystemService(ijiami_1011.s.s.s.d(new byte[]{15, 12, 82, 81, 69, 80, 14, 11}, "cc1019"));

    public class a implements LocationListener {
        public a() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            b4.a(b4.this, location);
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
    }

    public class b implements LocationListener {
        public b() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            b4.a(b4.this, location);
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
    }

    public class c implements LocationListener {
        public c() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            b4.a(b4.this, location);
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
    }

    public interface d {
    }

    public final void a(LocationListener locationListener) {
        try {
            LocationManager locationManager = this.f6635a;
            if (locationManager == null || locationListener == null) {
                return;
            }
            locationManager.removeUpdates(locationListener);
        } catch (Exception unused) {
        }
    }

    public final boolean b() {
        boolean z;
        if (!a()) {
            return false;
        }
        if (this.f6635a != null) {
            a(this.c);
            a(this.d);
            a(this.e);
        }
        try {
            if (this.f6635a.isProviderEnabled(ijiami_1011.s.s.s.d(new byte[]{11, 93, 70, 17, 88, 16, 10}, "e82f7b")) && (a(ijiami_1011.s.s.s.d(new byte[]{85, 11, 6, Ascii.DC4, 86, 92, 5, 75, 66, 85, 69, 11, 93, Ascii.SYN, 17, 15, 86, 91, 79, 36, 113, 115, 114, 53, 103, 58, 36, 47, 119, 112, 62, 41, 125, 115, 118, 50, 125, 42, 44}, "4ebf95")) || a(ijiami_1011.s.s.s.d(new byte[]{5, 87, 82, 71, 12, 94, 5, 75, 66, 85, 69, 11, 13, 74, 69, 92, 12, 89, 79, 36, 113, 115, 114, 53, 55, 102, 117, 122, 34, 101, 50, 32, 109, 124, 120, 37, 37, 109, Byte.MAX_VALUE, 122, 45}, "d965c7")))) {
                this.f6635a.requestLocationUpdates(ijiami_1011.s.s.s.d(new byte[]{94, 93, 65, Ascii.NAK, 11, 16, 10}, "085bdb"), 1000L, 100.0f, this.c);
                z = true;
            } else {
                z = false;
            }
            if (a(ijiami_1011.s.s.s.d(new byte[]{0, 87, 81, 68, 10, 80, 5, 75, 66, 85, 69, 11, 8, 74, 70, 95, 10, 87, 79, 36, 113, 115, 114, 53, 50, 102, 115, Byte.MAX_VALUE, 43, 124, 62, 41, 125, 115, 118, 50, 40, 118, 123}, "a956e9"))) {
                if (this.f6635a.isProviderEnabled(ijiami_1011.s.s.s.d(new byte[]{87, 65, 74}, "0195e3"))) {
                    this.f6635a.requestLocationUpdates(ijiami_1011.s.s.s.d(new byte[]{84, 65, 65}, "3125f4"), 1000L, 100.0f, this.d);
                    z = true;
                }
                if (this.f6635a.isProviderEnabled(ijiami_1011.s.s.s.d(new byte[]{68, 82, Ascii.SYN, SignedBytes.MAX_POWER_OF_TWO, 91, 69, 4}, "43e323"))) {
                    this.f6635a.requestLocationUpdates(ijiami_1011.s.s.s.d(new byte[]{68, 7, Ascii.ETB, Ascii.SYN, 10, Ascii.NAK, 4}, "4fdecc"), 1000L, 100.0f, this.e);
                    return true;
                }
            }
            return z;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void a(b4 b4Var, Location location) {
        b4Var.getClass();
        o8.d(new c4(b4Var, location));
    }

    public final boolean a() {
        if (this.f6635a == null) {
            this.f6635a = (LocationManager) p8.f6839a.getSystemService(ijiami_1011.s.s.s.d(new byte[]{95, 13, 86, 5, Ascii.SYN, 95, 14, 11}, "3b5db6"));
        }
        return this.f6635a != null;
    }

    public final boolean a(String str) {
        return ContextCompat.checkSelfPermission(p8.f6839a, str) == 0;
    }
}
