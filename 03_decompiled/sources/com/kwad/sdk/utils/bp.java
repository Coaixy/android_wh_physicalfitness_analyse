package com.kwad.sdk.utils;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class bp {
    public static boolean Wp() {
        return ai.m("ksadsdk_pref", "config_data_transfer", false);
    }

    private static void Wq() {
        ai.l("ksadsdk_pref", "config_data_transfer", true);
    }

    public static void Wr() {
        ai.l("ksadsdk_pref", "splash_daily_transfer", true);
    }

    public static boolean Ws() {
        return ai.m("ksadsdk_pref", "splash_daily_transfer", false);
    }

    public static void Wt() {
        ai.l("ksadsdk_pref", "reward_auto_transfer", true);
    }

    public static boolean Wu() {
        return ai.m("ksadsdk_pref", "reward_auto_transfer", false);
    }

    @Nullable
    @WorkerThread
    public static String aE(Context context, String str) {
        if (context == null) {
            return "";
        }
        File file = new File(context.getFilesDir(), str);
        if (!file.exists()) {
            return "";
        }
        try {
            String J = com.kwad.sdk.crash.utils.h.J(file);
            return TextUtils.isEmpty(J) ? "" : J;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void i(final Context context, final String str, final String str2) {
        i.execute(new bi() { // from class: com.kwad.sdk.utils.bp.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                bp.j(context, str, str2);
            }
        });
    }

    public static void j(Context context, String str, String str2) {
        if (context != null) {
            com.kwad.sdk.crash.utils.h.k(new File(context.getFilesDir(), str).getAbsolutePath(), str2, false);
            Wq();
        }
    }
}
