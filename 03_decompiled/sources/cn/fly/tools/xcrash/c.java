package cn.fly.tools.xcrash;

import android.text.TextUtils;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class c {
    public static boolean a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str3 == null) {
            return false;
        }
        return b.a().a(str, "\n\n" + str2 + ":\n" + str3 + "\n\n");
    }

    public static boolean a(String str) {
        return b.a().a(new File(str));
    }
}
