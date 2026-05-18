package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import com.amap.api.navi.R;
import com.amap.api.navi.view.ForbiddenTipView;
import com.amap.api.navi.view.SuggestPathPopView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class gi extends PopupWindow {

    /* renamed from: a, reason: collision with root package name */
    private SuggestPathPopView f2652a;

    public gi(Context context) {
        View a2 = ib.a(context, R.layout.amap_navi_lbs_route_foot_layout_suggestpath, null);
        SuggestPathPopView suggestPathPopView = (SuggestPathPopView) a2.findViewById(R.id.navi_sdk_lbs_suggestpath_tip);
        this.f2652a = suggestPathPopView;
        suggestPathPopView.setBackgroundResource(R.drawable.amap_navi_tip_bg_white);
        setContentView(a2);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable(0));
        setHeight(hx.a(context, SuggestPathPopView.TIP_HEIGHT));
        setWidth(-1);
        setFocusable(false);
    }

    public final void a(String str, String str2, long j) {
        this.f2652a.updatePathInfo(str, str2, j);
        this.f2652a.setTipListener(new ForbiddenTipView.TipVisibleListener() { // from class: com.amap.api.col.3nsl.gi.1
            @Override // com.amap.api.navi.view.ForbiddenTipView.TipVisibleListener
            public final void onTipHide() {
                if (gi.this.isShowing()) {
                    gi.this.dismiss();
                }
            }

            @Override // com.amap.api.navi.view.ForbiddenTipView.TipVisibleListener
            public final void onTipShow() {
            }
        });
    }
}
