package com.geetest.captcha;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import com.geetest.captcha.GTCaptcha4Client;
import com.geetest.captcha.utils.LogUtils;
import com.geetest.captcha.v;
import com.geetest.captcha.y;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f4256a;

    @NotNull
    public final c b;

    @NotNull
    public y.a c;

    @NotNull
    public y d;

    @Nullable
    public d e;

    @Nullable
    public GTCaptcha4Client.OnSuccessListener f;

    @Nullable
    public GTCaptcha4Client.OnFailureListener g;

    @Nullable
    public GTCaptcha4Client.OnWebViewShowListener h;

    public v(@NotNull Context context, @NotNull c dataBean) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataBean, "dataBean");
        this.f4256a = context;
        this.b = dataBean;
        this.c = y.a.NONE;
        this.d = y.FLOWING;
    }

    public final void a(@NotNull y.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.c = aVar;
    }

    public final void b() {
        try {
            LogUtils.f4252a.d("Request.onWebViewShow");
            if (a()) {
                return;
            }
            if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                GTCaptcha4Client.OnWebViewShowListener onWebViewShowListener = this.h;
                if (onWebViewShowListener != null) {
                    onWebViewShowListener.onWebViewShow();
                }
            } else {
                ((Activity) this.f4256a).runOnUiThread(new Runnable() { // from class: fu1
                    @Override // java.lang.Runnable
                    public final void run() {
                        v.a(v.this);
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void a(@NotNull y yVar) {
        Intrinsics.checkNotNullParameter(yVar, "<set-?>");
        this.d = yVar;
    }

    public final boolean a() {
        return this.d == y.CANCEL;
    }

    public static final void a(v this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        GTCaptcha4Client.OnWebViewShowListener onWebViewShowListener = this$0.h;
        if (onWebViewShowListener != null) {
            onWebViewShowListener.onWebViewShow();
        }
    }

    public final void a(@NotNull final String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        try {
            LogUtils.f4252a.d("Request.onFailure: " + error);
            if (a()) {
                return;
            }
            if (!Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                ((Activity) this.f4256a).runOnUiThread(new Runnable() { // from class: gu1
                    @Override // java.lang.Runnable
                    public final void run() {
                        v.a(v.this, error);
                    }
                });
            } else {
                GTCaptcha4Client.OnFailureListener onFailureListener = this.g;
                if (onFailureListener != null) {
                    onFailureListener.onFailure(error);
                }
            }
            this.d = y.CANCEL;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static final void a(v this$0, String error) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(error, "$error");
        GTCaptcha4Client.OnFailureListener onFailureListener = this$0.g;
        if (onFailureListener != null) {
            onFailureListener.onFailure(error);
        }
    }

    public final void a(final boolean z, @NotNull final String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            if (!Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                ((Activity) this.f4256a).runOnUiThread(new Runnable() { // from class: eu1
                    @Override // java.lang.Runnable
                    public final void run() {
                        v.a(v.this, z, result);
                    }
                });
            } else {
                GTCaptcha4Client.OnSuccessListener onSuccessListener = this.f;
                if (onSuccessListener != null) {
                    onSuccessListener.onSuccess(z, result);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static final void a(v this$0, boolean z, String result) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(result, "$result");
        GTCaptcha4Client.OnSuccessListener onSuccessListener = this$0.f;
        if (onSuccessListener != null) {
            onSuccessListener.onSuccess(z, result);
        }
    }
}
