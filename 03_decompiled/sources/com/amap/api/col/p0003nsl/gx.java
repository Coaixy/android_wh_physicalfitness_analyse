package com.amap.api.col.p0003nsl;

import android.annotation.TargetApi;
import android.content.Context;
import android.location.GpsStatus;
import android.location.LocationManager;
import android.location.OnNmeaMessageListener;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.navi.model.NaviLatLng;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class gx implements AMapLocationListener {

    /* renamed from: a, reason: collision with root package name */
    private AMapLocationClient f2688a;
    private AMapLocationClientOption b;
    private AMapLocation c = null;
    private gv d;
    private LocationManager e;
    private Object f;

    /* renamed from: com.amap.api.col.3nsl.gx$2, reason: invalid class name */
    public class AnonymousClass2 implements GpsStatus.NmeaListener {
        public AnonymousClass2() {
        }

        @Override // android.location.GpsStatus.NmeaListener
        public final void onNmeaReceived(long j, String str) {
            if (gx.this.d != null) {
                gx.this.d.a(j, str);
            }
        }
    }

    public gx(Context context) {
        try {
            AMapLocationClient aMapLocationClient = new AMapLocationClient(context);
            this.f2688a = aMapLocationClient;
            aMapLocationClient.setLocationListener(this);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.e = (LocationManager) context.getSystemService("location");
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        this.b = aMapLocationClientOption;
        aMapLocationClientOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
        this.b.setNeedAddress(false);
        this.b.setOffset(true);
        this.f = new OnNmeaMessageListener() { // from class: com.amap.api.col.3nsl.gx.1
            @Override // android.location.OnNmeaMessageListener
            public final void onNmeaMessage(String str, long j) {
                if (gx.this.d != null) {
                    gx.this.d.a(j, str);
                }
            }
        };
    }

    public final void b() {
        a(1000L);
    }

    public final void c() {
        AMapLocationClient aMapLocationClient = this.f2688a;
        if (aMapLocationClient != null) {
            aMapLocationClient.stopLocation();
        }
    }

    public final void d() {
        try {
            LocationManager locationManager = this.e;
            if (locationManager != null) {
                locationManager.addNmeaListener((OnNmeaMessageListener) this.f, new Handler(Looper.getMainLooper()));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void e() {
        try {
            LocationManager locationManager = this.e;
            if (locationManager != null) {
                locationManager.removeNmeaListener((OnNmeaMessageListener) this.f);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void f() {
        AMapLocationClient aMapLocationClient = this.f2688a;
        if (aMapLocationClient != null) {
            aMapLocationClient.unRegisterLocationListener(this);
            this.f2688a.onDestroy();
        }
    }

    @Override // com.amap.api.location.AMapLocationListener
    public final void onLocationChanged(AMapLocation aMapLocation) {
        if (aMapLocation == null) {
            return;
        }
        if (aMapLocation.getErrorCode() != 0) {
            Log.e("AmapErr", "定位失败," + aMapLocation.getErrorCode() + ": " + aMapLocation.getErrorInfo());
            return;
        }
        gt.a(aMapLocation.getAltitude());
        aMapLocation.toString();
        if (aMapLocation.getLocationType() == 1) {
            this.c = aMapLocation;
        }
        gv gvVar = this.d;
        if (gvVar != null) {
            gvVar.a(aMapLocation);
        }
    }

    public final void a(gv gvVar) {
        this.d = gvVar;
    }

    public final AMapLocation a() {
        AMapLocationClient aMapLocationClient = this.f2688a;
        if (aMapLocationClient != null) {
            return aMapLocationClient.getLastKnownLocation();
        }
        return null;
    }

    @TargetApi(24)
    public final void a(long j) {
        if (this.f2688a != null) {
            this.b.setInterval(j);
            this.f2688a.setLocationOption(this.b);
            this.f2688a.startLocation();
        }
    }

    public final void a(boolean z) {
        if (this.f2688a != null) {
            this.b.setLocationCacheEnable(z);
            this.f2688a.setLocationOption(this.b);
        }
    }

    public final float a(double d, double d2) {
        if (this.c != null && hx.a(new NaviLatLng(d, d2), new NaviLatLng(this.c.getLatitude(), this.c.getLongitude())) < 50.0f) {
            return this.c.getBearing();
        }
        return 0.1111f;
    }
}
