package com.zjwh.map.gaode;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import com.zjwh.sw.map.interfaces.IDownloadOfflineMapControl;
import com.zjwh.sw.map.interfaces.listener.IDownloadCallback;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GaoDeDownloadOfflineMapControl implements IDownloadOfflineMapControl, OfflineMapManager.OfflineMapDownloadListener {
    private IDownloadCallback mCallback;
    private GaoDeLocationHelper mLocationHelper;
    private OfflineMapManager mOffline;

    public GaoDeDownloadOfflineMapControl(Context context) throws Exception {
        this.mOffline = new OfflineMapManager(context, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public OfflineMapCity getDownLoadMapInfo(String str) {
        ArrayList<OfflineMapCity> offlineMapCityList = this.mOffline.getOfflineMapCityList();
        if (offlineMapCityList == null || offlineMapCityList.size() <= 0) {
            return null;
        }
        Iterator<OfflineMapCity> it = offlineMapCityList.iterator();
        while (it.hasNext()) {
            OfflineMapCity next = it.next();
            if (next.getCity().equals(str)) {
                return next;
            }
        }
        return null;
    }

    @Override // com.zjwh.sw.map.interfaces.IDownloadOfflineMapControl
    public void initLocation(Context context) {
        this.mLocationHelper = new GaoDeLocationHelper();
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        aMapLocationClientOption.setOnceLocation(true);
        aMapLocationClientOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
        this.mLocationHelper.init(context, aMapLocationClientOption, new AMapLocationListener() { // from class: com.zjwh.map.gaode.GaoDeDownloadOfflineMapControl.1
            @Override // com.amap.api.location.AMapLocationListener
            public void onLocationChanged(AMapLocation aMapLocation) {
                if (GaoDeDownloadOfflineMapControl.this.mCallback == null || aMapLocation == null) {
                    return;
                }
                String city = aMapLocation.getCity();
                GaoDeDownloadOfflineMapControl.this.mCallback.onLocationBack(city);
                OfflineMapCity downLoadMapInfo = GaoDeDownloadOfflineMapControl.this.getDownLoadMapInfo(city);
                if (downLoadMapInfo == null) {
                    GaoDeDownloadOfflineMapControl.this.search(city);
                } else {
                    GaoDeDownloadOfflineMapControl.this.mCallback.onOfflineInfoBack(city, -1, downLoadMapInfo.getcompleteCode(), downLoadMapInfo.getState() == 4);
                }
            }
        });
    }

    @Override // com.amap.api.maps.offlinemap.OfflineMapManager.OfflineMapDownloadListener
    public void onCheckUpdate(boolean z, String str) {
    }

    @Override // com.zjwh.sw.map.interfaces.IDownloadOfflineMapControl
    public void onDestroy() {
        OfflineMapManager offlineMapManager = this.mOffline;
        if (offlineMapManager != null) {
            offlineMapManager.destroy();
            this.mOffline = null;
        }
        GaoDeLocationHelper gaoDeLocationHelper = this.mLocationHelper;
        if (gaoDeLocationHelper != null) {
            gaoDeLocationHelper.onDestroy();
            this.mLocationHelper = null;
        }
        this.mCallback = null;
    }

    @Override // com.amap.api.maps.offlinemap.OfflineMapManager.OfflineMapDownloadListener
    public void onDownload(int i, int i2, String str) {
        IDownloadCallback iDownloadCallback = this.mCallback;
        if (iDownloadCallback != null) {
            iDownloadCallback.onUpdateInfoBack(i2, i);
        }
    }

    @Override // com.amap.api.maps.offlinemap.OfflineMapManager.OfflineMapDownloadListener
    public void onRemove(boolean z, String str, String str2) {
    }

    @Override // com.zjwh.sw.map.interfaces.IDownloadOfflineMapControl
    public void pauseDownLoad(String str, int i) {
        this.mOffline.pause();
    }

    @Override // com.zjwh.sw.map.interfaces.IDownloadOfflineMapControl
    public void remove(String str, int i) {
        this.mOffline.remove(str);
    }

    @Override // com.zjwh.sw.map.interfaces.IDownloadOfflineMapControl
    public void search(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        OfflineMapCity itemByCityName = this.mOffline.getItemByCityName(str);
        if (itemByCityName != null) {
            IDownloadCallback iDownloadCallback = this.mCallback;
            if (iDownloadCallback != null) {
                iDownloadCallback.onSearchBack(itemByCityName.getCity(), -1, itemByCityName.getSize());
                return;
            }
            return;
        }
        IDownloadCallback iDownloadCallback2 = this.mCallback;
        if (iDownloadCallback2 != null) {
            iDownloadCallback2.onSearchError();
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IDownloadOfflineMapControl
    public void setCallback(IDownloadCallback iDownloadCallback) {
        this.mCallback = iDownloadCallback;
    }

    @Override // com.zjwh.sw.map.interfaces.IDownloadOfflineMapControl
    public void startDownLoad(String str, int i) {
        try {
            this.mOffline.downloadByCityName(str);
        } catch (AMapException e) {
            e.printStackTrace();
        }
    }
}
