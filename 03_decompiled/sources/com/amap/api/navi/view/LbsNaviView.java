package com.amap.api.navi.view;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.amap.api.col.p0003nsl.ev;
import com.amap.api.navi.AMapNaviMarkerOptions;
import com.amap.api.navi.AmapRouteActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class LbsNaviView extends RelativeLayout {
    private ev core;

    public LbsNaviView(Context context) {
        super(context);
        init();
    }

    private void init() {
        this.core = new ev(this);
    }

    public void addPositionMarker(AMapNaviMarkerOptions aMapNaviMarkerOptions) {
        ev evVar = this.core;
        if (evVar != null) {
            evVar.a(aMapNaviMarkerOptions);
        }
    }

    public void back() {
        ev evVar = this.core;
        if (evVar != null) {
            evVar.i();
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        try {
            this.core.c();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void onCreate(AmapRouteActivity amapRouteActivity, Bundle bundle) {
        this.core.a(amapRouteActivity, bundle);
    }

    public final void onDestroy() {
        this.core.f();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        try {
            super.onLayout(z, i, i2, i3, i4);
            this.core.m();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void onPause() {
        this.core.e();
    }

    public final void onResume() {
        this.core.d();
    }

    public final void onSaveInstanceState(Bundle bundle) {
        try {
            this.core.a(bundle);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void removePositionMarker(AMapNaviMarkerOptions aMapNaviMarkerOptions) {
        ev evVar = this.core;
        if (evVar != null) {
            evVar.c(aMapNaviMarkerOptions);
        }
    }

    public void setCustomMiddleView(View view) {
        ev evVar = this.core;
        if (evVar != null) {
            evVar.b(view);
        }
    }

    public void setCustomNaviBottomView(View view) {
        ev evVar = this.core;
        if (evVar != null) {
            evVar.c(view);
        }
    }

    public void setCustomNaviView(View view) {
        ev evVar = this.core;
        if (evVar != null) {
            evVar.a(view);
        }
    }

    public void setNaviMode(int i) {
        this.core.a(i);
    }

    public void showExitDialog() {
        ev evVar = this.core;
        if (evVar != null) {
            evVar.n();
        }
    }

    public void updateMarkerPosition(AMapNaviMarkerOptions aMapNaviMarkerOptions) {
        ev evVar = this.core;
        if (evVar != null) {
            evVar.b(aMapNaviMarkerOptions);
        }
    }

    public LbsNaviView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public LbsNaviView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }
}
