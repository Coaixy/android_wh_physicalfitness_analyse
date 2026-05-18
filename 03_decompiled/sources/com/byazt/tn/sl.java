package com.byazt.tn;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.byazt.hv.jf;
import com.byazt.iv.dm;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 290, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl {
    public static void st(Activity activity, final String[] strArr, final re reVar) {
        if (strArr != null && strArr.length > 0) {
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if ("android.permission.WRITE_EXTERNAL_STORAGE".equalsIgnoreCase(strArr[i])) {
                    com.byazt.cy.k g = com.byazt.hv.dm.iy().g();
                    if (g != null && reVar != null && !g.eb()) {
                        reVar.st("android.permission.WRITE_EXTERNAL_STORAGE");
                        return;
                    }
                } else {
                    i++;
                }
            }
        }
        if (com.byazt.pv.st.l(activity) < 23) {
            if (reVar != null) {
                reVar.st();
                return;
            }
            return;
        }
        if (strArr == null || strArr.length <= 0) {
            if (reVar != null) {
                reVar.st();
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
                if (reVar != null) {
                    reVar.st(str2);
                }
                com.byazt.vl.ax.st().st(false, new String[]{str2});
                return;
            }
        }
        com.byazt.iv.dm.st(String.valueOf(hashCode), strArr, new dm.st() { // from class: com.byazt.tn.sl.1
            @Override // com.byazt.iv.dm.st
            public void onDenied(String str3) {
                re reVar2 = re.this;
                if (reVar2 != null) {
                    reVar2.st(str3);
                }
                com.byazt.vl.ax.st().st(false, new String[]{str3});
            }

            @Override // com.byazt.iv.dm.st
            public void onGranted() {
                re reVar2 = re.this;
                if (reVar2 != null) {
                    reVar2.st();
                }
                com.byazt.vl.ax.st().st(true, strArr);
            }
        });
    }

    public static boolean st(Context context, String str) {
        com.byazt.cy.k f;
        if ("android.permission.WRITE_EXTERNAL_STORAGE".equalsIgnoreCase(str) && (f = com.byazt.hv.dm.iy().f()) != null && !f.eb()) {
            return false;
        }
        if (context == null) {
            context = jf.getContext();
        }
        return com.byazt.ixa.eb.st().st(context, str);
    }
}
