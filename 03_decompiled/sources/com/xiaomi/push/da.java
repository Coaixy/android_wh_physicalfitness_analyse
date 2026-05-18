package com.xiaomi.push;

import android.content.Context;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class da {

    /* renamed from: a, reason: collision with root package name */
    private static cz f12128a;

    public static File a(Context context) {
        String str;
        if (context == null) {
            str = "ERROR: Context cannot be null.";
        } else {
            cz czVar = f12128a;
            if (czVar != null) {
                return czVar.a(context);
            }
            str = "ERROR: XMSF not configure the instance of LogAgent.";
        }
        com.xiaomi.channel.commonutils.logger.b.d(str);
        return null;
    }
}
