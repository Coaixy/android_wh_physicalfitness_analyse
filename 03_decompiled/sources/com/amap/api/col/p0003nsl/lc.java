package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.weather.LocalWeatherForecast;
import com.amap.api.services.weather.WeatherSearchQuery;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class lc extends le<WeatherSearchQuery, LocalWeatherForecast> {
    private LocalWeatherForecast g;

    public lc(Context context, WeatherSearchQuery weatherSearchQuery) {
        super(context, weatherSearchQuery);
        this.g = new LocalWeatherForecast();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p0003nsl.jg, com.amap.api.col.p0003nsl.jf
    public final String c() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("output=json");
        String city = ((WeatherSearchQuery) ((jf) this).b).getCity();
        if (!jw.i(city)) {
            String b = jg.b(city);
            stringBuffer.append("&city=");
            stringBuffer.append(b);
        }
        stringBuffer.append("&extensions=all");
        stringBuffer.append("&key=" + mf.f(((jf) this).e));
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.p0003nsl.le, com.amap.api.col.p0003nsl.pa
    public final /* bridge */ /* synthetic */ String getURL() {
        return super.getURL();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.amap.api.col.p0003nsl.jg, com.amap.api.col.p0003nsl.jf
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public LocalWeatherForecast a(String str) throws AMapException {
        LocalWeatherForecast h = jw.h(str);
        this.g = h;
        return h;
    }
}
