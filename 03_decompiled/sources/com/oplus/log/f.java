package com.oplus.log;

import android.text.TextUtils;
import android.util.Log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f extends com.oplus.log.f.b {

    /* renamed from: a, reason: collision with root package name */
    private final com.oplus.log.a.a f7157a;

    public f(com.oplus.log.a.a aVar) {
        this.f7157a = aVar;
    }

    @Override // com.oplus.log.f.b
    public final void a(String str, String str2, boolean z, byte b) {
        com.oplus.log.a.a aVar;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (a() != -1 && b >= a() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (aVar = this.f7157a) != null) {
            aVar.a(str, str2, b, c());
        }
        if (!z || b() == -1 || b < b() || b != 5) {
            return;
        }
        Log.e(str, str2);
    }
}
