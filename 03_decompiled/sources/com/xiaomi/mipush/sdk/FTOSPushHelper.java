package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class FTOSPushHelper {

    /* renamed from: a, reason: collision with root package name */
    private static long f11792a = 0;

    /* renamed from: a, reason: collision with other field name */
    private static volatile boolean f54a = false;

    private static void a(Context context) {
        AbstractPushManager a2 = e.a(context).a(d.ASSEMBLE_PUSH_FTOS);
        if (a2 != null) {
            com.xiaomi.channel.commonutils.logger.b.m131a("ASSEMBLE_PUSH :  register fun touch os when network change!");
            a2.register();
        }
    }

    public static void doInNetworkChange(Context context) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (getNeedRegister()) {
            long j = f11792a;
            if (j <= 0 || j + 300000 <= elapsedRealtime) {
                f11792a = elapsedRealtime;
                a(context);
            }
        }
    }

    public static boolean getNeedRegister() {
        return f54a;
    }

    public static boolean hasNetwork(Context context) {
        return f.m181a(context);
    }

    public static void notifyFTOSNotificationClicked(Context context, Map<String, String> map) {
        PushMessageReceiver a2;
        if (map == null || !map.containsKey("pushMsg")) {
            return;
        }
        String str = map.get("pushMsg");
        if (TextUtils.isEmpty(str) || (a2 = f.a(context)) == null) {
            return;
        }
        MiPushMessage a3 = f.a(str);
        if (a3.getExtra().containsKey("notify_effect")) {
            return;
        }
        a2.onNotificationMessageClicked(context, a3);
    }

    public static void setNeedRegister(boolean z) {
        f54a = z;
    }

    public static void uploadToken(Context context, String str) {
        f.m180a(context, d.ASSEMBLE_PUSH_FTOS, str);
    }
}
