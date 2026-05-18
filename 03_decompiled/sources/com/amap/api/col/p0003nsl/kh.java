package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.kn;
import com.amap.api.col.p0003nsl.kp;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItemV2;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.poisearch.PoiResultV2;
import com.hihonor.adsdk.base.g.j.e.a;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class kh extends kd<kl, PoiResultV2> {
    private int g;
    private boolean h;

    public kh(Context context, kl klVar) {
        super(context, klVar);
        this.g = 0;
        this.h = false;
    }

    private static String b(boolean z) {
        return z ? "distance" : "weight";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p0003nsl.jg, com.amap.api.col.p0003nsl.jf
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public PoiResultV2 a(String str) throws AMapException {
        ArrayList<PoiItemV2> arrayList = new ArrayList<>();
        if (str == null) {
            T t = ((jf) this).b;
            return PoiResultV2.createPagedResult(((kl) t).f2825a, ((kl) t).b, this.g, arrayList);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.g = jSONObject.optInt(a.Q0);
            arrayList = jw.d(jSONObject);
        } catch (JSONException e) {
            jo.a(e, "PoiSearchKeywordHandler", "paseJSONJSONException");
        } catch (Exception e2) {
            jo.a(e2, "PoiSearchKeywordHandler", "paseJSONException");
        }
        T t2 = ((jf) this).b;
        return PoiResultV2.createPagedResult(((kl) t2).f2825a, ((kl) t2).b, this.g, arrayList);
    }

    private static kp f() {
        ko a2 = kn.a().a("regeo");
        if (a2 == null) {
            return null;
        }
        return (kp) a2;
    }

    @Override // com.amap.api.col.p0003nsl.jg, com.amap.api.col.p0003nsl.jf
    public final String c() {
        return a(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p0003nsl.jf
    public final kn.b e() {
        kn.b bVar = new kn.b();
        if (this.h) {
            kp f = f();
            double a2 = f != null ? f.a() : 0.0d;
            bVar.f2829a = getURL() + a(false) + "language=" + ServiceSettings.getInstance().getLanguage();
            if (((kl) ((jf) this).b).b.getShape().equals("Bound")) {
                bVar.b = new kp.a(jo.a(((kl) ((jf) this).b).b.getCenter().getLatitude()), jo.a(((kl) ((jf) this).b).b.getCenter().getLongitude()), a2);
            }
        } else {
            bVar.f2829a = getURL() + c() + "language=" + ServiceSettings.getInstance().getLanguage();
        }
        return bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        String str = jn.c() + "/place";
        T t = ((jf) this).b;
        if (((kl) t).b == null) {
            return str + "/text?";
        }
        if (((kl) t).b.getShape().equals("Bound")) {
            String str2 = str + "/around?";
            this.h = true;
            return str2;
        }
        if (!((kl) ((jf) this).b).b.getShape().equals("Rectangle") && !((kl) ((jf) this).b).b.getShape().equals("Polygon")) {
            return str;
        }
        return str + "/polygon?";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String a(boolean z) {
        List<LatLonPoint> polyGonList;
        StringBuilder sb = new StringBuilder();
        sb.append("output=json");
        T t = ((jf) this).b;
        if (((kl) t).b != null) {
            if (((kl) t).b.getShape().equals("Bound")) {
                if (z) {
                    double a2 = jo.a(((kl) ((jf) this).b).b.getCenter().getLongitude());
                    double a3 = jo.a(((kl) ((jf) this).b).b.getCenter().getLatitude());
                    sb.append("&location=");
                    sb.append(a2 + "," + a3);
                }
                sb.append("&radius=");
                sb.append(((kl) ((jf) this).b).b.getRange());
                sb.append("&sortrule=");
                sb.append(b(((kl) ((jf) this).b).b.isDistanceSort()));
            } else if (((kl) ((jf) this).b).b.getShape().equals("Rectangle")) {
                LatLonPoint lowerLeft = ((kl) ((jf) this).b).b.getLowerLeft();
                LatLonPoint upperRight = ((kl) ((jf) this).b).b.getUpperRight();
                double a4 = jo.a(lowerLeft.getLatitude());
                double a5 = jo.a(lowerLeft.getLongitude());
                double a6 = jo.a(upperRight.getLatitude());
                sb.append("&polygon=" + a5 + "," + a4 + ";" + jo.a(upperRight.getLongitude()) + "," + a6);
            } else if (((kl) ((jf) this).b).b.getShape().equals("Polygon") && (polyGonList = ((kl) ((jf) this).b).b.getPolyGonList()) != null && polyGonList.size() > 0) {
                sb.append("&polygon=" + jo.a(polyGonList));
            }
        }
        String city = ((kl) ((jf) this).b).f2825a.getCity();
        if (!kd.c(city)) {
            String b = jg.b(city);
            sb.append("&region=");
            sb.append(b);
        }
        String b2 = jg.b(((kl) ((jf) this).b).f2825a.getQueryString());
        if (!kd.c(b2)) {
            sb.append("&keywords=");
            sb.append(b2);
        }
        sb.append("&page_size=");
        sb.append(((kl) ((jf) this).b).f2825a.getPageSize());
        sb.append("&page_num=");
        sb.append(((kl) ((jf) this).b).f2825a.getPageNum());
        String building = ((kl) ((jf) this).b).f2825a.getBuilding();
        if (building != null && building.trim().length() > 0) {
            sb.append("&building=");
            sb.append(((kl) ((jf) this).b).f2825a.getBuilding());
        }
        String b3 = jg.b(((kl) ((jf) this).b).f2825a.getCategory());
        if (!kd.c(b3)) {
            sb.append("&types=");
            sb.append(b3);
        }
        String a7 = kd.a(((kl) ((jf) this).b).f2825a.getShowFields());
        if (a7 != null) {
            sb.append("&show_fields=");
            sb.append(a7);
        }
        sb.append("&key=");
        sb.append(mf.f(((jf) this).e));
        if (((kl) ((jf) this).b).f2825a.getCityLimit()) {
            sb.append("&citylimit=true");
        } else {
            sb.append("&citylimit=false");
        }
        if (this.h) {
            if (((kl) ((jf) this).b).f2825a.isSpecial()) {
                sb.append("&special=1");
            } else {
                sb.append("&special=0");
            }
        }
        String channel = ((kl) ((jf) this).b).f2825a.getChannel();
        if (!TextUtils.isEmpty(channel)) {
            sb.append("&channel=");
            sb.append(channel);
        }
        String premium = ((kl) ((jf) this).b).f2825a.getPremium();
        if (!TextUtils.isEmpty(premium)) {
            sb.append("&permium=");
            sb.append(premium);
        }
        T t2 = ((jf) this).b;
        if (((kl) t2).b == null && ((kl) t2).f2825a.getLocation() != null) {
            sb.append("&sortrule=");
            sb.append(b(((kl) ((jf) this).b).f2825a.isDistanceSort()));
            double a8 = jo.a(((kl) ((jf) this).b).f2825a.getLocation().getLongitude());
            double a9 = jo.a(((kl) ((jf) this).b).f2825a.getLocation().getLatitude());
            sb.append("&location=");
            sb.append(a8 + "," + a9);
        }
        return sb.toString();
    }
}
