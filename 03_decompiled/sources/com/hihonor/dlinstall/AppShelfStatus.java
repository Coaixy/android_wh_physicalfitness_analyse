package com.hihonor.dlinstall;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class AppShelfStatus {
    public boolean isOnline;
    public boolean isOnlineMaxVersion;
    public String packageName;
    public List<String> supportedCountryList;

    public AppShelfStatus(String str, boolean z, boolean z2, List<String> list) {
        this.packageName = str;
        this.isOnline = z;
        this.isOnlineMaxVersion = z2;
        this.supportedCountryList = list;
    }
}
