package com.kwad.sdk.wrapper;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ab;
import com.yfanads.android.qapp.Val;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class m {
    private static Application bta;

    public static void E(Context context, boolean z) {
        try {
            context.getSharedPreferences("kssdk_api_pref", 0).edit().putBoolean("useContextClassLoader", z).apply();
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTrace(th);
        }
    }

    private static boolean XO() {
        if (f.XH().We()) {
            return true;
        }
        ServiceProvider.reportSdkCaughtException(new RuntimeException("please init KSPlugin"));
        return false;
    }

    public static Application XP() {
        XO();
        Application XQ = XQ();
        if (j.XM()) {
            bta = (Application) j.wrapContextIfNeed(XQ);
        }
        return bta;
    }

    private static Application XQ() {
        Application application = bta;
        if (application != null) {
            return application;
        }
        Context TU = ServiceProvider.TU();
        if (TU instanceof Application) {
            Application application2 = (Application) TU;
            bta = application2;
            return application2;
        }
        Context applicationContext = TU.getApplicationContext();
        if (applicationContext instanceof Application) {
            Application application3 = (Application) applicationContext;
            bta = application3;
            return application3;
        }
        Context eI = bd(applicationContext) ? j.eI(applicationContext) : k.bd(applicationContext) ? k.eI(applicationContext) : TU.getApplicationContext();
        if (eI instanceof Application) {
            bta = (Application) eI;
        } else {
            Application application4 = com.kwad.sdk.core.c.b.LQ().getApplication();
            if (application4 != null) {
                bta = application4;
            } else if (eI instanceof ContextWrapper) {
                Context baseContext = ((ContextWrapper) eI).getBaseContext();
                if (baseContext != null) {
                    baseContext = baseContext.getApplicationContext();
                }
                if (baseContext instanceof Application) {
                    bta = (Application) baseContext;
                }
            }
        }
        if (bta == null) {
            bta = XR();
        }
        Application eN = eN(bta);
        bta = eN;
        return eN;
    }

    private static Application XR() {
        Application application = (Application) ab.a(Val.AT, "currentApplication", new Object[0]);
        return application != null ? application : (Application) ab.a("android.app.AppGlobals", "getInitialApplication", new Object[0]);
    }

    public static boolean XS() {
        return ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).Ft() || f.XH().XI();
    }

    public static View a(Context context, @LayoutRes int i, @Nullable ViewGroup viewGroup, boolean z) {
        LayoutInflater layoutInflater;
        try {
            layoutInflater = eQ(context);
            try {
                return layoutInflater.inflate(i, viewGroup, z);
            } catch (RuntimeException e) {
                e = e;
                throw WrapperException.createFromInflater(layoutInflater, e);
            }
        } catch (RuntimeException e2) {
            e = e2;
            layoutInflater = null;
        }
    }

    private static Context bb(Context context) {
        return context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : context;
    }

    private static boolean bd(Context context) {
        return context instanceof b;
    }

    public static void d(Application application) {
        if (bta == null) {
            bta = application;
        }
    }

    @NonNull
    private static Context eK(Context context) {
        if (j.XM() && !bd(context)) {
            ServiceProvider.reportSdkCaughtException(new RuntimeException("expect KSContext in external --context:" + context.getClass().getName() + "--initFinish:" + ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).Fw()));
        } else if (!j.XM() && !k.bd(context)) {
            ServiceProvider.reportSdkCaughtException(new RuntimeException("expect ResContext in external --context:" + context.getClass().getName() + "--initFinish:" + ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).Fw()));
        }
        return context;
    }

    @NonNull
    public static Context eL(Context context) {
        if (XO() && XS() && !eO(context)) {
            return eM(bd(context) ? j.eH(context) : k.unwrapContextIfNeed(context));
        }
        return context;
    }

    private static Context eM(Context context) {
        if (k.bd(context) || (context instanceof b)) {
            ServiceProvider.reportSdkCaughtException(new RuntimeException("expect normalContext --context:" + context.getClass().getName() + "--initFinish:" + ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).Fw()));
        }
        return context;
    }

    private static Application eN(Context context) {
        if (context instanceof Application) {
            return (Application) context;
        }
        ServiceProvider.reportSdkCaughtException(new RuntimeException("expect normalContext --context:" + context.getClass().getName() + "--initFinish:" + ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).Fw() + "--isExternal:" + ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).Ft() + "--isInnerDex:" + f.XH().XI()));
        return null;
    }

    public static boolean eO(Context context) {
        return (bd(context) || k.bd(context)) ? false : true;
    }

    public static Context eP(Context context) {
        try {
            if (k.bd(context)) {
                context = k.bc(context);
            }
            if (context instanceof b) {
                context = ((b) context).getDelegatedContext();
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        if (eO(context)) {
            return context;
        }
        for (int i = 0; i < 5; i++) {
            if (k.bd(context)) {
                context = k.bc(context);
            }
            if (context instanceof b) {
                context = ((b) context).getDelegatedContext();
            }
            if (eO(context)) {
                return context;
            }
        }
        return context;
    }

    public static LayoutInflater eQ(Context context) {
        Context wrapContextIfNeed = wrapContextIfNeed(context);
        if (!k.bd(wrapContextIfNeed)) {
            return LayoutInflater.from(wrapContextIfNeed);
        }
        LayoutInflater from = LayoutInflater.from(wrapContextIfNeed);
        a(from);
        return from;
    }

    @Nullable
    public static Activity getActivityFromContext(@Nullable Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        Context eL = eL(context);
        if (eL instanceof Activity) {
            return (Activity) eL;
        }
        com.kwad.sdk.core.c.b.LQ();
        return com.kwad.sdk.core.c.b.getCurrentActivity();
    }

    public static int getThemeResId(Context context) {
        if (!(context instanceof ContextThemeWrapper)) {
            if (context instanceof androidx.appcompat.view.ContextThemeWrapper) {
                return ((androidx.appcompat.view.ContextThemeWrapper) context).getThemeResId();
            }
            return 0;
        }
        Object a2 = ab.a((Object) context, "android.view.ContextThemeWrapper", "getThemeResId");
        if (a2 != null) {
            return ((Integer) a2).intValue();
        }
        return 0;
    }

    public static View inflate(Context context, @LayoutRes int i, @Nullable ViewGroup viewGroup) {
        LayoutInflater layoutInflater;
        try {
            layoutInflater = eQ(context);
            try {
                return eQ(context).inflate(i, viewGroup);
            } catch (RuntimeException e) {
                e = e;
                throw WrapperException.createFromInflater(layoutInflater, e);
            }
        } catch (RuntimeException e2) {
            e = e2;
            layoutInflater = null;
        }
    }

    public static void u(Activity activity) {
        k.onDestroy(activity);
    }

    @NonNull
    public static Context wrapContextIfNeed(Context context) {
        if (XO() && XS()) {
            return eK(j.XM() ? j.wrapContextIfNeed(context) : k.wrapContextIfNeed(context));
        }
        return context;
    }

    public static LayoutInflater a(Context context, Context context2) {
        LayoutInflater cloneInContext = LayoutInflater.from(bb(context)).cloneInContext(context2);
        a(cloneInContext);
        return cloneInContext;
    }

    private static void a(LayoutInflater layoutInflater) {
        ab.a(layoutInflater, "mFactory", (Object) null);
        ab.a(layoutInflater, "mFactory2", (Object) null);
    }
}
