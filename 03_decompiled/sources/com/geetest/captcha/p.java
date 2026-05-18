package com.geetest.captcha;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class p implements o {

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    public p f4248a;

    public final void b(@NotNull v request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (request.a()) {
            return;
        }
        if (a() >= 0) {
            a(request);
            return;
        }
        p pVar = this.f4248a;
        if (pVar != null) {
            pVar.b(request);
        }
    }
}
