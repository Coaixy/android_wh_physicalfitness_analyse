package com.yfanads.android.adx.core.model;

import androidx.annotation.Keep;
import com.yfanads.android.adx.core.annotate.AdSdkApi;

@AdSdkApi
@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface AppDownloadListener {
    @AdSdkApi
    @Keep
    void onDownloadFailed();

    @AdSdkApi
    @Keep
    void onDownloadFinished();

    @AdSdkApi
    @Keep
    void onDownloadStarted();

    @AdSdkApi
    @Keep
    void onIdle();

    @AdSdkApi
    @Keep
    void onInstalled();

    @AdSdkApi
    @Keep
    void onProgressUpdate(int i);
}
