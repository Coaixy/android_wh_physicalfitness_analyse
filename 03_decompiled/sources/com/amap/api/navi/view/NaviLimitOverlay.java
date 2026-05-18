package com.amap.api.navi.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import com.amap.api.col.p0003nsl.hx;
import com.amap.api.col.p0003nsl.ib;
import com.amap.api.maps.AMap;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.navi.R;
import com.amap.api.navi.model.AMapNaviForbiddenInfo;
import com.amap.api.navi.model.AMapNaviLimitInfo;
import com.amap.api.navi.model.AMapNotAvoidInfo;
import com.amap.api.navi.model.AMapTrafficIncidentInfo;
import com.amap.api.navi.model.NaviLatLng;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class NaviLimitOverlay {
    private AMap aMap;
    private BitmapDescriptor limitGoStraightDescriptor;
    private BitmapDescriptor limitHeightDescriptor;
    private BitmapDescriptor limitTurnLeftDescriptor;
    private BitmapDescriptor limitTurnLeftRoundDescriptor;
    private BitmapDescriptor limitTurnRightDescriptor;
    private BitmapDescriptor limitTurnRightRoundDescriptor;
    private BitmapDescriptor limitWidthDescriptor;
    private List<Marker> markers = new ArrayList();
    private BitmapDescriptor routeClosedRoundDescriptor;

    public NaviLimitOverlay(Context context, AMap aMap) {
        try {
            this.aMap = aMap;
            Resources b = ib.b(context);
            this.limitHeightDescriptor = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(b, R.drawable.default_path_map_roadfacility_81));
            this.limitWidthDescriptor = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(b, R.drawable.default_path_map_roadfacility_82));
            this.limitGoStraightDescriptor = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(b, R.drawable.default_path_map_forbidden_4));
            this.limitTurnLeftDescriptor = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(b, R.drawable.default_path_map_forbidden_0));
            this.limitTurnRightDescriptor = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(b, R.drawable.default_path_map_forbidden_1));
            this.limitTurnLeftRoundDescriptor = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(b, R.drawable.default_path_map_forbidden_2));
            this.limitTurnRightRoundDescriptor = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(b, R.drawable.default_path_map_forbidden_3));
            this.routeClosedRoundDescriptor = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(b, R.drawable.default_layer_texture_roadclose_normal));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private Marker addMarker(BitmapDescriptor bitmapDescriptor, LatLng latLng) {
        Marker addMarker = this.aMap.addMarker(new MarkerOptions().position(latLng).anchor(0.5f, 0.5f).icon(bitmapDescriptor));
        this.markers.add(addMarker);
        return addMarker;
    }

    private void handleForbiddenAndAddMarker(AMapNaviForbiddenInfo aMapNaviForbiddenInfo) {
        int i = aMapNaviForbiddenInfo.forbiddenType;
        BitmapDescriptor bitmapDescriptor = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : this.limitGoStraightDescriptor : this.limitTurnRightRoundDescriptor : this.limitTurnLeftRoundDescriptor : this.limitTurnRightDescriptor : this.limitTurnLeftDescriptor;
        if (bitmapDescriptor != null) {
            addMarker(bitmapDescriptor, new LatLng(aMapNaviForbiddenInfo.latitude, aMapNaviForbiddenInfo.longitude)).setObject(aMapNaviForbiddenInfo);
        }
    }

    private void handleIncidentAndAddMarker(AMapTrafficIncidentInfo aMapTrafficIncidentInfo) {
        int type = aMapTrafficIncidentInfo.getType();
        BitmapDescriptor bitmapDescriptor = (type == 0 || type == 1 || type == 2 || type == 3) ? this.routeClosedRoundDescriptor : null;
        if (bitmapDescriptor != null) {
            addMarker(bitmapDescriptor, new LatLng(aMapTrafficIncidentInfo.getLatitude(), aMapTrafficIncidentInfo.getLongitude())).setObject(aMapTrafficIncidentInfo);
        }
    }

    private void handleLimitAndAddMarker(AMapNaviLimitInfo aMapNaviLimitInfo) {
        byte b = aMapNaviLimitInfo.type;
        BitmapDescriptor bitmapDescriptor = b != 81 ? b != 82 ? null : this.limitWidthDescriptor : this.limitHeightDescriptor;
        if (bitmapDescriptor != null) {
            addMarker(bitmapDescriptor, new LatLng(aMapNaviLimitInfo.latitude, aMapNaviLimitInfo.longitude)).setObject(aMapNaviLimitInfo);
        }
    }

    public void destroy() {
        try {
            removeAllMarker();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void drawForbiddenInfo(List<AMapNaviForbiddenInfo> list) {
        for (int i = 0; i < list.size(); i++) {
            handleForbiddenAndAddMarker(list.get(i));
        }
    }

    public void drawIncidentInfo(List<AMapTrafficIncidentInfo> list) {
        Iterator<AMapTrafficIncidentInfo> it = list.iterator();
        while (it.hasNext()) {
            handleIncidentAndAddMarker(it.next());
        }
    }

    public void drawLimitInfo(List<AMapNaviLimitInfo> list) {
        for (int i = 0; i < list.size(); i++) {
            handleLimitAndAddMarker(list.get(i));
        }
    }

    public void handlePassLimitAndForbidden(AMapNotAvoidInfo aMapNotAvoidInfo) {
        int i = 0;
        while (true) {
            try {
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
            if (i >= this.markers.size()) {
                i = -1;
                break;
            }
            Marker marker = this.markers.get(i);
            LatLng position = marker.getPosition();
            float a2 = hx.a(new NaviLatLng(aMapNotAvoidInfo.coord2D.getLatitude(), aMapNotAvoidInfo.coord2D.getLongitude()), new NaviLatLng(position.latitude, position.longitude));
            if (marker.getObject() instanceof AMapNaviLimitInfo) {
                AMapNaviLimitInfo aMapNaviLimitInfo = (AMapNaviLimitInfo) marker.getObject();
                if (a2 < 10.0f && aMapNaviLimitInfo.type == aMapNotAvoidInfo.type + 80) {
                    marker.remove();
                    break;
                }
                i++;
            } else {
                if (marker.getObject() instanceof AMapNaviForbiddenInfo) {
                    AMapNaviForbiddenInfo aMapNaviForbiddenInfo = (AMapNaviForbiddenInfo) marker.getObject();
                    if (a2 < 10.0f && aMapNaviForbiddenInfo.forbiddenType == aMapNotAvoidInfo.forbidType) {
                        marker.remove();
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            }
            th.printStackTrace();
            return;
        }
        if (i >= 0) {
            this.markers.remove(i);
        }
    }

    public void removeAllMarker() {
        try {
            Iterator<Marker> it = this.markers.iterator();
            while (it.hasNext()) {
                it.next().remove();
            }
            this.markers.clear();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setVisible(boolean z) {
        try {
            Iterator<Marker> it = this.markers.iterator();
            while (it.hasNext()) {
                it.next().setVisible(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
