package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.p0003nsl.jz;
import com.amap.api.col.p0003nsl.mo;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IWeatherSearch;
import com.amap.api.services.weather.LocalWeatherForecastResult;
import com.amap.api.services.weather.LocalWeatherLiveResult;
import com.amap.api.services.weather.WeatherSearch;
import com.amap.api.services.weather.WeatherSearchQuery;
import com.huawei.openalliance.ad.constant.ai;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class lv implements IWeatherSearch {

    /* renamed from: a, reason: collision with root package name */
    private Context f2890a;
    private WeatherSearchQuery b;
    private WeatherSearch.OnWeatherSearchListener c;
    private LocalWeatherLiveResult d;
    private LocalWeatherForecastResult e;
    private Handler f;

    public lv(Context context) throws AMapException {
        this.f = null;
        mp a2 = mo.a(context, jn.a(false));
        if (a2.f2985a != mo.c.SuccessCode) {
            String str = a2.b;
            throw new AMapException(str, 1, str, a2.f2985a.a());
        }
        this.f2890a = context.getApplicationContext();
        this.f = jz.a();
    }

    @Override // com.amap.api.services.interfaces.IWeatherSearch
    public final WeatherSearchQuery getQuery() {
        return this.b;
    }

    @Override // com.amap.api.services.interfaces.IWeatherSearch
    public final void searchWeatherAsyn() {
        try {
            ky.a().a(new Runnable() { // from class: com.amap.api.col.3nsl.lv.1
                @Override // java.lang.Runnable
                public final void run() {
                    Message obtainMessage = jz.a().obtainMessage();
                    obtainMessage.arg1 = 13;
                    Bundle bundle = new Bundle();
                    if (lv.this.b == null) {
                        try {
                            throw new AMapException("无效的参数 - IllegalArgumentException");
                        } catch (AMapException e) {
                            jo.a(e, "WeatherSearch", "searchWeatherAsyn");
                            return;
                        }
                    }
                    if (lv.this.b.getType() == 1) {
                        try {
                            lv lvVar = lv.this;
                            lvVar.d = lvVar.a();
                            bundle.putInt("errorCode", 1000);
                            return;
                        } catch (AMapException e2) {
                            bundle.putInt("errorCode", e2.getErrorCode());
                            jo.a(e2, "WeatherSearch", "searchWeatherAsyn");
                            return;
                        } catch (Throwable th) {
                            jo.a(th, "WeatherSearch", "searchWeatherAnsyThrowable");
                            return;
                        } finally {
                            jz.o oVar = new jz.o();
                            obtainMessage.what = ai.ak;
                            oVar.b = lv.this.c;
                            oVar.f2819a = lv.this.d;
                            obtainMessage.obj = oVar;
                            obtainMessage.setData(bundle);
                            lv.this.f.sendMessage(obtainMessage);
                        }
                    }
                    if (lv.this.b.getType() == 2) {
                        try {
                            lv lvVar2 = lv.this;
                            lvVar2.e = lvVar2.b();
                            bundle.putInt("errorCode", 1000);
                        } catch (AMapException e3) {
                            bundle.putInt("errorCode", e3.getErrorCode());
                            jo.a(e3, "WeatherSearch", "searchWeatherAsyn");
                        } catch (Throwable th2) {
                            jo.a(th2, "WeatherSearch", "searchWeatherAnsyThrowable");
                        } finally {
                            jz.n nVar = new jz.n();
                            obtainMessage.what = 1302;
                            nVar.b = lv.this.c;
                            nVar.f2818a = lv.this.e;
                            obtainMessage.obj = nVar;
                            obtainMessage.setData(bundle);
                            lv.this.f.sendMessage(obtainMessage);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IWeatherSearch
    public final void setOnWeatherSearchListener(WeatherSearch.OnWeatherSearchListener onWeatherSearchListener) {
        this.c = onWeatherSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IWeatherSearch
    public final void setQuery(WeatherSearchQuery weatherSearchQuery) {
        this.b = weatherSearchQuery;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LocalWeatherForecastResult b() throws AMapException {
        jx.a(this.f2890a);
        WeatherSearchQuery weatherSearchQuery = this.b;
        if (weatherSearchQuery == null) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        lc lcVar = new lc(this.f2890a, weatherSearchQuery);
        return LocalWeatherForecastResult.createPagedResult(lcVar.f(), lcVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LocalWeatherLiveResult a() throws AMapException {
        jx.a(this.f2890a);
        WeatherSearchQuery weatherSearchQuery = this.b;
        if (weatherSearchQuery != null) {
            ld ldVar = new ld(this.f2890a, weatherSearchQuery);
            return LocalWeatherLiveResult.createPagedResult(ldVar.f(), ldVar.d());
        }
        throw new AMapException("无效的参数 - IllegalArgumentException");
    }
}
