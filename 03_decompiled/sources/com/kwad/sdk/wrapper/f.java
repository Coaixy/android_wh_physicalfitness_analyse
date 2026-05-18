package com.kwad.sdk.wrapper;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.acse.ottn.p3;
import com.kwad.sdk.api.core.IKsAdSDK;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ab;
import com.kwad.sdk.utils.w;
import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class f {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private Resources aDi;
    private Resources bsK;
    private i bsL;
    private boolean bsM;
    private ClassLoader bsN;
    private boolean bsO;
    private final AtomicBoolean mHasInit;

    public static class a {
        private static final f bsP = new f(0);
    }

    public /* synthetic */ f(byte b) {
        this();
    }

    private boolean FV() {
        boolean Ft = ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).Ft();
        if (!this.bsO || Ft) {
            return ((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).FV();
        }
        return false;
    }

    private static boolean FW() {
        return ((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).FW();
    }

    public static f XH() {
        return a.bsP;
    }

    private boolean XJ() {
        Context TU = ServiceProvider.TU();
        if (m.eO(TU)) {
            this.aDi = TU.getResources();
            return true;
        }
        ((com.kwad.sdk.service.a.e) ServiceProvider.get(com.kwad.sdk.service.a.e.class)).gatherException(new IllegalArgumentException("KSPlugin unwrapContextIfNeed fail"));
        return false;
    }

    private boolean XK() {
        Context TU;
        Object a2;
        Resources resources;
        try {
            TU = ServiceProvider.TU();
        } catch (Throwable th) {
            ((com.kwad.sdk.service.a.e) ServiceProvider.get(com.kwad.sdk.service.a.e.class)).gatherException(th);
        }
        if (!m.eO(TU)) {
            ((com.kwad.sdk.service.a.e) ServiceProvider.get(com.kwad.sdk.service.a.e.class)).gatherException(new IllegalArgumentException("KSPlugin unwrapContextIfNeed fail"));
            return false;
        }
        Class<?> cls = Class.forName("com.kwad.sdk.api.loader.Loader", false, getClass().getClassLoader());
        Object invoke = cls.getDeclaredMethod(p3.f, null).invoke(null, null);
        for (Field field : cls.getDeclaredFields()) {
            if (field.getType() != IKsAdSDK.class && field.getType() != Context.class && field.getType() != AtomicBoolean.class && (a2 = ab.a(field, invoke)) != null) {
                for (Field field2 : a2.getClass().getDeclaredFields()) {
                    if (field2.getType() == Resources.class) {
                        field2.setAccessible(true);
                        String y = com.kwad.sdk.wrapper.a.y(TU, w.bn(TU));
                        if (TextUtils.isEmpty(y)) {
                            com.kwad.sdk.core.d.c.d("KSDY/KSPlugin", "find dynamicFile failed");
                            resources = null;
                        } else {
                            Resources a3 = com.kwad.library.b.b.b.a(TU, TU.getResources(), y);
                            com.kwad.sdk.core.d.c.d("KSDY/KSPlugin", "use merge res ");
                            resources = a3;
                        }
                        if (resources == null) {
                            resources = (Resources) field2.get(a2);
                        }
                        Resources resources2 = TU.getResources();
                        i iVar = new i(resources, resources2);
                        ab.a(field2, a2, iVar);
                        this.aDi = resources2;
                        this.bsK = resources;
                        this.bsL = iVar;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean We() {
        return this.mHasInit.get();
    }

    public final boolean XI() {
        return this.bsO;
    }

    public final ClassLoader getClassLoader() {
        return this.bsN;
    }

    public final Resources getResources() {
        boolean Ft = ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).Ft();
        com.kwad.sdk.core.d.c.d("KSDY/KSPlugin", "getResources mIsInnerDexMode: " + this.bsO + ", mHostResources: " + this.aDi + ", isExternal: " + Ft);
        return (!this.bsO || Ft) ? this.bsL : this.aDi;
    }

    public final void init() {
        if (this.mHasInit.get()) {
            return;
        }
        try {
            if (((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).Ft()) {
                if (FV() && XK()) {
                    this.bsN = getClass().getClassLoader();
                    j.cK(FW());
                    com.kwad.sdk.core.d.c.d("KSDY/KSPlugin", toString());
                    this.bsM = true;
                } else {
                    this.bsM = false;
                }
            } else if (this.bsO) {
                j.cK(true);
                XJ();
                this.bsN = getClass().getClassLoader();
                this.bsM = true;
            }
        } catch (Throwable th) {
            ((com.kwad.sdk.service.a.e) ServiceProvider.get(com.kwad.sdk.service.a.e.class)).gatherException(th);
        }
        this.mHasInit.set(true);
    }

    @NonNull
    public String toString() {
        return "KSPlugin{mHostResources=" + this.aDi + ", mResResources=" + this.bsK + ", mPluginResources=" + this.bsL + ", mEnable=" + this.bsM + '}';
    }

    private f() {
        this.mHasInit = new AtomicBoolean(false);
        this.bsO = com.kwad.framework.a.a.ayl.booleanValue();
    }
}
