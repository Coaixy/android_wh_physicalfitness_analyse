package com.geetest.captcha;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.Pair;
import com.geetest.captcha.l;
import com.geetest.captcha.utils.LogUtils;
import com.geetest.captcha.y;
import com.huawei.hms.ads.gh;
import com.tencent.open.SocialConstants;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class GTCaptcha4Client implements NoProguard {

    /* renamed from: a, reason: collision with root package name */
    public final l f4232a;

    public interface OnDialogShowListener extends NoProguard {
        void actionAfterDialogShow(Dialog dialog);

        void actionBeforeDialogShow(Dialog dialog);

        void onDialogFocusChanged(Dialog dialog, boolean z);
    }

    public interface OnFailureListener extends NoProguard {
        void onFailure(String str);
    }

    public interface OnSuccessListener extends NoProguard {
        void onSuccess(boolean z, String str);
    }

    public interface OnWebViewShowListener extends NoProguard {
        void onWebViewShow();
    }

    private GTCaptcha4Client(Context context) {
        this.f4232a = new l(context);
    }

    public static GTCaptcha4Client getClient(Context context) {
        return new GTCaptcha4Client(context);
    }

    public static String getVersion() {
        return "1.8.10";
    }

    public static Pair<Boolean, String> isSupportWebView(Context context) {
        return l.b.a(context);
    }

    public GTCaptcha4Client addOnFailureListener(OnFailureListener listener) {
        l lVar = this.f4232a;
        lVar.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        lVar.c = listener;
        return this;
    }

    public GTCaptcha4Client addOnSuccessListener(OnSuccessListener response) {
        l lVar = this.f4232a;
        lVar.getClass();
        Intrinsics.checkNotNullParameter(response, "response");
        lVar.b = response;
        return this;
    }

    public GTCaptcha4Client addOnWebViewShowListener(OnWebViewShowListener webViewShowListener) {
        l lVar = this.f4232a;
        lVar.getClass();
        Intrinsics.checkNotNullParameter(webViewShowListener, "webViewShowListener");
        lVar.d = webViewShowListener;
        return this;
    }

    public void cancel() {
        l lVar = this.f4232a;
        lVar.getClass();
        if (System.currentTimeMillis() - l.e < 1000) {
            LogUtils.f4252a.release("The interval between the two cancel is at least 1 second.");
            return;
        }
        a aVar = lVar.f4245a;
        v vVar = aVar.g;
        v vVar2 = null;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("request");
            vVar = null;
        }
        if (vVar.a()) {
            return;
        }
        v vVar3 = aVar.g;
        if (vVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("request");
            vVar3 = null;
        }
        vVar3.a(y.FAIL);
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
        LogUtils.f4252a.release("Controller: " + jSONObject2);
        v vVar4 = aVar.g;
        if (vVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("request");
            vVar4 = null;
        }
        d dVar = vVar4.e;
        if (dVar != null) {
            dVar.a();
        }
        vVar4.e = null;
        v vVar5 = aVar.g;
        if (vVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("request");
        } else {
            vVar2 = vVar5;
        }
        vVar2.a(jSONObject2);
    }

    public void configurationChanged() {
        k kVar;
        a aVar = this.f4232a.f4245a;
        aVar.getClass();
        try {
            v vVar = aVar.g;
            if (vVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("request");
                vVar = null;
            }
            d dVar = vVar.e;
            if (dVar == null || (kVar = dVar.f4239a) == null) {
                return;
            }
            kVar.a();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void destroy() {
        this.f4232a.getClass();
        LogUtils.f4252a.destroy();
    }

    public GTCaptcha4Client init(String str) {
        this.f4232a.a(str, null);
        return this;
    }

    public void setLogEnable(boolean z) {
        this.f4232a.getClass();
        LogUtils.f4252a.setReleaseLog(z);
    }

    public GTCaptcha4Client verifyWithCaptcha() {
        l lVar = this.f4232a;
        lVar.getClass();
        if (System.currentTimeMillis() - l.e < 1000) {
            LogUtils.f4252a.release("The interval between the two captcha is at least 1 second.");
        } else {
            l.e = System.currentTimeMillis();
            a aVar = lVar.f4245a;
            OnSuccessListener onSuccessListener = lVar.b;
            aVar.c = onSuccessListener;
            OnFailureListener onFailureListener = lVar.c;
            aVar.d = onFailureListener;
            aVar.e = lVar.d;
            Context context = aVar.f4235a;
            if (onFailureListener == null) {
                throw new IllegalArgumentException("The OnFailureListener object cannot be null.".toString());
            }
            if (onSuccessListener == null) {
                String code = y.FLOWING.getType() + h.PARAM.getType() + gh.Code;
                String msg = i.e;
                JSONObject desc = new JSONObject();
                desc.put("description", "The GTC4SessionResponse object cannot be null");
                Unit unit = Unit.INSTANCE;
                Intrinsics.checkNotNullParameter(code, "code");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(desc, "desc");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", code);
                    jSONObject.put("msg", msg);
                    jSONObject.put(SocialConstants.PARAM_APP_DESC, desc);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                String jSONObject2 = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "jsonObject.toString()");
                LogUtils.f4252a.release(jSONObject2);
                OnFailureListener onFailureListener2 = aVar.d;
                if (onFailureListener2 != null) {
                    onFailureListener2.onFailure(jSONObject2);
                }
            } else if (context == null) {
                String code2 = y.FLOWING.getType() + h.PARAM.getType() + "71";
                String msg2 = i.e;
                JSONObject desc2 = new JSONObject();
                desc2.put("description", "The context parameter should not be null");
                Unit unit2 = Unit.INSTANCE;
                Intrinsics.checkNotNullParameter(code2, "code");
                Intrinsics.checkNotNullParameter(msg2, "msg");
                Intrinsics.checkNotNullParameter(desc2, "desc");
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("code", code2);
                    jSONObject3.put("msg", msg2);
                    jSONObject3.put(SocialConstants.PARAM_APP_DESC, desc2);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                String jSONObject4 = jSONObject3.toString();
                Intrinsics.checkNotNullExpressionValue(jSONObject4, "jsonObject.toString()");
                LogUtils.f4252a.release(jSONObject4);
                OnFailureListener onFailureListener3 = aVar.d;
                if (onFailureListener3 != null) {
                    onFailureListener3.onFailure(jSONObject4);
                }
            } else if (context instanceof Activity) {
                String str = aVar.b;
                v vVar = null;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appId");
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    String code3 = y.FLOWING.getType() + h.PARAM.getType() + "74";
                    String msg3 = i.e;
                    JSONObject desc3 = new JSONObject();
                    desc3.put("description", "The 'AppId' parameter should not be null");
                    Unit unit3 = Unit.INSTANCE;
                    Intrinsics.checkNotNullParameter(code3, "code");
                    Intrinsics.checkNotNullParameter(msg3, "msg");
                    Intrinsics.checkNotNullParameter(desc3, "desc");
                    JSONObject jSONObject5 = new JSONObject();
                    try {
                        jSONObject5.put("code", code3);
                        jSONObject5.put("msg", msg3);
                        jSONObject5.put(SocialConstants.PARAM_APP_DESC, desc3);
                    } catch (JSONException e3) {
                        e3.printStackTrace();
                    }
                    String jSONObject6 = jSONObject5.toString();
                    Intrinsics.checkNotNullExpressionValue(jSONObject6, "jsonObject.toString()");
                    LogUtils.f4252a.release(jSONObject6);
                    OnFailureListener onFailureListener4 = aVar.d;
                    if (onFailureListener4 != null) {
                        onFailureListener4.onFailure(jSONObject6);
                    }
                } else {
                    v vVar2 = aVar.g;
                    if (vVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("request");
                        vVar2 = null;
                    }
                    y.a aVar2 = vVar2.c;
                    y.a aVar3 = y.a.NONE;
                    if (aVar2 != aVar3) {
                        v vVar3 = aVar.g;
                        if (vVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("request");
                            vVar3 = null;
                        }
                        if (vVar3.d == y.NONE) {
                            v vVar4 = aVar.g;
                            if (vVar4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("request");
                                vVar4 = null;
                            }
                            vVar4.a(y.FLOWING);
                            v vVar5 = aVar.g;
                            if (vVar5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("request");
                                vVar5 = null;
                            }
                            vVar5.f = aVar.c;
                            v vVar6 = aVar.g;
                            if (vVar6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("request");
                                vVar6 = null;
                            }
                            vVar6.g = aVar.d;
                            v vVar7 = aVar.g;
                            if (vVar7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("request");
                                vVar7 = null;
                            }
                            vVar7.h = aVar.e;
                            z zVar = aVar.i;
                            if (zVar == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("webViewHandler");
                                zVar = null;
                            }
                            v vVar8 = aVar.g;
                            if (vVar8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("request");
                            } else {
                                vVar = vVar8;
                            }
                            zVar.b(vVar);
                        }
                    }
                    aVar.i = new z();
                    Context context2 = aVar.f4235a;
                    String captchaId = aVar.b;
                    if (captchaId == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("appId");
                        captchaId = null;
                    }
                    GTCaptcha4Config gTCaptcha4Config = aVar.f;
                    Intrinsics.checkNotNullParameter(captchaId, "captchaId");
                    c cVar = new c();
                    cVar.f4238a = captchaId;
                    if (gTCaptcha4Config != null) {
                        cVar.c = gTCaptcha4Config.isDebug();
                        String html = gTCaptcha4Config.getHtml();
                        Intrinsics.checkNotNullExpressionValue(html, "it.html");
                        cVar.b = html;
                        cVar.d = gTCaptcha4Config.getLanguage();
                        cVar.e = gTCaptcha4Config.getApiServers();
                        cVar.f = gTCaptcha4Config.getStaticServers();
                        cVar.h = gTCaptcha4Config.isCanceledOnTouchOutside();
                        cVar.i = gTCaptcha4Config.isGTC4ViewHidden();
                        cVar.g = gTCaptcha4Config.getParams();
                        cVar.j = gTCaptcha4Config.getTimeOut();
                        cVar.k = gTCaptcha4Config.getBackgroundColor();
                        cVar.l = gTCaptcha4Config.getDialogStyle();
                        cVar.m = gTCaptcha4Config.isUseResDisplayMetrics();
                    }
                    if (StringsKt.isBlank(cVar.b)) {
                        cVar.b = "file:///android_asset/gt4-index.html";
                    }
                    v vVar9 = new v(context2, cVar);
                    aVar.g = vVar9;
                    vVar9.a(aVar3);
                    v vVar10 = aVar.g;
                    if (vVar10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("request");
                        vVar10 = null;
                    }
                    vVar10.a(y.FLOWING);
                    v vVar11 = aVar.g;
                    if (vVar11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("request");
                        vVar11 = null;
                    }
                    GTCaptcha4Config gTCaptcha4Config2 = aVar.f;
                    vVar11.e = new d(gTCaptcha4Config2 != null ? gTCaptcha4Config2.getDialogShowListener() : null);
                    v vVar12 = aVar.g;
                    if (vVar12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("request");
                        vVar12 = null;
                    }
                    vVar12.f = aVar.c;
                    v vVar13 = aVar.g;
                    if (vVar13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("request");
                        vVar13 = null;
                    }
                    vVar13.g = aVar.d;
                    v vVar14 = aVar.g;
                    if (vVar14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("request");
                        vVar14 = null;
                    }
                    vVar14.h = aVar.e;
                    z zVar2 = aVar.i;
                    if (zVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("webViewHandler");
                        zVar2 = null;
                    }
                    v vVar15 = aVar.g;
                    if (vVar15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("request");
                    } else {
                        vVar = vVar15;
                    }
                    zVar2.b(vVar);
                }
            } else {
                String code4 = y.FLOWING.getType() + h.PARAM.getType() + "72";
                String msg4 = i.e;
                JSONObject desc4 = new JSONObject();
                desc4.put("description", "The context must be an 'Activity' object");
                Unit unit4 = Unit.INSTANCE;
                Intrinsics.checkNotNullParameter(code4, "code");
                Intrinsics.checkNotNullParameter(msg4, "msg");
                Intrinsics.checkNotNullParameter(desc4, "desc");
                JSONObject jSONObject7 = new JSONObject();
                try {
                    jSONObject7.put("code", code4);
                    jSONObject7.put("msg", msg4);
                    jSONObject7.put(SocialConstants.PARAM_APP_DESC, desc4);
                } catch (JSONException e4) {
                    e4.printStackTrace();
                }
                String jSONObject8 = jSONObject7.toString();
                Intrinsics.checkNotNullExpressionValue(jSONObject8, "jsonObject.toString()");
                LogUtils.f4252a.release(jSONObject8);
                OnFailureListener onFailureListener5 = aVar.d;
                if (onFailureListener5 != null) {
                    onFailureListener5.onFailure(jSONObject8);
                }
            }
        }
        return this;
    }

    public GTCaptcha4Client init(String str, GTCaptcha4Config gTCaptcha4Config) {
        this.f4232a.a(str, gTCaptcha4Config);
        return this;
    }

    public void configurationChanged(Configuration configuration) {
        k kVar;
        a aVar = this.f4232a.f4245a;
        aVar.getClass();
        try {
            v vVar = aVar.g;
            if (vVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("request");
                vVar = null;
            }
            d dVar = vVar.e;
            if (dVar == null || (kVar = dVar.f4239a) == null) {
                return;
            }
            kVar.a();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
