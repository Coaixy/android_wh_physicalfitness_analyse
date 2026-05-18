package com.zjwh.sw.map.interfaces.listener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface IDownloadCallback {
    void onLocationBack(String str);

    void onOfflineInfoBack(String str, int i, int i2, boolean z);

    void onSearchBack(String str, int i, long j);

    void onSearchError();

    void onUpdateInfoBack(int i, int i2);
}
