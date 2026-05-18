package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.p0003nsl.jz;
import com.amap.api.col.p0003nsl.mo;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItemV2;
import com.amap.api.services.interfaces.IPoiSearchV2;
import com.amap.api.services.poisearch.PoiResultV2;
import com.amap.api.services.poisearch.PoiSearchV2;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class lq implements IPoiSearchV2 {
    private static HashMap<Integer, PoiResultV2> i;

    /* renamed from: a, reason: collision with root package name */
    private PoiSearchV2.SearchBound f2866a;
    private PoiSearchV2.Query b;
    private Context c;
    private PoiSearchV2.OnPoiSearchListener d;
    private String e = "zh-CN";
    private PoiSearchV2.Query f;
    private PoiSearchV2.SearchBound g;
    private int h;
    private Handler j;

    public lq(Context context, PoiSearchV2.Query query) throws AMapException {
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
        PoiSearchV2.SearchBound bound = getBound();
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

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final PoiSearchV2.SearchBound getBound() {
        return this.f2866a;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final String getLanguage() {
        return this.e;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final PoiSearchV2.Query getQuery() {
        return this.b;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final PoiResultV2 searchPOI() throws AMapException {
        try {
            jx.a(this.c);
            if (!b() && !a()) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!c()) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            PoiSearchV2.Query query = this.b;
            if (query == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if ((!query.queryEquals(this.f) && this.f2866a == null) || (!this.b.queryEquals(this.f) && !this.f2866a.equals(this.g))) {
                this.h = 0;
                this.f = this.b.m39clone();
                PoiSearchV2.SearchBound searchBound = this.f2866a;
                if (searchBound != null) {
                    this.g = searchBound.m40clone();
                }
                HashMap<Integer, PoiResultV2> hashMap = i;
                if (hashMap != null) {
                    hashMap.clear();
                }
            }
            PoiSearchV2.SearchBound searchBound2 = this.f2866a;
            PoiSearchV2.SearchBound m40clone = searchBound2 != null ? searchBound2.m40clone() : null;
            kq.a().a(this.b.getQueryString());
            this.b.setPageNum(kq.a().k(this.b.getPageNum()));
            this.b.setPageSize(kq.a().l(this.b.getPageSize()));
            if (this.h == 0) {
                PoiResultV2 d = new kh(this.c, new kl(this.b.m39clone(), m40clone)).d();
                a(d);
                return d;
            }
            PoiResultV2 a2 = a(this.b.getPageNum());
            if (a2 != null) {
                return a2;
            }
            PoiResultV2 d2 = new kh(this.c, new kl(this.b.m39clone(), m40clone)).d();
            i.put(Integer.valueOf(this.b.getPageNum()), d2);
            return d2;
        } catch (AMapException e) {
            jo.a(e, "PoiSearch", "searchPOI");
            throw new AMapException(e.getErrorMessage());
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final void searchPOIAsyn() {
        try {
            ky.a().a(new Runnable() { // from class: com.amap.api.col.3nsl.lq.1
                @Override // java.lang.Runnable
                public final void run() {
                    jz.k kVar;
                    Message obtainMessage = lq.this.j.obtainMessage();
                    obtainMessage.arg1 = 19;
                    obtainMessage.what = MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_BUFLEN;
                    Bundle bundle = new Bundle();
                    PoiResultV2 poiResultV2 = null;
                    try {
                        try {
                            poiResultV2 = lq.this.searchPOI();
                            bundle.putInt("errorCode", 1000);
                            kVar = new jz.k();
                        } catch (AMapException e) {
                            bundle.putInt("errorCode", e.getErrorCode());
                            kVar = new jz.k();
                        }
                        kVar.b = lq.this.d;
                        kVar.f2815a = poiResultV2;
                        obtainMessage.obj = kVar;
                        obtainMessage.setData(bundle);
                        lq.this.j.sendMessage(obtainMessage);
                    } catch (Throwable th) {
                        jz.k kVar2 = new jz.k();
                        kVar2.b = lq.this.d;
                        kVar2.f2815a = poiResultV2;
                        obtainMessage.obj = kVar2;
                        obtainMessage.setData(bundle);
                        lq.this.j.sendMessage(obtainMessage);
                        throw th;
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final PoiItemV2 searchPOIId(String str) throws AMapException {
        jx.a(this.c);
        PoiSearchV2.Query query = this.b;
        return new kf(this.c, str, query != null ? query.m39clone() : null).d();
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final void searchPOIIdAsyn(final String str) {
        ky.a().a(new Runnable() { // from class: com.amap.api.col.3nsl.lq.2
            @Override // java.lang.Runnable
            public final void run() {
                jz.i iVar;
                Message obtainMessage = jz.a().obtainMessage();
                obtainMessage.arg1 = 19;
                obtainMessage.what = MediaPlayer.MEDIA_PLAYER_OPTION_BASEPLAYER_VIDEO_BUFLEN;
                Bundle bundle = new Bundle();
                PoiItemV2 poiItemV2 = null;
                try {
                    try {
                        poiItemV2 = lq.this.searchPOIId(str);
                        bundle.putInt("errorCode", 1000);
                        iVar = new jz.i();
                    } catch (AMapException e) {
                        jo.a(e, "PoiSearch", "searchPOIIdAsyn");
                        bundle.putInt("errorCode", e.getErrorCode());
                        iVar = new jz.i();
                    }
                    iVar.b = lq.this.d;
                    iVar.f2813a = poiItemV2;
                    obtainMessage.obj = iVar;
                    obtainMessage.setData(bundle);
                    lq.this.j.sendMessage(obtainMessage);
                } catch (Throwable th) {
                    jz.i iVar2 = new jz.i();
                    iVar2.b = lq.this.d;
                    iVar2.f2813a = poiItemV2;
                    obtainMessage.obj = iVar2;
                    obtainMessage.setData(bundle);
                    lq.this.j.sendMessage(obtainMessage);
                    throw th;
                }
            }
        });
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final void setBound(PoiSearchV2.SearchBound searchBound) {
        this.f2866a = searchBound;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final void setLanguage(String str) {
        if ("en".equals(str)) {
            this.e = "en";
        } else {
            this.e = "zh-CN";
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final void setOnPoiSearchListener(PoiSearchV2.OnPoiSearchListener onPoiSearchListener) {
        this.d = onPoiSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final void setQuery(PoiSearchV2.Query query) {
        this.b = query;
    }

    private boolean a() {
        PoiSearchV2.Query query = this.b;
        if (query == null) {
            return false;
        }
        return (jo.a(query.getQueryString()) && jo.a(this.b.getCategory())) ? false : true;
    }

    private boolean b() {
        PoiSearchV2.SearchBound bound = getBound();
        return bound != null && bound.getShape().equals("Bound");
    }

    private boolean b(int i2) {
        return i2 <= this.h && i2 >= 0;
    }

    private void a(PoiResultV2 poiResultV2) {
        int i2;
        i = new HashMap<>();
        PoiSearchV2.Query query = this.b;
        if (query == null || poiResultV2 == null || (i2 = this.h) <= 0 || i2 <= query.getPageNum()) {
            return;
        }
        i.put(Integer.valueOf(this.b.getPageNum()), poiResultV2);
    }

    private PoiResultV2 a(int i2) {
        if (b(i2)) {
            return i.get(Integer.valueOf(i2));
        }
        throw new IllegalArgumentException("page out of range");
    }
}
