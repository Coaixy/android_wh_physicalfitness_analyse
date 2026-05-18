package com.amap.api.navi.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.amap.api.col.p0003nsl.ib;
import com.amap.api.navi.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ZoomButtonView extends LinearLayout {
    private ImageButton zoomInBtn;
    private ImageButton zoomOutBtn;

    public ZoomButtonView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    private void init() {
        try {
            ib.a(getContext(), R.layout.amap_navi_api_zoom_button_view, this);
            this.zoomOutBtn = (ImageButton) findViewById(R.id.navi_sdk_autonavi_zoom_out);
            this.zoomInBtn = (ImageButton) findViewById(R.id.navi_sdk_autonavi_zoom_in);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public ImageButton getZoomInBtn() {
        return this.zoomInBtn;
    }

    public ImageButton getZoomOutBtn() {
        return this.zoomOutBtn;
    }

    public void processNightMode(boolean z) {
        try {
            this.zoomOutBtn.setBackground(ib.b(getContext()).getDrawable(z ? R.drawable.navi_icon_zoomout_night_selector : R.drawable.navi_icon_zoomout_day_selector));
            this.zoomInBtn.setBackground(ib.b(getContext()).getDrawable(z ? R.drawable.navi_icon_zoomin_night_selector : R.drawable.navi_icon_zoomin_day_selector));
        } catch (Throwable unused) {
        }
    }

    public ZoomButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public ZoomButtonView(Context context) {
        super(context);
        init();
    }
}
