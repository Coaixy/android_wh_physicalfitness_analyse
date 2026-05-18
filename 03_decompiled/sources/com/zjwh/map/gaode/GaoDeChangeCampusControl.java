package com.zjwh.map.gaode;

import android.content.Context;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.zjwh.map.gaode.GaoDeChangeCampusControl;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.IChangeCampusControl;
import com.zjwh.sw.map.interfaces.listener.ILocationCallBack;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GaoDeChangeCampusControl implements IChangeCampusControl {
    private ILocationCallBack mCallback;
    private GaoDeLocationHelper mLocationHelper;

    public GaoDeChangeCampusControl(ILocationCallBack iLocationCallBack) {
        this.mCallback = iLocationCallBack;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initLocation$0(AMapLocation aMapLocation) {
        ILocationCallBack iLocationCallBack = this.mCallback;
        if (iLocationCallBack != null) {
            iLocationCallBack.locDataChanged(new SWLatLng(aMapLocation.getLatitude(), aMapLocation.getLongitude(), -1.0d, -1.0d));
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IChangeCampusControl
    public void initLocation(Context context) {
        this.mLocationHelper = new GaoDeLocationHelper();
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        aMapLocationClientOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
        aMapLocationClientOption.setOnceLocation(true);
        this.mLocationHelper.init(context, aMapLocationClientOption, new AMapLocationListener() { // from class: vq
            @Override // com.amap.api.location.AMapLocationListener
            public final void onLocationChanged(AMapLocation aMapLocation) {
                GaoDeChangeCampusControl.this.lambda$initLocation$0(aMapLocation);
            }
        });
    }

    @Override // com.zjwh.sw.map.interfaces.IChangeCampusControl
    public void onDestroy() {
        if (this.mCallback != null) {
            this.mCallback = null;
        }
        GaoDeLocationHelper gaoDeLocationHelper = this.mLocationHelper;
        if (gaoDeLocationHelper != null) {
            gaoDeLocationHelper.onDestroy();
            this.mLocationHelper = null;
        }
    }
}
