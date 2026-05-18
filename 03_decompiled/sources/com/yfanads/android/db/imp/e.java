package com.yfanads.android.db.imp;

import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class e implements com.yfanads.android.db.inf.a<String> {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f12534a = new HashMap();

    @Override // com.yfanads.android.db.inf.a
    public final String a(String str) {
        return (String) f12534a.get(str);
    }

    @Override // com.yfanads.android.db.inf.a
    public final boolean a(String str, String str2) {
        f12534a.put(str, str2);
        return true;
    }
}
