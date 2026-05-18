package com.geetest.captcha;

import android.content.Context;
import com.geetest.captcha.utils.LogUtils;
import com.geetest.captcha.y;
import com.tencent.open.SocialConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class u extends p {
    @Override // com.geetest.captcha.o
    public final int a() {
        return 1;
    }

    @Override // com.geetest.captcha.o
    public final void a(@NotNull v request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (request.a()) {
            return;
        }
        LogUtils.f4252a.release("Step: PreLoadHandler.handler");
        request.a(y.a.FLOWING);
        a webViewObserver = new a(request, this);
        Context context = request.f4256a;
        c dataBean = request.b;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataBean, "dataBean");
        Intrinsics.checkNotNullParameter(webViewObserver, "webViewObserver");
        d dVar = request.e;
        if (dVar != null) {
            dVar.a(context, dataBean, webViewObserver);
        }
    }

    public static final class a implements b0 {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final v f4251a;

        @NotNull
        public final p b;

        public a(@NotNull v request, @NotNull p handler) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(handler, "handler");
            this.f4251a = request;
            this.b = handler;
        }

        @Override // com.geetest.captcha.b0
        public final void a() {
            p pVar;
            if (this.f4251a.a()) {
                return;
            }
            LogUtils.f4252a.i("PreLoadHandler", "HandlerObserver.onCallReady");
            this.f4251a.a(y.a.SUCCESS);
            v vVar = this.f4251a;
            y yVar = vVar.d;
            if (yVar == y.NONE || yVar != y.FLOWING || (pVar = this.b.f4248a) == null) {
                return;
            }
            pVar.b(vVar);
        }

        @Override // com.geetest.captcha.b0
        public final void b() {
            if (this.f4251a.a()) {
                return;
            }
            LogUtils.f4252a.i("PreLoadHandler", "PreLoadHandler.HandlerObserver.onClose");
        }

        @Override // com.geetest.captcha.b0
        public final void a(@NotNull String error) {
            p pVar;
            Intrinsics.checkNotNullParameter(error, "error");
            if (this.f4251a.a()) {
                return;
            }
            LogUtils logUtils = LogUtils.f4252a;
            logUtils.i("PreLoadHandler", "PreLoadHandler.HandlerObserver.onWebError: " + error);
            this.f4251a.a(y.a.FAIL);
            logUtils.release(error);
            v vVar = this.f4251a;
            y yVar = vVar.d;
            if (yVar == y.NONE || yVar != y.FLOWING || (pVar = this.b.f4248a) == null) {
                return;
            }
            pVar.b(vVar);
        }

        @Override // com.geetest.captcha.b0
        public final void a(@NotNull String code, @NotNull String msg, @NotNull JSONObject desc) {
            p pVar;
            Intrinsics.checkNotNullParameter(code, "errorCode");
            Intrinsics.checkNotNullParameter(msg, "errorMsg");
            Intrinsics.checkNotNullParameter(desc, "errorDesc");
            if (this.f4251a.a()) {
                return;
            }
            this.f4251a.a(y.a.FAIL);
            String type = this.f4251a.c.getType();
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
            String jSONObject2 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "jsonObject.toString()");
            LogUtils.f4252a.i("PreLoadHandler", "PreLoadHandler.HandlerObserver.onError: " + jSONObject2);
            v vVar = this.f4251a;
            y yVar = vVar.d;
            if (yVar == y.NONE || yVar != y.FLOWING || (pVar = this.b.f4248a) == null) {
                return;
            }
            pVar.b(vVar);
        }

        @Override // com.geetest.captcha.b0
        public final void a(boolean z, @NotNull String result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (this.f4251a.a()) {
                return;
            }
            LogUtils.f4252a.i("PreLoadHandler", "PreLoadHandler.HandlerObserver.onResult: " + result);
            this.f4251a.a(y.a.FAIL);
        }
    }
}
