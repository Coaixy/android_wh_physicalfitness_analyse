package com.tianmu.c.p;

import android.os.SystemClock;
import android.text.TextUtils;
import com.tianmu.biz.utils.f1;
import com.tianmu.biz.utils.g0;
import com.tianmu.biz.utils.s0;
import com.tianmu.config.TianmuAdConfig;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class m {
    private static m b;

    /* renamed from: a, reason: collision with root package name */
    private String f10760a;

    public static m b() {
        if (b == null) {
            synchronized (m.class) {
                try {
                    if (b == null) {
                        b = new m();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    private String c() {
        try {
            return g0.a(f1.a() + SystemClock.elapsedRealtime());
        } catch (Exception unused) {
            return g0.a(f1.a());
        }
    }

    public String a() {
        if (TextUtils.isEmpty(this.f10760a)) {
            String machineId = TianmuAdConfig.getInstance().getMachineId();
            if (!TextUtils.isEmpty(machineId)) {
                this.f10760a = machineId;
                return machineId;
            }
            String c = s0.a().c("machine", "TIANMU_MACHINE_ID");
            this.f10760a = c;
            if (TextUtils.isEmpty(c)) {
                this.f10760a = c();
                s0.a().a("machine", "TIANMU_MACHINE_ID", this.f10760a);
            }
        }
        return this.f10760a;
    }
}
