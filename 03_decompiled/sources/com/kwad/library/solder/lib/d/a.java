package com.kwad.library.solder.lib.d;

import android.os.Process;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static String aEW;
    private static String aEX;
    private static final Map<String, String> aEY;

    static {
        HashMap hashMap = new HashMap();
        aEY = hashMap;
        hashMap.put("mips", "mips");
        hashMap.put("mips64", "mips64");
        hashMap.put("x86", "x86");
        hashMap.put("x86_64", "x86_64");
        hashMap.put("arm64", "arm64-v8a");
    }

    public static String Ew() {
        return is64Bit() ? "arm64-v8a" : "armeabi-v7a";
    }

    private static boolean is64Bit() {
        return Process.is64Bit();
    }
}
