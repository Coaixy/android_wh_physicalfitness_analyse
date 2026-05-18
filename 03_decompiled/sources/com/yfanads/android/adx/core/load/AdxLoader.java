package com.yfanads.android.adx.core.load;

import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.acse.ottn.p3;
import com.getui.gtc.dyc.b.b;
import com.yfanads.android.adx.AdxSDK;
import com.yfanads.android.adx.AdxSdkConfig;
import com.yfanads.android.adx.api.IAdxSDK;
import com.yfanads.android.adx.core.annotate.AdSdkDynamicApi;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class AdxLoader {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final AtomicBoolean JR;
    private IAdxSDK alt;
    private Context mContext;

    public static class LoaderHold {
        private static final AdxLoader INSTANCE = new AdxLoader();

        private LoaderHold() {
        }
    }

    private void checkInitSDK(Context context) {
        AtomicBoolean atomicBoolean = AdxSDK.sHasInit;
        if (atomicBoolean.get()) {
            return;
        }
        synchronized (AdxLoader.class) {
            try {
                if (!atomicBoolean.get()) {
                    AdxSDK.init(context, AdxSdkConfig.create(SPManager.getString(context, b.f4721a)));
                }
            } finally {
            }
        }
    }

    public static AdxLoader get() {
        return LoaderHold.INSTANCE;
    }

    @NonNull
    @MainThread
    public static synchronized IAdxSDK load(ClassLoader classLoader) {
        IAdxSDK iAdxSDK;
        synchronized (AdxLoader.class) {
            try {
                Object invoke = Class.forName(((AdSdkDynamicApi) IAdxSDK.class.getAnnotation(AdSdkDynamicApi.class)).value(), true, classLoader).getDeclaredMethod(p3.f, null).invoke(null, null);
                if (invoke == null) {
                    throw new RuntimeException("Can not get sdk form " + classLoader);
                }
                iAdxSDK = (IAdxSDK) invoke;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return iAdxSDK;
    }

    public IAdxSDK init(Context context, ClassLoader classLoader) {
        if (!this.JR.get()) {
            this.mContext = context.getApplicationContext();
            this.alt = load(classLoader);
            this.JR.set(true);
        }
        return this.alt;
    }

    @MainThread
    public <T> T newInstance(Class<T> cls) {
        checkInitSDK(this.mContext);
        return (T) this.alt.newInstance(cls);
    }

    private AdxLoader() {
        this.JR = new AtomicBoolean(false);
    }
}
