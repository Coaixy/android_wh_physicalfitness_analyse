package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.auto.AutoTChargeStationResult;
import com.amap.api.services.auto.AutoTSearch;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class jc extends jg<AutoTSearch.Query, AutoTChargeStationResult> {
    private jb g;

    public jc(Context context, AutoTSearch.Query query) {
        super(context, query);
        this.g = null;
        this.g = new jb(context);
    }

    @Override // com.amap.api.col.p0003nsl.jg, com.amap.api.col.p0003nsl.jf
    public final /* synthetic */ Object a(String str) throws AMapException {
        return c(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p0003nsl.jg, com.amap.api.col.p0003nsl.jf
    public final String c() {
        StringBuilder sb = new StringBuilder(this.g.a());
        String adCode = ((AutoTSearch.Query) ((jf) this).b).getAdCode();
        if (!TextUtils.isEmpty(adCode)) {
            sb.append("&adcode=");
            sb.append(jg.b(adCode));
        }
        String city = ((AutoTSearch.Query) ((jf) this).b).getCity();
        if (!TextUtils.isEmpty(city)) {
            sb.append("&city=");
            sb.append(jg.b(city));
        }
        String dataType = ((AutoTSearch.Query) ((jf) this).b).getDataType();
        if (!TextUtils.isEmpty(dataType)) {
            sb.append("&data_type=");
            sb.append(jg.b(dataType));
        }
        String geoObj = ((AutoTSearch.Query) ((jf) this).b).getGeoObj();
        if (!TextUtils.isEmpty(geoObj)) {
            sb.append("&geoobj=");
            sb.append(jg.b(geoObj));
        }
        String keywords = ((AutoTSearch.Query) ((jf) this).b).getKeywords();
        if (!TextUtils.isEmpty(keywords)) {
            sb.append("&keywords=");
            sb.append(jg.b(keywords));
        }
        sb.append("&pagenum=");
        sb.append(((AutoTSearch.Query) ((jf) this).b).getPageNum());
        sb.append("&pagesize=");
        sb.append(((AutoTSearch.Query) ((jf) this).b).getPageSize());
        sb.append("&qii=");
        sb.append(((AutoTSearch.Query) ((jf) this).b).isQii());
        String queryType = ((AutoTSearch.Query) ((jf) this).b).getQueryType();
        if (!TextUtils.isEmpty(queryType)) {
            sb.append("&query_type=");
            sb.append(jg.b(queryType));
        }
        sb.append("&range=");
        sb.append(((AutoTSearch.Query) ((jf) this).b).getRange());
        LatLonPoint latLonPoint = ((AutoTSearch.Query) ((jf) this).b).getLatLonPoint();
        if (latLonPoint != null) {
            sb.append("&longitude=");
            sb.append(latLonPoint.getLongitude());
            sb.append("&latitude=");
            sb.append(latLonPoint.getLatitude());
        }
        String userLoc = ((AutoTSearch.Query) ((jf) this).b).getUserLoc();
        if (!TextUtils.isEmpty(userLoc)) {
            sb.append("&user_loc=");
            sb.append(jg.b(userLoc));
        }
        String userCity = ((AutoTSearch.Query) ((jf) this).b).getUserCity();
        if (!TextUtils.isEmpty(userCity)) {
            sb.append("&user_city=");
            sb.append(jg.b(userCity));
        }
        AutoTSearch.FilterBox filterBox = ((AutoTSearch.Query) ((jf) this).b).getFilterBox();
        if (filterBox != null) {
            String retainState = filterBox.getRetainState();
            if (!TextUtils.isEmpty(retainState)) {
                sb.append("&retain_state=");
                sb.append(jg.b(retainState));
            }
            String checkedLevel = filterBox.getCheckedLevel();
            if (!TextUtils.isEmpty(checkedLevel)) {
                sb.append("&checked_level=");
                sb.append(jg.b(checkedLevel));
            }
            String classifyV2Data = filterBox.getClassifyV2Data();
            if (!TextUtils.isEmpty(classifyV2Data)) {
                sb.append("&classify_v2_data=");
                sb.append(jg.b(classifyV2Data));
            }
            String classifyV2Level2Data = filterBox.getClassifyV2Level2Data();
            if (!TextUtils.isEmpty(classifyV2Level2Data)) {
                sb.append("&classify_v2_level2_data=");
                sb.append(jg.b(classifyV2Level2Data));
            }
            String classifyV2Level3Data = filterBox.getClassifyV2Level3Data();
            if (!TextUtils.isEmpty(classifyV2Level3Data)) {
                sb.append("&classify_v2_level3_data=");
                sb.append(jg.b(classifyV2Level3Data));
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        try {
            String a2 = je.a(new HashMap(), ((AutoTSearch.Query) ((jf) this).b).getAccessKey());
            return jn.f() + "/ws/mapapi/poi/infolite/auto?" + a2 + "&Signature=" + je.a("POST", a2, ((AutoTSearch.Query) ((jf) this).b).getSecretKey());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static AutoTChargeStationResult c(String str) throws AMapException {
        try {
            return jd.a(new JSONObject(str));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
