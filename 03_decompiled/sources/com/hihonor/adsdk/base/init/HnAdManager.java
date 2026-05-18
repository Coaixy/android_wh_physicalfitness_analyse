package com.hihonor.adsdk.base.init;

import android.content.Context;
import android.view.View;
import androidx.annotation.Keep;
import com.hihonor.adsdk.base.callback.AppDownloadListener;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface HnAdManager {
    void dismissInstallNotify();

    int getAdCacheCount(String str);

    String getSDKVersion();

    void onAppBackground();

    void onAppForeground(View view);

    void registerNotifyListener(AppDownloadListener appDownloadListener);

    void requestPermissions(Context context);

    void setAppActivateStrategy(ActivateStyle activateStyle, int i);

    void startLocation();

    void stopLocation(long j);

    void unregisterNotifyListener(AppDownloadListener appDownloadListener);
}
