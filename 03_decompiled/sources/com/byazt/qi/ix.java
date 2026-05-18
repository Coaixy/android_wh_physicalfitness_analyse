package com.byazt.qi;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import java.io.File;

@com.byazt.od.st(st = {0, 1, 1843, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static String st;

    public static String st(Context context) {
        if (st == null) {
            String[] st2 = l.st(new File(context.getApplicationInfo().sourceDir));
            String str = st2[0];
            st = str;
            if (TextUtils.isEmpty(str)) {
                ZeusLogger.w(ZeusLogger.TAG_INIT, "getHostIdentity failed. Reason: " + st2[2]);
            }
        }
        return st;
    }

    public static boolean st() {
        try {
            return (Zeus.getAppApplication().getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }
}
