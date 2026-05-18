package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.view.View;
import com.miui.zeus.mimo.sdk.ad.template.TemplateUIController;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface c3 {
    void destroy();

    int getRequestMinHeight();

    int getRequestMinWidth();

    View getRootAdView();

    void pause();

    void resume();

    void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo);

    void setDownloadListener(m3 m3Var);

    void setMute(boolean z);

    void setTemplateUIControllerAdListener(TemplateUIController.a aVar);
}
