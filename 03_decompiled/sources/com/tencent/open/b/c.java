package com.tencent.open.b;

import android.os.Bundle;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap<String, String> f10029a;

    public c(Bundle bundle) {
        this.f10029a = new HashMap<>();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                this.f10029a.put(str, bundle.getString(str));
            }
        }
    }

    public String toString() {
        return "BaseData{time=" + this.f10029a.get(CrashHianalyticsData.TIME) + ", name=" + this.f10029a.get("interface_name") + '}';
    }

    public c(HashMap<String, String> hashMap) {
        this.f10029a = new HashMap<>(hashMap);
    }
}
