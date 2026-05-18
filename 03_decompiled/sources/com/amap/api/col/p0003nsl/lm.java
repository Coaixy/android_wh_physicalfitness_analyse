package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.p0003nsl.jz;
import com.amap.api.col.p0003nsl.mo;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.geocoder.GeocodeAddress;
import com.amap.api.services.geocoder.GeocodeQuery;
import com.amap.api.services.geocoder.GeocodeResult;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.amap.api.services.geocoder.RegeocodeAddress;
import com.amap.api.services.geocoder.RegeocodeQuery;
import com.amap.api.services.geocoder.RegeocodeResult;
import com.amap.api.services.interfaces.IGeocodeSearch;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class lm implements IGeocodeSearch {

    /* renamed from: a, reason: collision with root package name */
    private Context f2853a;
    private GeocodeSearch.OnGeocodeSearchListener b;
    private Handler c;

    public lm(Context context) throws AMapException {
        mp a2 = mo.a(context, jn.a(false));
        if (a2.f2985a != mo.c.SuccessCode) {
            String str = a2.b;
            throw new AMapException(str, 1, str, a2.f2985a.a());
        }
        this.f2853a = context.getApplicationContext();
        this.c = jz.a();
    }

    @Override // com.amap.api.services.interfaces.IGeocodeSearch
    public final RegeocodeAddress getFromLocation(RegeocodeQuery regeocodeQuery) throws AMapException {
        try {
            jx.a(this.f2853a);
            if (a(regeocodeQuery)) {
                return new kr(this.f2853a, regeocodeQuery).d();
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        } catch (AMapException e) {
            jo.a(e, "GeocodeSearch", "getFromLocationAsyn");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IGeocodeSearch
    public final void getFromLocationAsyn(final RegeocodeQuery regeocodeQuery) {
        try {
            ky.a().a(new Runnable() { // from class: com.amap.api.col.3nsl.lm.1
                @Override // java.lang.Runnable
                public final void run() {
                    Message obtainMessage = jz.a().obtainMessage();
                    try {
                        try {
                            obtainMessage.arg1 = 2;
                            obtainMessage.what = 201;
                            jz.l lVar = new jz.l();
                            lVar.b = lm.this.b;
                            obtainMessage.obj = lVar;
                            lVar.f2816a = new RegeocodeResult(regeocodeQuery, lm.this.getFromLocation(regeocodeQuery));
                            obtainMessage.arg2 = 1000;
                        } catch (AMapException e) {
                            obtainMessage.arg2 = e.getErrorCode();
                        }
                    } finally {
                        lm.this.c.sendMessage(obtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            jo.a(th, "GeocodeSearch", "getFromLocationAsyn_threadcreate");
        }
    }

    @Override // com.amap.api.services.interfaces.IGeocodeSearch
    public final List<GeocodeAddress> getFromLocationName(GeocodeQuery geocodeQuery) throws AMapException {
        try {
            jx.a(this.f2853a);
            if (geocodeQuery != null) {
                return new ju(this.f2853a, geocodeQuery).d();
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        } catch (AMapException e) {
            jo.a(e, "GeocodeSearch", "getFromLocationName");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IGeocodeSearch
    public final void getFromLocationNameAsyn(final GeocodeQuery geocodeQuery) {
        try {
            ky.a().a(new Runnable() { // from class: com.amap.api.col.3nsl.lm.2
                @Override // java.lang.Runnable
                public final void run() {
                    Message obtainMessage = jz.a().obtainMessage();
                    try {
                        try {
                            obtainMessage.what = 200;
                            obtainMessage.arg1 = 2;
                            obtainMessage.arg2 = 1000;
                            jz.f fVar = new jz.f();
                            fVar.b = lm.this.b;
                            obtainMessage.obj = fVar;
                            fVar.f2810a = new GeocodeResult(geocodeQuery, lm.this.getFromLocationName(geocodeQuery));
                        } catch (AMapException e) {
                            obtainMessage.arg2 = e.getErrorCode();
                        }
                    } finally {
                        lm.this.c.sendMessage(obtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            jo.a(th, "GeocodeSearch", "getFromLocationNameAsynThrowable");
        }
    }

    @Override // com.amap.api.services.interfaces.IGeocodeSearch
    public final void setOnGeocodeSearchListener(GeocodeSearch.OnGeocodeSearchListener onGeocodeSearchListener) {
        this.b = onGeocodeSearchListener;
    }

    private static boolean a(RegeocodeQuery regeocodeQuery) {
        return (regeocodeQuery == null || regeocodeQuery.getPoint() == null || regeocodeQuery.getLatLonType() == null) ? false : true;
    }
}
