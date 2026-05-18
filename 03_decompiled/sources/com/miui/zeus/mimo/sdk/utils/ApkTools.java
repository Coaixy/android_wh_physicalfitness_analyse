package com.miui.zeus.mimo.sdk.utils;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.b;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ApkTools {
    private ApkTools() {
    }

    public static boolean a() {
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            if (b.a(s.d(new byte[]{80, 88, 5, 16, 91, 88, 5, 75, 68, 89, 82, 17, Ascii.US, 96, 8, 7, 67, Ascii.NAK, 49, 0, SignedBytes.MAX_POWER_OF_TWO, 86, 88, Ascii.DC4, 92, 117, 13, 11, 87, 90}, "16ab41"), stackTraceElement.getClassName()) && b.a(stackTraceElement.getFileName(), s.d(new byte[]{100, 81, 80, 19, 72, 89, 0, 19, 83}, "285df3")) && b.a(stackTraceElement.getMethodName(), s.d(new byte[]{Ascii.SYN, 77, 88}, "d86372"))) {
                return true;
            }
        }
        return false;
    }

    public static boolean b() {
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            int i = 0;
            while (true) {
                if (i >= stackTrace.length) {
                    i = 0;
                    break;
                }
                if (b.a(stackTrace[i].getMethodName(), s.d(new byte[]{82, 90, 75, 70, 89, 77, 2, 13, 102, 95, 66, 5, 94, 118, 78, 83, 86, 77}, "638689"))) {
                    break;
                }
                i++;
            }
            int i2 = i + 1;
            if (i2 < stackTrace.length) {
                StackTraceElement stackTraceElement = stackTrace[i2];
                if (b.a(s.d(new byte[]{5, 12, 6, 67, 14, 89, 5, 75, 68, 89, 82, 17, 74, 52, 11, 84, Ascii.SYN, 119, 19, 10, 71, SignedBytes.MAX_POWER_OF_TWO}, "dbb1a0"), stackTraceElement.getClassName()) && b.a(stackTraceElement.getFileName(), s.d(new byte[]{53, 95, 83, 67, 117, 69, 14, 16, 66, Ascii.RS, 93, 7, Ascii.NAK, 87}, "c66427"))) {
                    if (b.a(stackTraceElement.getMethodName(), s.d(new byte[]{87, 88, 17, Ascii.NAK, 85, Ascii.SYN, 2, 13, 102, 66, 86, 8, SignedBytes.MAX_POWER_OF_TWO, 87, 13, Ascii.ETB, 89, 7, 5, 49, 93, 69, 84, 14, 118, 71, 7, 11, SignedBytes.MAX_POWER_OF_TWO}, "31be4b"))) {
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
