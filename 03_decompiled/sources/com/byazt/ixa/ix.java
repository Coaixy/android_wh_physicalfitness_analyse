package com.byazt.ixa;

import android.app.Activity;
import android.content.Context;
import android.os.Process;
import com.byazt.hd.ax;

@com.byazt.od.st(st = {0, 1, 684, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static void requestPermissions(Activity activity, String[] strArr, int i) {
        activity.requestPermissions(strArr, i);
    }

    public static int st(Context context, String str) {
        if (str == null) {
            throw new IllegalArgumentException("permission is null");
        }
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        } catch (Throwable th) {
            ax.st(th);
            return -1;
        }
    }
}
