package com.vivo.push;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.util.ah;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class aa implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f11603a;
    final /* synthetic */ z b;

    public aa(z zVar, String str) {
        this.b = zVar;
        this.f11603a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context b = com.vivo.push.restructure.a.a().b();
        if (b == null) {
            return;
        }
        long j = m.a().f() ? 506L : 356L;
        if (TextUtils.isEmpty(this.f11603a) || !ah.a(b, b.getPackageName(), this.f11603a, j)) {
            return;
        }
        com.vivo.push.restructure.a.a().e().e();
        this.b.d = "";
    }
}
