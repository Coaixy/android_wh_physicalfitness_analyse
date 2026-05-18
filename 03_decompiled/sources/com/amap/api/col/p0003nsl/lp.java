package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.p0003nsl.jz;
import com.amap.api.col.p0003nsl.mo;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.interfaces.IPoiSearch;
import com.amap.api.services.poisearch.PoiResult;
import com.amap.api.services.poisearch.PoiSearch;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class lp implements IPoiSearch {
    private static HashMap<Integer, PoiResult> i;

    /* renamed from: a, reason: collision with root package name */
    private PoiSearch.SearchBound f2863a;
    private PoiSearch.Query b;
    private Context c;
    private PoiSearch.OnPoiSearchListener d;
    private String e = "zh-CN";
    private PoiSearch.Query f;
    private PoiSearch.SearchBound g;
    private int h;
    private Handler j;

    public lp(Context context, PoiSearch.Query query) throws AMapException {
        this.j = null;
        mp a2 = mo.a(context, jn.a(false));
        if (a2.f2985a != mo.c.SuccessCode) {
            String str = a2.b;
            throw new AMapException(str, 1, str, a2.f2985a.a());
        }
        this.c = context.getApplicationContext();
        setQuery(query);
        this.j = jz.a();
    }

    private boolean c() {
        PoiSearch.SearchBound bound = getBound();
        if (bound == null) {
            return true;
        }
        if (bound.getShape().equals("Bound")) {
            return bound.getCenter() != null;
        }
        if (!bound.getShape().equals("Polygon")) {
            if (!bound.getShape().equals("Rectangle")) {
                return true;
            }
            LatLonPoint lowerLeft = bound.getLowerLeft();
            LatLonPoint upperRight = bound.getUpperRight();
            return lowerLeft != null && upperRight != null && lowerLeft.getLatitude() < upperRight.getLatitude() && lowerLeft.getLongitude() < upperRight.getLongitude();
        }
        List<LatLonPoint> polyGonList = bound.getPolyGonList();
        if (polyGonList == null || polyGonList.size() == 0) {
            return false;
        }
        for (int i2 = 0; i2 < polyGonList.size(); i2++) {
            if (polyGonList.get(i2) == null) {
                return false;
            }
        }
        return true;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final PoiSearch.SearchBound getBound() {
        return this.f2863a;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final String getLanguage() {
        return this.e;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final PoiSearch.Query getQuery() {
        return this.b;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final PoiResult searchPOI() throws AMapException {
        try {
            jx.a(this.c);
            if (!b() && !a()) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!c()) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            PoiSearch.Query query = this.b;
            if (query == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if ((!query.queryEquals(this.f) && this.f2863a == null) || (!this.b.queryEquals(this.f) && !this.f2863a.equals(this.g))) {
                this.h = 0;
                this.f = this.b.m37clone();
                PoiSearch.SearchBound searchBound = this.f2863a;
                if (searchBound != null) {
                    this.g = searchBound.m38clone();
                }
                HashMap<Integer, PoiResult> hashMap = i;
                if (hashMap != null) {
                    hashMap.clear();
                }
            }
            PoiSearch.SearchBound searchBound2 = this.f2863a;
            PoiSearch.SearchBound m38clone = searchBound2 != null ? searchBound2.m38clone() : null;
            kq.a().a(this.b.getQueryString());
            this.b.setPageNum(kq.a().k(this.b.getPageNum()));
            this.b.setPageSize(kq.a().l(this.b.getPageSize()));
            if (this.h == 0) {
                PoiResult d = new kg(this.c, new kk(this.b.m37clone(), m38clone)).d();
                a(d);
                return d;
            }
            PoiResult a2 = a(this.b.getPageNum());
            if (a2 != null) {
                return a2;
            }
            PoiResult d2 = new kg(this.c, new kk(this.b.m37clone(), m38clone)).d();
            i.put(Integer.valueOf(this.b.getPageNum()), d2);
            return d2;
        } catch (AMapException e) {
            jo.a(e, "PoiSearch", "searchPOI");
            throw new AMapException(e.getErrorMessage());
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void searchPOIAsyn() {
        try {
            ky.a().a(new Runnable() { // from class: com.amap.api.col.3nsl.lp.1
                @Override // java.lang.Runnable
                public final void run() {
                    jz.j jVar;
                    Message obtainMessage = lp.this.j.obtainMessage();
                    obtainMessage.arg1 = 6;
                    obtainMessage.what = 600;
                    Bundle bundle = new Bundle();
                    PoiResult poiResult = null;
                    try {
                        try {
                            poiResult = lp.this.searchPOI();
                            bundle.putInt("errorCode", 1000);
                            jVar = new jz.j();
                        } catch (AMapException e) {
                            bundle.putInt("errorCode", e.getErrorCode());
                            jVar = new jz.j();
                        }
                        jVar.b = lp.this.d;
                        jVar.f2814a = poiResult;
                        obtainMessage.obj = jVar;
                        obtainMessage.setData(bundle);
                        lp.this.j.sendMessage(obtainMessage);
                    } catch (Throwable th) {
                        jz.j jVar2 = new jz.j();
                        jVar2.b = lp.this.d;
                        jVar2.f2814a = poiResult;
                        obtainMessage.obj = jVar2;
                        obtainMessage.setData(bundle);
                        lp.this.j.sendMessage(obtainMessage);
                        throw th;
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final PoiItem searchPOIId(String str) throws AMapException {
        jx.a(this.c);
        PoiSearch.Query query = this.b;
        return new ke(this.c, str, query != null ? query.m37clone() : null).d();
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void searchPOIIdAsyn(final String str) {
        ky.a().a(new Runnable() { // from class: com.amap.api.col.3nsl.lp.2
            @Override // java.lang.Runnable
            public final void run() {
                jz.h hVar;
                Message obtainMessage = jz.a().obtainMessage();
                obtainMessage.arg1 = 6;
                obtainMessage.what = 602;
                Bundle bundle = new Bundle();
                PoiItem poiItem = null;
                try {
                    try {
                        poiItem = lp.this.searchPOIId(str);
                        bundle.putInt("errorCode", 1000);
                        hVar = new jz.h();
                    } catch (AMapException e) {
                        jo.a(e, "PoiSearch", "searchPOIIdAsyn");
                        bundle.putInt("errorCode", e.getErrorCode());
                        hVar = new jz.h();
                    }
                    hVar.b = lp.this.d;
                    hVar.f2812a = poiItem;
                    obtainMessage.obj = hVar;
                    obtainMessage.setData(bundle);
                    lp.this.j.sendMessage(obtainMessage);
                } catch (Throwable th) {
                    jz.h hVar2 = new jz.h();
                    hVar2.b = lp.this.d;
                    hVar2.f2812a = poiItem;
                    obtainMessage.obj = hVar2;
                    obtainMessage.setData(bundle);
                    lp.this.j.sendMessage(obtainMessage);
                    throw th;
                }
            }
        });
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void setBound(PoiSearch.SearchBound searchBound) {
        this.f2863a = searchBound;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void setLanguage(String str) {
        if ("en".equals(str)) {
            this.e = "en";
        } else {
            this.e = "zh-CN";
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void setOnPoiSearchListener(PoiSearch.OnPoiSearchListener onPoiSearchListener) {
        this.d = onPoiSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void setQuery(PoiSearch.Query query) {
        this.b = query;
    }

    private boolean a() {
        PoiSearch.Query query = this.b;
        if (query == null) {
            return false;
        }
        return (jo.a(query.getQueryString()) && jo.a(this.b.getCategory())) ? false : true;
    }

    private boolean b() {
        PoiSearch.SearchBound bound = getBound();
        return bound != null && bound.getShape().equals("Bound");
    }

    private boolean b(int i2) {
        return i2 <= this.h && i2 >= 0;
    }

    private void a(PoiResult poiResult) {
        int i2;
        i = new HashMap<>();
        PoiSearch.Query query = this.b;
        if (query == null || poiResult == null || (i2 = this.h) <= 0 || i2 <= query.getPageNum()) {
            return;
        }
        i.put(Integer.valueOf(this.b.getPageNum()), poiResult);
    }

    private PoiResult a(int i2) {
        if (b(i2)) {
            return i.get(Integer.valueOf(i2));
        }
        throw new IllegalArgumentException("page out of range");
    }
}
