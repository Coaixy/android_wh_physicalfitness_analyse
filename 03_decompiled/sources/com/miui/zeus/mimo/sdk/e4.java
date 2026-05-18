package com.miui.zeus.mimo.sdk;

import androidx.annotation.NonNull;
import com.google.common.base.Ascii;
import com.miui.zeus.jni.NativeUtils;
import com.miui.zeus.mimo.sdk.utils.MimoSdkInitHolder;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e4 implements Thread.UncaughtExceptionHandler {
    public static volatile e4 b = new e4();

    /* renamed from: a, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f6689a = Thread.getDefaultUncaughtExceptionHandler();

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(@NonNull Thread thread, @NonNull Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.close();
        String stringWriter2 = stringWriter.toString();
        if (b.h(stringWriter2) && (stringWriter2.contains(MimoSdk.class.getPackage().getName()) || stringWriter2.contains(NativeUtils.class.getPackage().getName()) || stringWriter2.contains(ijiami_1011.s.s.s.d(new byte[]{6, 11, 95, 74, 12, 95, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, Ascii.SYN}, "ed2da6")))) {
            String versionName = MimoSdkInitHolder.getVersionName();
            c6 a2 = c6.a();
            a2.getClass();
            if (!b.g(stringWriter2)) {
                o8.h.execute(new a6(a2, ijiami_1011.s.s.s.d(new byte[]{45, 10, 81, 53, 17, 81, 2, 14, 87, 66}, "bd4ac0"), ijiami_1011.s.s.s.d(new byte[]{Byte.MAX_VALUE, 87, 81, 109, 68, 81, 2, 14, 102, 66, 86, 5, 91, 92, 70, Ascii.EM, 82, 89, 0, 2, 92, 95, 68, 15, 67, 122, 70, 88, 69, 88, 65, 0, 74, 83, 82, Ascii.SYN, 68, 80, 91, 87, 12}, "094960"), versionName, stringWriter2));
            }
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f6689a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
