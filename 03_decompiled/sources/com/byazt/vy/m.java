package com.byazt.vy;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.byazt.hv.jf;
import com.byazt.iv.dm;
import com.byazt.vl.ax;
import com.bytedance.sdk.openadsdk.downloadnew.core.ITTPermissionCallback;

@com.byazt.od.st(st = {0, 1, 778, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m {
    public static boolean hasPermission(Context context, String str) {
        com.byazt.cy.k f;
        if ("android.permission.WRITE_EXTERNAL_STORAGE".equalsIgnoreCase(str) && (f = com.byazt.hv.dm.iy().f()) != null && !f.eb()) {
            return false;
        }
        if (context == null) {
            context = jf.getContext();
        }
        return com.byazt.ixa.eb.st().st(context, str);
    }

    public static void requestPermission(Activity activity, final String[] strArr, final ITTPermissionCallback iTTPermissionCallback) {
        if (strArr != null && strArr.length > 0) {
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if ("android.permission.WRITE_EXTERNAL_STORAGE".equalsIgnoreCase(strArr[i])) {
                    com.byazt.cy.k g = com.byazt.hv.dm.iy().g();
                    if (g != null && iTTPermissionCallback != null && !g.eb()) {
                        iTTPermissionCallback.onDenied("android.permission.WRITE_EXTERNAL_STORAGE");
                        return;
                    }
                } else {
                    i++;
                }
            }
        }
        if (com.byazt.pv.st.l(activity) < 23) {
            if (iTTPermissionCallback != null) {
                iTTPermissionCallback.onGranted();
                return;
            }
            return;
        }
        if (strArr == null || strArr.length <= 0) {
            if (iTTPermissionCallback != null) {
                iTTPermissionCallback.onGranted();
                return;
            }
            return;
        }
        long hashCode = activity.hashCode();
        for (String str : strArr) {
            hashCode += str.hashCode();
        }
        if (activity.getApplicationInfo().targetSdkVersion >= 33 && Build.VERSION.SDK_INT >= 33 && strArr.length == 1) {
            String str2 = strArr[0];
            if (TextUtils.equals(str2, "android.permission.READ_EXTERNAL_STORAGE") || TextUtils.equals(str2, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                if (iTTPermissionCallback != null) {
                    iTTPermissionCallback.onDenied(str2);
                }
                ax.st().st(false, new String[]{str2});
                return;
            }
        }
        com.byazt.iv.dm.st(String.valueOf(hashCode), strArr, new dm.st() { // from class: com.byazt.vy.m.1
            @Override // com.byazt.iv.dm.st
            public void onDenied(String str3) {
                ITTPermissionCallback iTTPermissionCallback2 = iTTPermissionCallback;
                if (iTTPermissionCallback2 != null) {
                    iTTPermissionCallback2.onDenied(str3);
                }
                ax.st().st(false, new String[]{str3});
            }

            @Override // com.byazt.iv.dm.st
            public void onGranted() {
                ITTPermissionCallback iTTPermissionCallback2 = iTTPermissionCallback;
                if (iTTPermissionCallback2 != null) {
                    iTTPermissionCallback2.onGranted();
                }
                ax.st().st(true, strArr);
            }
        });
    }
}
