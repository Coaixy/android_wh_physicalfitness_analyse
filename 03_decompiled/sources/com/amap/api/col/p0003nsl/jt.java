package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.DriveRouteResultV2;
import com.amap.api.services.route.RouteSearchV2;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class jt extends jg<RouteSearchV2.DriveRouteQuery, DriveRouteResultV2> {
    public jt(Context context, RouteSearchV2.DriveRouteQuery driveRouteQuery) {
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
        if (((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getFromAndTo() != null) {
            stringBuffer.append("&origin=");
            stringBuffer.append(jo.a(((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getFromAndTo().getFrom()));
            if (!jw.i(((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getFromAndTo().getStartPoiID())) {
                stringBuffer.append("&origin_id=");
                stringBuffer.append(((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getFromAndTo().getStartPoiID());
            }
            stringBuffer.append("&destination=");
            stringBuffer.append(jo.a(((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getFromAndTo().getTo()));
            if (!jw.i(((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getFromAndTo().getDestinationPoiID())) {
                stringBuffer.append("&destination_id=");
                stringBuffer.append(((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getFromAndTo().getDestinationPoiID());
            }
            if (!jw.i(((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getFromAndTo().getOriginType())) {
                stringBuffer.append("&origin_type=");
                stringBuffer.append(((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getFromAndTo().getOriginType());
            }
            if (!jw.i(((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getFromAndTo().getPlateNumber())) {
                stringBuffer.append("&plate=");
                stringBuffer.append(((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getFromAndTo().getPlateNumber());
            }
        }
        stringBuffer.append("&strategy=");
        StringBuilder sb = new StringBuilder();
        sb.append(((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getMode().getValue());
        stringBuffer.append(sb.toString());
        int showFields = ((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getShowFields();
        stringBuffer.append("&show_fields=");
        stringBuffer.append(jo.a(showFields));
        RouteSearchV2.NewEnergy newEnergy = ((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getNewEnergy();
        if (newEnergy != null) {
            stringBuffer.append(newEnergy.buildParam());
            stringBuffer.append("&force_new_version=true");
        }
        stringBuffer.append("&ferry=");
        stringBuffer.append(!((RouteSearchV2.DriveRouteQuery) ((jf) this).b).isUseFerry() ? 1 : 0);
        stringBuffer.append("&cartype=");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getCarType());
        stringBuffer.append(sb2.toString());
        if (((RouteSearchV2.DriveRouteQuery) ((jf) this).b).hasPassPoint()) {
            stringBuffer.append("&waypoints=");
            stringBuffer.append(((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getPassedPointStr());
        }
        if (((RouteSearchV2.DriveRouteQuery) ((jf) this).b).hasAvoidpolygons()) {
            stringBuffer.append("&avoidpolygons=");
            stringBuffer.append(((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getAvoidpolygonsStr());
        }
        if (((RouteSearchV2.DriveRouteQuery) ((jf) this).b).hasAvoidRoad()) {
            stringBuffer.append("&avoidroad=");
            stringBuffer.append(jg.b(((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getAvoidRoad()));
        }
        stringBuffer.append("&output=json");
        stringBuffer.append("&geometry=false");
        if (((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getExclude() != null) {
            stringBuffer.append("&exclude=");
            stringBuffer.append(((RouteSearchV2.DriveRouteQuery) ((jf) this).b).getExclude());
        }
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        return jn.c() + "/direction/driving?";
    }

    private static DriveRouteResultV2 c(String str) throws AMapException {
        return jw.d(str);
    }
}
