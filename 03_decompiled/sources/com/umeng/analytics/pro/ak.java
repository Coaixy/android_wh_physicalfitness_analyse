package com.umeng.analytics.pro;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ak {

    /* renamed from: a, reason: collision with root package name */
    private String f11200a;
    private boolean e = false;
    private int d = -1;
    private int c = -1;
    private int b = -1;

    public ak(String str) {
        this.f11200a = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a();
    }

    private void a() {
        try {
            if (!this.f11200a.contains("-")) {
                this.d = Integer.valueOf(this.f11200a).intValue();
                this.e = false;
                return;
            }
            String[] split = this.f11200a.split("-");
            if (split.length == 2) {
                this.b = Integer.valueOf(split[0]).intValue();
                int intValue = Integer.valueOf(split[1]).intValue();
                this.c = intValue;
                if (this.b < 1) {
                    this.b = 1;
                }
                if (intValue > 24) {
                    this.c = 24;
                }
            }
            this.e = true;
        } catch (Throwable unused) {
        }
    }

    public boolean a(int i) {
        int i2;
        if (this.e) {
            int i3 = this.b;
            if (i3 != -1 && (i2 = this.c) != -1 && i >= i3 && i <= i2) {
                return true;
            }
        } else {
            int i4 = this.d;
            if (i4 != -1 && i == i4) {
                return true;
            }
        }
        return false;
    }
}
