package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.busline.BusLineQuery;
import com.amap.api.services.busline.BusLineResult;
import com.amap.api.services.busline.BusStationQuery;
import com.amap.api.services.busline.BusStationResult;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.SuggestionCity;
import com.hihonor.adsdk.base.g.j.e.a;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class jj<T> extends jg<T, Object> {
    private int g;
    private List<String> h;
    private List<SuggestionCity> i;

    public jj(Context context, T t) {
        super(context, t);
        this.g = 0;
        this.h = new ArrayList();
        this.i = new ArrayList();
    }

    @Override // com.amap.api.col.p0003nsl.jg, com.amap.api.col.p0003nsl.jf
    public final Object a(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject optJSONObject = jSONObject.optJSONObject("suggestion");
            if (optJSONObject != null) {
                this.i = jw.a(optJSONObject);
                this.h = jw.b(optJSONObject);
            }
            this.g = jSONObject.optInt(a.Q0);
            if (((jf) this).b instanceof BusLineQuery) {
                return BusLineResult.createPagedResult((BusLineQuery) ((jf) this).b, this.g, this.i, this.h, jw.h(jSONObject));
            }
            return BusStationResult.createPagedResult((BusStationQuery) ((jf) this).b, this.g, this.i, this.h, jw.g(jSONObject));
        } catch (Exception e) {
            jo.a(e, "BusSearchServerHandler", "paseJSON");
            return null;
        }
    }

    @Override // com.amap.api.col.p0003nsl.jg, com.amap.api.col.p0003nsl.jf
    public final String c() {
        StringBuilder sb = new StringBuilder();
        sb.append("output=json");
        T t = ((jf) this).b;
        if (t instanceof BusLineQuery) {
            BusLineQuery busLineQuery = (BusLineQuery) t;
            if (TextUtils.isEmpty(busLineQuery.getExtensions())) {
                sb.append("&extensions=base");
            } else {
                sb.append("&extensions=");
                sb.append(busLineQuery.getExtensions());
            }
            if (busLineQuery.getCategory() == BusLineQuery.SearchType.BY_LINE_ID) {
                sb.append("&id=");
                sb.append(jg.b(((BusLineQuery) ((jf) this).b).getQueryString()));
            } else {
                String city = busLineQuery.getCity();
                if (!jw.i(city)) {
                    String b = jg.b(city);
                    sb.append("&city=");
                    sb.append(b);
                }
                sb.append("&keywords=" + jg.b(busLineQuery.getQueryString()));
                sb.append("&offset=" + busLineQuery.getPageSize());
                sb.append("&page=" + busLineQuery.getPageNumber());
            }
        } else {
            BusStationQuery busStationQuery = (BusStationQuery) t;
            String city2 = busStationQuery.getCity();
            if (!jw.i(city2)) {
                String b2 = jg.b(city2);
                sb.append("&city=");
                sb.append(b2);
            }
            sb.append("&keywords=" + jg.b(busStationQuery.getQueryString()));
            sb.append("&offset=" + busStationQuery.getPageSize());
            sb.append("&page=" + busStationQuery.getPageNumber());
        }
        sb.append("&key=" + mf.f(((jf) this).e));
        return sb.toString();
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        T t = ((jf) this).b;
        return jn.a() + "/bus/" + (t instanceof BusLineQuery ? ((BusLineQuery) t).getCategory() == BusLineQuery.SearchType.BY_LINE_ID ? "lineid" : ((BusLineQuery) ((jf) this).b).getCategory() == BusLineQuery.SearchType.BY_LINE_NAME ? "linename" : "" : "stopname") + "?";
    }
}
