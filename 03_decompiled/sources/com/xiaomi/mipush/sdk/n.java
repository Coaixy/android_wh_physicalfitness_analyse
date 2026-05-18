package com.xiaomi.mipush.sdk;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class n {

    /* renamed from: a, reason: collision with root package name */
    int f11826a = 0;

    /* renamed from: a, reason: collision with other field name */
    String f99a = "";

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return !TextUtils.isEmpty(nVar.f99a) && nVar.f99a.equals(this.f99a);
    }
}
