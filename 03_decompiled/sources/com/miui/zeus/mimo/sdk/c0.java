package com.miui.zeus.mimo.sdk;

import android.view.View;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface c0 {
    void destroy();

    View getRootView();

    float getTranslationX();

    boolean isStartBtnDownLoad();

    void pause();

    void resume();

    void setAdInfo(MimoAdInfo mimoAdInfo, boolean z);

    void setDownloadListener(m3 m3Var);

    void setTranslationX(float f);

    void setViewListener(b0 b0Var);
}
