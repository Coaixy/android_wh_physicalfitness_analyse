package cn.fly.tools.deprecated;

import android.content.Context;
import cn.fly.commons.ad;
import cn.fly.commons.f;
import cn.fly.commons.k;
import cn.fly.tools.proguard.PublicMemberKeeper;

@Deprecated
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class DeprecatedCompat implements PublicMemberKeeper {
    public static String authorizeForOnce() {
        return f.b();
    }

    public static String getMString(Context context) {
        return f.a(context);
    }

    public static String getUserIdentity() {
        return ad.e();
    }

    public static boolean isClear() {
        return k.a().b();
    }

    public static boolean isFor() {
        return f.a();
    }
}
