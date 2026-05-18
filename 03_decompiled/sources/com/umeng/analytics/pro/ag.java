package com.umeng.analytics.pro;

import android.content.SharedPreferences;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ag implements ac {

    /* renamed from: a, reason: collision with root package name */
    private String f11197a;
    private long b;

    public ag(String str, long j) {
        this.f11197a = str;
        this.b = j;
    }

    @Override // com.umeng.analytics.pro.ac
    public boolean a() {
        try {
            String str = at.b + this.f11197a;
            SharedPreferences a2 = at.a(UMGlobalContext.getAppContext());
            if (a2 == null) {
                return false;
            }
            long currentTimeMillis = System.currentTimeMillis() - a2.getLong(str, 0L);
            if (currentTimeMillis > this.b * 1000) {
                return true;
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "internal period skipped. elapse: " + currentTimeMillis + "; config: " + (this.b * 1000));
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.umeng.analytics.pro.ac
    public boolean b() {
        return !a();
    }

    @Override // com.umeng.analytics.pro.ac
    public long c() {
        return 0L;
    }
}
