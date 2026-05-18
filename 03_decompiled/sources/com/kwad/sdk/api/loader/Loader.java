package com.kwad.sdk.api.loader;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.acse.ottn.p3;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.api.core.IKsAdSDK;
import com.kwad.sdk.api.core.KSLifecycleObserver;
import com.kwad.sdk.api.core.KsAdSdkDynamicApi;
import com.kwad.sdk.api.proxy.IComponentProxy;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class Loader {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    @SuppressLint({"StaticFieldLeak"})
    private static Context mContext;
    private IKsAdSDK aHP;
    private m aHQ;
    private final AtomicBoolean mHasInit;

    public static class a {
        private static final Loader aHR = new Loader(0);
    }

    public /* synthetic */ Loader(byte b) {
        this();
    }

    private static void C(Context context, String str) {
        j.B(context, str);
    }

    private static void HE() {
        try {
            int Hs = com.kwad.sdk.api.c.Hs();
            if (Hs > 0) {
                try {
                    f.bm(mContext).setDefaultUncaughtExceptionHandler(Thread.getDefaultUncaughtExceptionHandler());
                    Thread.setDefaultUncaughtExceptionHandler(f.bm(mContext));
                    f.bm(mContext).de(Hs);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @NonNull
    @MainThread
    public static synchronized IKsAdSDK a(ClassLoader classLoader) {
        IKsAdSDK iKsAdSDK;
        synchronized (Loader.class) {
            try {
                Object invoke = Class.forName(((KsAdSdkDynamicApi) IKsAdSDK.class.getAnnotation(KsAdSdkDynamicApi.class)).value(), true, classLoader).getDeclaredMethod(p3.f, null).invoke(null, null);
                if (invoke == null) {
                    throw new RuntimeException("Can not get sdk form " + classLoader);
                }
                iKsAdSDK = (IKsAdSDK) invoke;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return iKsAdSDK;
    }

    private boolean bs(Context context) {
        try {
            String bn = i.bn(context);
            String bo = i.bo(context);
            if (TextUtils.isEmpty(bn) && TextUtils.isEmpty(bo)) {
                return false;
            }
            if (!TextUtils.isEmpty(bo) && i.M(bo, bn)) {
                i.s(context, bo);
                C(context, bn);
                i.t(context, "");
                bn = bo;
            }
            return !TextUtils.isEmpty(bn);
        } catch (Throwable th) {
            com.kwad.sdk.api.c.t(th);
            return false;
        }
    }

    private static void bt(Context context) {
        try {
            String bp = i.bp(context);
            boolean b = b.b(context, i.aHu, false);
            if (!TextUtils.isEmpty(bp) && bp.equals(BuildConfig.VERSION_NAME) && !b) {
                return;
            }
            String bn = i.bn(context);
            i.s(context, "");
            i.t(context, "");
            b.a(context, i.aHu, false);
            j.j(j.x(context, bn));
            i.u(context, BuildConfig.VERSION_NAME);
        } catch (Throwable th) {
            com.kwad.sdk.api.c.t(th);
        }
    }

    public static void checkInitSDK(Context context) {
        if (KsAdSDK.sHasInit.get()) {
            return;
        }
        if (context == null) {
            context = KSLifecycleObserver.getInstance().getApplication();
        }
        if (context == null) {
            context = c.Hz();
        }
        KsAdSDK.init(context, SdkConfig.create(b.getString(context, com.getui.gtc.dyc.b.b.f4721a)));
    }

    public static Loader get() {
        return a.aHR;
    }

    public Context getContext() {
        return mContext;
    }

    @MainThread
    public ClassLoader getExternalClassLoader() {
        m mVar = this.aHQ;
        ClassLoader classLoader = mVar != null ? mVar.getClassLoader() : null;
        if (com.kwad.sdk.api.a.aGN.booleanValue()) {
            classLoader = this.aHP.getClass().getClassLoader();
            Objects.toString(classLoader);
        }
        Objects.toString(classLoader);
        return classLoader;
    }

    @MainThread
    public Resources getExternalResource() {
        m mVar = this.aHQ;
        if (mVar != null) {
            return mVar.HA();
        }
        return null;
    }

    public ClassLoader getRealClassLoader() {
        m mVar = this.aHQ;
        return mVar != null ? mVar.getClassLoader() : getClass().getClassLoader();
    }

    public IKsAdSDK init(@NonNull Context context, ClassLoader classLoader) {
        if (this.mHasInit.get()) {
            return this.aHP;
        }
        mContext = context.getApplicationContext();
        bt(context);
        if (bs(context)) {
            this.aHQ = m.a(context, classLoader, i.bn(context));
        }
        boolean booleanValue = com.kwad.sdk.api.a.aGN.booleanValue();
        m mVar = this.aHQ;
        if (mVar == null && booleanValue) {
            ClassLoader initDex = DexLoader.initDex(context, classLoader);
            if (initDex == null) {
                return null;
            }
            initDex.toString();
            this.aHP = a(initDex);
            Objects.toString(this.aHP);
        } else if (mVar == null) {
            IKsAdSDK a2 = a(getClass().getClassLoader());
            this.aHP = a2;
            a2.setIsExternal(false);
        } else {
            IKsAdSDK HB = mVar.HB();
            this.aHP = HB;
            HB.setIsExternal(true);
        }
        com.kwad.sdk.api.c.a(this.aHP);
        if (this.aHQ != null) {
            HE();
        }
        this.mHasInit.set(true);
        return this.aHP;
    }

    public boolean isExternalLoaded() {
        return this.aHQ != null;
    }

    @MainThread
    public <T extends IComponentProxy> T newComponentProxy(Context context, Class<?> cls, Object obj) {
        checkInitSDK(context);
        return (T) this.aHP.newComponentProxy(cls, obj);
    }

    @MainThread
    public <T> T newInstance(Class<T> cls) {
        checkInitSDK(mContext);
        return (T) this.aHP.newInstance(cls);
    }

    public void rest() {
        this.mHasInit.set(false);
        mContext = null;
        this.aHP = null;
        this.aHQ = null;
    }

    private Loader() {
        this.aHQ = null;
        this.mHasInit = new AtomicBoolean(false);
    }
}
