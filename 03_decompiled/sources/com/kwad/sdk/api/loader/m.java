package com.kwad.sdk.api.loader;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.kwad.sdk.api.core.IKsAdSDK;
import com.kwad.sdk.api.loader.g;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class m {
    private final String aHJ;
    private final String aHK;
    private final String aHL;
    private Resources aHM;
    private ClassLoader aHN;
    private IKsAdSDK aHO;

    private m(String str, String str2, String str3) {
        this.aHJ = str;
        this.aHK = str2;
        this.aHL = str3;
    }

    private void HC() {
        if (TextUtils.isEmpty(this.aHJ)) {
            throw new RuntimeException("mApk is null");
        }
        File file = new File(this.aHJ);
        if (!file.isFile() || !file.exists()) {
            throw new RuntimeException("mApk not a file");
        }
    }

    public static synchronized m a(Context context, ClassLoader classLoader, String str) {
        m b;
        synchronized (m.class) {
            try {
                b = b(context, classLoader, j.y(context, str), j.z(context, str), j.A(context, str));
            } catch (Throwable th) {
                com.kwad.sdk.api.c.t(th);
                return null;
            }
        }
        return b;
    }

    public static m b(Context context, ClassLoader classLoader, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("mApk is null");
        }
        File file = new File(str);
        if (!file.exists() || !file.isFile()) {
            throw new RuntimeException("mApk not a file");
        }
        try {
            if (Build.VERSION.SDK_INT >= 34 && context != null && context.getApplicationInfo().targetSdkVersion >= 34) {
                file.setReadOnly();
            }
        } catch (Throwable unused) {
        }
        m mVar = new m(str, str2, str3);
        mVar.a(context, classLoader);
        return mVar;
    }

    public final Resources HA() {
        return this.aHM;
    }

    public final IKsAdSDK HB() {
        return this.aHO;
    }

    public final ClassLoader getClassLoader() {
        return this.aHN;
    }

    public final String toString() {
        return "ExternalPackage{mApk='" + this.aHJ + "', mDexDir='" + this.aHK + "', mNativeLibDir='" + this.aHL + "', mResource=" + this.aHM + ", mClassLoader=" + this.aHN + ", mKsSdk=" + this.aHO + '}';
    }

    private void a(Context context, ClassLoader classLoader) {
        HC();
        Resources a2 = w.a(context, context.getResources(), this.aHJ);
        ClassLoader a3 = g.a(context, classLoader, this.aHJ, this.aHK, this.aHL);
        IKsAdSDK a4 = Loader.a(a3);
        this.aHM = a2;
        this.aHN = a3;
        this.aHO = a4;
        if (a4.getClass().getClassLoader() instanceof g.a) {
            int sDKType = a4.getSDKType();
            if (sDKType == 1) {
                return;
            }
            throw new RuntimeException("sdkType error apiType: 1 , sdkType:" + sDKType);
        }
        throw new RuntimeException("classLoader is not expect dynamic classloader:");
    }
}
