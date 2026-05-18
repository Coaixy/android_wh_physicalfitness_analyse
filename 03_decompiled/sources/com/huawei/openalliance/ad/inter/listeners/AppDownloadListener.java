package com.huawei.openalliance.ad.inter.listeners;

import com.huawei.openalliance.ad.download.app.AppStatus;
import com.huawei.openalliance.ad.inter.data.AppInfo;

@com.huawei.openalliance.ad.annotations.b
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface AppDownloadListener {
    void Code(AppStatus appStatus, AppInfo appInfo);

    void Code(AppInfo appInfo);

    void Code(AppInfo appInfo, int i);

    void Code(String str);

    void V(AppInfo appInfo);
}
