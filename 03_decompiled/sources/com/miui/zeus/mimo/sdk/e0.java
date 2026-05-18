package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface e0 {
    void destroy();

    View getRootView();

    void pause();

    void resume();

    void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo);

    void setDownloadListener(m3 m3Var);

    void setInterstitialViewCreateListener(h0 h0Var);

    void setMute(boolean z);

    void setOnInteractionEventListener(d0 d0Var);

    void setVideoBitmap(Bitmap bitmap);
}
