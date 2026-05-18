package com.xiaomi.push;

import android.content.Context;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class ci {

    /* renamed from: a, reason: collision with root package name */
    private int f12106a;

    public ci(int i) {
        this.f12106a = i;
    }

    public int a() {
        return this.f12106a;
    }

    public abstract String a(Context context, String str, List<au> list);

    /* renamed from: a, reason: collision with other method in class */
    public boolean m322a(Context context, String str, List<au> list) {
        return true;
    }
}
