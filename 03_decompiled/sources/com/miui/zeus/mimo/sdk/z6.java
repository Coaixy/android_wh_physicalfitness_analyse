package com.miui.zeus.mimo.sdk;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class z6 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f7001a = ijiami_1011.s.s.s.d(new byte[]{74, 0}, "064e5f");
    public static final String[] b = {ijiami_1011.s.s.s.d(new byte[]{90, 89, 80, 81, 83, 85, 17, 0, 85, 111, 81, 9, 68, 111, 95, 94, 69, 84, 0, Ascii.FS, 87, 66, 68, 2, 93, Ascii.RS, 65, 88}, "602758"), ijiami_1011.s.s.s.d(new byte[]{10, 80, 1, 70, 92, 85, 11, 11, 91, Ascii.RS, 68, 9}, "f9c006"), ijiami_1011.s.s.s.d(new byte[]{15, 94, 0, 95, 93, 12, 13, 10, 83, 84, 82, Ascii.DC4, 77, 68, 13}, "c7b53e")};
    public static boolean c = false;
    public static volatile z6 d;

    public final boolean a(File file) {
        for (String str : b) {
            File file2 = new File(file, str);
            if (!file2.exists() || !file2.isFile()) {
                return false;
            }
        }
        return true;
    }

    public boolean a(MimoAdInfo mimoAdInfo) {
        if (mimoAdInfo == null || !mimoAdInfo.Q0) {
            return false;
        }
        if (c) {
            return true;
        }
        File file = new File(p8.f6839a.getFilesDir(), ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 10, 86, 72, 1, 17}, "0f71dc"));
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file.getAbsolutePath());
        if (!a(file2)) {
            return false;
        }
        try {
            c = false;
            q6.a(p8.f6839a.getClassLoader(), file2);
            for (String str : b) {
                System.loadLibrary(str.replaceAll(ijiami_1011.s.s.s.d(new byte[]{Ascii.US, 67, 11}, "10d4e6"), "").replaceAll(ijiami_1011.s.s.s.d(new byte[]{89, 93, 91}, "549316"), ""));
            }
            c = true;
            m.b(f7001a, ijiami_1011.s.s.s.d(new byte[]{115, 95, 16, 67, 65, 69, 13, 10, 83, 84, Ascii.ETB, Ascii.RS, 92, 87, 13, 93, 92, 54, 14, 69, 65, 69, 84, 5, 80, 69, 17}, "56b05e"));
            return true;
        } catch (Throwable th) {
            c = false;
            m.c(f7001a, ijiami_1011.s.s.s.d(new byte[]{34, 8, 75, 67, 69, 66, 13, 10, 83, 84, Ascii.ETB, Ascii.RS, 13, 0, 86, 93, 88, 49, 14, 69, 84, 81, 94, 10, 72}, "da901b"), th);
            return false;
        }
    }
}
