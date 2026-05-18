package com.jd.ad.sdk.mdt.service;

import android.view.View;
import androidx.annotation.NonNull;
import com.jd.ad.sdk.bl.exposuremonitor.JADExposureListener;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface JADExposureService {
    ConcurrentHashMap<String, WeakReference<View>> getNativeExposureFeedShakeViewMap();

    void registerExposureView(@NonNull String str);

    void registerNativeExposureFeedShakeView(@NonNull String str, @NonNull View view);

    void setViewExposureCallback(@NonNull String str, int i, @NonNull View view, @NonNull JADExposureListener jADExposureListener);

    void setViewForceExposure(@NonNull String str);

    void unregisterExposureView(@NonNull String str);

    void unregisterNativeExposureFeedShakeView(@NonNull String str);
}
