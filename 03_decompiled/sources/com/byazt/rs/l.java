package com.byazt.rs;

import android.app.Activity;
import android.content.Context;
import android.os.Process;
import androidx.annotation.NonNull;
import com.byazt.hd.ax;

@com.byazt.od.st(st = {0, 1, 708, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static void requestPermissions(@NonNull Activity activity, @NonNull String[] strArr, int i) {
        activity.requestPermissions(strArr, i);
    }

    public static int st(@NonNull Context context, @NonNull String str) {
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
