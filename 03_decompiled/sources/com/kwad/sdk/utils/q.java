package com.kwad.sdk.utils;

import com.alibaba.idst.nui.FileUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class q {
    public static long bnM;
    public static long sLaunchTime;

    public static long Uu() {
        return bnM - sLaunchTime;
    }

    public static String a(StackTraceElement stackTraceElement) {
        return stackTraceElement.getClassName() + FileUtil.FILE_EXTENSION_SEPARATOR + stackTraceElement.getMethodName();
    }

    public static void setInitStartTime(long j) {
        bnM = j;
    }

    public static void setLaunchTime(long j) {
        sLaunchTime = j;
    }
}
