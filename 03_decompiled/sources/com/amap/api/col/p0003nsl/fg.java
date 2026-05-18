package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.amap.api.maps.AMap;
import com.amap.api.maps.CameraUpdateFactory;
import com.amap.api.maps.TextureMapView;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.Polygon;
import com.amap.api.maps.model.PolygonOptions;
import com.amap.api.maps.model.Polyline;
import com.amap.api.navi.AMapNavi;
import com.amap.api.navi.AMapNaviRestrictAreaInfoListener;
import com.amap.api.navi.AmapNaviPage;
import com.amap.api.navi.AmapRouteActivity;
import com.amap.api.navi.INaviInfoCallback;
import com.amap.api.navi.R;
import com.amap.api.navi.model.AMapCalcRouteResult;
import com.amap.api.navi.model.AMapCarInfo;
import com.amap.api.navi.model.AMapNaviForbiddenInfo;
import com.amap.api.navi.model.AMapNaviLimitInfo;
import com.amap.api.navi.model.AMapNaviPath;
import com.amap.api.navi.model.AMapNaviStep;
import com.amap.api.navi.model.AMapRestrictionInfo;
import com.amap.api.navi.model.AMapTrafficIncidentInfo;
import com.amap.api.navi.model.NaviLatLng;
import com.amap.api.navi.model.NaviPoi;
import com.amap.api.navi.model.RouteOverlayOptions;
import com.amap.api.navi.view.BaseRouteOverLay;
import com.amap.api.navi.view.ForbiddenTipView;
import com.amap.api.navi.view.PoiInputSearchWidget;
import com.amap.api.navi.view.RouteOverLay;
import com.amap.api.navi.view.SlidingTabLayout;
import com.amap.api.navi.view.SlidingUpPanelLayout;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class fg extends et implements fd, AMap.OnCameraChangeListener, AMap.OnMapTouchListener, AMap.OnMarkerClickListener, AMap.OnPolylineClickListener {
    private ImageButton A;
    private ImageButton B;
    private long C;
    private Polygon D;
    private boolean E;
    private boolean F;
    private gh G;
    private PoiInputSearchWidget H;
    private ge I;
    private gd J;
    private ForbiddenTipView K;
    private ImageView L;
    private Resources M;
    private b N;
    private NaviPoi O;
    private NaviPoi P;
    private NaviPoi Q;
    private NaviPoi R;
    private NaviPoi S;
    private Bitmap T;
    private Bitmap U;
    private Bitmap V;
    private Bitmap W;
    private Bitmap X;
    private Bitmap Y;
    private Bitmap Z;
    private Bitmap aa;
    private Bitmap ab;
    private Bitmap ac;
    private Bitmap ad;
    private Bitmap ae;
    private ForbiddenTipView.TipVisibleListener af;
    List<Polygon> d;
    private final String e;
    private TextureMapView f;
    private AMap g;
    private RelativeLayout h;
    private RelativeLayout i;
    private fe j;
    private ImageButton k;
    private ImageButton l;
    private ImageButton m;
    private ImageButton n;
    private SlidingUpPanelLayout o;
    private SlidingTabLayout p;
    private SparseArray<BaseRouteOverLay> q;
    private int r;
    private int s;
    private int t;
    private int[] u;
    private long v;
    private int w;
    private int x;
    private int y;
    private Bundle z;

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final int f2613a = 1;
        public static final int b = 2;
        public static final int c = 3;
        private static final /* synthetic */ int[] d = {1, 2, 3};
    }

    public static class b extends Handler {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference<fg> f2614a;

        public b(fg fgVar) {
            this.f2614a = new WeakReference<>(fgVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                fg fgVar = this.f2614a.get();
                if (fgVar == null) {
                    return;
                }
                int i = message.what;
                if (i == 1) {
                    gh.c();
                    if (gh.b() == 0) {
                        removeCallbacksAndMessages(null);
                        fgVar.G.dismiss();
                    }
                    if (fgVar.E) {
                        sendEmptyMessageDelayed(1, 1000L);
                        return;
                    }
                    return;
                }
                if (i == 2) {
                    gh.a();
                    fg.c(fgVar);
                } else if (i == 4) {
                    fgVar.g.getUiSettings().setScaleControlsEnabled(false);
                } else {
                    if (i != 5) {
                        return;
                    }
                    fgVar.c(0);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public fg(AmapRouteActivity amapRouteActivity) {
        super(amapRouteActivity);
        this.e = "RoutePage";
        this.q = new SparseArray<>();
        this.r = 10;
        this.s = 12;
        this.t = R.id.navi_sdk_route_select_tab1;
        this.d = null;
        this.v = 0L;
        this.w = a.f2613a;
        this.x = 4;
        this.E = true;
        this.F = false;
        this.N = null;
        this.af = new ForbiddenTipView.TipVisibleListener() { // from class: com.amap.api.col.3nsl.fg.8
            @Override // com.amap.api.navi.view.ForbiddenTipView.TipVisibleListener
            public final void onTipHide() {
                fg.this.c(0);
                fg.this.L.setVisibility(0);
            }

            @Override // com.amap.api.navi.view.ForbiddenTipView.TipVisibleListener
            public final void onTipShow() {
                fg.this.c(20);
            }
        };
    }

    @Override // com.amap.api.col.p0003nsl.et, com.amap.api.navi.AMapNaviListener
    public final void onCalculateRouteFailure(AMapCalcRouteResult aMapCalcRouteResult) {
        super.onCalculateRouteFailure(aMapCalcRouteResult);
        PoiInputSearchWidget poiInputSearchWidget = this.H;
        if (poiInputSearchWidget != null) {
            poiInputSearchWidget.isInRouteCal(false);
        }
        this.w = a.c;
        String errorDescription = aMapCalcRouteResult.getErrorDescription();
        if (TextUtils.isEmpty(errorDescription)) {
            errorDescription = "算路失败，" + aMapCalcRouteResult.getErrorDetail();
        }
        this.p.showFailedLoading(errorDescription);
        this.o.setTouchEnabled(false);
    }

    @Override // com.amap.api.col.p0003nsl.et, com.amap.api.navi.AMapNaviListener
    public final void onCalculateRouteSuccess(AMapCalcRouteResult aMapCalcRouteResult) {
        super.onCalculateRouteSuccess(aMapCalcRouteResult);
        this.o.setTouchEnabled(true);
        a(aMapCalcRouteResult.getRouteid());
    }

    @Override // com.amap.api.maps.AMap.OnCameraChangeListener
    public final void onCameraChange(CameraPosition cameraPosition) {
    }

    @Override // com.amap.api.maps.AMap.OnCameraChangeListener
    public final void onCameraChangeFinish(CameraPosition cameraPosition) {
        AMap aMap = this.g;
        if (aMap == null) {
            return;
        }
        if (aMap.getCameraPosition().zoom >= this.g.getMaxZoomLevel()) {
            this.A.setEnabled(false);
        } else {
            this.A.setEnabled(true);
        }
        if (this.g.getCameraPosition().zoom <= this.g.getMinZoomLevel()) {
            this.B.setEnabled(false);
        } else {
            this.B.setEnabled(true);
        }
    }

    @Override // com.amap.api.col.p0003nsl.et, android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            if (this.p.isLoadingShowing()) {
                if (view.getId() == 2147479662) {
                    int i = this.w;
                    if (i == a.c) {
                        a(this.r);
                        return;
                    } else {
                        if (i == a.b) {
                            a(true);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (view.getId() != 2147479809 && view.getId() != 2147479813 && view.getId() != 2147479817) {
                if (view.getId() == 2147479629) {
                    this.j.a();
                    LatLng c = this.j.c();
                    if (c != null) {
                        this.g.moveCamera(CameraUpdateFactory.newLatLngZoom(c, 15.0f));
                        return;
                    }
                    return;
                }
                if (view.getId() != 2147479826 && view.getId() != 2147479829) {
                    if (view.getId() == 2147479828) {
                        b(2);
                        return;
                    }
                    if (view.getId() == 2147479630) {
                        k();
                        return;
                    }
                    if (view.getId() == 2147479631) {
                        if (System.currentTimeMillis() - this.C <= 6000) {
                            gb.a(this.f2585a, "重算路径与当前一致，请稍后再试");
                            return;
                        } else {
                            this.r = 19;
                            a(19);
                            return;
                        }
                    }
                    if (view.getId() == 2147479632) {
                        this.n.setImageDrawable(this.M.getDrawable(this.g.isTrafficEnabled() ? R.drawable.amap_navi_traffic_off : R.drawable.amap_navi_traffic_on));
                        this.g.setTrafficEnabled(!r5.isTrafficEnabled());
                        return;
                    } else if (view.getId() == 2147479636) {
                        this.g.animateCamera(CameraUpdateFactory.zoomOut());
                        return;
                    } else if (view.getId() == 2147479635) {
                        this.g.animateCamera(CameraUpdateFactory.zoomIn());
                        return;
                    } else {
                        if (view.getId() == 2147479633) {
                            l();
                            return;
                        }
                        return;
                    }
                }
                if ("我的位置".equals(this.f2585a.getSearchResult().f().getName())) {
                    gb.a(this.f2585a, "导航终点不能为“当前位置”");
                    return;
                } else {
                    b(1);
                    return;
                }
            }
            if (view.getId() == this.t) {
                this.o.setPanelState(SlidingUpPanelLayout.PanelState.NAVI_SDK_EXPANDED);
                return;
            }
            if (this.p.selectRouteTab(view.getId())) {
                this.t = view.getId();
                NaviPoi b2 = this.f2585a.getSearchResult().b();
                NaviPoi f = this.f2585a.getSearchResult().f();
                if (this.o.getPanelState() == SlidingUpPanelLayout.PanelState.NAVI_SDK_EXPANDED) {
                    this.p.setGuideData(b2.getName(), f.getName(), this.s);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.maps.AMap.OnMarkerClickListener
    public final boolean onMarkerClick(Marker marker) {
        if (!(marker.getObject() instanceof AMapNaviLimitInfo) && !(marker.getObject() instanceof AMapNaviForbiddenInfo)) {
            return false;
        }
        a(marker.getObject());
        return true;
    }

    @Override // com.amap.api.maps.AMap.OnPolylineClickListener
    public final void onPolylineClick(Polyline polyline) {
        if (this.o.getPanelState() == SlidingUpPanelLayout.PanelState.NAVI_SDK_EXPANDED) {
            return;
        }
        for (int i = 0; i < this.q.size(); i++) {
            int keyAt = this.q.keyAt(i);
            if (keyAt != this.s && this.q.get(keyAt).getPolylineIdList().contains(polyline.getId())) {
                this.s = keyAt;
                if (keyAt == 12) {
                    this.t = R.id.navi_sdk_route_select_tab1;
                } else if (keyAt == 13) {
                    this.t = R.id.navi_sdk_route_select_tab2;
                } else if (keyAt == 14) {
                    this.t = R.id.navi_sdk_route_select_tab3;
                }
                this.p.selectRouteTab(this.t);
                return;
            }
        }
    }

    @Override // com.amap.api.maps.AMap.OnMapTouchListener
    public final void onTouch(MotionEvent motionEvent) {
        AMap aMap = this.g;
        if (aMap != null) {
            aMap.getUiSettings().setScaleControlsEnabled(true);
        }
        this.N.removeMessages(4);
        this.N.sendEmptyMessageDelayed(4, 1000L);
    }

    public static /* synthetic */ boolean c(fg fgVar) {
        fgVar.E = false;
        return false;
    }

    private void g() {
        PoiInputSearchWidget poiInputSearchWidget;
        try {
            this.y = AmapNaviPage.getInstance().getEngineType();
            this.r = id.a(this.f2585a);
            this.l.setVisibility(AmapNaviPage.getInstance().isShowRouteStrategyPreferenceView() ? 0 : 8);
            this.x = this.z.getInt("from", 4);
            this.n.setImageDrawable(this.M.getDrawable(AmapNaviPage.getInstance().isTrafficEnable() ? R.drawable.amap_navi_traffic_on : R.drawable.amap_navi_traffic_off));
            this.g.setTrafficEnabled(AmapNaviPage.getInstance().isTrafficEnable());
            this.H.setCallback(new PoiInputSearchWidget.Callback() { // from class: com.amap.api.col.3nsl.fg.1
                @Override // com.amap.api.navi.view.PoiInputSearchWidget.Callback
                public final void onBack() {
                    fg.this.f2585a.closeScr();
                }

                @Override // com.amap.api.navi.view.PoiInputSearchWidget.Callback
                public final void onClick(int i, int i2, NaviPoi naviPoi) {
                    try {
                        Bundle bundle = new Bundle();
                        bundle.putString("content", fg.this.b(i, i2));
                        bundle.putInt("input_type", i);
                        bundle.putInt("input_type_mid", i2);
                        if (i == 2) {
                            bundle.putString("hint", "请输入途经点");
                        }
                        fg.this.f2585a.newScr(new fa(3, bundle));
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }

                @Override // com.amap.api.navi.view.PoiInputSearchWidget.Callback
                public final void onDelete(int i, NaviPoi naviPoi) {
                    if (i < 3) {
                        if (i == 0) {
                            fg.this.f2585a.getSearchResult().c(fg.this.f2585a.getSearchResult().d());
                            fg.this.f2585a.getSearchResult().d(fg.this.f2585a.getSearchResult().e());
                            fg.this.f2585a.getSearchResult().e(null);
                        } else if (i == 1) {
                            fg.this.f2585a.getSearchResult().d(fg.this.f2585a.getSearchResult().e());
                            fg.this.f2585a.getSearchResult().e(null);
                        } else if (i == 2) {
                            fg.this.f2585a.getSearchResult().e(null);
                        }
                    }
                }

                @Override // com.amap.api.navi.view.PoiInputSearchWidget.Callback
                public final void onFinishChooseMid() {
                    if (fg.this.j()) {
                        if (fg.this.o.getVisibility() == 8) {
                            fg.this.o.setVisibility(0);
                            fg.this.o.setPanelState(SlidingUpPanelLayout.PanelState.NAVI_SDK_COLLAPSED);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fg.this.i.getLayoutParams();
                            layoutParams.bottomMargin = hx.a(fg.this.f2585a, 150);
                            fg.this.i.setLayoutParams(layoutParams);
                        }
                        fg fgVar = fg.this;
                        fgVar.a(fgVar.r);
                    }
                }

                @Override // com.amap.api.navi.view.PoiInputSearchWidget.Callback
                public final void onStartChooseMid() {
                }

                @Override // com.amap.api.navi.view.PoiInputSearchWidget.Callback
                public final boolean onSwitch() {
                    NaviPoi b2 = fg.this.f2585a.getSearchResult().b();
                    NaviPoi f = fg.this.f2585a.getSearchResult().f();
                    NaviPoi c = fg.this.f2585a.getSearchResult().c();
                    NaviPoi d = fg.this.f2585a.getSearchResult().d();
                    NaviPoi e = fg.this.f2585a.getSearchResult().e();
                    if (c != null && d != null && e != null) {
                        fg.this.f2585a.getSearchResult().c(e);
                        fg.this.f2585a.getSearchResult().e(c);
                    } else if (c != null && d != null) {
                        fg.this.f2585a.getSearchResult().c(d);
                        fg.this.f2585a.getSearchResult().d(c);
                    }
                    fg.this.f2585a.getSearchResult().b(f);
                    fg.this.f2585a.getSearchResult().f(b2);
                    if (!fg.this.H.isFinishBtnVisible() && b2 != null && f != null) {
                        fg fgVar = fg.this;
                        fgVar.a(fgVar.r);
                    }
                    return true;
                }

                @Override // com.amap.api.navi.view.PoiInputSearchWidget.Callback
                public final void onSwitchFail() {
                }
            });
            int i = this.x;
            if (i == 4) {
                h();
                return;
            }
            if (i != 2) {
                if (i == 3) {
                    NaviPoi a2 = this.f2585a.getSearchResult().a();
                    if (a2 != null && a2.getCoordinate() != null) {
                        this.g.moveCamera(CameraUpdateFactory.newLatLngZoom(a2.getCoordinate(), 15.0f));
                    }
                    boolean z = this.z.getBoolean("needRecalculate");
                    a(this.z.getInt("input_type"), this.z.getInt("input_type_mid"));
                    if (z && (poiInputSearchWidget = this.H) != null && poiInputSearchWidget.isAllInputItemsFilled()) {
                        if (this.o.getVisibility() == 8) {
                            this.o.setVisibility(0);
                            this.o.setPanelState(SlidingUpPanelLayout.PanelState.NAVI_SDK_COLLAPSED);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.i.getLayoutParams();
                            layoutParams.bottomMargin = hx.a(this.f2585a, 150);
                            this.i.setLayoutParams(layoutParams);
                        }
                        this.H.setShowChooseRes();
                        a(this.r);
                    } else {
                        a(this.u);
                    }
                    a(false);
                    return;
                }
                return;
            }
            int i2 = this.z.getInt("route_id", 12);
            HashMap<Integer, AMapNaviPath> naviPaths = this.b.getNaviPaths();
            if (naviPaths != null && !naviPaths.isEmpty()) {
                int[] iArr = new int[naviPaths.size()];
                long j = 0;
                int i3 = 0;
                for (Integer num : naviPaths.keySet()) {
                    iArr[i3] = num.intValue();
                    j += naviPaths.get(num).getPathid();
                    i3++;
                }
                if (this.v != j) {
                    this.t = R.id.navi_sdk_route_select_tab1;
                    a(this.r);
                } else {
                    if (i2 == 12) {
                        this.t = R.id.navi_sdk_route_select_tab1;
                    } else if (i2 == 13) {
                        this.t = R.id.navi_sdk_route_select_tab2;
                    } else if (i2 == 14) {
                        this.t = R.id.navi_sdk_route_select_tab3;
                    }
                    a(iArr);
                }
                a(false);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void h() {
        try {
            NaviPoi b2 = this.f2585a.getSearchResult().b();
            NaviPoi f = this.f2585a.getSearchResult().f();
            if (b2 != null && f != null && i()) {
                this.f2585a.getSearchResult().f(null);
                gb.a(this.f2585a, "起点与终点不能相同");
                f = null;
            }
            if (f == null) {
                this.o.setVisibility(8);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.i.getLayoutParams();
                layoutParams.bottomMargin = 0;
                this.i.setLayoutParams(layoutParams);
                this.k.setVisibility(8);
                this.l.setVisibility(8);
            }
            ArrayList arrayList = new ArrayList();
            if (this.f2585a.getSearchResult().c() != null) {
                arrayList.add(this.f2585a.getSearchResult().c());
            }
            if (this.f2585a.getSearchResult().d() != null) {
                arrayList.add(this.f2585a.getSearchResult().d());
            }
            if (this.f2585a.getSearchResult().e() != null) {
                arrayList.add(this.f2585a.getSearchResult().e());
            }
            this.H.initUI(b2, f, arrayList, 3);
            a((List<NaviPoi>) arrayList);
            if (b2 != null && f != null) {
                a(this.r);
            }
            a(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean i() {
        NaviPoi b2 = this.f2585a.getSearchResult().b();
        NaviPoi f = this.f2585a.getSearchResult().f();
        NaviPoi c = this.f2585a.getSearchResult().c();
        NaviPoi d = this.f2585a.getSearchResult().d();
        NaviPoi e = this.f2585a.getSearchResult().e();
        if (c != null || d != null || e != null) {
            return false;
        }
        if (TextUtils.isEmpty(b2.getPoiId()) || TextUtils.isEmpty(f.getPoiId()) || !b2.getPoiId().equals(f.getPoiId())) {
            return b2.getCoordinate() != null && f.getCoordinate() != null && b2.getCoordinate().longitude == f.getCoordinate().longitude && b2.getCoordinate().latitude == f.getCoordinate().latitude;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j() {
        try {
            NaviPoi b2 = this.f2585a.getSearchResult().b();
            NaviPoi f = this.f2585a.getSearchResult().f();
            NaviPoi c = this.f2585a.getSearchResult().c();
            NaviPoi d = this.f2585a.getSearchResult().d();
            NaviPoi e = this.f2585a.getSearchResult().e();
            if (b2 == this.O && this.S == e && this.Q == c && this.R == d && this.P == f) {
                return false;
            }
            if (b2 != null && f != null) {
                ArrayList arrayList = new ArrayList();
                if (c != null) {
                    arrayList.add(c);
                }
                if (d != null) {
                    arrayList.add(d);
                }
                if (e != null) {
                    arrayList.add(e);
                }
                a((List<NaviPoi>) arrayList);
                if (c != null || d != null || e != null || b2.getCoordinate().longitude != f.getCoordinate().longitude || b2.getCoordinate().latitude != f.getCoordinate().latitude) {
                    return true;
                }
                this.p.showFailedLoading("起点与终点不能相同");
                return false;
            }
            this.p.showFailedLoading("起点或终点坐标不能为空");
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return true;
        }
    }

    private void k() {
        this.G.setHeight(hx.a(this.f2585a, 220));
        this.G.a(this.f2585a);
        this.G.showAtLocation(this.c, 80, 0, 0);
        this.G.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.amap.api.col.3nsl.fg.3
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                try {
                    fg.this.N.sendEmptyMessage(2);
                    int a2 = id.a(fg.this.f2585a);
                    if (a2 == fg.this.r) {
                        return;
                    }
                    gn.a("composite", "strategy:".concat(String.valueOf(a2)));
                    fg.this.r = a2;
                    fg fgVar = fg.this;
                    fgVar.a(fgVar.r);
                    INaviInfoCallback callback = AmapNaviPage.getInstance().getCallback();
                    if (callback != null) {
                        callback.onStrategyChanged(a2);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
        this.E = false;
        this.N.sendEmptyMessage(1);
    }

    private void l() {
        if (this.J != null) {
            WindowManager.LayoutParams attributes = this.f2585a.getWindow().getAttributes();
            attributes.alpha = 0.7f;
            this.f2585a.getWindow().setAttributes(attributes);
            int[] iArr = new int[2];
            this.L.getLocationInWindow(iArr);
            if (this.J.isShowing()) {
                this.J.update(iArr[0], iArr[1], -1, -1);
            } else {
                this.J.showAtLocation(this.L, 0, iArr[0], iArr[1]);
            }
        }
    }

    private void m() {
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) this.c.findViewById(R.id.navi_sdk_route_sliding_info);
        this.p = slidingTabLayout;
        slidingTabLayout.setSlidingClickCallback(this);
        this.p.setSlidingCallback(new SlidingTabLayout.ISlidingCallback() { // from class: com.amap.api.col.3nsl.fg.5
            @Override // com.amap.api.navi.view.SlidingTabLayout.ISlidingCallback
            public final void drawRoutes(int i, AMapNaviPath aMapNaviPath) {
                fg.this.a(i, aMapNaviPath);
            }

            @Override // com.amap.api.navi.view.SlidingTabLayout.ISlidingCallback
            public final boolean selectRoute(int i) {
                return fg.this.d(i);
            }
        });
        this.i = (RelativeLayout) this.c.findViewById(R.id.navi_sdk_route_select_top);
        this.H = (PoiInputSearchWidget) this.c.findViewById(R.id.navi_sdk_lbs_route_header);
        SlidingUpPanelLayout slidingUpPanelLayout = (SlidingUpPanelLayout) this.c.findViewById(R.id.navi_sdk_sliding_layout);
        this.o = slidingUpPanelLayout;
        slidingUpPanelLayout.setPanelHeight(hx.a(this.f2585a, 150));
        this.o.setTopView(this.H);
        this.o.addPanelSlideListener(new SlidingUpPanelLayout.PanelSlideListener() { // from class: com.amap.api.col.3nsl.fg.6
            @Override // com.amap.api.navi.view.SlidingUpPanelLayout.PanelSlideListener
            public final void onPanelSlide(View view, float f) {
                try {
                    if (fg.this.K != null && fg.this.K.isShown()) {
                        fg.this.K.setAlpha(1.0f - (4.8f * f));
                    }
                    Button topNaviButton = fg.this.p.getTopNaviButton();
                    if (topNaviButton != null) {
                        topNaviButton.setAlpha(1.0f - f);
                        if (f == 1.0f) {
                            topNaviButton.setVisibility(4);
                            return;
                        }
                        if (f > 0.0f && !fg.this.F) {
                            NaviPoi b2 = fg.this.f2585a.getSearchResult().b();
                            if (b2 == null) {
                                b2 = new NaviPoi("当前位置", null, null);
                            }
                            NaviPoi f2 = fg.this.f2585a.getSearchResult().f();
                            if (f2 != null) {
                                fg.this.p.setGuideData(b2.getName(), f2.getName(), fg.this.s);
                            }
                            fg.this.F = true;
                        } else if (f == 0.0f) {
                            fg.this.F = false;
                        }
                        topNaviButton.setVisibility(0);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            @Override // com.amap.api.navi.view.SlidingUpPanelLayout.PanelSlideListener
            public final void onPanelStateChanged(View view, SlidingUpPanelLayout.PanelState panelState, SlidingUpPanelLayout.PanelState panelState2) {
            }
        });
        ImageButton imageButton = (ImageButton) this.c.findViewById(R.id.navi_sdk_lbs_route_lbs_btn);
        this.m = imageButton;
        imageButton.setOnClickListener(this);
        ImageButton imageButton2 = (ImageButton) this.c.findViewById(R.id.navi_sdk_lbs_route_strategy_btn);
        this.l = imageButton2;
        imageButton2.setOnClickListener(this);
        ImageButton imageButton3 = (ImageButton) this.c.findViewById(R.id.navi_sdk_lbs_route__recalculate);
        this.k = imageButton3;
        imageButton3.setOnClickListener(this);
        ImageButton imageButton4 = (ImageButton) this.c.findViewById(R.id.navi_sdk_lbs_navi_zoomout);
        this.A = imageButton4;
        imageButton4.setOnClickListener(this);
        ImageButton imageButton5 = (ImageButton) this.c.findViewById(R.id.navi_sdk_lbs_navi_zoomin);
        this.B = imageButton5;
        imageButton5.setOnClickListener(this);
        ImageButton imageButton6 = (ImageButton) this.c.findViewById(R.id.navi_sdk_lbs_route_traffic_btn);
        this.n = imageButton6;
        imageButton6.setOnClickListener(this);
        ImageView imageView = (ImageView) this.c.findViewById(R.id.navi_sdk_lbs_route_iv_forbidden_pop);
        this.L = imageView;
        imageView.setOnClickListener(this);
        ForbiddenTipView forbiddenTipView = (ForbiddenTipView) this.c.findViewById(R.id.navi_sdk_forbidden_head);
        this.K = forbiddenTipView;
        forbiddenTipView.setForbiddenTipListener(this.af);
        if (this.J == null) {
            gd gdVar = new gd(this.f2585a);
            this.J = gdVar;
            gdVar.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.amap.api.col.3nsl.fg.7
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    try {
                        WindowManager.LayoutParams attributes = fg.this.f2585a.getWindow().getAttributes();
                        attributes.alpha = 1.0f;
                        fg.this.f2585a.getWindow().setAttributes(attributes);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        }
    }

    @Override // com.amap.api.col.p0003nsl.et
    public final void e() {
        this.N.sendEmptyMessageDelayed(5, 100L);
    }

    @Override // com.amap.api.col.p0003nsl.et
    public final View f() {
        if (this.c == null) {
            this.c = ib.a(this.f2585a, R.layout.amap_navi_lbs_activity_route, null);
        }
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0073 A[Catch: Exception -> 0x0057, TRY_LEAVE, TryCatch #1 {Exception -> 0x0057, blocks: (B:11:0x006d, B:13:0x0073, B:36:0x0048, B:38:0x004e, B:32:0x005d, B:34:0x0063), top: B:35:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String b(int r5, int r6) {
        /*
            r4 = this;
            com.amap.api.navi.AmapRouteActivity r0 = r4.f2585a
            com.amap.api.col.3nsl.fb r0 = r0.getSearchResult()
            java.lang.String r1 = ""
            if (r0 != 0) goto Lb
            return r1
        Lb:
            if (r5 != 0) goto L1f
            com.amap.api.navi.model.NaviPoi r2 = r0.b()     // Catch: java.lang.Exception -> L1c
            if (r2 == 0) goto L1f
            com.amap.api.navi.model.NaviPoi r5 = r0.b()     // Catch: java.lang.Exception -> L1c
            java.lang.String r5 = r5.getName()     // Catch: java.lang.Exception -> L1c
            goto L6d
        L1c:
            r5 = move-exception
            goto L7e
        L1f:
            r2 = 1
            if (r5 != r2) goto L31
            com.amap.api.navi.model.NaviPoi r3 = r0.f()     // Catch: java.lang.Exception -> L1c
            if (r3 == 0) goto L31
            com.amap.api.navi.model.NaviPoi r5 = r0.f()     // Catch: java.lang.Exception -> L1c
            java.lang.String r5 = r5.getName()     // Catch: java.lang.Exception -> L1c
            goto L6d
        L31:
            r3 = 2
            if (r5 != r3) goto L6c
            if (r6 != 0) goto L45
            com.amap.api.navi.model.NaviPoi r5 = r0.c()     // Catch: java.lang.Exception -> L1c
            if (r5 == 0) goto L45
            com.amap.api.navi.model.NaviPoi r5 = r0.c()     // Catch: java.lang.Exception -> L1c
            java.lang.String r5 = r5.getName()     // Catch: java.lang.Exception -> L1c
            goto L46
        L45:
            r5 = r1
        L46:
            if (r6 != r2) goto L5b
            com.amap.api.navi.model.NaviPoi r2 = r0.d()     // Catch: java.lang.Exception -> L57
            if (r2 == 0) goto L5b
            com.amap.api.navi.model.NaviPoi r2 = r0.d()     // Catch: java.lang.Exception -> L57
            java.lang.String r5 = r2.getName()     // Catch: java.lang.Exception -> L57
            goto L5b
        L57:
            r6 = move-exception
            r1 = r5
            r5 = r6
            goto L7e
        L5b:
            if (r6 != r3) goto L6d
            com.amap.api.navi.model.NaviPoi r6 = r0.e()     // Catch: java.lang.Exception -> L57
            if (r6 == 0) goto L6d
            com.amap.api.navi.model.NaviPoi r6 = r0.e()     // Catch: java.lang.Exception -> L57
            java.lang.String r5 = r6.getName()     // Catch: java.lang.Exception -> L57
            goto L6d
        L6c:
            r5 = r1
        L6d:
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L57
            if (r6 != 0) goto L81
            java.lang.String r6 = "我的位置"
            boolean r6 = r6.equals(r5)     // Catch: java.lang.Exception -> L57
            if (r6 == 0) goto L7c
            goto L81
        L7c:
            r1 = r5
            goto L81
        L7e:
            r5.printStackTrace()
        L81:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.fg.b(int, int):java.lang.String");
    }

    private static String e(int i) {
        if (i < 0) {
            return null;
        }
        if (i >= 1000) {
            return String.format("%.1f公里", Float.valueOf((float) (i / 1000.0d)));
        }
        return i + "米";
    }

    @Override // com.amap.api.col.p0003nsl.et
    public final void c() {
        super.c();
        TextureMapView textureMapView = this.f;
        if (textureMapView != null) {
            textureMapView.onPause();
        }
    }

    @Override // com.amap.api.col.p0003nsl.et
    public final boolean d() {
        SlidingUpPanelLayout slidingUpPanelLayout = this.o;
        if (slidingUpPanelLayout == null || slidingUpPanelLayout.getPanelState() != SlidingUpPanelLayout.PanelState.NAVI_SDK_EXPANDED) {
            return true;
        }
        this.o.setPanelState(SlidingUpPanelLayout.PanelState.NAVI_SDK_COLLAPSED);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(int i) {
        AMapNaviPath aMapNaviPath;
        try {
            HashMap<Integer, AMapNaviPath> naviPaths = this.b.getNaviPaths();
            if (naviPaths == null || naviPaths.isEmpty() || (aMapNaviPath = naviPaths.get(Integer.valueOf(i))) == null) {
                return false;
            }
            if (!(this.b.getNaviType() == -1 ? this.b.selectRouteId(i) : true)) {
                return false;
            }
            this.s = i;
            a(aMapNaviPath, 0);
            for (int i2 = 0; i2 < this.q.size(); i2++) {
                int keyAt = this.q.keyAt(i2);
                BaseRouteOverLay baseRouteOverLay = this.q.get(keyAt);
                if (keyAt != i) {
                    b(baseRouteOverLay);
                } else {
                    a(baseRouteOverLay);
                }
            }
            List<AMapNaviStep> steps = aMapNaviPath.getSteps();
            int tollCost = aMapNaviPath.getTollCost();
            Iterator<AMapNaviStep> it = steps.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                i3 += it.next().getTrafficLightNumber();
            }
            StringBuilder sb = new StringBuilder();
            sb.append("红绿灯");
            sb.append(i3);
            sb.append("个 ");
            if (tollCost > 0) {
                sb.append("过路费");
                sb.append(tollCost);
                sb.append("元");
            }
            this.p.updateRouteInfo(sb.toString());
            b(aMapNaviPath);
            if (AmapNaviPage.getInstance().isDrawRestrictArea() && hs.a()) {
                a(aMapNaviPath);
            }
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i) {
        try {
            AMapNaviPath naviPath = this.b.getNaviPath();
            if (naviPath != null) {
                a(naviPath, i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0003nsl.et
    public final void a(Bundle bundle) {
        super.a(bundle);
        if (bundle == null) {
            bundle = new Bundle();
        }
        this.z = bundle;
        this.f2585a.setRequestedOrientation(1);
        this.M = ib.b(this.f2585a);
        this.N = new b(this);
        this.V = BitmapFactory.decodeResource(this.M, R.drawable.amap_navi_lbs_custtexture);
        this.T = BitmapFactory.decodeResource(this.M, R.drawable.amap_navi_lbs_custtexture_green);
        this.X = BitmapFactory.decodeResource(this.M, R.drawable.amap_navi_lbs_custtexture_slow);
        this.Z = BitmapFactory.decodeResource(this.M, R.drawable.amap_navi_lbs_custtexture_bad);
        this.ab = BitmapFactory.decodeResource(this.M, R.drawable.amap_navi_lbs_custtexture_grayred);
        this.ad = BitmapFactory.decodeResource(this.M, R.drawable.amap_navi_lbs_custtexture_dott_gray);
        this.W = BitmapFactory.decodeResource(this.M, R.drawable.amap_navi_lbs_custtexture_no_unselected);
        this.U = BitmapFactory.decodeResource(this.M, R.drawable.amap_navi_lbs_custtexture_green_unselected);
        this.Y = BitmapFactory.decodeResource(this.M, R.drawable.amap_navi_lbs_custtexture_slow_unselected);
        this.aa = BitmapFactory.decodeResource(this.M, R.drawable.amap_navi_lbs_custtexture_bad_unselected);
        this.ac = BitmapFactory.decodeResource(this.M, R.drawable.amap_navi_lbs_custtexture_serious_unselected);
        this.ae = BitmapFactory.decodeResource(this.M, R.drawable.amap_navi_lbs_custtexture_dott_gray_unselected);
        this.f = new TextureMapView(this.f2585a);
        RelativeLayout relativeLayout = (RelativeLayout) this.c.findViewById(R.id.navi_sdk_mapContainer);
        this.h = relativeLayout;
        relativeLayout.addView(this.f);
        this.f.setBackgroundColor(-1);
        this.f.onCreate(this.z);
        AMap map = this.f.getMap();
        this.g = map;
        map.setOnCameraChangeListener(this);
        this.g.setOnMapTouchListener(this);
        this.g.setOnMarkerClickListener(this);
        this.g.setOnPolylineClickListener(this);
        this.g.getUiSettings().setZoomControlsEnabled(false);
        this.g.getUiSettings().setLogoLeftMargin(hx.a(this.f2585a, 45));
        this.g.getUiSettings().setLogoBottomMargin(hx.a(this.f2585a, 7));
        this.g.setMapType(4);
        ew ewVar = new ew(this.f2585a, this.g);
        this.j = ewVar;
        ewVar.a(this);
        m();
        g();
        this.G = new gh(this.f2585a, false);
        try {
            Context applicationContext = this.f2585a.getApplicationContext();
            pj pjVar = new pj(applicationContext, "navi", "10.0.700", "O008");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("amap_navi_component", "2");
            jSONObject.put("amap_navi_type", String.valueOf(this.y));
            pjVar.a(jSONObject.toString());
            pk.a(pjVar, applicationContext);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0003nsl.et
    public final void b() {
        super.b();
        TextureMapView textureMapView = this.f;
        if (textureMapView != null) {
            textureMapView.onResume();
        }
        this.N.sendEmptyMessage(5);
    }

    private void b(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("navi_mode", i);
        this.f2585a.newScr(new fa(2, bundle));
        this.v = 0L;
        Iterator<AMapNaviPath> it = this.b.getNaviPaths().values().iterator();
        while (it.hasNext()) {
            this.v += it.next().getPathid();
        }
    }

    private void b(BaseRouteOverLay baseRouteOverLay) {
        RouteOverlayOptions routeOverlayOptions = new RouteOverlayOptions();
        routeOverlayOptions.setLineWidth(hx.a(this.f2585a.getApplicationContext(), 24));
        routeOverlayOptions.setSmoothTraffic(this.U);
        routeOverlayOptions.setUnknownTraffic(this.W);
        routeOverlayOptions.setSlowTraffic(this.Y);
        routeOverlayOptions.setJamTraffic(this.aa);
        routeOverlayOptions.setVeryJamTraffic(this.ac);
        routeOverlayOptions.setFairWayRes(this.ae);
        baseRouteOverLay.setRouteOverlayOptions(routeOverlayOptions);
        baseRouteOverLay.showRouteStart(false);
        baseRouteOverLay.showRouteEnd(false);
        baseRouteOverLay.showStartMarker(false);
        baseRouteOverLay.showViaMarker(false);
        baseRouteOverLay.showEndMarker(false);
        baseRouteOverLay.setZindex(-1);
    }

    private void b(AMapNaviPath aMapNaviPath) {
        int i;
        int i2;
        String str;
        if (this.J != null) {
            List<AMapNaviLimitInfo> limitInfos = aMapNaviPath.getLimitInfos();
            List<AMapNaviForbiddenInfo> forbiddenInfos = aMapNaviPath.getForbiddenInfos();
            if (limitInfos != null) {
                Iterator<AMapNaviLimitInfo> it = limitInfos.iterator();
                i = 0;
                i2 = 0;
                while (it.hasNext()) {
                    byte b2 = it.next().type;
                    if (b2 == 82) {
                        i2++;
                    } else if (b2 == 81) {
                        i++;
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            int size = forbiddenInfos != null ? forbiddenInfos.size() : 0;
            String str2 = "";
            if (size > 0) {
                str2 = "" + size + "处禁行，";
            }
            if (i > 0) {
                str2 = str2 + i + "处限高，";
            }
            if (i2 > 0) {
                str2 = str2 + i + "处限宽，";
            }
            if (str2.length() > 2) {
                str = str2.substring(0, str2.length() - 1) + "无法避开";
            } else {
                str = null;
            }
            this.p.updateLimitForbiddenInfo(str);
            AMapRestrictionInfo restrictionInfo = aMapNaviPath.getRestrictionInfo();
            if (restrictionInfo != null) {
                this.J.a(restrictionInfo);
            }
            List<AMapTrafficIncidentInfo> trafficIncidentInfo = aMapNaviPath.getTrafficIncidentInfo();
            if (trafficIncidentInfo != null) {
                this.J.a(trafficIncidentInfo);
            }
        }
    }

    private void a(List<NaviPoi> list) {
        try {
            if (list.size() > 0) {
                int size = list.size();
                if (size == 1) {
                    this.f2585a.getSearchResult().c(list.get(0));
                    this.f2585a.getSearchResult().d(null);
                    this.f2585a.getSearchResult().e(null);
                    this.H.setPoi(2, 0, list.get(0));
                    return;
                }
                if (size == 2) {
                    this.f2585a.getSearchResult().c(list.get(0));
                    this.f2585a.getSearchResult().d(list.get(1));
                    this.f2585a.getSearchResult().e(null);
                    this.H.setPoi(2, 0, list.get(0));
                    this.H.setPoi(2, 1, list.get(1));
                    return;
                }
                if (size != 3) {
                    return;
                }
                this.f2585a.getSearchResult().c(list.get(0));
                this.f2585a.getSearchResult().d(list.get(1));
                this.f2585a.getSearchResult().e(list.get(2));
                this.H.setPoi(2, 0, list.get(0));
                this.H.setPoi(2, 1, list.get(1));
                this.H.setPoi(2, 2, list.get(2));
                return;
            }
            this.f2585a.getSearchResult().c(null);
            this.f2585a.getSearchResult().d(null);
            this.f2585a.getSearchResult().e(null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void a(int i, int i2) {
        if (i == 0) {
            this.H.setPoi(0, -1, this.f2585a.getSearchResult().b());
            return;
        }
        if (i == 1) {
            this.H.setPoi(1, -1, this.f2585a.getSearchResult().f());
            return;
        }
        if (i == 2) {
            NaviPoi c = this.f2585a.getSearchResult().c();
            NaviPoi d = this.f2585a.getSearchResult().d();
            NaviPoi e = this.f2585a.getSearchResult().e();
            if (i2 == 0) {
                this.H.setPoi(2, 0, c);
            } else if (i2 == 1) {
                this.H.setPoi(2, 1, d);
            } else if (i2 == 2) {
                this.H.setPoi(2, 2, e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        try {
            NaviPoi b2 = this.f2585a.getSearchResult().b();
            NaviPoi f = this.f2585a.getSearchResult().f();
            NaviPoi c = this.f2585a.getSearchResult().c();
            NaviPoi d = this.f2585a.getSearchResult().d();
            NaviPoi e = this.f2585a.getSearchResult().e();
            if (b2 != null && f != null) {
                if (i()) {
                    gb.a(this.f2585a, "起点与终点不能相同");
                    return;
                }
                this.t = R.id.navi_sdk_route_select_tab1;
                this.o.setPanelState(SlidingUpPanelLayout.PanelState.NAVI_SDK_COLLAPSED);
                this.p.showLoading();
                this.O = b2;
                this.P = f;
                this.Q = c;
                this.R = d;
                this.S = e;
                AMapCarInfo g = this.f2585a.getSearchResult().g();
                if (g != null) {
                    this.b.setCarInfo(g);
                }
                ArrayList arrayList = new ArrayList();
                if (c != null) {
                    arrayList.add(c);
                }
                if (d != null) {
                    arrayList.add(d);
                }
                if (e != null) {
                    arrayList.add(e);
                }
                gn.a("composite", "action:calculate");
                if (this.y == 0) {
                    AMapNavi aMapNavi = this.b;
                    if ("我的位置".equals(b2.getName())) {
                        b2 = null;
                    }
                    aMapNavi.calculateDriveRoute(b2, f, arrayList, i);
                } else {
                    NaviLatLng naviLatLng = b2.getCoordinate() != null ? new NaviLatLng(b2.getCoordinate().latitude, b2.getCoordinate().longitude) : null;
                    NaviLatLng naviLatLng2 = f.getCoordinate() != null ? new NaviLatLng(f.getCoordinate().latitude, f.getCoordinate().longitude) : null;
                    int i2 = this.y;
                    if (i2 == 2) {
                        this.b.calculateRideRoute(naviLatLng, naviLatLng2);
                    } else if (i2 == 1) {
                        this.b.calculateWalkRoute(naviLatLng, naviLatLng2);
                    }
                }
                PoiInputSearchWidget poiInputSearchWidget = this.H;
                if (poiInputSearchWidget != null) {
                    poiInputSearchWidget.isInRouteCal(true);
                }
                this.C = System.currentTimeMillis();
                return;
            }
            gb.a(this.f2585a, "起点或终点坐标不能为空");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0003nsl.et
    public final void a() {
        try {
            super.a();
            TextureMapView textureMapView = this.f;
            if (textureMapView != null) {
                textureMapView.onDestroy();
                RelativeLayout relativeLayout = this.h;
                if (relativeLayout != null) {
                    relativeLayout.removeView(this.f);
                }
            }
            fe feVar = this.j;
            if (feVar != null) {
                feVar.b();
            }
            Polygon polygon = this.D;
            if (polygon != null) {
                polygon.remove();
            }
            gd gdVar = this.J;
            if (gdVar != null) {
                gdVar.a();
                this.J = null;
            }
            ForbiddenTipView forbiddenTipView = this.K;
            if (forbiddenTipView != null) {
                forbiddenTipView.destroy();
            }
            this.N.removeCallbacksAndMessages(null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, AMapNaviPath aMapNaviPath) {
        this.g.moveCamera(CameraUpdateFactory.changeTilt(0.0f));
        RouteOverLay routeOverLay = new RouteOverLay(this.g, aMapNaviPath, this.f2585a);
        routeOverLay.setLightsVisible(false);
        routeOverLay.addToMap();
        this.q.put(i, routeOverLay);
    }

    private void a(AMapNaviPath aMapNaviPath) {
        if (this.d == null) {
            this.d = new ArrayList();
        }
        List<Polygon> list = this.d;
        if (list != null && list.size() > 0) {
            for (Polygon polygon : this.d) {
                if (polygon != null) {
                    polygon.remove();
                }
            }
            this.d.clear();
        }
        if (ia.f2749a) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("DRAO", "DW");
                ia.a(this.f2585a.getApplicationContext(), "O012", jSONObject);
                ia.f2749a = false;
            } catch (Throwable unused) {
            }
        }
        this.b.getRestrictareaInfo(aMapNaviPath, new AMapNaviRestrictAreaInfoListener() { // from class: com.amap.api.col.3nsl.fg.2
            @Override // com.amap.api.navi.AMapNaviRestrictAreaInfoListener
            public final void onRestrictAreaInfoResult(boolean z, String str, String str2) {
                String[] strArr;
                int i;
                if (!z || str == null) {
                    return;
                }
                try {
                    JSONArray jSONArray = new JSONObject(str).getJSONArray("citys");
                    if (jSONArray == null || jSONArray.length() <= 0) {
                        return;
                    }
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        JSONArray jSONArray2 = jSONArray.getJSONObject(i2).getJSONArray("rules");
                        if (jSONArray2 != null && jSONArray2.length() > 0) {
                            for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                                String[] split = jSONArray2.getJSONObject(i3).getString("areapoints").split("\\|");
                                if (split != null && split.length > 0) {
                                    int length = split.length;
                                    int i4 = 0;
                                    while (i4 < length) {
                                        String str3 = split[i4];
                                        ArrayList arrayList = new ArrayList();
                                        PolygonOptions polygonOptions = new PolygonOptions();
                                        String[] split2 = str3.split(";");
                                        int length2 = split2.length;
                                        int i5 = 0;
                                        while (i5 < length2) {
                                            String[] split3 = split2[i5].split(",");
                                            if (split3 == null || split3.length < 2) {
                                                strArr = split;
                                                i = length;
                                            } else {
                                                strArr = split;
                                                i = length;
                                                arrayList.add(new LatLng(Double.valueOf(split3[1]).doubleValue(), Double.valueOf(split3[0]).doubleValue()));
                                            }
                                            i5++;
                                            split = strArr;
                                            length = i;
                                        }
                                        String[] strArr2 = split;
                                        int i6 = length;
                                        if (fg.this.g != null && arrayList.size() > 0) {
                                            polygonOptions.addAll(arrayList).fillColor(Color.argb(26, 255, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH, 134)).strokeColor(Color.argb(255, 255, 171, 171)).strokeWidth(5.0f);
                                            fg.this.d.add(fg.this.g.addPolygon(polygonOptions));
                                        }
                                        i4++;
                                        split = strArr2;
                                        length = i6;
                                    }
                                }
                            }
                        }
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private void a(BaseRouteOverLay baseRouteOverLay) {
        RouteOverlayOptions routeOverlayOptions = new RouteOverlayOptions();
        routeOverlayOptions.setLineWidth(hx.a(this.f2585a.getApplicationContext(), 28));
        routeOverlayOptions.setUnknownTraffic(this.V);
        routeOverlayOptions.setSmoothTraffic(this.T);
        routeOverlayOptions.setSlowTraffic(this.X);
        routeOverlayOptions.setJamTraffic(this.Z);
        routeOverlayOptions.setVeryJamTraffic(this.ab);
        routeOverlayOptions.setFairWayRes(this.ad);
        baseRouteOverLay.setRouteOverlayOptions(routeOverlayOptions);
        baseRouteOverLay.showRouteStart(true);
        baseRouteOverLay.showRouteEnd(true);
        baseRouteOverLay.showStartMarker(true);
        baseRouteOverLay.showViaMarker(true);
        baseRouteOverLay.showEndMarker(true);
        baseRouteOverLay.setZindex(0);
    }

    private void a(Object obj) {
        final WindowManager.LayoutParams attributes = this.f2585a.getWindow().getAttributes();
        attributes.alpha = 0.7f;
        this.f2585a.getWindow().setAttributes(attributes);
        if (this.I == null) {
            ge geVar = new ge(this.f2585a);
            this.I = geVar;
            geVar.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.amap.api.col.3nsl.fg.4
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    try {
                        attributes.alpha = 1.0f;
                        fg.this.f2585a.getWindow().setAttributes(attributes);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        }
        if (obj instanceof AMapNaviForbiddenInfo) {
            this.I.a((AMapNaviForbiddenInfo) obj);
        } else {
            this.I.a((AMapNaviLimitInfo) obj);
        }
        this.I.showAtLocation(this.c, 81, 0, 0);
    }

    private void a(AMapNaviPath aMapNaviPath, int i) {
        if (aMapNaviPath == null) {
            return;
        }
        int i2 = i + 65;
        int i3 = i + 80;
        this.g.animateCamera(CameraUpdateFactory.newLatLngBoundsRect(aMapNaviPath.getBoundsForPath(), hx.a(this.f2585a, i2), hx.a(this.f2585a, i2), this.H.getHeight() + hx.a(this.f2585a, i3), hx.a(this.f2585a, i3)), 300L, null);
    }

    @Override // com.amap.api.col.p0003nsl.fd
    public final void a(int i, LatLng latLng) {
        NaviPoi b2 = this.f2585a.getSearchResult().b();
        NaviPoi f = this.f2585a.getSearchResult().f();
        if (i != 0 && (b2 == null || f == null)) {
            this.w = a.b;
            this.H.setPoi(0, -1, new NaviPoi("", new LatLng(0.0d, 0.0d), null));
            this.o.setPanelState(SlidingUpPanelLayout.PanelState.NAVI_SDK_COLLAPSED);
            this.p.showFailedLoading(ga.b(i));
            return;
        }
        if (latLng != null && b2 == null) {
            NaviPoi naviPoi = new NaviPoi("我的位置", new LatLng(latLng.latitude, latLng.longitude), null);
            this.f2585a.getSearchResult().b(naviPoi);
            this.H.setPoi(0, -1, naviPoi);
            this.H.setShowChooseRes();
            if (this.x == 4) {
                if (f != null && (f.getCoordinate() != null || !TextUtils.isEmpty(f.getPoiId()))) {
                    this.H.setPoi(1, -1, f);
                    this.H.setShowChooseRes();
                    a(this.r);
                    return;
                }
                this.m.performClick();
            }
        }
    }

    private void a(boolean z) {
        this.j.a(z);
        this.j.a();
    }

    private void a(int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        this.u = iArr;
        PoiInputSearchWidget poiInputSearchWidget = this.H;
        if (poiInputSearchWidget != null) {
            poiInputSearchWidget.isInRouteCal(false);
        }
        if (this.D != null) {
            this.D = this.g.addPolygon(new PolygonOptions().zIndex(-1.0f).add(new LatLng(85.0d, -180.0d), new LatLng(85.0d, 179.99999d), new LatLng(-85.0d, 179.9999d), new LatLng(-85.0d, -180.0d)).fillColor(-1996488705));
        }
        this.k.setVisibility(0);
        for (int i = 0; i < this.q.size(); i++) {
            this.q.valueAt(i).destroy();
        }
        this.q.clear();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.i.getLayoutParams();
        AMapNaviPath naviPath = this.b.getNaviPath();
        if (iArr.length == 1) {
            this.o.setPanelHeight(hx.a(this.f2585a, 132));
            this.p.setMultipleRouteLayoutVisible(false);
            this.p.setSingleRouteLayoutVisible(true);
            this.p.updateSingleRouteInfo(hx.c(naviPath.getAllTime()) + PPSLabelView.Code + e(naviPath.getAllLength()));
            a(iArr[0], naviPath);
            d(iArr[0]);
            layoutParams.bottomMargin = hx.a(this.f2585a, 130);
        } else {
            this.o.setPanelHeight(hx.a(this.f2585a, 150));
            this.p.setMultipleRouteLayoutVisible(true);
            this.p.setSingleRouteLayoutVisible(false);
            this.p.updateRouteTable(iArr);
            this.p.selectRouteTab(this.t);
            layoutParams.bottomMargin = hx.a(this.f2585a, 150);
        }
        this.i.setLayoutParams(layoutParams);
        this.p.hideLoading();
        this.w = a.f2613a;
        this.L.setVisibility(8);
        AMapRestrictionInfo restrictionInfo = naviPath.getRestrictionInfo();
        if (restrictionInfo != null) {
            this.K.setRestrictionInfo(restrictionInfo, 20, true);
        }
        List<AMapTrafficIncidentInfo> trafficIncidentInfo = naviPath.getTrafficIncidentInfo();
        if (trafficIncidentInfo != null) {
            this.K.setTrafficIncidentInfo(trafficIncidentInfo, 20, true);
        }
    }
}
