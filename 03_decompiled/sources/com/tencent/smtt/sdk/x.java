package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.nio.channels.FileLock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class x {

    /* renamed from: a, reason: collision with root package name */
    private static x f10244a;
    private static FileLock e;
    private y b;
    private boolean c;
    private boolean d;

    private x() {
    }

    public static x a() {
        if (f10244a == null) {
            synchronized (x.class) {
                try {
                    if (f10244a == null) {
                        f10244a = new x();
                    }
                } finally {
                }
            }
        }
        return f10244a;
    }

    public FileLock b(Context context) {
        String str;
        String str2;
        TbsLog.i("X5CoreEngine", "tryTbsCoreLoadFileLock ##");
        FileLock fileLock = e;
        if (fileLock != null) {
            return fileLock;
        }
        synchronized (x.class) {
            try {
                if (e == null) {
                    FileLock e2 = FileUtil.e(context);
                    e = e2;
                    if (e2 == null) {
                        str = "X5CoreEngine";
                        str2 = "init -- sTbsCoreLoadFileLock failed!";
                    } else {
                        str = "X5CoreEngine";
                        str2 = "init -- sTbsCoreLoadFileLock succeeded: " + e;
                    }
                    TbsLog.i(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return e;
    }

    public y c() {
        if (QbSdk.f10093a) {
            return null;
        }
        return this.b;
    }

    public boolean d() {
        return this.d;
    }

    private boolean c(Context context) {
        return this.b == null && com.tencent.smtt.utils.r.n(context);
    }

    public y a(boolean z) {
        return z ? this.b : c();
    }

    public boolean b() {
        if (QbSdk.f10093a) {
            return false;
        }
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00c8 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #0 {all -> 0x0037, blocks: (B:3:0x0001, B:6:0x002c, B:8:0x0030, B:12:0x0096, B:14:0x00c8, B:29:0x0143, B:31:0x014f, B:32:0x0224, B:34:0x0247, B:35:0x028e, B:40:0x018f, B:43:0x013a, B:44:0x01ce, B:46:0x01d4, B:47:0x0213, B:48:0x024e, B:50:0x026a, B:51:0x026d, B:53:0x0273, B:54:0x003a, B:61:0x0079, B:63:0x007d, B:65:0x005b, B:66:0x0076, B:67:0x008c, B:56:0x004c, B:58:0x0054, B:19:0x00d9, B:21:0x00df, B:22:0x00ee, B:24:0x00f2, B:25:0x0121, B:27:0x0125), top: B:2:0x0001, inners: #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x024e A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:3:0x0001, B:6:0x002c, B:8:0x0030, B:12:0x0096, B:14:0x00c8, B:29:0x0143, B:31:0x014f, B:32:0x0224, B:34:0x0247, B:35:0x028e, B:40:0x018f, B:43:0x013a, B:44:0x01ce, B:46:0x01d4, B:47:0x0213, B:48:0x024e, B:50:0x026a, B:51:0x026d, B:53:0x0273, B:54:0x003a, B:61:0x0079, B:63:0x007d, B:65:0x005b, B:66:0x0076, B:67:0x008c, B:56:0x004c, B:58:0x0054, B:19:0x00d9, B:21:0x00df, B:22:0x00ee, B:24:0x00f2, B:25:0x0121, B:27:0x0125), top: B:2:0x0001, inners: #1, #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void a(android.content.Context r12) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.x.a(android.content.Context):void");
    }
}
