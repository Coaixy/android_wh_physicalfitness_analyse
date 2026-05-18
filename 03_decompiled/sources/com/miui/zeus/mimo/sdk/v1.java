package com.miui.zeus.mimo.sdk;

import android.graphics.Bitmap;
import android.view.View;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface v1 {
    void destroy();

    View getRootView();

    boolean onBackPressed();

    void pause();

    void resume();

    void setAdInfo(MimoAdInfo mimoAdInfo);

    void setDownloadListener(m3 m3Var);

    void setMute(boolean z);

    void setRewardVideoAdViewListener(x1 x1Var);

    void setRewardViewCreateListener(w1 w1Var);

    void setVideoBitmap(Bitmap bitmap);
}
