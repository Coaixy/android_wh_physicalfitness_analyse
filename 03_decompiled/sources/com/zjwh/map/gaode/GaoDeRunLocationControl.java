package com.zjwh.map.gaode;

import android.content.Context;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.maps.CoordinateConverter;
import com.amap.api.maps.model.LatLng;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.IRunLocationControl;
import com.zjwh.sw.map.interfaces.listener.ILocationCallBack;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GaoDeRunLocationControl implements IRunLocationControl {
    private boolean isRunMode = false;
    private ILocationCallBack mCallback;
    private Context mContext;
    private GaoDeLocationHelper mLocationHelper;

    public GaoDeRunLocationControl(ILocationCallBack iLocationCallBack) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void setMyLocation(AMapLocation aMapLocation) {
        this.mCallback.locDataChanged(new SWLatLng(aMapLocation.getLatitude(), aMapLocation.getLongitude(), -1.0d, -1.0d));
        this.mCallback.satelliteChanged(aMapLocation.getSatellites());
    }

    @Override // com.zjwh.sw.map.interfaces.IRunLocationControl
    public void disableBackgroundLocation() {
        GaoDeLocationHelper gaoDeLocationHelper = this.mLocationHelper;
        if (gaoDeLocationHelper != null) {
            gaoDeLocationHelper.disableBackgroundLocation();
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunLocationControl
    public void enableBackgroundLocation() {
        GaoDeLocationHelper gaoDeLocationHelper = this.mLocationHelper;
        if (gaoDeLocationHelper != null) {
            gaoDeLocationHelper.enableBackgroundLocation(this.mContext);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunLocationControl
    public double getDistance(SWLatLng sWLatLng, SWLatLng sWLatLng2) {
        double d;
        double d2;
        CoordinateConverter coordinateConverter = new CoordinateConverter(this.mContext);
        double gLat = sWLatLng.getGLat();
        double gLon = sWLatLng.getGLon();
        double gLat2 = sWLatLng2.getGLat();
        double gLon2 = sWLatLng2.getGLon();
        if (gLat < 1.0d || gLon < 1.0d) {
            coordinateConverter.from(CoordinateConverter.CoordType.BAIDU).coord(new LatLng(sWLatLng.getBLat(), sWLatLng.getBLon()));
            LatLng convert = coordinateConverter.convert();
            d = convert.latitude;
            d2 = convert.longitude;
        } else {
            d = gLat;
            d2 = gLon;
        }
        if (gLat2 < 1.0d || gLon2 < 1.0d) {
            coordinateConverter.from(CoordinateConverter.CoordType.BAIDU).coord(new LatLng(sWLatLng2.getBLat(), sWLatLng2.getBLon()));
            LatLng convert2 = coordinateConverter.convert();
            gLat2 = convert2.latitude;
            gLon2 = convert2.longitude;
        }
        return GaoDeUtils.getDistance(d, d2, gLat2, gLon2);
    }

    @Override // com.zjwh.sw.map.interfaces.IRunLocationControl
    public void onDestroy() {
        this.mCallback = null;
        GaoDeLocationHelper gaoDeLocationHelper = this.mLocationHelper;
        if (gaoDeLocationHelper != null) {
            gaoDeLocationHelper.onDestroy();
            this.mLocationHelper = null;
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunLocationControl
    public void setIsRun(boolean z) {
        this.isRunMode = z;
    }

    @Override // com.zjwh.sw.map.interfaces.IRunLocationControl
    public void startLocation(Context context) {
        this.mContext = context;
        this.mLocationHelper = new GaoDeLocationHelper();
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        setDefaultOption(aMapLocationClientOption);
        aMapLocationClientOption.setInterval(5000L);
        this.mLocationHelper.init(context, aMapLocationClientOption, new AMapLocationListener() { // from class: com.zjwh.map.gaode.GaoDeRunLocationControl.1
            @Override // com.amap.api.location.AMapLocationListener
            public void onLocationChanged(AMapLocation aMapLocation) {
                try {
                    if (aMapLocation.getLatitude() >= 1.0d && aMapLocation.getLongitude() >= 1.0d && GaoDeRunLocationControl.this.mCallback != null) {
                        GaoDeRunLocationControl.this.setMyLocation(aMapLocation);
                        if (GaoDeRunLocationControl.this.isRunMode) {
                            GaoDeRunLocationControl.this.mCallback.handleRunData(aMapLocation.getSatellites(), aMapLocation.getLatitude(), aMapLocation.getLongitude(), GaoDeUtils.formatDateTime(aMapLocation.getTime()), aMapLocation.getLocationType(), aMapLocation.getAccuracy(), aMapLocation.getLocationType() == 1, aMapLocation.getAltitude(), aMapLocation.getBearing(), aMapLocation.getGpsAccuracyStatus(), aMapLocation.getSpeed(), -1.0d, -1.0d, aMapLocation.getConScenario(), aMapLocation.getProvider(), 1, aMapLocation.getAddress(), aMapLocation.getAdCode(), aMapLocation.getCoordType().toLowerCase(), aMapLocation.getTrustedLevel() - 1, 0.0d);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
