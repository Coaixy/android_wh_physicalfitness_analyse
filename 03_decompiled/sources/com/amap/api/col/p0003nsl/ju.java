package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.col.p0003nsl.kn;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.geocoder.GeocodeAddress;
import com.amap.api.services.geocoder.GeocodeQuery;
import com.hihonor.adsdk.base.g.j.e.a;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ju extends jg<GeocodeQuery, ArrayList<GeocodeAddress>> {
    public ju(Context context, GeocodeQuery geocodeQuery) {
        super(context, geocodeQuery);
    }

    private static ArrayList<GeocodeAddress> c(String str) throws AMapException {
        ArrayList<GeocodeAddress> arrayList = new ArrayList<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            return (jSONObject.has(a.Q0) && jSONObject.getInt(a.Q0) > 0) ? jw.i(jSONObject) : arrayList;
        } catch (JSONException e) {
            jo.a(e, "GeocodingHandler", "paseJSONJSONException");
            return arrayList;
        } catch (Exception e2) {
            jo.a(e2, "GeocodingHandler", "paseJSONException");
            return arrayList;
        }
    }

    @Override // com.amap.api.col.p0003nsl.jg, com.amap.api.col.p0003nsl.jf
    public final /* synthetic */ Object a(String str) throws AMapException {
        return c(str);
    }

    @Override // com.amap.api.col.p0003nsl.jf
    public final kn.b e() {
        kn.b bVar = new kn.b();
        bVar.f2829a = getURL() + c() + "language=" + ServiceSettings.getInstance().getLanguage();
        return bVar;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        return jn.a() + "/geocode/geo?";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p0003nsl.jg, com.amap.api.col.p0003nsl.jf
    public final String c() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("output=json&address=");
        stringBuffer.append(jg.b(((GeocodeQuery) ((jf) this).b).getLocationName()));
        String city = ((GeocodeQuery) ((jf) this).b).getCity();
        if (!jw.i(city)) {
            String b = jg.b(city);
            stringBuffer.append("&city=");
            stringBuffer.append(b);
        }
        if (!jw.i(((GeocodeQuery) ((jf) this).b).getCountry())) {
            stringBuffer.append("&country=");
            stringBuffer.append(jg.b(((GeocodeQuery) ((jf) this).b).getCountry()));
        }
        stringBuffer.append("&key=" + mf.f(((jf) this).e));
        return stringBuffer.toString();
    }
}
