package com.yfanads.android.db;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.yfanads.android.libs.utils.DeviceUtils;
import com.yfanads.android.libs.utils.Util;
import com.yfanads.android.utils.YFTimeUtils;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicLong f12533a = new AtomicLong(0);

    public static void a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(DeviceUtils.SP_NAME, 0);
        long j = sharedPreferences.getLong("init_time_long", 0L);
        long j2 = sharedPreferences.getLong("last_time_long", 0L);
        long currentTime = Util.getCurrentTime() / 1000;
        if (j != 0 && currentTime - j2 < 5184000) {
            f12533a.set(j);
            context.getSharedPreferences(DeviceUtils.SP_NAME, 0).edit().putLong("last_time_long", currentTime).apply();
            return;
        }
        f12533a.set(currentTime);
        SharedPreferences.Editor edit = context.getSharedPreferences(DeviceUtils.SP_NAME, 0).edit();
        edit.putLong("init_time_long", currentTime);
        edit.putLong("last_time_long", currentTime);
        edit.apply();
    }

    public static String a(Context context, String str, String str2) {
        return context.getSharedPreferences(DeviceUtils.SP_NAME, 0).getString(str + "&" + str2, "");
    }

    public static void a(Context context, String str) {
        SharedPreferences.Editor edit = context.getSharedPreferences(DeviceUtils.SP_NAME, 0).edit();
        SharedPreferences sharedPreferences = context.getSharedPreferences(DeviceUtils.SP_NAME, 0);
        int a2 = a(5, sharedPreferences.getString("dayT&" + str, ""));
        int a3 = a(11, sharedPreferences.getString("hourT&" + str, ""));
        edit.putString(e.a("timeT&", str), System.currentTimeMillis() + "&0");
        StringBuilder sb = new StringBuilder("dayT&");
        sb.append(str);
        edit.putString(sb.toString(), System.currentTimeMillis() + "&" + a2);
        edit.putString(e.a("hourT&", str), System.currentTimeMillis() + "&" + a3);
        edit.apply();
    }

    public static int a(int i, String str) {
        int parseInt;
        if (TextUtils.isEmpty(str)) {
            return 1;
        }
        try {
            String[] split = str.split("&");
            if (split.length < 2) {
                return 1;
            }
            if (i == 5) {
                if (!YFTimeUtils.isEquals(split[0], i)) {
                    return 1;
                }
                parseInt = Integer.parseInt(split[1]);
            } else {
                if (!YFTimeUtils.isEqualsHour(split[0])) {
                    return 1;
                }
                parseInt = Integer.parseInt(split[1]);
            }
            return 1 + parseInt;
        } catch (Exception e) {
            com.yfanads.android.core.f.a(e, new StringBuilder("saveFrequencyTime getShowNum exception "));
            return 1;
        }
    }
}
