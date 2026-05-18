package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import com.amap.api.navi.R;
import com.amap.api.navi.model.AMapNaviRouteNotifyData;
import com.amap.api.navi.model.AMapRestrictionInfo;
import com.amap.api.navi.model.AMapTrafficIncidentInfo;
import com.amap.api.navi.view.ForbiddenTipView;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class gd extends PopupWindow {

    /* renamed from: a, reason: collision with root package name */
    private ForbiddenTipView f2637a;
    private boolean b = false;

    public gd(Context context) {
        View a2 = ib.a(context, R.layout.amap_navi_lbs_foridden_tip_pop, null);
        ForbiddenTipView forbiddenTipView = (ForbiddenTipView) a2.findViewById(R.id.navi_sdk_lbs_forbidden_tip);
        this.f2637a = forbiddenTipView;
        forbiddenTipView.setForbiddenTipListener(new ForbiddenTipView.TipVisibleListener() { // from class: com.amap.api.col.3nsl.gd.1
            @Override // com.amap.api.navi.view.ForbiddenTipView.TipVisibleListener
            public final void onTipHide() {
                try {
                    if (gd.this.isShowing()) {
                        gd.this.dismiss();
                    }
                } catch (Throwable unused) {
                }
            }

            @Override // com.amap.api.navi.view.ForbiddenTipView.TipVisibleListener
            public final void onTipShow() {
            }
        });
        setContentView(a2);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable(0));
        setHeight(hx.a(context, 60));
        setWidth(-1);
        setFocusable(false);
    }

    public final void a(AMapRestrictionInfo aMapRestrictionInfo) {
        if (this.b) {
            return;
        }
        this.f2637a.setRestrictionInfo(aMapRestrictionInfo, -1, false);
    }

    public final void a(List<AMapTrafficIncidentInfo> list) {
        if (this.b) {
            return;
        }
        this.f2637a.setTrafficIncidentInfo(list, -1, false);
    }

    public final void a(AMapNaviRouteNotifyData aMapNaviRouteNotifyData) {
        if (this.b) {
            return;
        }
        if (aMapNaviRouteNotifyData.getNotifyType() == 21) {
            this.f2637a.showGPSWeak(aMapNaviRouteNotifyData);
        } else {
            this.f2637a.setNotifyData(aMapNaviRouteNotifyData);
        }
    }

    public final void a() {
        try {
            this.b = true;
            this.f2637a.destroy();
            if (isShowing()) {
                dismiss();
            }
        } catch (Throwable unused) {
        }
    }
}
