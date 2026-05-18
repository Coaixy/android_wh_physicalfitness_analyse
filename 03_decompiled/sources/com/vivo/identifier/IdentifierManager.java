package com.vivo.identifier;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class IdentifierManager {
    public static native String getAAID(Context context);

    public static native String getAAID(Context context, String str);

    public static native String getOAID(Context context);

    public static native String getOAIDStatus(Context context);

    public static native String getVAID(Context context);

    public static native String getVAID(Context context, String str);

    public static native boolean isSupported(Context context);

    public static native boolean setDebuggable(boolean z);
}
