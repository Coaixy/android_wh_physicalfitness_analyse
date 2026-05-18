package com.miui.zeus.mimo.sdk;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.google.common.base.Ascii;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f6782a;

    public l(Context context) {
        this.f6782a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f6782a;
        if (context == null) {
            return;
        }
        try {
            int myPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService(ijiami_1011.s.s.s.d(new byte[]{89, 90, 66, 80, 16, 94, Ascii.NAK, Ascii.FS}, "8969f7"));
            if (activityManager != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                    if (runningAppProcessInfo.pid == myPid) {
                        if (TextUtils.isEmpty(runningAppProcessInfo.processName)) {
                            String.valueOf(runningAppProcessInfo.pid);
                        } else if (!TextUtils.equals(runningAppProcessInfo.processName, context.getPackageName())) {
                            m.c(runningAppProcessInfo.processName, ijiami_1011.s.s.s.d(new byte[]{91}, "aa9528"));
                        }
                    }
                }
            }
        } catch (Exception e) {
            m.b(ijiami_1011.s.s.s.d(new byte[]{120, 45, 11, 81}, "5ad63a"), ijiami_1011.s.s.s.d(new byte[]{5, 87, Ascii.SYN, 118, 71, 71, 19, 0, 92, 68, 103, Ascii.DC4, 13, 81, 7, 70, 65, 123, 0, 8, 87, 117, 79, 5, 7, 66, Ascii.SYN, 92, 93, 91}, "b2b525"), e);
        }
    }
}
