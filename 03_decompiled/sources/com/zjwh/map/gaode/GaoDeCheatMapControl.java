package com.zjwh.map.gaode;

import android.content.Context;
import android.os.Bundle;
import androidx.core.internal.view.SupportMenu;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.maps.MapView;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.Polyline;
import com.amap.api.maps.model.PolylineOptions;
import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.RunPeopleBean;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.ICheatMapControl;
import com.zjwh.sw.map.interfaces.IMapControl;
import com.zjwh.sw.map.interfaces.listener.ICheatCallback;
import com.zjwh.sw.map.interfaces.listener.ICheatMapClickListener;
import com.zjwh.sw.map.interfaces.listener.IMapClickListener;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GaoDeCheatMapControl extends GaoDeBaseControl implements ICheatMapControl {
    private static final int NEAR_DIS_OFFSET = 5;
    private ICheatCallback mCallback;
    private Marker mClickMarker;
    private final BitmapDescriptor mFeMale;
    private final BitmapDescriptor mFeMaleSelected;
    private GaoDeLocationHelper mLocationHelper;
    private final BitmapDescriptor mMale;
    private final BitmapDescriptor mMaleSelected;
    private Polyline mOverLayLine;
    private int mSelectedNum;

    public GaoDeCheatMapControl(MapView mapView) {
        super(mapView);
        this.mMale = BitmapDescriptorFactory.fromResource(R.drawable.cheat_report_male);
        this.mMaleSelected = BitmapDescriptorFactory.fromResource(R.drawable.cheat_report_male_selected);
        this.mFeMale = BitmapDescriptorFactory.fromResource(R.drawable.cheat_report_female);
        this.mFeMaleSelected = BitmapDescriptorFactory.fromResource(R.drawable.cheat_report_female_selected);
        this.mSelectedNum = 0;
    }

    @Override // com.zjwh.sw.map.interfaces.ICheatMapControl
    public void addLines(List<SWLatLng> list) throws TypeErrorException {
        ArrayList arrayList = new ArrayList();
        for (SWLatLng sWLatLng : list) {
            arrayList.add(new LatLng(sWLatLng.getGLat(), sWLatLng.getGLon()));
        }
        Polyline polyline = this.mOverLayLine;
        if (polyline != null) {
            polyline.remove();
            this.mOverLayLine = null;
        }
        PolylineOptions polylineOptions = new PolylineOptions();
        polylineOptions.color(SupportMenu.CATEGORY_MASK).setPoints(arrayList);
        this.mOverLayLine = (Polyline) this.mMapControl.addMarker(polylineOptions);
    }

    @Override // com.zjwh.sw.map.interfaces.ICheatMapControl
    public void addPeople(List<RunPeopleBean> list) throws TypeErrorException {
        this.mSelectedNum = 0;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            RunPeopleBean runPeopleBean = list.get(i);
            if (runPeopleBean.isChoose()) {
                this.mSelectedNum++;
            }
            MarkerOptions flat = new MarkerOptions().position(new LatLng(runPeopleBean.getGLat(), runPeopleBean.getGLon())).perspective(true).setFlat(true);
            if (runPeopleBean.getSex() != 1) {
                flat.icon(runPeopleBean.isChoose() ? this.mFeMaleSelected : this.mFeMale);
            } else {
                flat.icon(runPeopleBean.isChoose() ? this.mMaleSelected : this.mMale);
            }
            flat.snippet(i + "");
            arrayList.add(flat);
        }
        this.mMapControl.clearMarker();
        this.mMapControl.addMarkers(arrayList);
    }

    @Override // com.zjwh.sw.map.interfaces.ICheatMapControl
    public void changeChoosePeople(int i, boolean z) {
        if (i != 1) {
            this.mClickMarker.setIcon(z ? this.mFeMaleSelected : this.mFeMale);
        } else {
            this.mClickMarker.setIcon(z ? this.mMaleSelected : this.mMale);
        }
        Polyline polyline = this.mOverLayLine;
        if (polyline != null) {
            polyline.remove();
            this.mOverLayLine = null;
        }
        if (z) {
            this.mSelectedNum++;
        } else {
            this.mSelectedNum--;
        }
    }

    @Override // com.zjwh.sw.map.interfaces.ICheatMapControl
    public void chooseNear(List<RunPeopleBean> list, RunPeopleBean runPeopleBean, List<SWLatLng> list2) throws TypeErrorException {
        if (runPeopleBean == null || list == null) {
            return;
        }
        for (RunPeopleBean runPeopleBean2 : list) {
            if (GaoDeUtils.getDistance(runPeopleBean.getGLat(), runPeopleBean.getGLon(), runPeopleBean2.getGLat(), runPeopleBean2.getGLon()) <= 5.0d) {
                runPeopleBean2.setChoose(true);
            }
        }
        addPeople(list);
        if (list2 == null || list2.size() <= 1) {
            return;
        }
        addLines(list2);
    }

    @Override // com.zjwh.sw.map.interfaces.ICheatMapControl
    public int getSelectedNum() {
        return this.mSelectedNum;
    }

    @Override // com.zjwh.sw.map.interfaces.ICheatMapControl
    public void initLocation(Context context) {
        this.mLocationHelper = new GaoDeLocationHelper();
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        aMapLocationClientOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
        aMapLocationClientOption.setInterval(5000L);
        this.mLocationHelper.init(context, aMapLocationClientOption, new AMapLocationListener() { // from class: com.zjwh.map.gaode.GaoDeCheatMapControl.1
            @Override // com.amap.api.location.AMapLocationListener
            public void onLocationChanged(AMapLocation aMapLocation) {
                if (GaoDeCheatMapControl.this.mCallback != null) {
                    GaoDeCheatMapControl.this.setMyLocation(aMapLocation.getLatitude(), aMapLocation.getLongitude(), aMapLocation.getBearing());
                    GaoDeCheatMapControl.this.resetMyLocation(aMapLocation.getLatitude(), aMapLocation.getLongitude());
                }
            }
        });
    }

    @Override // com.zjwh.sw.map.interfaces.ICheatMapControl
    public void onCreate(Bundle bundle) {
        super.onCreate(1, bundle);
    }

    @Override // com.zjwh.map.gaode.GaoDeBaseControl, com.zjwh.sw.map.interfaces.ICheatMapControl
    public void onDestroy() {
        super.onDestroy();
        this.mCallback = null;
        GaoDeLocationHelper gaoDeLocationHelper = this.mLocationHelper;
        if (gaoDeLocationHelper != null) {
            gaoDeLocationHelper.onDestroy();
            this.mLocationHelper = null;
        }
    }

    @Override // com.zjwh.sw.map.interfaces.ICheatMapControl
    public void resetMyLocation(double d, double d2) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.resetMyLocation(d, d2, 17.0f);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.ICheatMapControl
    public void setCallback(ICheatCallback iCheatCallback) {
        this.mCallback = iCheatCallback;
    }

    @Override // com.zjwh.sw.map.interfaces.ICheatMapControl
    public void setMapClickListener(final ICheatMapClickListener iCheatMapClickListener) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.setMapClickListener(new IMapClickListener() { // from class: com.zjwh.map.gaode.GaoDeCheatMapControl.2
                @Override // com.zjwh.sw.map.interfaces.listener.IMapClickListener
                public void onMapClick() {
                }

                @Override // com.zjwh.sw.map.interfaces.listener.IMapClickListener
                public void onMarkerClick(Object obj) {
                    if (obj instanceof Marker) {
                        Marker marker = (Marker) obj;
                        GaoDeCheatMapControl.this.mClickMarker = marker;
                        int intValue = Integer.valueOf(marker.getSnippet()).intValue();
                        ICheatMapClickListener iCheatMapClickListener2 = iCheatMapClickListener;
                        if (iCheatMapClickListener2 != null) {
                            iCheatMapClickListener2.onMarkerClick(intValue);
                        }
                        marker.setSnippet(null);
                    }
                }
            });
        }
    }

    @Override // com.zjwh.sw.map.interfaces.ICheatMapControl
    public void setMyLocation(double d, double d2, float f) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.setMyLocation(d, d2, f);
        }
    }
}
