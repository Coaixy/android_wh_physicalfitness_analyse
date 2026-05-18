package com.yfanads.android.core.render.api;

import android.app.FragmentManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface YFNativeCall {
    void handleClickByIndex(boolean z, int i);

    void handleClose();

    void handleExposureByIndex(int i);

    void handleFailed(String str, String str2);

    void showFeedBackDialog(FragmentManager fragmentManager, String str);
}
