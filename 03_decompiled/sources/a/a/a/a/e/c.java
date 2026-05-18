package a.a.a.a.e;

import android.content.Context;
import android.content.pm.PackageManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class c {
    public static String a(Context context) {
        String str;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            str = "";
        }
        String[] split = str.split("\\.");
        if (split.length < 4) {
            return str;
        }
        return split[0] + '.' + split[1] + '.' + split[2];
    }
}
