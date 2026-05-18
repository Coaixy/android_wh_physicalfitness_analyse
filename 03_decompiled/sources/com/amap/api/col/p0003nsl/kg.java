package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.col.p0003nsl.kn;
import com.amap.api.col.p0003nsl.kp;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.core.SuggestionCity;
import com.amap.api.services.poisearch.PoiResult;
import com.hihonor.adsdk.base.g.j.e.a;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class kg extends kd<kk, PoiResult> {
    private int g;
    private boolean h;
    private List<String> i;
    private List<SuggestionCity> j;

    public kg(Context context, kk kkVar) {
        super(context, kkVar);
        this.g = 0;
        this.h = false;
        this.i = new ArrayList();
        this.j = new ArrayList();
    }

    private static String b(boolean z) {
        return z ? "distance" : "weight";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p0003nsl.jg, com.amap.api.col.p0003nsl.jf
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public PoiResult a(String str) throws AMapException {
        JSONObject jSONObject;
        ArrayList<PoiItem> arrayList = new ArrayList<>();
        if (str == null) {
            T t = ((jf) this).b;
            return PoiResult.createPagedResult(((kk) t).f2824a, ((kk) t).b, this.i, this.j, ((kk) t).f2824a.getPageSize(), this.g, arrayList);
        }
        try {
            jSONObject = new JSONObject(str);
            this.g = jSONObject.optInt(a.Q0);
            arrayList = jw.c(jSONObject);
        } catch (JSONException e) {
            jo.a(e, "PoiSearchKeywordHandler", "paseJSONJSONException");
        } catch (Exception e2) {
            jo.a(e2, "PoiSearchKeywordHandler", "paseJSONException");
        }
        if (!jSONObject.has("suggestion")) {
            T t2 = ((jf) this).b;
            return PoiResult.createPagedResult(((kk) t2).f2824a, ((kk) t2).b, this.i, this.j, ((kk) t2).f2824a.getPageSize(), this.g, arrayList);
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("suggestion");
        if (optJSONObject == null) {
            T t3 = ((jf) this).b;
            return PoiResult.createPagedResult(((kk) t3).f2824a, ((kk) t3).b, this.i, this.j, ((kk) t3).f2824a.getPageSize(), this.g, arrayList);
        }
        this.j = jw.a(optJSONObject);
        this.i = jw.b(optJSONObject);
        ArrayList<PoiItem> arrayList2 = arrayList;
        T t4 = ((jf) this).b;
        return PoiResult.createPagedResult(((kk) t4).f2824a, ((kk) t4).b, this.i, this.j, ((kk) t4).f2824a.getPageSize(), this.g, arrayList2);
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
            if (((kk) ((jf) this).b).b.getShape().equals("Bound")) {
                bVar.b = new kp.a(jo.a(((kk) ((jf) this).b).b.getCenter().getLatitude()), jo.a(((kk) ((jf) this).b).b.getCenter().getLongitude()), a2);
            }
        } else {
            bVar.f2829a = getURL() + c() + "language=" + ServiceSettings.getInstance().getLanguage();
        }
        return bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        String str = jn.a() + "/place";
        T t = ((jf) this).b;
        if (((kk) t).b == null) {
            return str + "/text?";
        }
        if (((kk) t).b.getShape().equals("Bound")) {
            String str2 = str + "/around?";
            this.h = true;
            return str2;
        }
        if (!((kk) ((jf) this).b).b.getShape().equals("Rectangle") && !((kk) ((jf) this).b).b.getShape().equals("Polygon")) {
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
        if (((kk) t).b != null) {
            if (((kk) t).b.getShape().equals("Bound")) {
                if (z) {
                    double a2 = jo.a(((kk) ((jf) this).b).b.getCenter().getLongitude());
                    double a3 = jo.a(((kk) ((jf) this).b).b.getCenter().getLatitude());
                    sb.append("&location=");
                    sb.append(a2 + "," + a3);
                }
                sb.append("&radius=");
                sb.append(((kk) ((jf) this).b).b.getRange());
                sb.append("&sortrule=");
                sb.append(b(((kk) ((jf) this).b).b.isDistanceSort()));
            } else if (((kk) ((jf) this).b).b.getShape().equals("Rectangle")) {
                LatLonPoint lowerLeft = ((kk) ((jf) this).b).b.getLowerLeft();
                LatLonPoint upperRight = ((kk) ((jf) this).b).b.getUpperRight();
                double a4 = jo.a(lowerLeft.getLatitude());
                double a5 = jo.a(lowerLeft.getLongitude());
                double a6 = jo.a(upperRight.getLatitude());
                sb.append("&polygon=" + a5 + "," + a4 + ";" + jo.a(upperRight.getLongitude()) + "," + a6);
            } else if (((kk) ((jf) this).b).b.getShape().equals("Polygon") && (polyGonList = ((kk) ((jf) this).b).b.getPolyGonList()) != null && polyGonList.size() > 0) {
                sb.append("&polygon=" + jo.a(polyGonList));
            }
        }
        String city = ((kk) ((jf) this).b).f2824a.getCity();
        if (!kd.c(city)) {
            String b = jg.b(city);
            sb.append("&city=");
            sb.append(b);
        }
        String b2 = jg.b(((kk) ((jf) this).b).f2824a.getQueryString());
        if (!kd.c(b2)) {
            sb.append("&keywords=");
            sb.append(b2);
        }
        sb.append("&offset=");
        sb.append(((kk) ((jf) this).b).f2824a.getPageSize());
        sb.append("&page=");
        sb.append(((kk) ((jf) this).b).f2824a.getPageNum());
        String building = ((kk) ((jf) this).b).f2824a.getBuilding();
        if (building != null && building.trim().length() > 0) {
            sb.append("&building=");
            sb.append(((kk) ((jf) this).b).f2824a.getBuilding());
        }
        String b3 = jg.b(((kk) ((jf) this).b).f2824a.getCategory());
        if (!kd.c(b3)) {
            sb.append("&types=");
            sb.append(b3);
        }
        if (kd.c(((kk) ((jf) this).b).f2824a.getExtensions())) {
            sb.append("&extensions=base");
        } else {
            sb.append("&extensions=");
            sb.append(((kk) ((jf) this).b).f2824a.getExtensions());
        }
        sb.append("&key=");
        sb.append(mf.f(((jf) this).e));
        if (((kk) ((jf) this).b).f2824a.getCityLimit()) {
            sb.append("&citylimit=true");
        } else {
            sb.append("&citylimit=false");
        }
        if (((kk) ((jf) this).b).f2824a.isRequireSubPois()) {
            sb.append("&children=1");
        } else {
            sb.append("&children=0");
        }
        if (this.h) {
            if (((kk) ((jf) this).b).f2824a.isSpecial()) {
                sb.append("&special=1");
            } else {
                sb.append("&special=0");
            }
        }
        T t2 = ((jf) this).b;
        if (((kk) t2).b == null && ((kk) t2).f2824a.getLocation() != null) {
            sb.append("&sortrule=");
            sb.append(b(((kk) ((jf) this).b).f2824a.isDistanceSort()));
            double a7 = jo.a(((kk) ((jf) this).b).f2824a.getLocation().getLongitude());
            double a8 = jo.a(((kk) ((jf) this).b).f2824a.getLocation().getLatitude());
            sb.append("&location=");
            sb.append(a7 + "," + a8);
        }
        return sb.toString();
    }
}
