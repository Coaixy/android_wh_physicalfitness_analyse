package com.kwad.sdk.utils;

import android.content.Context;
import android.os.Process;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class AbiUtil {
    private static Abi bnd;

    public enum Abi {
        UNKNOWN,
        ARMEABI_V7A,
        ARM64_V8A
    }

    public static String cJ(Context context) {
        return isArm64(context) ? "arm64-v8a" : "armeabi-v7a";
    }

    private static Abi cK(Context context) {
        Abi abi = bnd;
        if (abi != null) {
            return abi;
        }
        Abi abi2 = Process.is64Bit() ? Abi.ARM64_V8A : Abi.ARMEABI_V7A;
        bnd = abi2;
        return abi2;
    }

    public static boolean isArm64(Context context) {
        return cK(context) == Abi.ARM64_V8A;
    }
}
