package com.geetest.captcha;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import com.geetest.captcha.utils.LogUtils;
import com.geetest.captcha.y;
import com.geetest.captcha.z;
import com.tencent.open.SocialConstants;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class z extends p {
    @Override // com.geetest.captcha.o
    public final int a() {
        return 5;
    }

    @Override // com.geetest.captcha.o
    public final void a(@NotNull v request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (request.a()) {
            return;
        }
        LogUtils logUtils = LogUtils.f4252a;
        logUtils.release("Step: WebViewHandler.handler");
        a webViewObserver = new a(request, this);
        request.a(y.FLOWING);
        logUtils.d("Request", "currentStatus preLoadStatus: " + request.c.name() + ", status: " + request.d.name());
        y.a aVar = request.c;
        if (aVar == y.a.FLOWING) {
            Context context = request.f4256a;
            c dataBean = request.b;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dataBean, "dataBean");
            Intrinsics.checkNotNullParameter(webViewObserver, "webViewObserver");
            d dVar = request.e;
            if (dVar != null) {
                dVar.a(context, dataBean, webViewObserver);
                return;
            }
            return;
        }
        if (aVar == y.a.SUCCESS) {
            d dVar2 = request.e;
            if (dVar2 != null) {
                dVar2.b();
            }
            request.b();
            Context context2 = request.f4256a;
            c dataBean2 = request.b;
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(dataBean2, "dataBean");
            Intrinsics.checkNotNullParameter(webViewObserver, "webViewObserver");
            d dVar3 = request.e;
            if (dVar3 != null) {
                dVar3.a(context2, dataBean2, webViewObserver);
                return;
            }
            return;
        }
        if (aVar == y.a.FAIL) {
            Context context3 = request.f4256a;
            c dataBean3 = request.b;
            Intrinsics.checkNotNullParameter(context3, "context");
            Intrinsics.checkNotNullParameter(dataBean3, "dataBean");
            Intrinsics.checkNotNullParameter(webViewObserver, "webViewObserver");
            d dVar4 = request.e;
            if (dVar4 != null) {
                dVar4.a(context3, dataBean3, (b0) webViewObserver);
            }
            if (request.d != y.FAIL) {
                Context context4 = request.f4256a;
                c dataBean4 = request.b;
                Intrinsics.checkNotNullParameter(context4, "context");
                Intrinsics.checkNotNullParameter(dataBean4, "dataBean");
                Intrinsics.checkNotNullParameter(webViewObserver, "webViewObserver");
                d dVar5 = request.e;
                if (dVar5 != null) {
                    dVar5.a(context4, dataBean4, webViewObserver);
                    return;
                }
                return;
            }
            return;
        }
        if (aVar == y.a.NONE) {
            Context context5 = request.f4256a;
            c dataBean5 = request.b;
            Intrinsics.checkNotNullParameter(context5, "context");
            Intrinsics.checkNotNullParameter(dataBean5, "dataBean");
            Intrinsics.checkNotNullParameter(webViewObserver, "webViewObserver");
            d dVar6 = request.e;
            if (dVar6 != null) {
                dVar6.a(context5, dataBean5, (b0) webViewObserver);
            }
            if (request.d != y.FAIL) {
                Context context6 = request.f4256a;
                c dataBean6 = request.b;
                Intrinsics.checkNotNullParameter(context6, "context");
                Intrinsics.checkNotNullParameter(dataBean6, "dataBean");
                Intrinsics.checkNotNullParameter(webViewObserver, "webViewObserver");
                d dVar7 = request.e;
                if (dVar7 != null) {
                    dVar7.a(context6, dataBean6, webViewObserver);
                }
            }
        }
    }

    public static final class a implements b0 {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final v f4266a;

        @NotNull
        public final p b;

        public a(@NotNull v request, @NotNull p handler) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(handler, "handler");
            this.f4266a = request;
            this.b = handler;
        }

        @Override // com.geetest.captcha.b0
        public final void a() {
            if (this.f4266a.a()) {
                return;
            }
            LogUtils.f4252a.d("WebViewHandler", "WebViewHandler.HandlerObserver.onCallReady");
            this.f4266a.a(y.SUCCESS);
            if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                ((Activity) this.f4266a.f4256a).runOnUiThread(new Runnable() { // from class: lu1
                    @Override // java.lang.Runnable
                    public final void run() {
                        z.a.a(z.a.this);
                    }
                });
                return;
            }
            v vVar = this.f4266a;
            d dVar = vVar.e;
            if (dVar != null) {
                dVar.b();
            }
            vVar.b();
        }

        @Override // com.geetest.captcha.b0
        public final void b() {
            if (this.f4266a.a()) {
                return;
            }
            LogUtils logUtils = LogUtils.f4252a;
            logUtils.d("WebViewHandler", "WebViewHandler.HandlerObserver.onClose");
            this.f4266a.a(y.FAIL);
            String type = y.CANCEL.getType();
            String code = h.USER_ERROR.getType() + "60";
            Intrinsics.checkNotNullParameter(code, "code");
            String code2 = type + code;
            String msg = i.f;
            JSONObject desc = new JSONObject();
            desc.put("description", "User cancelled 'Captcha'");
            Unit unit = Unit.INSTANCE;
            Intrinsics.checkNotNullParameter(code2, "code");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(desc, "desc");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("code", code2);
                jSONObject.put("msg", msg);
                jSONObject.put(SocialConstants.PARAM_APP_DESC, desc);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            String jSONObject2 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "jsonObject.toString()");
            logUtils.release("WebViewHandler: " + jSONObject2);
            v vVar = this.f4266a;
            d dVar = vVar.e;
            if (dVar != null) {
                dVar.a();
            }
            vVar.e = null;
            this.f4266a.a(jSONObject2);
        }

        public static final void a(a this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            v vVar = this$0.f4266a;
            d dVar = vVar.e;
            if (dVar != null) {
                dVar.b();
            }
            vVar.b();
        }

        @Override // com.geetest.captcha.b0
        public final void a(@NotNull String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            if (this.f4266a.a()) {
                return;
            }
            LogUtils logUtils = LogUtils.f4252a;
            logUtils.i("WebViewHandler", "WebViewHandler.HandlerObserver.onWebError: " + error);
            v vVar = this.f4266a;
            y yVar = y.FAIL;
            vVar.a(yVar);
            p pVar = this.b;
            v request = this.f4266a;
            pVar.getClass();
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(error, "error");
            if (request.a()) {
                return;
            }
            logUtils.release("HandlerImpl.onFailure: " + error);
            if (request.d == yVar) {
                d dVar = request.e;
                if (dVar != null) {
                    dVar.a();
                }
                request.e = null;
                request.a(error);
            }
        }

        @Override // com.geetest.captcha.b0
        public final void a(@NotNull String code, @NotNull String msg, @NotNull JSONObject desc) {
            Intrinsics.checkNotNullParameter(code, "errorCode");
            Intrinsics.checkNotNullParameter(msg, "errorMsg");
            Intrinsics.checkNotNullParameter(desc, "errorDesc");
            if (this.f4266a.a()) {
                return;
            }
            v vVar = this.f4266a;
            y yVar = y.FAIL;
            vVar.a(yVar);
            String type = this.f4266a.d.getType();
            Intrinsics.checkNotNullParameter(code, "code");
            String code2 = type + code;
            Intrinsics.checkNotNullParameter(code2, "code");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(desc, "desc");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("code", code2);
                jSONObject.put("msg", msg);
                jSONObject.put(SocialConstants.PARAM_APP_DESC, desc);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            String error = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(error, "jsonObject.toString()");
            LogUtils logUtils = LogUtils.f4252a;
            logUtils.i("WebViewHandler", "WebViewHandler.HandlerObserver.onError: " + error);
            p pVar = this.b;
            v request = this.f4266a;
            pVar.getClass();
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(error, "error");
            if (request.a()) {
                return;
            }
            logUtils.release("HandlerImpl.onFailure: " + error);
            if (request.d == yVar) {
                d dVar = request.e;
                if (dVar != null) {
                    dVar.a();
                }
                request.e = null;
                request.a(error);
            }
        }

        @Override // com.geetest.captcha.b0
        public final void a(boolean z, @NotNull String result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (this.f4266a.a()) {
                return;
            }
            LogUtils.f4252a.i("WebViewHandler", "HandlerObserver.onResult: " + result);
            if (z) {
                this.f4266a.a(y.END);
                p pVar = this.b;
                v request = this.f4266a;
                pVar.getClass();
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(result, "result");
                if (request.a()) {
                    return;
                }
                d dVar = request.e;
                if (dVar != null) {
                    dVar.a();
                }
                request.e = null;
                request.a(true, result);
                return;
            }
            this.f4266a.a(y.FLOWING);
            p pVar2 = this.b;
            v request2 = this.f4266a;
            pVar2.getClass();
            Intrinsics.checkNotNullParameter(request2, "request");
            Intrinsics.checkNotNullParameter(result, "result");
            if (request2.a()) {
                return;
            }
            request2.a(false, result);
        }
    }
}
