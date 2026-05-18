package com.zjwh.map.gaode;

import android.content.Context;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.zjwh.sw.map.interfaces.IIndoorLocationControl;
import com.zjwh.sw.map.interfaces.listener.IOnceLocationCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GaoDeIndoorLocationControl implements IIndoorLocationControl {
    private IOnceLocationCallback mCallback;
    private GaoDeLocationHelper mLocationHelper;

    public GaoDeIndoorLocationControl(IOnceLocationCallback iOnceLocationCallback) {
        this.mCallback = iOnceLocationCallback;
    }

    private void setDefaultOption(AMapLocationClientOption aMapLocationClientOption) {
        aMapLocationClientOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Battery_Saving);
        aMapLocationClientOption.setGpsFirst(false);
        aMapLocationClientOption.setHttpTimeOut(30000L);
        aMapLocationClientOption.setNeedAddress(true);
        aMapLocationClientOption.setOnceLocation(true);
        aMapLocationClientOption.setOnceLocationLatest(true);
        AMapLocationClientOption.setLocationProtocol(AMapLocationClientOption.AMapLocationProtocol.HTTP);
        aMapLocationClientOption.setSensorEnable(false);
        aMapLocationClientOption.setWifiScan(true);
        aMapLocationClientOption.setLocationCacheEnable(true);
        aMapLocationClientOption.setMockEnable(false);
    }

    @Override // com.zjwh.sw.map.interfaces.IIndoorLocationControl
    public void initLocation(Context context) {
        this.mLocationHelper = new GaoDeLocationHelper();
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        setDefaultOption(aMapLocationClientOption);
        this.mLocationHelper.initBackError(context, aMapLocationClientOption, new AMapLocationListener() { // from class: com.zjwh.map.gaode.GaoDeIndoorLocationControl.1
            @Override // com.amap.api.location.AMapLocationListener
            public void onLocationChanged(AMapLocation aMapLocation) {
                String str = "";
                if (GaoDeIndoorLocationControl.this.mCallback != null) {
                    try {
                        if (aMapLocation.getLatitude() > 1.0d && aMapLocation.getLongitude() > 1.0d) {
                            str = aMapLocation.getProvince() + aMapLocation.getCity() + aMapLocation.getDistrict();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    GaoDeIndoorLocationControl.this.mCallback.onLocationChanged(aMapLocation.getLatitude(), aMapLocation.getLongitude(), str, aMapLocation.getErrorCode());
                }
            }
        });
    }

    @Override // com.zjwh.sw.map.interfaces.IIndoorLocationControl
    public void onDestroy() {
        this.mCallback = null;
        GaoDeLocationHelper gaoDeLocationHelper = this.mLocationHelper;
        if (gaoDeLocationHelper != null) {
            gaoDeLocationHelper.onDestroy();
            this.mLocationHelper = null;
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IIndoorLocationControl
    public void startLocation() {
        GaoDeLocationHelper gaoDeLocationHelper = this.mLocationHelper;
        if (gaoDeLocationHelper != null) {
            gaoDeLocationHelper.startLocation();
        }
    }
}
