package com.geetest.captcha;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.webkit.ValueCallback;
import com.geetest.captcha.GTCaptcha4Client;
import com.geetest.captcha.d;
import com.geetest.captcha.utils.LogUtils;
import com.geetest.captcha.views.GTC4WebView;
import com.geetest.captcha.z;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    public k f4239a;

    @Nullable
    public GTC4WebView b;

    @Nullable
    public com.geetest.captcha.views.a c;

    @Nullable
    public final GTCaptcha4Client.OnDialogShowListener d;

    public d(@Nullable GTCaptcha4Client.OnDialogShowListener onDialogShowListener) {
        this.d = onDialogShowListener;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(28:6|(1:155)(4:10|(6:13|(4:40|41|(1:45)|46)(2:15|(1:(7:20|21|(4:24|(2:26|27)(1:29)|28|22)|30|31|32|33))(2:38|39))|35|36|33|11)|47|48)|(4:50|(2:53|51)|54|55)|56|(1:58)|59|(1:154)(1:63)|64|(4:68|(1:70)|71|72)|73|(4:77|(1:79)|80|81)|82|(7:83|84|85|86|87|(3:91|(2:94|92)|95)|96)|98|99|(4:(14:101|(1:105)|106|(1:108)|109|(1:111)|112|113|(4:118|(2:121|119)|122|123)|124|125|126|127|129)|126|127|129)|139|(1:141)(1:144)|142|106|(0)|109|(0)|112|113|(5:115|118|(1:119)|122|123)|124|125) */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x03c6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02de A[Catch: Exception -> 0x02fb, TryCatch #1 {Exception -> 0x02fb, blocks: (B:99:0x02d8, B:101:0x02de, B:103:0x02e6, B:139:0x02fd, B:141:0x0310, B:142:0x0315, B:144:0x0313), top: B:98:0x02d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0381 A[Catch: Exception -> 0x03c6, TryCatch #2 {Exception -> 0x03c6, blocks: (B:113:0x037a, B:115:0x0381, B:118:0x0388, B:119:0x039d, B:121:0x03a3, B:123:0x03ca, B:124:0x03de), top: B:112:0x037a }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03a3 A[Catch: Exception -> 0x03c6, LOOP:6: B:119:0x039d->B:121:0x03a3, LOOP_END, TryCatch #2 {Exception -> 0x03c6, blocks: (B:113:0x037a, B:115:0x0381, B:118:0x0388, B:119:0x039d, B:121:0x03a3, B:123:0x03ca, B:124:0x03de), top: B:112:0x037a }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0310 A[Catch: Exception -> 0x02fb, TryCatch #1 {Exception -> 0x02fb, blocks: (B:99:0x02d8, B:101:0x02de, B:103:0x02e6, B:139:0x02fd, B:141:0x0310, B:142:0x0315, B:144:0x0313), top: B:98:0x02d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0313 A[Catch: Exception -> 0x02fb, TryCatch #1 {Exception -> 0x02fb, blocks: (B:99:0x02d8, B:101:0x02de, B:103:0x02e6, B:139:0x02fd, B:141:0x0310, B:142:0x0315, B:144:0x0313), top: B:98:0x02d8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(@org.jetbrains.annotations.NotNull android.content.Context r26, @org.jetbrains.annotations.NotNull com.geetest.captcha.c r27, @org.jetbrains.annotations.NotNull com.geetest.captcha.b0 r28) {
        /*
            Method dump skipped, instructions count: 1091
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geetest.captcha.d.a(android.content.Context, com.geetest.captcha.c, com.geetest.captcha.b0):void");
    }

    public final void b() {
        GTC4WebView gTC4WebView = this.b;
        if (gTC4WebView != null) {
            gTC4WebView.evaluateJavascript("javascript:jsBridge.callback('showBox')", new ValueCallback() { // from class: rk1
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    d.a((String) obj);
                }
            });
        }
    }

    public final void a(@NotNull final Context context, @NotNull final c dataBean, @NotNull final z.a webViewObserver) {
        k kVar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataBean, "dataBean");
        Intrinsics.checkNotNullParameter(webViewObserver, "webViewObserver");
        try {
            a0 a0Var = new a0();
            a0Var.a(webViewObserver);
            GTC4WebView gTC4WebView = this.b;
            if (gTC4WebView != null) {
                gTC4WebView.setWebViewObservable(a0Var);
            }
            com.geetest.captcha.views.a aVar = this.c;
            if (aVar != null) {
                aVar.a(a0Var);
            }
            if (dataBean.i) {
                return;
            }
            if (!Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                ((Activity) context).runOnUiThread(new Runnable() { // from class: ml1
                    @Override // java.lang.Runnable
                    public final void run() {
                        d.a(d.this, context, dataBean, webViewObserver);
                    }
                });
                return;
            }
            if (TextUtils.isEmpty(dataBean.l)) {
                kVar = new k(context);
            } else {
                String str = dataBean.l;
                kVar = str != null ? new k(context, str) : null;
            }
            this.f4239a = kVar;
            if (kVar != null) {
                kVar.b = this.d;
            }
            if (kVar != null) {
                kVar.c = dataBean.m;
            }
            if (kVar != null) {
                kVar.f4244a = this.b;
            }
            a(kVar, webViewObserver);
            k kVar2 = this.f4239a;
            if (kVar2 != null) {
                kVar2.show();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static final void a(d this$0, Context context, c dataBean, b0 webViewObserver) {
        k kVar;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(dataBean, "$dataBean");
        Intrinsics.checkNotNullParameter(webViewObserver, "$webViewObserver");
        try {
            this$0.getClass();
            if (TextUtils.isEmpty(dataBean.l)) {
                kVar = new k(context);
            } else {
                String str = dataBean.l;
                kVar = str != null ? new k(context, str) : null;
            }
            this$0.f4239a = kVar;
            if (kVar != null) {
                kVar.b = this$0.d;
            }
            if (kVar != null) {
                kVar.c = dataBean.m;
            }
            if (kVar != null) {
                kVar.f4244a = this$0.b;
            }
            a(kVar, webViewObserver);
            k kVar2 = this$0.f4239a;
            if (kVar2 != null) {
                kVar2.show();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
    
        r2 = r2.getOnBackInvokedDispatcher();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(com.geetest.captcha.k r2, final com.geetest.captcha.b0 r3) {
        /*
            if (r2 == 0) goto La
            gl1 r0 = new gl1
            r0.<init>()
            r2.setOnKeyListener(r0)
        La:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L23
            if (r2 == 0) goto L23
            android.window.OnBackInvokedDispatcher r2 = defpackage.ak1.OooO00o(r2)
            if (r2 == 0) goto L23
            jl1 r0 = new jl1
            r0.<init>()
            r3 = 1000000(0xf4240, float:1.401298E-39)
            defpackage.oOo0o0oO.OooO00o(r2, r3, r0)
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geetest.captcha.d.a(com.geetest.captcha.k, com.geetest.captcha.b0):void");
    }

    public static final boolean a(b0 webViewObserver, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(webViewObserver, "$webViewObserver");
        if (i != 4 || keyEvent == null || keyEvent.getRepeatCount() != 0 || keyEvent.getAction() != 1) {
            return false;
        }
        webViewObserver.b();
        return false;
    }

    public static final void a(b0 webViewObserver) {
        Intrinsics.checkNotNullParameter(webViewObserver, "$webViewObserver");
        webViewObserver.b();
    }

    public static final void a(String str) {
        LogUtils.f4252a.release("DialogController javascript:jsBridge.callback('showBox') return: " + str);
    }

    public final void a() {
        try {
            final k kVar = this.f4239a;
            if (kVar == null || !kVar.isShowing()) {
                return;
            }
            GTC4WebView gTC4WebView = this.b;
            Context context = gTC4WebView != null ? gTC4WebView.getContext() : null;
            if (context != null) {
                Activity activity = (Activity) context;
                if (activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                if (!Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                    activity.runOnUiThread(new Runnable() { // from class: cl1
                        @Override // java.lang.Runnable
                        public final void run() {
                            d.a(d.this, kVar);
                        }
                    });
                    return;
                }
                GTC4WebView gTC4WebView2 = this.b;
                if (gTC4WebView2 != null) {
                    gTC4WebView2.destroy();
                }
                kVar.dismiss();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static final void a(d this$0, k this_apply) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        GTC4WebView gTC4WebView = this$0.b;
        if (gTC4WebView != null) {
            gTC4WebView.destroy();
        }
        this_apply.dismiss();
    }
}
