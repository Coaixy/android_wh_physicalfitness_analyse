package com.byazt.eox;

import android.content.Context;
import android.content.pm.ServiceInfo;
import com.byazt.hd.ax;

@com.byazt.od.st(st = {0, 1, 295, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class m {
    public static boolean st(Context context, String str, String str2) {
        try {
            for (ServiceInfo serviceInfo : context.getPackageManager().getPackageInfo(str, 4).services) {
                if (serviceInfo.exported && serviceInfo.enabled && serviceInfo.permission == null && serviceInfo.name.equals(str2)) {
                    return true;
                }
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        return false;
    }
}
