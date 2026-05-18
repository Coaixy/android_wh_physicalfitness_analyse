package com.zjwh.android_wh_physicalfitness.utils.sport;

import android.content.Context;
import com.amap.api.maps.model.LatLng;
import com.zjwh.android_wh_physicalfitness.entity.RunAreaModels;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFenceBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFencesBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFencesPointBean;
import com.zjwh.android_wh_physicalfitness.mvi.home.SportTypeViewModel;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.map.gaode.GaoDeUtils;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class LocationGeoFenceHelper {
    private Context context;
    private int serviceType;

    public LocationGeoFenceHelper(Context context) {
        this.context = context;
    }

    private List<GeoFencesBean> filterGeoFences(GeoFenceBean geoFence, RunAreaModels runAreaModels) {
        if (geoFence == null || geoFence.getGeoFences() == null || geoFence.getGeoFences().isEmpty()) {
            return Collections.emptyList();
        }
        HashMap hashMap = new HashMap();
        for (GeoFencesBean geoFencesBean : geoFence.getGeoFences()) {
            hashMap.put(Integer.valueOf(geoFencesBean.getId()), geoFencesBean);
        }
        List<Integer> fenceIds = runAreaModels.getFenceIds();
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = fenceIds.iterator();
        while (it.hasNext()) {
            GeoFencesBean geoFencesBean2 = (GeoFencesBean) hashMap.get(it.next());
            if (geoFencesBean2 != null) {
                arrayList.add(geoFencesBean2);
            }
        }
        return arrayList;
    }

    private List<List<SWLatLng>> getGeoFences() {
        List<GeoFencesBean> geoFences;
        GeoFenceBean geoFence = CacheDataUtils.getGeoFence();
        List<RunAreaModels> runAreaModelsList = CacheDataUtils.getRunAreaModelsList();
        ArrayList arrayList = new ArrayList();
        if (geoFence != null && (geoFences = geoFence.getGeoFences()) != null) {
            if (runAreaModelsList != null) {
                if ((this.serviceType == 3 ? SportTypeViewModel.getSelectedFreePosition() : SportTypeViewModel.getSelectedPosition()) != -1) {
                    geoFences = filterGeoFences(geoFence, runAreaModelsList.get(this.serviceType == 3 ? SportTypeViewModel.getSelectedFreePosition() : SportTypeViewModel.getSelectedPosition()));
                }
            }
            for (GeoFencesBean geoFencesBean : geoFences) {
                ArrayList arrayList2 = new ArrayList();
                for (GeoFencesPointBean geoFencesPointBean : geoFencesBean.getPoints()) {
                    arrayList2.add(new SWLatLng(geoFencesPointBean.getGlat(), geoFencesPointBean.getGlon(), geoFencesPointBean.getLat(), geoFencesPointBean.getLng()));
                }
                arrayList.add(arrayList2);
            }
        }
        return arrayList;
    }

    public boolean isInArea(SWLatLng CurLatLng) {
        List<List<SWLatLng>> geoFences = getGeoFences();
        boolean z = true;
        if (geoFences.size() > 0) {
            for (List<SWLatLng> list : geoFences) {
                ArrayList arrayList = new ArrayList();
                for (SWLatLng sWLatLng : list) {
                    SWLatLng initLatLng = GaoDeUtils.initLatLng(sWLatLng.getGLat(), sWLatLng.getGLon(), sWLatLng.getBLat(), sWLatLng.getBLon(), this.context);
                    arrayList.add(new LatLng(initLatLng.getGLat(), initLatLng.getGLon()));
                }
                z = GaoDeUtils.ptInPolygon(new LatLng(CurLatLng.getGLat(), CurLatLng.getGLon()), arrayList);
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    public LocationGeoFenceHelper(Context context, int serviceType) {
        this.context = context;
        this.serviceType = serviceType;
    }
}
