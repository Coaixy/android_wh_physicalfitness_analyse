package com.geetest.captcha;

import android.content.Context;
import android.util.Pair;
import com.geetest.captcha.GTCaptcha4Client;
import com.geetest.captcha.utils.LogUtils;
import com.geetest.captcha.views.GTC4WebView;
import com.geetest.captcha.y;
import java.io.File;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class l {
    public static long e;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final com.geetest.captcha.a f4245a;

    @Nullable
    public GTCaptcha4Client.OnSuccessListener b;

    @Nullable
    public GTCaptcha4Client.OnFailureListener c;

    @Nullable
    public GTCaptcha4Client.OnWebViewShowListener d;

    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            File externalFilesDir = this.$context.getApplicationContext().getExternalFilesDir(null);
            x.f4263a = externalFilesDir != null ? externalFilesDir.getAbsolutePath() : null;
        }
    }

    public static final class b {
        @NotNull
        public static Pair a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                new GTC4WebView(context).destroy();
                return new Pair(Boolean.TRUE, null);
            } catch (Exception e) {
                e.printStackTrace();
                LogUtils.f4252a.release("The device does not support WebViews, error message: " + e.getMessage());
                return new Pair(Boolean.FALSE, e.getMessage());
            }
        }
    }

    public l(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4245a = new com.geetest.captcha.a(context);
        try {
            ThreadsKt.thread$default(false, false, null, null, 0, new a(context), 31, null);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        i.a(context);
    }

    public final void a(@NotNull String appId, @Nullable GTCaptcha4Config gTCaptcha4Config) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        com.geetest.captcha.a aVar = this.f4245a;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(appId, "appId");
        aVar.b = appId;
        com.geetest.captcha.a aVar2 = this.f4245a;
        aVar2.f = gTCaptcha4Config;
        aVar2.h = new u();
        aVar2.i = new z();
        u uVar = aVar2.h;
        v vVar = null;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preLoadHandler");
            uVar = null;
        }
        z zVar = aVar2.i;
        if (zVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewHandler");
            zVar = null;
        }
        uVar.f4248a = zVar;
        Context context = aVar2.f4235a;
        String captchaId = aVar2.b;
        if (captchaId == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appId");
            captchaId = null;
        }
        GTCaptcha4Config gTCaptcha4Config2 = aVar2.f;
        Intrinsics.checkNotNullParameter(captchaId, "captchaId");
        c cVar = new c();
        cVar.f4238a = captchaId;
        if (gTCaptcha4Config2 != null) {
            cVar.c = gTCaptcha4Config2.isDebug();
            String html = gTCaptcha4Config2.getHtml();
            Intrinsics.checkNotNullExpressionValue(html, "it.html");
            cVar.b = html;
            cVar.d = gTCaptcha4Config2.getLanguage();
            cVar.e = gTCaptcha4Config2.getApiServers();
            cVar.f = gTCaptcha4Config2.getStaticServers();
            cVar.h = gTCaptcha4Config2.isCanceledOnTouchOutside();
            cVar.i = gTCaptcha4Config2.isGTC4ViewHidden();
            cVar.g = gTCaptcha4Config2.getParams();
            cVar.j = gTCaptcha4Config2.getTimeOut();
            cVar.k = gTCaptcha4Config2.getBackgroundColor();
            cVar.l = gTCaptcha4Config2.getDialogStyle();
            cVar.m = gTCaptcha4Config2.isUseResDisplayMetrics();
        }
        if (StringsKt.isBlank(cVar.b)) {
            cVar.b = "file:///android_asset/gt4-index.html";
        }
        v vVar2 = new v(context, cVar);
        aVar2.g = vVar2;
        vVar2.a(y.a.FLOWING);
        v vVar3 = aVar2.g;
        if (vVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("request");
            vVar3 = null;
        }
        vVar3.a(y.NONE);
        v vVar4 = aVar2.g;
        if (vVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("request");
            vVar4 = null;
        }
        GTCaptcha4Config gTCaptcha4Config3 = aVar2.f;
        vVar4.e = new d(gTCaptcha4Config3 != null ? gTCaptcha4Config3.getDialogShowListener() : null);
        u uVar2 = aVar2.h;
        if (uVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preLoadHandler");
            uVar2 = null;
        }
        v vVar5 = aVar2.g;
        if (vVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("request");
        } else {
            vVar = vVar5;
        }
        uVar2.b(vVar);
    }
}
