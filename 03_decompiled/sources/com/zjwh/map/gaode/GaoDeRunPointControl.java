package com.zjwh.map.gaode;

import android.graphics.Color;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import com.amap.api.maps.MapView;
import com.amap.api.maps.TextureMapView;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.Polygon;
import com.amap.api.maps.model.PolygonOptions;
import com.amap.api.maps.model.Polyline;
import com.amap.api.maps.model.PolylineOptions;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.LineBean;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.IRunPointControl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GaoDeRunPointControl extends GaoDeBaseControl implements IRunPointControl {
    BitmapDescriptor bdAssign;
    BitmapDescriptor bdAssignPass;
    BitmapDescriptor bdCreditEnd;
    BitmapDescriptor bdCreditEndPass;
    BitmapDescriptor bdEnd;
    BitmapDescriptor bdNormal;
    BitmapDescriptor bdNormalPass;
    BitmapDescriptor[] bdPosition;
    BitmapDescriptor[] bdPositionLock;
    private BitmapDescriptor bdStart;
    private int mCachePoint;
    public SWLatLng mStartLatLng;
    public List<Polygon> polygonOptionsList;
    public List<Polyline> polygons;

    public GaoDeRunPointControl(MapView mapView) {
        super(mapView);
        this.bdNormal = BitmapDescriptorFactory.fromResource(R.drawable.img_point_normal);
        this.bdNormalPass = BitmapDescriptorFactory.fromResource(R.drawable.img_point_normal_pass);
        this.bdAssign = BitmapDescriptorFactory.fromResource(R.drawable.img_point_must_normal);
        this.bdAssignPass = BitmapDescriptorFactory.fromResource(R.drawable.img_point_must_pass);
        this.bdStart = BitmapDescriptorFactory.fromResource(R.drawable.img_point_start);
        this.bdEnd = BitmapDescriptorFactory.fromResource(R.drawable.img_point_end);
        this.bdCreditEnd = BitmapDescriptorFactory.fromResource(R.drawable.img_point_assign_end_normal);
        this.bdCreditEndPass = BitmapDescriptorFactory.fromResource(R.drawable.img_point_assign_end_pass);
        this.bdPosition = new BitmapDescriptor[]{BitmapDescriptorFactory.fromResource(R.drawable.run_point_first), BitmapDescriptorFactory.fromResource(R.drawable.run_point_second), BitmapDescriptorFactory.fromResource(R.drawable.run_point_third), BitmapDescriptorFactory.fromResource(R.drawable.run_point_fourth), BitmapDescriptorFactory.fromResource(R.drawable.run_point_fifth)};
        this.bdPositionLock = new BitmapDescriptor[]{BitmapDescriptorFactory.fromResource(R.drawable.run_point_first_lock), BitmapDescriptorFactory.fromResource(R.drawable.run_point_second_lock), BitmapDescriptorFactory.fromResource(R.drawable.run_point_third_lock), BitmapDescriptorFactory.fromResource(R.drawable.run_point_fourth_lock), BitmapDescriptorFactory.fromResource(R.drawable.run_point_fifth_lock)};
        this.mCachePoint = 0;
        this.polygons = new ArrayList();
        this.polygonOptionsList = new ArrayList();
    }

    @Override // com.zjwh.sw.map.interfaces.IRunPointControl
    public void addGeoFence(List<SWLatLng> list) {
        PolygonOptions polygonOptions = new PolygonOptions();
        polygonOptions.strokeWidth(4.0f).strokeColor(Color.argb(255, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START, 182, 85)).fillColor(Color.argb(26, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START, 182, 85));
        for (SWLatLng sWLatLng : list) {
            View view = this.mMapView;
            if (view == null) {
                view = this.mTextureMapView;
            }
            SWLatLng initLatLng = GaoDeUtils.initLatLng(sWLatLng, view.getContext());
            polygonOptions.add(new LatLng(initLatLng.getGLat(), initLatLng.getGLon()));
        }
        try {
            this.polygonOptionsList.add((Polygon) this.mMapControl.addMarker(polygonOptions));
        } catch (TypeErrorException e) {
            e.printStackTrace();
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunPointControl
    public void addLine(LineBean lineBean, LineBean lineBean2) throws TypeErrorException {
        if (this.mMapControl != null) {
            SWLatLng latLng = lineBean.getLatLng();
            View view = this.mMapView;
            if (view == null) {
                view = this.mTextureMapView;
            }
            GaoDeUtils.initLatLng(latLng, view.getContext());
            SWLatLng latLng2 = lineBean2.getLatLng();
            View view2 = this.mMapView;
            if (view2 == null) {
                view2 = this.mTextureMapView;
            }
            GaoDeUtils.initLatLng(latLng2, view2.getContext());
            if (this.mStartLatLng == null && lineBean.getType() != -1) {
                this.mStartLatLng = lineBean.getLatLng();
            }
            if (lineBean2.getType() == -1) {
                return;
            }
            if (this.mCachePoint < 1 && lineBean2.getType() == lineBean.getType() && Math.abs(lineBean.getBdD() - lineBean2.getBdD()) <= 10.0f) {
                this.mCachePoint++;
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new LatLng(this.mStartLatLng.getGLat(), this.mStartLatLng.getGLon()));
            arrayList.add(new LatLng(lineBean2.getLatLng().getGLat(), lineBean2.getLatLng().getGLon()));
            this.polygons.add((Polyline) this.mMapControl.addMarker(new PolylineOptions().width(16.0f).color((lineBean2.getType() == 3 || lineBean2.getType() == 4) ? -4868683 : (lineBean2.getType() == 7 || lineBean2.getType() == 10) ? SupportMenu.CATEGORY_MASK : -16727669).addAll(arrayList)));
            this.mCachePoint = 0;
            this.mStartLatLng = lineBean2.getLatLng();
        }
    }

    public void changeRunPointRes(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            BitmapDescriptor fromPath = BitmapDescriptorFactory.fromPath(entry.getValue());
            if (fromPath != null) {
                String key = entry.getKey();
                key.hashCode();
                switch (key) {
                    case "img_point_must_normal":
                        this.bdAssign = fromPath;
                        break;
                    case "run_point_fourth_lock":
                        this.bdPositionLock[3] = fromPath;
                        break;
                    case "run_point_fifth":
                        this.bdPosition[4] = fromPath;
                        break;
                    case "run_point_first":
                        this.bdPosition[0] = fromPath;
                        break;
                    case "run_point_third":
                        this.bdPosition[2] = fromPath;
                        break;
                    case "run_point_second_lock":
                        this.bdPositionLock[1] = fromPath;
                        break;
                    case "run_point_third_lock":
                        this.bdPositionLock[2] = fromPath;
                        break;
                    case "img_point_must_pass":
                        this.bdAssignPass = fromPath;
                        break;
                    case "img_point_start":
                        this.bdStart = fromPath;
                        break;
                    case "run_point_first_lock":
                        this.bdPositionLock[0] = fromPath;
                        break;
                    case "img_point_end":
                        this.bdEnd = fromPath;
                        break;
                    case "img_point_assign_end_normal":
                        this.bdCreditEnd = fromPath;
                        break;
                    case "run_point_fifth_lock":
                        this.bdPositionLock[4] = fromPath;
                        break;
                    case "run_point_fourth":
                        this.bdPosition[3] = fromPath;
                        break;
                    case "img_point_normal_pass":
                        this.bdNormalPass = fromPath;
                        break;
                    case "run_point_second":
                        this.bdPosition[1] = fromPath;
                        break;
                    case "img_point_assign_end_pass":
                        this.bdCreditEndPass = fromPath;
                        break;
                    case "img_point_normal":
                        this.bdNormal = fromPath;
                        break;
                }
            }
        }
    }

    @Override // com.zjwh.map.gaode.GaoDeBaseControl, com.zjwh.sw.map.interfaces.ICheatMapControl
    public void onDestroy() {
        super.onDestroy();
        BitmapDescriptor bitmapDescriptor = this.bdStart;
        if (bitmapDescriptor != null) {
            bitmapDescriptor.recycle();
            this.bdStart = null;
        }
        BitmapDescriptor bitmapDescriptor2 = this.bdAssignPass;
        if (bitmapDescriptor2 != null) {
            bitmapDescriptor2.recycle();
            this.bdAssignPass = null;
        }
        BitmapDescriptor bitmapDescriptor3 = this.bdAssign;
        if (bitmapDescriptor3 != null) {
            bitmapDescriptor3.recycle();
            this.bdAssign = null;
        }
        BitmapDescriptor bitmapDescriptor4 = this.bdNormal;
        if (bitmapDescriptor4 != null) {
            bitmapDescriptor4.recycle();
            this.bdNormal = null;
        }
        BitmapDescriptor bitmapDescriptor5 = this.bdNormalPass;
        if (bitmapDescriptor5 != null) {
            bitmapDescriptor5.recycle();
            this.bdNormalPass = null;
        }
        BitmapDescriptor bitmapDescriptor6 = this.bdEnd;
        if (bitmapDescriptor6 != null) {
            bitmapDescriptor6.recycle();
            this.bdEnd = null;
        }
        BitmapDescriptor bitmapDescriptor7 = this.bdCreditEnd;
        if (bitmapDescriptor7 != null) {
            bitmapDescriptor7.recycle();
            this.bdCreditEnd = null;
        }
        BitmapDescriptor bitmapDescriptor8 = this.bdCreditEndPass;
        if (bitmapDescriptor8 != null) {
            bitmapDescriptor8.recycle();
            this.bdCreditEndPass = null;
        }
        BitmapDescriptor[] bitmapDescriptorArr = this.bdPosition;
        if (bitmapDescriptorArr != null) {
            for (BitmapDescriptor bitmapDescriptor9 : bitmapDescriptorArr) {
                if (bitmapDescriptor9 != null) {
                    bitmapDescriptor9.recycle();
                }
            }
            this.bdPosition = null;
        }
        BitmapDescriptor[] bitmapDescriptorArr2 = this.bdPositionLock;
        if (bitmapDescriptorArr2 != null) {
            for (BitmapDescriptor bitmapDescriptor10 : bitmapDescriptorArr2) {
                if (bitmapDescriptor10 != null) {
                    bitmapDescriptor10.recycle();
                }
            }
            this.bdPositionLock = null;
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunPointControl
    public void setEndPoint(SWLatLng sWLatLng) throws TypeErrorException {
        if (this.mMapControl != null) {
            View view = this.mMapView;
            if (view == null) {
                view = this.mTextureMapView;
            }
            GaoDeUtils.initLatLng(sWLatLng, view.getContext());
            MarkerOptions zIndex = new MarkerOptions().position(new LatLng(sWLatLng.getGLat(), sWLatLng.getGLon())).icon(this.bdEnd).zIndex(5.0f);
            zIndex.period(99999);
            this.mMapControl.addMarker(zIndex);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunPointControl
    public void setStartPoint(SWLatLng sWLatLng) throws TypeErrorException {
        if (this.mMapControl != null) {
            View view = this.mMapView;
            if (view == null) {
                view = this.mTextureMapView;
            }
            GaoDeUtils.initLatLng(sWLatLng, view.getContext());
            MarkerOptions zIndex = new MarkerOptions().position(new LatLng(sWLatLng.getGLat(), sWLatLng.getGLon())).icon(this.bdStart).zIndex(5.0f);
            zIndex.period(99999);
            this.mMapControl.addMarker(zIndex);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunPointControl
    public void updateLine(List<LineBean> list) throws TypeErrorException {
        Iterator<Polyline> it = this.polygons.iterator();
        while (it.hasNext()) {
            it.next().remove();
        }
        addLine(list);
    }

    @Override // com.zjwh.sw.map.interfaces.IRunPointControl
    public void addLine(List<LineBean> list) throws TypeErrorException {
        int i;
        if (this.mMapControl != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            LineBean lineBean = null;
            this.mStartLatLng = null;
            this.mCachePoint = 0;
            for (LineBean lineBean2 : list) {
                if (lineBean2.getType() != -1) {
                    SWLatLng latLng = lineBean2.getLatLng();
                    View view = this.mMapView;
                    if (view == null) {
                        view = this.mTextureMapView;
                    }
                    GaoDeUtils.initLatLng(latLng, view.getContext());
                    if (this.mStartLatLng == null) {
                        this.mStartLatLng = lineBean2.getLatLng();
                        arrayList.add(new LatLng(lineBean2.getLatLng().getGLat(), lineBean2.getLatLng().getGLon()));
                    }
                    if (lineBean != null) {
                        if (this.mCachePoint < 1 && lineBean2.getType() == lineBean.getType() && Math.abs(lineBean.getBdD() - lineBean2.getBdD()) <= 10.0f) {
                            this.mCachePoint++;
                        } else {
                            if (lineBean2.getType() == 3 || lineBean2.getType() == 4) {
                                i = -4868683;
                            } else {
                                i = (lineBean2.getType() == 10 || lineBean2.getType() == 7) ? SupportMenu.CATEGORY_MASK : -16727669;
                            }
                            this.mCachePoint = 0;
                            this.mStartLatLng = lineBean2.getLatLng();
                            arrayList2.add(Integer.valueOf(i));
                            arrayList.add(new LatLng(lineBean2.getLatLng().getGLat(), lineBean2.getLatLng().getGLon()));
                        }
                    }
                    lineBean = lineBean2;
                }
            }
            this.polygons.add((Polyline) this.mMapControl.addMarker(new PolylineOptions().width(16.0f).colorValues(arrayList2).addAll(arrayList)));
        }
    }

    public GaoDeRunPointControl(TextureMapView textureMapView) {
        super(textureMapView);
        this.bdNormal = BitmapDescriptorFactory.fromResource(R.drawable.img_point_normal);
        this.bdNormalPass = BitmapDescriptorFactory.fromResource(R.drawable.img_point_normal_pass);
        this.bdAssign = BitmapDescriptorFactory.fromResource(R.drawable.img_point_must_normal);
        this.bdAssignPass = BitmapDescriptorFactory.fromResource(R.drawable.img_point_must_pass);
        this.bdStart = BitmapDescriptorFactory.fromResource(R.drawable.img_point_start);
        this.bdEnd = BitmapDescriptorFactory.fromResource(R.drawable.img_point_end);
        this.bdCreditEnd = BitmapDescriptorFactory.fromResource(R.drawable.img_point_assign_end_normal);
        this.bdCreditEndPass = BitmapDescriptorFactory.fromResource(R.drawable.img_point_assign_end_pass);
        this.bdPosition = new BitmapDescriptor[]{BitmapDescriptorFactory.fromResource(R.drawable.run_point_first), BitmapDescriptorFactory.fromResource(R.drawable.run_point_second), BitmapDescriptorFactory.fromResource(R.drawable.run_point_third), BitmapDescriptorFactory.fromResource(R.drawable.run_point_fourth), BitmapDescriptorFactory.fromResource(R.drawable.run_point_fifth)};
        this.bdPositionLock = new BitmapDescriptor[]{BitmapDescriptorFactory.fromResource(R.drawable.run_point_first_lock), BitmapDescriptorFactory.fromResource(R.drawable.run_point_second_lock), BitmapDescriptorFactory.fromResource(R.drawable.run_point_third_lock), BitmapDescriptorFactory.fromResource(R.drawable.run_point_fourth_lock), BitmapDescriptorFactory.fromResource(R.drawable.run_point_fifth_lock)};
        this.mCachePoint = 0;
        this.polygons = new ArrayList();
        this.polygonOptionsList = new ArrayList();
    }
}
