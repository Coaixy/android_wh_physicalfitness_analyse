package com.opos.mobad.f.a;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f8216a;
    public final String b;
    public final int c;
    public int d = 0;
    public int e;
    public d f;

    public b(String str, String str2, int i, d dVar) {
        this.f8216a = str;
        this.b = str2;
        this.c = i;
        this.f = dVar;
    }

    public boolean a(String str) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(this.b) || !str.equals(this.b)) ? false : true;
    }
}
