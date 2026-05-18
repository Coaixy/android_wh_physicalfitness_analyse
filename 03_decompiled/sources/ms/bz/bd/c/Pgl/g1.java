package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.os.Process;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class g1 {
    public static boolean st(String... strArr) {
        try {
            Context ix = pblw.st().ix();
            for (String str : strArr) {
                if (ix.checkPermission(str, Process.myPid(), Process.myUid()) != 0) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
