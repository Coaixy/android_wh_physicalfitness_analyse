package com.zjwh.map.gaode;

import android.content.Context;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.maps.model.LatLng;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.IRunStartControl;
import com.zjwh.sw.map.interfaces.listener.ILocationCallBack;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GaoDeRunStartLocationControl implements IRunStartControl.ILocationControl {
    private ILocationCallBack mCallback;
    private Context mContext;
    private GaoDeLocationHelper mLocationHelper;

    public GaoDeRunStartLocationControl(ILocationCallBack iLocationCallBack) {
        this.mCallback = iLocationCallBack;
    }

    private void setDefaultOption(AMapLocationClientOption aMapLocationClientOption) {
        aMapLocationClientOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
        aMapLocationClientOption.setGpsFirst(true);
        aMapLocationClientOption.setHttpTimeOut(30000L);
        aMapLocationClientOption.setNeedAddress(false);
        aMapLocationClientOption.setOnceLocation(false);
        aMapLocationClientOption.setOnceLocationLatest(false);
        AMapLocationClientOption.setLocationProtocol(AMapLocationClientOption.AMapLocationProtocol.HTTP);
        aMapLocationClientOption.setSensorEnable(false);
        aMapLocationClientOption.setWifiScan(true);
        aMapLocationClientOption.setLocationCacheEnable(false);
        aMapLocationClientOption.setMockEnable(false);
    }

    @Override // com.zjwh.sw.map.interfaces.IRunStartControl.ILocationControl
    public void initLocation(Context context) {
        this.mLocationHelper = new GaoDeLocationHelper();
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        setDefaultOption(aMapLocationClientOption);
        aMapLocationClientOption.setInterval(5000L);
        this.mContext = context;
        this.mLocationHelper.init(context, aMapLocationClientOption, new AMapLocationListener() { // from class: com.zjwh.map.gaode.GaoDeRunStartLocationControl.1
            @Override // com.amap.api.location.AMapLocationListener
            public void onLocationChanged(AMapLocation aMapLocation) {
                try {
                    if (aMapLocation.getLatitude() >= 1.0d && aMapLocation.getLongitude() >= 1.0d && GaoDeRunStartLocationControl.this.mCallback != null) {
                        aMapLocation.getErrorCode();
                        aMapLocation.getLocationQualityReport().isInstalledHighDangerMockApp();
                        aMapLocation.getTrustedLevel();
                        GaoDeRunStartLocationControl.this.mCallback.handleRunData(aMapLocation.getSatellites(), aMapLocation.getLatitude(), aMapLocation.getLongitude(), GaoDeUtils.formatDateTime(aMapLocation.getTime()), aMapLocation.getLocationType(), aMapLocation.getAccuracy(), aMapLocation.getLocationType() == 1, aMapLocation.getAltitude(), aMapLocation.getBearing(), aMapLocation.getGpsAccuracyStatus(), aMapLocation.getSpeed(), -1.0d, -1.0d, aMapLocation.getConScenario(), aMapLocation.getProvider(), 1, aMapLocation.getAddress(), aMapLocation.getAdCode(), aMapLocation.getCoordType().toLowerCase(), aMapLocation.getTrustedLevel() - 1, 0.0d);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @Override // com.zjwh.sw.map.interfaces.IRunStartControl.ILocationControl
    public boolean isInFences(ArrayList<ArrayList<SWLatLng>> arrayList, double d, double d2) {
        Iterator<ArrayList<SWLatLng>> it = arrayList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            ArrayList<SWLatLng> next = it.next();
            ArrayList arrayList2 = new ArrayList();
            for (SWLatLng sWLatLng : next) {
                SWLatLng initLatLng = GaoDeUtils.initLatLng(sWLatLng.getGLat(), sWLatLng.getGLon(), sWLatLng.getBLat(), sWLatLng.getBLon(), this.mContext);
                arrayList2.add(new LatLng(initLatLng.getGLat(), initLatLng.getGLon()));
            }
            z = GaoDeUtils.ptInPolygon(new LatLng(d, d2), arrayList2);
            if (z) {
                break;
            }
        }
        return z;
    }

    @Override // com.zjwh.sw.map.interfaces.IRunStartControl.ILocationControl
    public void onDestroy() {
        GaoDeLocationHelper gaoDeLocationHelper = this.mLocationHelper;
        if (gaoDeLocationHelper != null) {
            gaoDeLocationHelper.onDestroy();
            this.mLocationHelper = null;
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunStartControl.ILocationControl
    public void startLocation() {
        GaoDeLocationHelper gaoDeLocationHelper = this.mLocationHelper;
        if (gaoDeLocationHelper != null) {
            gaoDeLocationHelper.startLocation();
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunStartControl.ILocationControl
    public void stopLocation() {
        GaoDeLocationHelper gaoDeLocationHelper = this.mLocationHelper;
        if (gaoDeLocationHelper != null) {
            gaoDeLocationHelper.stopLocation();
        }
    }
}
