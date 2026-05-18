package com.kwad.sdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.i;
import com.kwad.sdk.service.ServiceProvider;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ah {
    private static AtomicInteger bor = new AtomicInteger(0);
    private static volatile boolean bos = false;
    private static volatile boolean bot;

    private static int UJ() {
        com.kwad.sdk.service.a.h hVar = (com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class);
        if (hVar == null) {
            com.kwad.sdk.core.d.c.w("Ks_UnionHelper", "sdkConfigProvider == null");
            return 0;
        }
        int FS = hVar.FS();
        com.kwad.sdk.core.d.c.d("Ks_UnionHelper", "config mode:" + FS);
        return FS;
    }

    private static void UK() {
        if (bos) {
            return;
        }
        bor.set(UN());
        bot = bq.m("kssdk_kv_mode", "downgrade", false);
        bos = true;
    }

    public static void UL() {
        if (UO() || UJ() == 0) {
            return;
        }
        i.execute(new bi() { // from class: com.kwad.sdk.utils.ah.3
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.sdk.utils.b.a UM = ah.UM();
                if (UM == null) {
                    return;
                }
                ah.c(UM);
                com.kwad.sdk.utils.b.b bVar = (com.kwad.sdk.utils.b.b) ServiceProvider.get(com.kwad.sdk.utils.b.b.class);
                if (bVar != null) {
                    bVar.a(UM);
                }
            }
        });
    }

    @WorkerThread
    public static com.kwad.sdk.utils.b.a UM() {
        Map<String, ?> all;
        com.kwad.sdk.utils.b.a aVar = new com.kwad.sdk.utils.b.a();
        SharedPreferences ie = bq.ie("ksadsdk_kv_perf");
        if (ie == null) {
            return null;
        }
        try {
            all = ie.getAll();
        } catch (Throwable unused) {
        }
        if (all == null) {
            return null;
        }
        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((Integer) it.next().getValue()).intValue();
        }
        aVar.brI = i;
        SharedPreferences.Editor edit = ie.edit();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (it2.hasNext()) {
            edit.putInt(it2.next().getKey(), 0);
        }
        edit.apply();
        d(aVar);
        e(aVar);
        return aVar;
    }

    private static int UN() {
        int b = bq.b("kssdk_kv_mode", "mode", 0);
        com.kwad.sdk.core.d.c.d("Ks_UnionHelper", "local mode:" + b);
        return b;
    }

    private static boolean UO() {
        UK();
        return bor.get() == 0;
    }

    private static boolean UP() {
        return true;
    }

    private static int UQ() {
        UK();
        int UJ = (bot || !UP()) ? 0 : UJ();
        com.kwad.sdk.core.d.c.d("Ks_UnionHelper", "targetMode:" + UJ);
        return UJ;
    }

    public static void UR() {
        UK();
        int i = bor.get();
        int UQ = UQ();
        boolean z = i != UQ;
        com.kwad.sdk.core.d.c.d("Ks_UnionHelper", "needTransfer:" + z);
        if (z) {
            transfer(UQ);
        }
    }

    private static void US() {
        i.execute(new bi() { // from class: com.kwad.sdk.utils.ah.4
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                Context context;
                try {
                    context = ai.getContext();
                } catch (Exception e) {
                    com.kwad.sdk.core.d.c.e("Ks_UnionHelper", Log.getStackTraceString(e));
                }
                if (context == null) {
                    return;
                }
                Iterator<String> it = i.a.aFs.iterator();
                while (it.hasNext()) {
                    ah.Y(context, it.next());
                }
                ah.fL(0);
                ah.bor.set(0);
            }
        });
    }

    private static void UT() {
        com.kwad.sdk.core.d.c.d("Ks_UnionHelper", "transferToKv");
        i.execute(new bi() { // from class: com.kwad.sdk.utils.ah.5
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                try {
                    Context context = ai.getContext();
                    if (context != null) {
                        Iterator<String> it = i.a.aFs.iterator();
                        while (it.hasNext()) {
                            ah.X(context, it.next());
                        }
                        ah.fL(1);
                        ah.bor.set(1);
                    }
                } catch (Exception e) {
                    com.kwad.sdk.core.d.c.e("Ks_UnionHelper", Log.getStackTraceString(e));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void X(Context context, String str) {
        SharedPreferences ie;
        com.kwad.sdk.utils.a.c aF = com.kwad.sdk.utils.a.e.aF(context, str);
        if ("ksadsdk_splash_preload_id_list".equals(str) && (ie = bq.ie(str)) == null) {
            SharedPreferences.Editor edit = ie.edit();
            if (edit != null) {
                edit.remove("kv_to_sp_transfer_flag").remove("sp_to_kv_transfer_flag").apply();
                return;
            }
            return;
        }
        if (aF.contains("sp_to_kv_transfer_flag")) {
            return;
        }
        SharedPreferences ie2 = bq.ie(str);
        if (ie2 == null) {
            aF.putBoolean("sp_to_kv_transfer_flag", true);
            return;
        }
        aF.putAll(ie2.getAll());
        aF.putBoolean("sp_to_kv_transfer_flag", true);
        bq.ay(str, "kv_to_sp_transfer_flag");
        a(str, aF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Y(Context context, String str) {
        SharedPreferences ie = bq.ie(str);
        if (ie == null) {
            return;
        }
        if ("ksadsdk_splash_preload_id_list".equals(str)) {
            SharedPreferences.Editor edit = ie.edit();
            if (edit != null) {
                edit.remove("kv_to_sp_transfer_flag").remove("sp_to_kv_transfer_flag").apply();
                return;
            }
            return;
        }
        if (ie.contains("kv_to_sp_transfer_flag")) {
            return;
        }
        com.kwad.sdk.utils.a.c aF = com.kwad.sdk.utils.a.e.aF(context, str);
        Map<String, Object> all = aF.getAll();
        if (all.isEmpty()) {
            bq.l(str, "kv_to_sp_transfer_flag", true);
            return;
        }
        bq.a(str, all);
        bq.l(str, "kv_to_sp_transfer_flag", true);
        aF.remove("sp_to_kv_transfer_flag");
        aF.release();
    }

    private static void a(String str, com.kwad.sdk.utils.a.c cVar) {
        if (i.a.aFt.contains(str)) {
            return;
        }
        cVar.release();
    }

    @WorkerThread
    public static void av(final String str, final String str2) {
        i.execute(new bi() { // from class: com.kwad.sdk.utils.ah.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                try {
                    int b = bq.b("ksadsdk_kv_perf", str, 0);
                    if (TextUtils.isEmpty(str2)) {
                        bq.ay("ksadsdk_kv_perf", str);
                    } else {
                        bq.a("ksadsdk_kv_perf", str, b + 1);
                    }
                } catch (Exception e) {
                    bq.ay("ksadsdk_kv_perf", str);
                    ServiceProvider.reportSdkCaughtException(e);
                }
            }
        });
    }

    public static void aw(final String str, final String str2) {
        i.execute(new bi() { // from class: com.kwad.sdk.utils.ah.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                SharedPreferences ie = bq.ie("ksadsdk_kv_perf");
                if (ie != null && ie.contains(str)) {
                    if (TextUtils.isEmpty(str2)) {
                        bq.a("ksadsdk_kv_perf_failed", str, bq.b("ksadsdk_kv_perf_failed", str, 0) + 1);
                    } else {
                        bq.a("ksadsdk_kv_perf_success", str, bq.b("ksadsdk_kv_perf_success", str, 0) + 1);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(@NonNull com.kwad.sdk.utils.b.a aVar) {
        if (aVar.brJ / (r0 + aVar.brK) > 0.10000000149011612d) {
            bot = true;
            com.kwad.sdk.core.d.c.d("Ks_UnionHelper", "need downgrade");
            bq.l("kssdk_kv_mode", "downgrade", true);
        }
        if (bot) {
            UR();
        }
    }

    private static void d(com.kwad.sdk.utils.b.a aVar) {
        SharedPreferences ie = bq.ie("ksadsdk_kv_perf_failed");
        int i = 0;
        if (ie == null) {
            aVar.brJ = 0;
            return;
        }
        Map<String, ?> all = ie.getAll();
        if (all != null) {
            Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
            while (it.hasNext()) {
                i += ((Integer) it.next().getValue()).intValue();
            }
        }
        aVar.brJ = i;
        SharedPreferences.Editor edit = ie.edit();
        edit.clear();
        edit.apply();
    }

    private static void e(com.kwad.sdk.utils.b.a aVar) {
        SharedPreferences ie = bq.ie("ksadsdk_kv_perf_success");
        int i = 0;
        if (ie == null) {
            aVar.brK = 0;
            return;
        }
        Map<String, ?> all = ie.getAll();
        if (all != null) {
            Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
            while (it.hasNext()) {
                i += ((Integer) it.next().getValue()).intValue();
            }
        }
        aVar.brK = i;
        SharedPreferences.Editor edit = ie.edit();
        edit.clear();
        edit.apply();
    }

    public static void fL(int i) {
        bq.a("kssdk_kv_mode", "mode", i);
    }

    private static boolean hL(String str) {
        return i.a.aFs.contains(str);
    }

    public static boolean hM(String str) {
        boolean z = UO() || !hL(str);
        com.kwad.sdk.core.d.c.d("Ks_UnionHelper", "shouldUseModeSp:" + z);
        return z;
    }

    private static void transfer(int i) {
        if (i == 0) {
            US();
        } else if (i == 1) {
            UT();
        }
    }
}
