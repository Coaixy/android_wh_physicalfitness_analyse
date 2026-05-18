package com.yfanads.android.core.splash;

import android.view.View;
import com.yfanads.android.callback.BaseAdapterEvent;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface YFSplashSetting extends BaseAdapterEvent {
    View getBottomView();

    int[] getSize();

    boolean isCustom();
}
