package com.opos.mobad.template.g;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class am {

    /* renamed from: a, reason: collision with root package name */
    public final int f9151a;
    public final int b;

    public am(int i, int i2) {
        this.f9151a = i;
        this.b = i2;
    }

    public static am a(Context context) {
        int a2 = com.opos.cmn.an.h.f.a.a(context, 360.0f);
        return new am(a2, (int) (a2 * 0.6d));
    }
}
