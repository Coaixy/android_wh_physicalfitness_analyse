package com.huawei.hms.hatool;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.UserManager;
import com.umeng.analytics.pro.aw;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class q1 {
    private static q1 c = new q1();

    /* renamed from: a, reason: collision with root package name */
    private boolean f5598a = false;
    private Context b = q0.i();

    private q1() {
    }

    public static q1 b() {
        return c;
    }

    @TargetApi(24)
    public boolean a() {
        if (!this.f5598a) {
            Context context = this.b;
            if (context == null) {
                return false;
            }
            UserManager userManager = (UserManager) context.getSystemService(aw.m);
            if (userManager != null) {
                this.f5598a = userManager.isUserUnlocked();
            } else {
                this.f5598a = false;
            }
        }
        return this.f5598a;
    }
}
