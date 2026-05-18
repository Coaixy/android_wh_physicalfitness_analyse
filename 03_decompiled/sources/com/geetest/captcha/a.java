package com.geetest.captcha;

import android.content.Context;
import com.geetest.captcha.GTCaptcha4Client;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f4235a;
    public String b;

    @Nullable
    public GTCaptcha4Client.OnSuccessListener c;

    @Nullable
    public GTCaptcha4Client.OnFailureListener d;

    @Nullable
    public GTCaptcha4Client.OnWebViewShowListener e;

    @Nullable
    public GTCaptcha4Config f;
    public v g;
    public u h;
    public z i;

    public a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4235a = context;
    }
}
