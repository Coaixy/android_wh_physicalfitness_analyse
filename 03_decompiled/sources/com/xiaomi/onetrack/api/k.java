package com.xiaomi.onetrack.api;

import android.os.Process;
import android.util.Log;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.lang.Thread;
import java.util.Date;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import kotlin.io.encoding.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class k implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11901a = ijiami_1011.s.s.s.d(new byte[]{124, 11, 4, 54, SignedBytes.MAX_POWER_OF_TWO, 85, 2, 14, 119, 72, 84, 3, 67, 17, 8, 13, 92, 124, 0, 11, 86, 92, 82, Ascii.DC4}, "3eab24");
    private static final String c = ijiami_1011.s.s.s.d(new byte[]{16, 11, 14, 91, 71, Ascii.DC2, 14, 11, 87}, "ddc94f");
    private static final String d = ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 91, 84, 69, 88, Ascii.ESC, Ascii.EM, 6, SignedBytes.MAX_POWER_OF_TWO, 81, 68, 14}, "915395");
    private static final String e = ijiami_1011.s.s.s.d(new byte[]{80, 7, 83, 95, Ascii.ETB, 71, 0, 6, 87, 16, 81, 3, 83, Ascii.DC2, 69, 70, 6, Ascii.NAK, 8, 1, 8, 58, 62}, "2f04c5");
    private static final String f = ijiami_1011.s.s.s.d(new byte[]{82, Ascii.DC4, 75, 88, Ascii.SYN, 68, 19, 0, 83, 67, 88, 8, 13, 108, 48}, "7f97dd");
    private static final long h = 2;
    private Thread.UncaughtExceptionHandler b;
    private final Date g = new Date();
    private int i = 50;
    private int j = 50;
    private int k = 200;
    private boolean l = true;
    private boolean m = true;

    private String a(Date date, Thread thread, String str) {
        return com.xiaomi.onetrack.util.b.a(this.g, date, ijiami_1011.s.s.s.d(new byte[]{11, 88, 69, 84}, "a9359a"), com.xiaomi.onetrack.f.a.e(), com.xiaomi.onetrack.util.b.a(com.xiaomi.onetrack.f.a.b())) + ijiami_1011.s.s.s.d(new byte[]{17, 81, 82, 10, 65}, "a860ae") + Process.myPid() + ijiami_1011.s.s.s.d(new byte[]{26, 68, Ascii.NAK, 15, 2, 89, 65}, "6daffc") + Process.myTid() + ijiami_1011.s.s.s.d(new byte[]{79, Ascii.DC2, 15, 3, 88, 3, 91, 69}, "c2ab5f") + thread.getName() + ijiami_1011.s.s.s.d(new byte[]{16, 67, 13, 10, 90, 66}, "0c34db") + com.xiaomi.onetrack.f.a.e() + ijiami_1011.s.s.s.d(new byte[]{69, 11, 94, 93, 62, 110, 11, 4, 68, 81, Ascii.ETB, Ascii.NAK, 17, 86, 1, 10, SignedBytes.MAX_POWER_OF_TWO, Ascii.SYN, 0, 6, 87, 10, Base64.padSymbol}, "e7ba4d") + str + "\n";
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        com.xiaomi.onetrack.util.p.a(f11901a);
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{1, 19, 86, SignedBytes.MAX_POWER_OF_TWO, 91, Ascii.SYN, 9, 4, 66, SignedBytes.MAX_POWER_OF_TWO, 82, 8, 7, 5, 26, 13, SignedBytes.MAX_POWER_OF_TWO, 66, 0, 6, 89, 68, 69, 7, 1, 4, 13, 19}, "ba7336"));
        sb.append(th.getStackTrace());
        FutureTask futureTask = new FutureTask(new l(this, thread, th), null);
        com.xiaomi.onetrack.util.i.a(futureTask);
        try {
            futureTask.get(2L, TimeUnit.SECONDS);
        } catch (Exception e2) {
            Log.e(com.xiaomi.onetrack.util.p.a(f11901a), ijiami_1011.s.s.s.d(new byte[]{91, 5, 12, 92, 85, 80, 36, Ascii.GS, 81, 85, 71, Ascii.DC2, 90, 11, 12, Ascii.CAN, 92, 71, 19, 10, SignedBytes.MAX_POWER_OF_TWO, 16, 13}, "3db895") + e2.getMessage());
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    public void a() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler instanceof k) {
            return;
        }
        this.b = defaultUncaughtExceptionHandler;
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(4:2|3|4|5)|(3:(3:7|8|(1:10))|18|(15:20|21|23|24|(1:26)|27|(1:46)|33|(1:35)|36|(1:38)|39|40|41|42)(1:66))|12|13|15|16|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x007d, code lost:
    
        r14 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0081, code lost:
    
        com.xiaomi.onetrack.util.p.b(com.xiaomi.onetrack.api.k.f11901a, ijiami_1011.s.s.s.d(new byte[]{47, 7, 78, 87, 116, com.google.common.base.Ascii.SYN, 0, com.google.common.base.Ascii.SYN, 90, 120, 86, 8, 1, 10, 93, 68, com.google.common.base.Ascii.ETB, 3, 4, 17, 119, 93, 82, com.google.common.base.Ascii.DC4, 2, 3, 86, 85, 78, 68, 7, 4, 91, 92, 82, 2}, "ef867d"), r14);
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x007f, code lost:
    
        r14 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0080, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.Thread r14, java.lang.Throwable r15) {
        /*
            Method dump skipped, instructions count: 725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.onetrack.api.k.a(java.lang.Thread, java.lang.Throwable):void");
    }
}
