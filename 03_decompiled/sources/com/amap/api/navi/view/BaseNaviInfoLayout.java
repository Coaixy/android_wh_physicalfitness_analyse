package com.amap.api.navi.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.amap.api.navi.model.InnerNaviInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class BaseNaviInfoLayout extends RelativeLayout {
    public static final int SHOW_NOW_DIS = 10;

    public BaseNaviInfoLayout(Context context) {
        super(context);
    }

    public abstract void expandNaviInfo(boolean z);

    public abstract void setGPSViewVisible(boolean z);

    public abstract void updateNaviInfo(InnerNaviInfo innerNaviInfo);

    public BaseNaviInfoLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
