package com.kwad.components.core.innerEc;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.components.core.innerEc.a.k;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.offline.api.adInnerEc.login.IAdInnerEcLoginBindListener;
import com.kwad.components.offline.api.adInnerEc.login.InnerEcLoginResponse;
import com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcExternalModule;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ai;
import com.kwad.sdk.utils.bz;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e {
    private static volatile e Sf;
    private static final AtomicBoolean Sh = new AtomicBoolean(false);
    private static final AtomicBoolean Si = new AtomicBoolean(false);
    private static final AtomicBoolean Sj = new AtomicBoolean(false);
    private IAdInnerEcExternalModule Sg;
    private final String TAG = "InnerEcLoginManager";
    private InnerEcUserLoginBindInfo Sk = new InnerEcUserLoginBindInfo();

    public static void b(String str, c cVar, String str2) {
        new d().a(str, cVar, str2);
    }

    private long getExpire() {
        return this.Sk.expire;
    }

    private void init() {
        AtomicBoolean atomicBoolean = Sh;
        if (atomicBoolean.get() || Sj.get()) {
            return;
        }
        AtomicBoolean atomicBoolean2 = Si;
        if (!atomicBoolean2.get()) {
            if (bz.aD(((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getApiVersion(), "4.10.30")) {
                try {
                    com.kwad.sdk.service.c.putComponentProxy(Class.forName("com.kwad.auth.login.KwadRouteHandlerActivity"), RouteHandlerActivityProxy.class);
                } catch (Throwable unused) {
                    Sj.set(true);
                    return;
                }
            } else {
                try {
                    com.kwad.sdk.service.c.putComponentProxy(Class.forName("com.kwai.auth.login.kwailogin.applogin.RouteHandlerActivity"), RouteHandlerActivityProxy.class);
                } catch (Throwable unused2) {
                    Sj.set(true);
                    return;
                }
            }
            atomicBoolean2.set(true);
        }
        com.kwad.components.core.offline.a.a.a aVar = (com.kwad.components.core.offline.a.a.a) com.kwad.sdk.components.d.f(com.kwad.components.core.offline.a.a.a.class);
        if (aVar == null || !aVar.tq()) {
            return;
        }
        Context context = ServiceProvider.getContext();
        com.kwad.sdk.core.d.c.w("InnerEcLoginManager", "getApp: " + context);
        context.getApplicationContext();
        IAdInnerEcExternalModule tr = aVar.tr();
        this.Sg = tr;
        if (tr != null) {
            atomicBoolean.set(true);
            qT();
        }
    }

    public static boolean isReady() {
        return Sh.get();
    }

    public static e qR() {
        if (Sf == null) {
            synchronized (e.class) {
                try {
                    if (Sf == null) {
                        Sf = new e();
                    }
                } finally {
                }
            }
        }
        if (!Sh.get()) {
            Sf.init();
        }
        return Sf;
    }

    private boolean qT() {
        try {
            String f = ai.f(ServiceProvider.getContext(), true);
            if (!TextUtils.isEmpty(f)) {
                InnerEcUserLoginBindInfo innerEcUserLoginBindInfo = new InnerEcUserLoginBindInfo();
                innerEcUserLoginBindInfo.parseJson(new JSONObject(f));
                this.Sk = innerEcUserLoginBindInfo;
            }
            return true;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
            return false;
        }
    }

    public final void a(Activity activity, IAdInnerEcLoginBindListener iAdInnerEcLoginBindListener, String str) {
        com.kwad.sdk.core.d.c.i("InnerEcLoginManager", "click start");
        if (!Sh.get()) {
            iAdInnerEcLoginBindListener.onFailed(-1, "adInnerEcExternalModule is null", 2);
            return;
        }
        IAdInnerEcExternalModule iAdInnerEcExternalModule = this.Sg;
        if (iAdInnerEcExternalModule == null) {
            iAdInnerEcLoginBindListener.onFailed(-1, "adInnerEcExternalModule is null", 2);
        } else {
            iAdInnerEcExternalModule.startLoginAuth(activity, iAdInnerEcLoginBindListener, str);
        }
    }

    @Nullable
    public final String getServiceToken() {
        return this.Sk.serviceToken;
    }

    @Nullable
    public final String getSid() {
        return this.Sk.sid;
    }

    public final long getUserId() {
        return this.Sk.userId;
    }

    public final String qQ() {
        return this.Sk.userName;
    }

    public final boolean qS() {
        if (Sh.get() && !ai.UW()) {
            return (!ai.UV() || qT()) && getExpire() > 0 && !TextUtils.isEmpty(getServiceToken()) && !TextUtils.isEmpty(getSid()) && getUserId() > 0 && System.currentTimeMillis() < getExpire();
        }
        return false;
    }

    public final void b(InnerEcUserLoginBindInfo innerEcUserLoginBindInfo) {
        if (innerEcUserLoginBindInfo != null) {
            this.Sk = innerEcUserLoginBindInfo;
            ai.c(ServiceProvider.getContext(), innerEcUserLoginBindInfo.toJson().toString(), false);
        }
    }

    public static void a(Context context, AdTemplate adTemplate, k kVar) {
        if (!Sh.get()) {
            kVar.k(2002, "not login");
            return;
        }
        String KM = com.kwad.sdk.core.config.e.KM();
        if (TextUtils.isEmpty(KM)) {
            kVar.k(2003, "getClosureH5AuthUrl is null");
        } else {
            AdWebViewActivityProxy.launch(context, new AdWebViewActivityProxy.a.C0726a().aX(com.kwad.sdk.core.response.b.b.dh(adTemplate)).aY(KM).aU(adTemplate).bl(3).b(kVar).tZ());
        }
    }

    public final void a(InnerEcLoginResponse innerEcLoginResponse, Activity activity) {
        if (!Sh.get()) {
            activity.finish();
            return;
        }
        IAdInnerEcExternalModule iAdInnerEcExternalModule = this.Sg;
        if (iAdInnerEcExternalModule == null) {
            activity.finish();
        } else {
            iAdInnerEcExternalModule.handleLoginResponse(innerEcLoginResponse, activity);
        }
    }
}
