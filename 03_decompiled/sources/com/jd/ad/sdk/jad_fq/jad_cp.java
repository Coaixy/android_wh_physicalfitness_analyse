package com.jd.ad.sdk.jad_fq;

import android.app.Application;
import androidx.annotation.Nullable;
import com.jd.ad.sdk.logger.Logger;
import com.yfanads.android.qapp.Val;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_cp {
    public static Application jad_an;

    @Nullable
    public static Application jad_an() {
        Application application = jad_an;
        if (application != null) {
            return application;
        }
        try {
            return (Application) Class.forName(Val.AT).getMethod("currentApplication", null).invoke(null, null);
        } catch (Exception e) {
            Logger.w("get application error: ", e.getMessage());
            try {
                return (Application) Class.forName("android.app.AppGlobals").getMethod("getInitialApplication", null).invoke(null, null);
            } catch (Exception e2) {
                Logger.w("get application error: ", e2.getMessage());
                return null;
            }
        }
    }
}
