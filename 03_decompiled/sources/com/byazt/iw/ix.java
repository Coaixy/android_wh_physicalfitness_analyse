package com.byazt.iw;

import android.content.Context;
import com.byazt.ip.re;

@com.byazt.od.st(st = {0, 1, 796, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static int ix(Context context, String str) {
        try {
            return context.getResources().getIdentifier(str, "style", context.getPackageName());
        } catch (Exception e) {
            re.st(e);
            return 0;
        }
    }

    public static int l(Context context, String str) {
        try {
            return context.getResources().getIdentifier(str, "id", context.getPackageName());
        } catch (Exception e) {
            re.st(e);
            return 0;
        }
    }

    public static int st(Context context, String str) {
        try {
            return context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        } catch (Exception e) {
            re.st(e);
            return 0;
        }
    }

    public static int ix(Context context, String str, String str2) {
        try {
            return context.getResources().getIdentifier(str, "attr", str2);
        } catch (Exception e) {
            re.st(e);
            return 0;
        }
    }

    public static int st(Context context, String str, String str2) {
        try {
            return context.getResources().getIdentifier(str, "drawable", str2);
        } catch (Exception e) {
            re.st(e);
            return 0;
        }
    }
}
