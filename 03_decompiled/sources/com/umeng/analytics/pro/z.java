package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import com.zjwh.android_wh_physicalfitness.utils.DeviceInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class z implements y {

    /* renamed from: a, reason: collision with root package name */
    private long f11313a = AnalyticsConfig.kContinueSessionMillis;

    @Override // com.umeng.analytics.pro.y
    public void a(long j) {
        this.f11313a = j;
    }

    @Override // com.umeng.analytics.pro.y
    public long a() {
        return this.f11313a;
    }

    @Override // com.umeng.analytics.pro.y
    public String a(Context context) {
        String appkey = UMUtils.getAppkey(context);
        long currentTimeMillis = System.currentTimeMillis();
        if (appkey != null) {
            return UMUtils.MD5(currentTimeMillis + appkey + DeviceInfo.DEFAULT_MAC_ADDRESS);
        }
        throw new RuntimeException("Appkey is null or empty, Please check!");
    }

    @Override // com.umeng.analytics.pro.y
    public boolean a(long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        return (j == 0 || currentTimeMillis - j >= this.f11313a) && j2 > 0 && currentTimeMillis - j2 > this.f11313a;
    }

    @Override // com.umeng.analytics.pro.y
    public void a(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(context).edit();
            edit.putString("session_id", str);
            edit.putLong(w.b, 0L);
            edit.putLong(w.e, currentTimeMillis);
            edit.putLong(w.f, 0L);
            edit.commit();
        } catch (Exception unused) {
        }
    }
}
