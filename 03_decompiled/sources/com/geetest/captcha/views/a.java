package com.geetest.captcha.views;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import com.acse.ottn.p3;
import com.geetest.captcha.a0;
import com.geetest.captcha.b0;
import com.geetest.captcha.h;
import com.geetest.captcha.i;
import com.geetest.captcha.s;
import com.geetest.captcha.utils.LogUtils;
import com.geetest.captcha.views.a;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f4259a;

    @NotNull
    public a0 b;

    @NotNull
    public final GTC4WebView c;
    public b d;

    /* renamed from: com.geetest.captcha.views.a$a, reason: collision with other inner class name */
    public static final class C0374a {

        /* renamed from: a, reason: collision with root package name */
        public String f4260a;
        public a0 b;
        public GTC4WebView c;

        /* renamed from: com.geetest.captcha.views.a$a$a, reason: collision with other inner class name */
        public static final class C0375a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Context $context;
            final /* synthetic */ com.geetest.captcha.c $dataBean;
            final /* synthetic */ a0 $observable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0375a(Context context, a0 a0Var, com.geetest.captcha.c cVar) {
                super(0);
                this.$context = context;
                this.$observable = a0Var;
                this.$dataBean = cVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C0374a c0374a = C0374a.this;
                GTC4WebView gTC4WebView = new GTC4WebView(this.$context);
                c0374a.getClass();
                Intrinsics.checkNotNullParameter(gTC4WebView, "<set-?>");
                c0374a.c = gTC4WebView;
                C0374a.this.c().a(this.$observable, this.$dataBean, C0374a.this.b());
                C0374a c0374a2 = C0374a.this;
                a0 a0Var = this.$observable;
                c0374a2.getClass();
                Intrinsics.checkNotNullParameter(a0Var, "<set-?>");
                c0374a2.b = a0Var;
            }
        }

        @NotNull
        public final a0 a() {
            a0 a0Var = this.b;
            if (a0Var != null) {
                return a0Var;
            }
            Intrinsics.throwUninitializedPropertyAccessException("observable");
            return null;
        }

        @NotNull
        public final String b() {
            String str = this.f4260a;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("url");
            return null;
        }

        @NotNull
        public final GTC4WebView c() {
            GTC4WebView gTC4WebView = this.c;
            if (gTC4WebView != null) {
                return gTC4WebView;
            }
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            return null;
        }

        @NotNull
        public final C0374a a(@NotNull Context context, @NotNull a0 observable, @NotNull com.geetest.captcha.c dataBean) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(observable, "observable");
            Intrinsics.checkNotNullParameter(dataBean, "dataBean");
            final C0375a c0375a = new C0375a(context, observable, dataBean);
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                c0375a.invoke();
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: gd1
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.C0374a.a(Function0.this);
                    }
                });
            }
            return this;
        }

        public static final void a(Function0 impl) {
            Intrinsics.checkNotNullParameter(impl, "$impl");
            impl.invoke();
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public String f4261a;

        @NotNull
        public GTC4WebView b;

        @NotNull
        public a0 c;

        /* renamed from: com.geetest.captcha.views.a$b$a, reason: collision with other inner class name */
        public static final class C0376a extends Lambda implements Function0<Unit> {
            public C0376a() {
                super(0);
            }

            public static final void a(b this$0, String str) {
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.b.evaluateJavascript("javascript:jsBridge.callback('postNativeMessage', '" + str + "')", new ValueCallback() { // from class: hd1
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        a.b.C0376a.a((String) obj);
                    }
                });
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                String str;
                Context context = b.this.b.getContext();
                String url = b.this.f4261a;
                Intrinsics.checkNotNullParameter(url, "url");
                final String str2 = null;
                if (context != null) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        s a2 = s.a.a(url);
                        if (a2 != null) {
                            String baseUrl = a2.f4250a;
                            Map<String, String> map = a2.b;
                            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                            if (map != null) {
                                str = map.get("data");
                                JSONObject jSONObject = new JSONObject(URLDecoder.decode(str, com.igexin.push.g.s.b));
                                String string = jSONObject.getString("challenge");
                                sb.append(jSONObject.getString("captchaId"));
                                sb.append(string);
                                sb.append(context.getPackageName());
                                sb.append("1.8.10");
                                LogUtils.f4252a.d("Sign content: " + ((Object) sb));
                                str2 = com.geetest.captcha.b.a(context, sb.toString());
                            }
                        }
                        str = null;
                        JSONObject jSONObject2 = new JSONObject(URLDecoder.decode(str, com.igexin.push.g.s.b));
                        String string2 = jSONObject2.getString("challenge");
                        sb.append(jSONObject2.getString("captchaId"));
                        sb.append(string2);
                        sb.append(context.getPackageName());
                        sb.append("1.8.10");
                        LogUtils.f4252a.d("Sign content: " + ((Object) sb));
                        str2 = com.geetest.captcha.b.a(context, sb.toString());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                if (str2 == null || StringsKt.isBlank(str2)) {
                    return;
                }
                Context context2 = b.this.b.getContext();
                if (context2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
                }
                final b bVar = b.this;
                ((Activity) context2).runOnUiThread(new Runnable() { // from class: id1
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.b.C0376a.a(a.b.this, str2);
                    }
                });
            }

            public static final void a(String str) {
                LogUtils.f4252a.d("WebViewBuilder javascript:jsBridge.callback('postNativeMessage') return: " + str);
            }
        }

        public b(@NotNull String url, @NotNull GTC4WebView webView, @NotNull a0 observable) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(webView, "webView");
            Intrinsics.checkNotNullParameter(observable, "observable");
            this.f4261a = url;
            this.b = webView;
            this.c = observable;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JavascriptInterface
        public final void gt4Notify(@Nullable String str) {
            LogUtils.f4252a.release("JSInterface.gt4Notify: " + str + ", main: " + Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper()));
            if (str == null || StringsKt.isBlank(str)) {
                a0 a0Var = this.c;
                String str2 = h.WEB_CALLBACK_ERROR.getType() + "80";
                String str3 = i.f4243a;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("description", "The Web callback data is empty");
                Unit unit = Unit.INSTANCE;
                a0Var.a(str2, str3, jSONObject);
                return;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                String string = jSONObject2.getString("type");
                if (string != null) {
                    switch (string.hashCode()) {
                        case -934426595:
                            if (!string.equals("result")) {
                                break;
                            } else {
                                String result = jSONObject2.getJSONObject("data").toString();
                                Intrinsics.checkNotNullExpressionValue(result, "jsonObject.getJSONObject(\"data\").toString()");
                                a0 a0Var2 = this.c;
                                a0Var2.getClass();
                                Intrinsics.checkNotNullParameter(result, "result");
                                Iterator<b0> it = a0Var2.f4236a.iterator();
                                while (it.hasNext()) {
                                    it.next().a(true, result);
                                }
                                break;
                            }
                        case 102230:
                            if (string.equals(p3.f)) {
                                try {
                                    if (Build.VERSION.SDK_INT >= 28 && !Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper()) && (this.b.getContext() instanceof Activity)) {
                                        ThreadsKt.thread$default(false, false, null, null, 0, new C0376a(), 31, null);
                                        break;
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                            break;
                        case 3135262:
                            if (!string.equals("fail")) {
                                break;
                            } else {
                                String result2 = jSONObject2.getJSONObject("data").toString();
                                Intrinsics.checkNotNullExpressionValue(result2, "jsonObject.getJSONObject(\"data\").toString()");
                                a0 a0Var3 = this.c;
                                a0Var3.getClass();
                                Intrinsics.checkNotNullParameter(result2, "result");
                                Iterator<b0> it2 = a0Var3.f4236a.iterator();
                                while (it2.hasNext()) {
                                    it2.next().a(false, result2);
                                }
                                break;
                            }
                        case 94756344:
                            if (!string.equals("close")) {
                                break;
                            } else {
                                Iterator<b0> it3 = this.c.f4236a.iterator();
                                while (it3.hasNext()) {
                                    it3.next().b();
                                }
                                break;
                            }
                        case 96784904:
                            if (!string.equals("error")) {
                                break;
                            } else {
                                String error = jSONObject2.getJSONObject("data").toString();
                                Intrinsics.checkNotNullExpressionValue(error, "jsonObject.getJSONObject(\"data\").toString()");
                                a0 a0Var4 = this.c;
                                a0Var4.getClass();
                                Intrinsics.checkNotNullParameter(error, "error");
                                Iterator<b0> it4 = a0Var4.f4236a.iterator();
                                while (it4.hasNext()) {
                                    it4.next().a(error);
                                }
                                break;
                            }
                        case 108386723:
                            if (!string.equals("ready")) {
                                break;
                            } else {
                                Iterator<b0> it5 = this.c.f4236a.iterator();
                                while (it5.hasNext()) {
                                    it5.next().a();
                                }
                                break;
                            }
                    }
                    return;
                }
                a0 a0Var5 = this.c;
                String str4 = h.WEB_CALLBACK_ERROR.getType() + "82";
                String str5 = i.f4243a;
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("description", jSONObject2);
                Unit unit2 = Unit.INSTANCE;
                a0Var5.a(str4, str5, jSONObject3);
            } catch (Exception e2) {
                e2.printStackTrace();
                a0 a0Var6 = this.c;
                String str6 = h.WEB_CALLBACK_ERROR.getType() + "81";
                String str7 = i.f4243a;
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("exception", e2.getMessage());
                jSONObject4.put("description", str);
                Unit unit3 = Unit.INSTANCE;
                a0Var6.a(str6, str7, jSONObject4);
            }
        }
    }

    public static final class c extends Lambda implements Function0<Unit> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            a aVar = a.this;
            aVar.d = new b(aVar.f4259a, aVar.c, aVar.b);
            a aVar2 = a.this;
            GTC4WebView gTC4WebView = aVar2.c;
            b bVar = aVar2.d;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jsInterface");
                bVar = null;
            }
            gTC4WebView.addJavascriptInterface(bVar, "JSInterface");
            a.this.c.buildLayer();
            a aVar3 = a.this;
            aVar3.c.loadUrl(aVar3.f4259a);
            a.this.c.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public a(C0374a c0374a) {
        this.f4259a = c0374a.b();
        this.b = c0374a.a();
        this.c = c0374a.c();
    }

    public final void a(@NotNull a0 observable) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        this.b = observable;
        b bVar = this.d;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsInterface");
            bVar = null;
        }
        String url = this.f4259a;
        GTC4WebView webView = this.c;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(observable, "observable");
        bVar.c = observable;
        bVar.b = webView;
        bVar.f4261a = url;
    }

    @SuppressLint({"AddJavascriptInterface", "JavascriptInterface"})
    @NotNull
    public final a a() {
        final c cVar = new c();
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            cVar.invoke();
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: pb1
                @Override // java.lang.Runnable
                public final void run() {
                    a.a(Function0.this);
                }
            });
        }
        return this;
    }

    public static final void a(Function0 impl) {
        Intrinsics.checkNotNullParameter(impl, "$impl");
        impl.invoke();
    }
}
