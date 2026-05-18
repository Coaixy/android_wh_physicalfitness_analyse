package com.kwad.sdk.api.loader;

import android.app.Application;
import com.yfanads.android.qapp.Val;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    public static Application Hz() {
        try {
            return (Application) Class.forName(Val.AT).getMethod("currentApplication", null).invoke(null, null);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
