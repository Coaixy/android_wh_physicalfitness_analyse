package com.amap.api.navi.model;

import com.autonavi.ae.guide.LinkLineStatus;
import com.autonavi.ae.route.GeoPoint;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapCongestionLink {
    private int mCongestionStatus;
    private ArrayList<NaviLatLng> mCoords;

    public AMapCongestionLink(LinkLineStatus linkLineStatus) {
        try {
            this.mCoords = new ArrayList<>();
            for (GeoPoint geoPoint : linkLineStatus.points) {
                this.mCoords.add(new NaviLatLng(geoPoint.getLatitude(), geoPoint.getLongitude()));
            }
            this.mCongestionStatus = linkLineStatus.status;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getCongestionStatus() {
        return this.mCongestionStatus;
    }

    public ArrayList<NaviLatLng> getCoords() {
        return this.mCoords;
    }

    public void setCongestionStatus(int i) {
        this.mCongestionStatus = i;
    }
}
