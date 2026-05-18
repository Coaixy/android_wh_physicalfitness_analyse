package com.kwad.sdk.api.loader;

import android.os.Process;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class ac {
    public static String Ew() {
        return is64Bit() ? "arm64-v8a" : "armeabi-v7a";
    }

    public static boolean is64Bit() {
        return Process.is64Bit();
    }
}
