package com.xiaomi.push;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class dn extends dm {
    public dn(Context context, int i) {
        super(context, i);
    }

    @Override // com.xiaomi.push.dm
    public gi a() {
        return gi.Storage;
    }

    @Override // com.xiaomi.push.dm
    public String b() {
        return "ram:" + i.m696a() + ",rom:" + i.m701b() + "|ramOriginal:" + i.c() + ",romOriginal:" + i.d();
    }

    @Override // com.xiaomi.push.af.a
    /* renamed from: a */
    public String mo266a() {
        return "23";
    }
}
