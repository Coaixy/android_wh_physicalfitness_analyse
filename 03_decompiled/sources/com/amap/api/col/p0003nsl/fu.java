package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.navi.model.search.LatLonPoint;
import com.amap.api.navi.model.search.Tip;
import com.amap.api.services.district.DistrictSearchQuery;
import com.hihonor.adsdk.base.g.j.e.a;
import java.util.ArrayList;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class fu extends ft<fl, ArrayList<Tip>> {
    public fu(Context context, fl flVar) {
        super(context, flVar);
    }

    private static ArrayList<Tip> d(String str) {
        try {
            return a(new JSONObject(str));
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.amap.api.col.p0003nsl.ft, com.amap.api.col.p0003nsl.fs
    public final /* synthetic */ Object a(String str) throws fi {
        return d(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p0003nsl.ft, com.amap.api.col.p0003nsl.fs
    public final String c() {
        StringBuilder sb = new StringBuilder();
        sb.append("output=json&keywords=");
        sb.append(ft.b(((fl) ((fs) this).f2628a).a()));
        String c = ((fl) ((fs) this).f2628a).c();
        if (!ft.c(c)) {
            String b = ft.b(c);
            sb.append("&city=");
            sb.append(b);
        }
        String b2 = ((fl) ((fs) this).f2628a).b();
        if (!ft.c(b2)) {
            String b3 = ft.b(b2);
            sb.append("&type=");
            sb.append(b3);
        }
        if (((fl) ((fs) this).f2628a).d()) {
            sb.append("&citylimit=true");
        } else {
            sb.append("&citylimit=false");
        }
        LatLonPoint e = ((fl) ((fs) this).f2628a).e();
        if (e != null) {
            sb.append("&location=");
            sb.append(e.getLongitude());
            sb.append(",");
            sb.append(e.getLatitude());
        }
        sb.append("&key=");
        sb.append(mf.f(((fs) this).c));
        return sb.toString();
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        return "http://restsdk.amap.com/v3/assistant/inputtips?";
    }

    private static String a(JSONObject jSONObject, String str) throws JSONException {
        return (jSONObject == null || !jSONObject.has(str) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(jSONObject.getString(str))) ? "" : jSONObject.optString(str).trim();
    }

    private static ArrayList<Tip> a(JSONObject jSONObject) throws JSONException {
        ArrayList<Tip> arrayList = new ArrayList<>();
        JSONArray optJSONArray = jSONObject.optJSONArray("tips");
        if (optJSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            Tip tip = new Tip();
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                tip.setName(a(optJSONObject, "name"));
                tip.setDistrict(a(optJSONObject, DistrictSearchQuery.KEYWORDS_DISTRICT));
                tip.setAdcode(a(optJSONObject, "adcode"));
                tip.setID(a(optJSONObject, "id"));
                tip.setAddress(a(optJSONObject, a.G0));
                tip.setTypeCode(a(optJSONObject, "typecode"));
                String a2 = a(optJSONObject, "location");
                if (!TextUtils.isEmpty(a2)) {
                    String[] split = a2.split(",");
                    if (split.length == 2) {
                        tip.setPosition(new LatLonPoint(Double.parseDouble(split[1]), Double.parseDouble(split[0])));
                    }
                }
                arrayList.add(tip);
            }
        }
        return arrayList;
    }
}
