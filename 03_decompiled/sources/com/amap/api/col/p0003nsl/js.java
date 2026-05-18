package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.RouteSearch;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class js extends jg<RouteSearch.DriveRouteQuery, DriveRouteResult> {
    public js(Context context, RouteSearch.DriveRouteQuery driveRouteQuery) {
        super(context, driveRouteQuery);
    }

    @Override // com.amap.api.col.p0003nsl.jg, com.amap.api.col.p0003nsl.jf
    public final /* synthetic */ Object a(String str) throws AMapException {
        return c(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p0003nsl.jg, com.amap.api.col.p0003nsl.jf
    public final String c() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=");
        stringBuffer.append(mf.f(((jf) this).e));
        if (((RouteSearch.DriveRouteQuery) ((jf) this).b).getFromAndTo() != null) {
            stringBuffer.append("&origin=");
            stringBuffer.append(jo.a(((RouteSearch.DriveRouteQuery) ((jf) this).b).getFromAndTo().getFrom()));
            if (!jw.i(((RouteSearch.DriveRouteQuery) ((jf) this).b).getFromAndTo().getStartPoiID())) {
                stringBuffer.append("&originid=");
                stringBuffer.append(((RouteSearch.DriveRouteQuery) ((jf) this).b).getFromAndTo().getStartPoiID());
            }
            stringBuffer.append("&destination=");
            stringBuffer.append(jo.a(((RouteSearch.DriveRouteQuery) ((jf) this).b).getFromAndTo().getTo()));
            if (!jw.i(((RouteSearch.DriveRouteQuery) ((jf) this).b).getFromAndTo().getDestinationPoiID())) {
                stringBuffer.append("&destinationid=");
                stringBuffer.append(((RouteSearch.DriveRouteQuery) ((jf) this).b).getFromAndTo().getDestinationPoiID());
            }
            if (!jw.i(((RouteSearch.DriveRouteQuery) ((jf) this).b).getFromAndTo().getOriginType())) {
                stringBuffer.append("&origintype=");
                stringBuffer.append(((RouteSearch.DriveRouteQuery) ((jf) this).b).getFromAndTo().getOriginType());
            }
            if (!jw.i(((RouteSearch.DriveRouteQuery) ((jf) this).b).getFromAndTo().getDestinationType())) {
                stringBuffer.append("&destinationtype=");
                stringBuffer.append(((RouteSearch.DriveRouteQuery) ((jf) this).b).getFromAndTo().getDestinationType());
            }
            if (!jw.i(((RouteSearch.DriveRouteQuery) ((jf) this).b).getFromAndTo().getPlateProvince())) {
                stringBuffer.append("&province=");
                stringBuffer.append(((RouteSearch.DriveRouteQuery) ((jf) this).b).getFromAndTo().getPlateProvince());
            }
            if (!jw.i(((RouteSearch.DriveRouteQuery) ((jf) this).b).getFromAndTo().getPlateNumber())) {
                stringBuffer.append("&number=");
                stringBuffer.append(((RouteSearch.DriveRouteQuery) ((jf) this).b).getFromAndTo().getPlateNumber());
            }
        }
        stringBuffer.append("&strategy=");
        StringBuilder sb = new StringBuilder();
        sb.append(((RouteSearch.DriveRouteQuery) ((jf) this).b).getMode());
        stringBuffer.append(sb.toString());
        if (TextUtils.isEmpty(((RouteSearch.DriveRouteQuery) ((jf) this).b).getExtensions())) {
            stringBuffer.append("&extensions=base");
        } else {
            stringBuffer.append("&extensions=");
            stringBuffer.append(((RouteSearch.DriveRouteQuery) ((jf) this).b).getExtensions());
        }
        stringBuffer.append("&ferry=");
        stringBuffer.append(!((RouteSearch.DriveRouteQuery) ((jf) this).b).isUseFerry() ? 1 : 0);
        stringBuffer.append("&cartype=");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((RouteSearch.DriveRouteQuery) ((jf) this).b).getCarType());
        stringBuffer.append(sb2.toString());
        if (((RouteSearch.DriveRouteQuery) ((jf) this).b).hasPassPoint()) {
            stringBuffer.append("&waypoints=");
            stringBuffer.append(((RouteSearch.DriveRouteQuery) ((jf) this).b).getPassedPointStr());
        }
        if (((RouteSearch.DriveRouteQuery) ((jf) this).b).hasAvoidpolygons()) {
            stringBuffer.append("&avoidpolygons=");
            stringBuffer.append(((RouteSearch.DriveRouteQuery) ((jf) this).b).getAvoidpolygonsStr());
        }
        if (((RouteSearch.DriveRouteQuery) ((jf) this).b).hasAvoidRoad()) {
            stringBuffer.append("&avoidroad=");
            stringBuffer.append(jg.b(((RouteSearch.DriveRouteQuery) ((jf) this).b).getAvoidRoad()));
        }
        stringBuffer.append("&output=json");
        stringBuffer.append("&geometry=false");
        if (((RouteSearch.DriveRouteQuery) ((jf) this).b).getExclude() != null) {
            stringBuffer.append("&exclude=");
            stringBuffer.append(((RouteSearch.DriveRouteQuery) ((jf) this).b).getExclude());
        }
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        return jn.a() + "/direction/driving?";
    }

    private static DriveRouteResult c(String str) throws AMapException {
        return jw.c(str);
    }
}
