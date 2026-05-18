package com.kwad.sdk.core.report;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class t {
    private static String aVS = Nf();
    private static long aVT = 0;
    private static Context aVU;

    public static String Nb() {
        com.kwad.sdk.core.d.c.d("ReportIdManager", ">> updateSessionId");
        String Nf = Nf();
        aVS = Nf;
        return Nf;
    }

    public static String Nc() {
        return aVS;
    }

    @WorkerThread
    public static long Nd() {
        long bY = bY(aVU);
        b(aVU, 1 + bY);
        return bY;
    }

    public static long Ne() {
        return aVT;
    }

    private static String Nf() {
        return UUID.randomUUID().toString();
    }

    @WorkerThread
    private static boolean b(Context context, long j) {
        if (context == null) {
            return false;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("ksadsdk_seq", 0).edit();
        edit.putLong("seq", j);
        return edit.commit();
    }

    @WorkerThread
    private static long bY(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getSharedPreferences("ksadsdk_seq", 0)) == null) {
            return 0L;
        }
        return sharedPreferences.getLong("seq", 1L);
    }

    public static void init(Context context) {
        aVU = context;
    }
}
