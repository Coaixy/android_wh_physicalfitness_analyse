package com.amap.api.col.p0003nsl;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.amap.api.navi.AMapNaviMarkerOptions;
import com.amap.api.navi.AmapNaviPage;
import com.amap.api.navi.AmapRouteActivity;
import com.amap.api.navi.INaviInfoCallback;
import com.amap.api.navi.R;
import com.amap.api.navi.enums.TravelStrategy;
import com.amap.api.navi.model.AMapCalcRouteResult;
import com.amap.api.navi.model.AMapCarInfo;
import com.amap.api.navi.model.AMapNaviLocation;
import com.amap.api.navi.model.NaviPoi;
import com.amap.api.navi.view.LbsNaviView;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ff extends et {
    private boolean d;
    private boolean e;
    private int f;
    private boolean g;
    private boolean h;
    private Dialog i;
    private int j;
    private long k;
    private LbsNaviView l;

    public ff(AmapRouteActivity amapRouteActivity) {
        super(amapRouteActivity);
        this.d = false;
        this.e = false;
        this.f = 0;
        this.g = false;
        this.h = true;
    }

    private void g() {
        if (!this.e) {
            gn.a("composite", "action:startNavi,type:" + (this.j - 1));
            this.b.startNavi(this.j);
            return;
        }
        if (this.h) {
            AMapCarInfo g = this.f2585a.getSearchResult().g();
            if (g != null) {
                this.b.setCarInfo(g);
            }
            h();
            this.g = true;
            return;
        }
        if (this.b.getNaviPath() != null) {
            gn.a("composite", "action:startNavi,type:" + (this.j - 1));
            this.b.startNavi(this.j);
            return;
        }
        AMapCalcRouteResult aMapCalcRouteResult = new AMapCalcRouteResult(28);
        aMapCalcRouteResult.setErrorDescription("参数错误，缺失有效的导航路径，无法开始导航");
        Dialog a2 = a(this.f2585a, aMapCalcRouteResult);
        if (a2 != null) {
            a2.show();
        }
    }

    private void h() {
        NaviPoi b = this.f2585a.getSearchResult().b();
        NaviPoi f = this.f2585a.getSearchResult().f();
        List<NaviPoi> h = this.f2585a.getSearchResult().h();
        int a2 = id.a(this.f2585a);
        gn.a("composite", "action:calculate");
        hx.a((Activity) this.f2585a);
        int i = this.f;
        if (i == 0) {
            this.b.calculateDriveRoute(b, f, h, a2);
        } else if (i == 1) {
            this.b.calculateWalkRoute(b, f, TravelStrategy.SINGLE);
        } else if (i == 2) {
            this.b.calculateRideRoute(b, f, TravelStrategy.SINGLE);
        }
    }

    @Override // com.amap.api.col.p0003nsl.et
    public final void a(Bundle bundle) {
        super.a(bundle);
        AmapRouteActivity amapRouteActivity = this.f2585a;
        int i = amapRouteActivity.orientation;
        if (i != 999) {
            amapRouteActivity.setRequestedOrientation(i);
        }
        iq.a(this.f2585a);
        this.e = AmapNaviPage.getInstance().isNaviPage();
        this.h = AmapNaviPage.getInstance().needCalculateRoute();
        this.f = AmapNaviPage.getInstance().getEngineType();
        LbsNaviView lbsNaviView = (LbsNaviView) this.c.findViewById(R.id.navi_sdk_navi_view);
        this.l = lbsNaviView;
        lbsNaviView.onCreate(this.f2585a, bundle);
        INaviInfoCallback callback = AmapNaviPage.getInstance().getCallback();
        if (callback != null) {
            View customNaviView = callback.getCustomNaviView();
            if (customNaviView != null) {
                this.l.setCustomNaviView(customNaviView);
            }
            View customNaviBottomView = callback.getCustomNaviBottomView();
            if (customNaviBottomView != null) {
                this.l.setCustomNaviBottomView(customNaviBottomView);
            }
            View customMiddleView = callback.getCustomMiddleView();
            if (customMiddleView != null) {
                this.l.setCustomMiddleView(customMiddleView);
            }
        }
        int i2 = bundle != null ? bundle.getInt("navi_mode", 1) : 1;
        this.j = i2;
        if (i2 == -1) {
            this.j = 1;
        }
        if (this.j == 1) {
            this.k = System.currentTimeMillis();
        }
        g();
        try {
            Context applicationContext = this.f2585a.getApplicationContext();
            pj pjVar = new pj(applicationContext, "navi", "10.0.700", "O008");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("amap_navi_component", "1");
            jSONObject.put("amap_navi_type", String.valueOf(this.f));
            pjVar.a(jSONObject.toString());
            pk.a(pjVar, applicationContext);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0003nsl.et
    public final void b() {
        try {
            super.b();
            this.l.onResume();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.amap.api.col.p0003nsl.et
    public final void c() {
        try {
            super.c();
            this.l.onPause();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.amap.api.col.p0003nsl.et
    public final boolean d() {
        if (this.l == null) {
            return false;
        }
        if (AmapNaviPage.getInstance().showExitNaviDialog()) {
            this.l.showExitDialog();
            return false;
        }
        this.l.back();
        return false;
    }

    @Override // com.amap.api.col.p0003nsl.et
    public final View f() {
        View a2 = ib.a(this.f2585a, R.layout.amap_navi_lbs_activity_navi, null);
        this.c = a2;
        return a2;
    }

    @Override // com.amap.api.col.p0003nsl.et, com.amap.api.navi.AMapNaviListener
    public final void onArriveDestination() {
        try {
            this.d = true;
            INaviInfoCallback callback = AmapNaviPage.getInstance().getCallback();
            if (callback != null) {
                callback.onArriveDestination(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0003nsl.et, com.amap.api.navi.AMapNaviListener
    public final void onArrivedWayPoint(int i) {
        try {
            INaviInfoCallback callback = AmapNaviPage.getInstance().getCallback();
            if (callback != null) {
                callback.onArrivedWayPoint(i);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0003nsl.et, com.amap.api.navi.AMapNaviListener
    public final void onCalculateRouteFailure(AMapCalcRouteResult aMapCalcRouteResult) {
        super.onCalculateRouteFailure(aMapCalcRouteResult);
        hx.b((Activity) this.f2585a);
        if (this.e && this.g) {
            Dialog a2 = a(this.f2585a, aMapCalcRouteResult);
            if (a2 != null) {
                a2.show();
                return;
            }
            return;
        }
        if (aMapCalcRouteResult.getCalcRouteType() == 3 || aMapCalcRouteResult.getCalcRouteType() == 12 || aMapCalcRouteResult.getCalcRouteType() == 0 || aMapCalcRouteResult.getCalcRouteType() == 1 || aMapCalcRouteResult.getCalcRouteType() == 4) {
            String errorDescription = aMapCalcRouteResult.getErrorDescription();
            if (TextUtils.isEmpty(errorDescription)) {
                errorDescription = "算路失败，" + aMapCalcRouteResult.getErrorDetail();
            }
            gb.a(this.f2585a, errorDescription);
        }
    }

    @Override // com.amap.api.col.p0003nsl.et, com.amap.api.navi.AMapNaviListener
    public final void onCalculateRouteSuccess(AMapCalcRouteResult aMapCalcRouteResult) {
        super.onCalculateRouteSuccess(aMapCalcRouteResult);
        hx.b((Activity) this.f2585a);
        Dialog dialog = this.i;
        if (dialog != null && dialog.isShowing()) {
            this.i.dismiss();
        }
        if (this.e) {
            StringBuilder sb = new StringBuilder("action:startNavi,type:");
            sb.append(this.j - 1);
            gn.a("composite", sb.toString());
            this.b.startNavi(this.j);
            this.g = false;
        }
    }

    @Override // com.amap.api.col.p0003nsl.et, android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            if (view.getId() == 2147479648) {
                this.i.dismiss();
                if (this.h) {
                    h();
                    return;
                }
                return;
            }
            if (view.getId() == 2147479646) {
                this.i.dismiss();
                this.f2585a.closeScr();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0003nsl.et, com.amap.api.navi.AMapNaviListener
    public final void onEndEmulatorNavi() {
        try {
            INaviInfoCallback callback = AmapNaviPage.getInstance().getCallback();
            if (callback != null) {
                callback.onArriveDestination(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0003nsl.et, com.amap.api.navi.AMapNaviListener
    public final void onGetNavigationText(String str) {
        try {
            INaviInfoCallback callback = AmapNaviPage.getInstance().getCallback();
            if (callback != null) {
                callback.onGetNavigationText(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0003nsl.et, com.amap.api.navi.AMapNaviListener
    public final void onLocationChange(AMapNaviLocation aMapNaviLocation) {
        try {
            INaviInfoCallback callback = AmapNaviPage.getInstance().getCallback();
            if (callback != null) {
                callback.onLocationChange(aMapNaviLocation);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0003nsl.et, com.amap.api.navi.AMapNaviListener
    public final void onReCalculateRouteForTrafficJam() {
        if (gr.a(this.f2585a.getApplicationContext()).c() == 0) {
            hx.a((Activity) this.f2585a);
        }
    }

    @Override // com.amap.api.col.p0003nsl.et, com.amap.api.navi.AMapNaviListener
    public final void onReCalculateRouteForYaw() {
        if (gr.a(this.f2585a.getApplicationContext()).c() == 0) {
            hx.a((Activity) this.f2585a);
        }
    }

    @Override // com.amap.api.col.p0003nsl.et, com.amap.api.navi.AMapNaviListener
    public final void onStartNavi(int i) {
        try {
            this.d = false;
            INaviInfoCallback callback = AmapNaviPage.getInstance().getCallback();
            if (callback != null) {
                callback.onStartNavi(i);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0003nsl.et
    public final void b(Bundle bundle) {
        try {
            this.l.onSaveInstanceState(bundle);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void c(AMapNaviMarkerOptions aMapNaviMarkerOptions) {
        LbsNaviView lbsNaviView = this.l;
        if (lbsNaviView != null) {
            lbsNaviView.removePositionMarker(aMapNaviMarkerOptions);
        }
    }

    public final void b(AMapNaviMarkerOptions aMapNaviMarkerOptions) {
        LbsNaviView lbsNaviView = this.l;
        if (lbsNaviView != null) {
            lbsNaviView.updateMarkerPosition(aMapNaviMarkerOptions);
        }
    }

    private Dialog a(Context context, AMapCalcRouteResult aMapCalcRouteResult) {
        try {
            if (this.i == null) {
                Dialog dialog = new Dialog(context);
                this.i = dialog;
                dialog.requestWindowFeature(1);
                this.i.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            }
            View a2 = ib.a(this.f2585a, R.layout.amap_navi_lbs_exit_dialog, null);
            TextView textView = (TextView) a2.findViewById(R.id.navi_sdk_strategy_select_title);
            TextView textView2 = (TextView) a2.findViewById(R.id.navi_sdk_lbs_dialog_cancle);
            TextView textView3 = (TextView) a2.findViewById(R.id.navi_sdk_lbs_dialog_ok);
            View findViewById = a2.findViewById(R.id.navi_sdk_view_split_line);
            String errorDescription = aMapCalcRouteResult.getErrorDescription();
            if (TextUtils.isEmpty(errorDescription)) {
                errorDescription = "算路失败，" + aMapCalcRouteResult.getErrorDetail();
            }
            textView2.setOnClickListener(this);
            textView3.setOnClickListener(this);
            textView.setText(errorDescription);
            textView2.setText("退出导航");
            textView3.setText("重试");
            this.i.setContentView(a2);
            this.i.setCancelable(false);
            if (aMapCalcRouteResult.getErrorCode() == 28) {
                textView3.setVisibility(8);
                findViewById.setVisibility(8);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this.i;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0042 A[Catch: Exception -> 0x0022, TryCatch #0 {Exception -> 0x0022, blocks: (B:2:0x0000, B:4:0x0017, B:7:0x0030, B:9:0x003b, B:10:0x003e, B:12:0x0042, B:15:0x006b, B:21:0x0024), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003b A[Catch: Exception -> 0x0022, TryCatch #0 {Exception -> 0x0022, blocks: (B:2:0x0000, B:4:0x0017, B:7:0x0030, B:9:0x003b, B:10:0x003e, B:12:0x0042, B:15:0x006b, B:21:0x0024), top: B:1:0x0000 }] */
    @Override // com.amap.api.col.p0003nsl.et
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r7 = this;
            com.amap.api.navi.AmapRouteActivity r0 = r7.f2585a     // Catch: java.lang.Exception -> L22
            com.amap.api.col.p0003nsl.hx.b(r0)     // Catch: java.lang.Exception -> L22
            super.a()     // Catch: java.lang.Exception -> L22
            com.amap.api.navi.view.LbsNaviView r0 = r7.l     // Catch: java.lang.Exception -> L22
            r0.onDestroy()     // Catch: java.lang.Exception -> L22
            com.amap.api.navi.AmapNaviPage r0 = com.amap.api.navi.AmapNaviPage.getInstance()     // Catch: java.lang.Exception -> L22
            boolean r0 = r0.needDestroyManagerOnExit()     // Catch: java.lang.Exception -> L22
            if (r0 != 0) goto L24
            com.amap.api.navi.AmapNaviPage r0 = com.amap.api.navi.AmapNaviPage.getInstance()     // Catch: java.lang.Exception -> L22
            boolean r0 = r0.isNaviPage()     // Catch: java.lang.Exception -> L22
            if (r0 != 0) goto L30
            goto L24
        L22:
            r0 = move-exception
            goto L7f
        L24:
            java.lang.String r0 = "composite"
            java.lang.String r1 = "action:stopNavi"
            com.amap.api.col.p0003nsl.gn.a(r0, r1)     // Catch: java.lang.Exception -> L22
            com.amap.api.navi.AMapNavi r0 = r7.b     // Catch: java.lang.Exception -> L22
            r0.stopNavi()     // Catch: java.lang.Exception -> L22
        L30:
            com.amap.api.navi.AmapNaviPage r0 = com.amap.api.navi.AmapNaviPage.getInstance()     // Catch: java.lang.Exception -> L22
            com.amap.api.navi.INaviInfoCallback r0 = r0.getCallback()     // Catch: java.lang.Exception -> L22
            r1 = 1
            if (r0 == 0) goto L3e
            r0.onExitPage(r1)     // Catch: java.lang.Exception -> L22
        L3e:
            int r0 = r7.j     // Catch: java.lang.Exception -> L22
            if (r0 != r1) goto L7e
            com.amap.api.col.3nsl.pj r0 = new com.amap.api.col.3nsl.pj     // Catch: java.lang.Exception -> L22
            com.amap.api.navi.AmapRouteActivity r1 = r7.f2585a     // Catch: java.lang.Exception -> L22
            java.lang.String r2 = "navi"
            java.lang.String r3 = "10.0.700"
            java.lang.String r4 = "O001"
            r0.<init>(r1, r2, r3, r4)     // Catch: java.lang.Exception -> L22
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L22
            r1.<init>()     // Catch: java.lang.Exception -> L22
            java.lang.String r2 = "time"
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L22
            long r5 = r7.k     // Catch: java.lang.Exception -> L22
            long r3 = r3 - r5
            r1.put(r2, r3)     // Catch: java.lang.Exception -> L22
            java.lang.String r2 = "isnavi"
            boolean r3 = r7.d     // Catch: java.lang.Exception -> L22
            if (r3 == 0) goto L69
            java.lang.String r3 = "1"
            goto L6b
        L69:
            java.lang.String r3 = "0"
        L6b:
            r1.put(r2, r3)     // Catch: java.lang.Exception -> L22
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L22
            r0.a(r1)     // Catch: java.lang.Exception -> L22
            com.amap.api.navi.AmapRouteActivity r1 = r7.f2585a     // Catch: java.lang.Exception -> L22
            android.content.Context r1 = r1.getApplicationContext()     // Catch: java.lang.Exception -> L22
            com.amap.api.col.p0003nsl.pk.a(r0, r1)     // Catch: java.lang.Exception -> L22
        L7e:
            return
        L7f:
            r0.printStackTrace()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.ff.a():void");
    }

    public final void a(AMapNaviMarkerOptions aMapNaviMarkerOptions) {
        LbsNaviView lbsNaviView = this.l;
        if (lbsNaviView != null) {
            lbsNaviView.addPositionMarker(aMapNaviMarkerOptions);
        }
    }
}
