package com.zjwh.sw.map.interfaces;

import android.content.Context;
import com.zjwh.sw.map.interfaces.listener.IDownloadCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface IDownloadOfflineMapControl {
    void initLocation(Context context);

    void onDestroy();

    void pauseDownLoad(String str, int i);

    void remove(String str, int i);

    void search(String str);

    void setCallback(IDownloadCallback iDownloadCallback);

    void startDownLoad(String str, int i);
}
