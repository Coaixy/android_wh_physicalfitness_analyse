package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.kn;
import com.amap.api.col.p0003nsl.kp;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.geocoder.RegeocodeAddress;
import com.amap.api.services.geocoder.RegeocodeQuery;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class kr extends jg<RegeocodeQuery, RegeocodeAddress> {
    public kr(Context context, RegeocodeQuery regeocodeQuery) {
        super(context, regeocodeQuery);
    }

    private static RegeocodeAddress c(String str) throws AMapException {
        JSONObject optJSONObject;
        RegeocodeAddress regeocodeAddress = new RegeocodeAddress();
        try {
            optJSONObject = new JSONObject(str).optJSONObject("regeocode");
        } catch (JSONException e) {
            jo.a(e, "ReverseGeocodingHandler", "paseJSON");
        }
        if (optJSONObject == null) {
            return regeocodeAddress;
        }
        regeocodeAddress.setFormatAddress(jw.a(optJSONObject, "formatted_address"));
        JSONObject optJSONObject2 = optJSONObject.optJSONObject("addressComponent");
        if (optJSONObject2 != null) {
            jw.a(optJSONObject2, regeocodeAddress);
        }
        regeocodeAddress.setPois(jw.c(optJSONObject));
        JSONArray optJSONArray = optJSONObject.optJSONArray("roads");
        if (optJSONArray != null) {
            jw.b(optJSONArray, regeocodeAddress);
        }
        JSONArray optJSONArray2 = optJSONObject.optJSONArray("roadinters");
        if (optJSONArray2 != null) {
            jw.a(optJSONArray2, regeocodeAddress);
        }
        JSONArray optJSONArray3 = optJSONObject.optJSONArray("aois");
        if (optJSONArray3 != null) {
            jw.c(optJSONArray3, regeocodeAddress);
        }
        return regeocodeAddress;
    }

    private static kp f() {
        ko a2 = kn.a().a("regeo");
        if (a2 == null) {
            return null;
        }
        return (kp) a2;
    }

    @Override // com.amap.api.col.p0003nsl.jg, com.amap.api.col.p0003nsl.jf
    public final /* synthetic */ Object a(String str) throws AMapException {
        return c(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p0003nsl.jf
    public final kn.b e() {
        kp f = f();
        double a2 = f != null ? f.a() : 0.0d;
        kn.b bVar = new kn.b();
        bVar.f2829a = getURL() + a(false) + "language=" + ServiceSettings.getInstance().getLanguage();
        T t = ((jf) this).b;
        if (t != 0 && ((RegeocodeQuery) t).getPoint() != null) {
            bVar.b = new kp.a(((RegeocodeQuery) ((jf) this).b).getPoint().getLatitude(), ((RegeocodeQuery) ((jf) this).b).getPoint().getLongitude(), a2);
        }
        return bVar;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        return jn.a() + "/geocode/regeo?";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String a(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("output=json&location=");
        if (z) {
            sb.append(jo.a(((RegeocodeQuery) ((jf) this).b).getPoint().getLongitude()));
            sb.append(",");
            sb.append(jo.a(((RegeocodeQuery) ((jf) this).b).getPoint().getLatitude()));
        }
        if (!TextUtils.isEmpty(((RegeocodeQuery) ((jf) this).b).getPoiType())) {
            sb.append("&poitype=");
            sb.append(((RegeocodeQuery) ((jf) this).b).getPoiType());
        }
        if (!TextUtils.isEmpty(((RegeocodeQuery) ((jf) this).b).getMode())) {
            sb.append("&mode=");
            sb.append(((RegeocodeQuery) ((jf) this).b).getMode());
        }
        if (TextUtils.isEmpty(((RegeocodeQuery) ((jf) this).b).getExtensions())) {
            sb.append("&extensions=base");
        } else {
            sb.append("&extensions=");
            sb.append(((RegeocodeQuery) ((jf) this).b).getExtensions());
        }
        sb.append("&radius=");
        sb.append((int) ((RegeocodeQuery) ((jf) this).b).getRadius());
        sb.append("&coordsys=");
        sb.append(((RegeocodeQuery) ((jf) this).b).getLatLonType());
        sb.append("&key=");
        sb.append(mf.f(((jf) this).e));
        return sb.toString();
    }

    @Override // com.amap.api.col.p0003nsl.jg, com.amap.api.col.p0003nsl.jf
    public final String c() {
        return a(true);
    }
}
