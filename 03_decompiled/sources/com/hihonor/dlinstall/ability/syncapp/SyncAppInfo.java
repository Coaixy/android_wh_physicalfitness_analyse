package com.hihonor.dlinstall.ability.syncapp;

import android.text.TextUtils;
import java.io.Serializable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class SyncAppInfo implements Serializable {
    private static final long serialVersionUID = 1;
    public String checkSum;
    public long installTime;
    public String packageName;

    public SyncAppInfo(String str, String str2) {
        this.packageName = "";
        this.checkSum = "";
        this.installTime = 0L;
        if (!TextUtils.isEmpty(str)) {
            this.packageName = str;
        }
        this.checkSum = str2;
    }

    public SyncAppInfo(String str, String str2, long j) {
        this(str, str2);
        this.installTime = j;
    }
}
