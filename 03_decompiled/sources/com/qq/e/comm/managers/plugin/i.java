package com.qq.e.comm.managers.plugin;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class i {

    /* renamed from: a, reason: collision with root package name */
    private static volatile String f9833a;

    public static synchronized String a(String str) {
        synchronized (i.class) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return str;
                }
                String str2 = f9833a;
                if (TextUtils.isEmpty(str2)) {
                    return str;
                }
                boolean endsWith = str2.endsWith(BundleUtil.UNDERLINE_TAG);
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(endsWith ? "" : BundleUtil.UNDERLINE_TAG);
                sb.append(d.a(str2));
                return sb.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized String a(Context context) {
        ActivityManager.RunningAppProcessInfo next;
        String processName;
        synchronized (i.class) {
            if (!TextUtils.isEmpty(f9833a)) {
                return f9833a;
            }
            if (Build.VERSION.SDK_INT >= 28) {
                processName = Application.getProcessName();
                f9833a = processName;
                return f9833a;
            }
            int myPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                while (it.hasNext()) {
                    try {
                        next = it.next();
                    } catch (Exception unused) {
                    }
                    if (next.pid == myPid) {
                        f9833a = next.processName;
                        return f9833a;
                    }
                    continue;
                }
            }
            return null;
        }
    }
}
