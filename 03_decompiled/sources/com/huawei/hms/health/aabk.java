package com.huawei.hms.health;

import android.app.Activity;
import android.content.Context;
import com.huawei.hms.utils.Checker;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class aabk {
    public static aabn aab(Activity activity, aabl aablVar) {
        Checker.assertNonNull(activity);
        return new aabj(activity, aablVar);
    }

    public static aabn aab(Context context, aabl aablVar) {
        Checker.assertNonNull(context);
        return new aabj(context, aablVar);
    }
}
