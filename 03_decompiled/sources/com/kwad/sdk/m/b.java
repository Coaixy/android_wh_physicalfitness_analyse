package com.kwad.sdk.m;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.BundleUtil;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.utils.ai;
import com.kwad.sdk.utils.q;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {
    public static final String TAG = "Ranger_" + b.class.getSimpleName();
    private List<com.kwad.sdk.m.a.a> blK;

    public static class a {
        private static final b blO = new b();
    }

    private static void D(int i, String str) {
        ai.h("ksadsdk_perf_ranger_v2", "aggregation_version" + (BundleUtil.UNDERLINE_TAG + i), str);
    }

    private boolean T(List<String> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<String> it = list.iterator();
        boolean z = true;
        while (it.hasNext()) {
            boolean z2 = false;
            for (String str : hu(it.next())) {
                z2 = ht(str);
                int i = z2 ? 0 : i + 1;
            }
            z &= z2;
        }
        return z;
    }

    public static b Tu() {
        return a.blO;
    }

    private void Tv() {
        long Uu = q.Uu();
        if (Uu <= 0) {
            return;
        }
        aX(Uu);
    }

    private static void Tx() {
        ai.a("ksadsdk_perf_ranger_v2", "ks_launch_delay", 0L);
    }

    private static void aX(long j) {
        ai.a("ksadsdk_perf_ranger_v2", "ks_launch_delay", j);
    }

    private static void fA(int i) {
        ai.a("ksadsdk_perf_ranger_v2", "call_ks_union_times" + (BundleUtil.UNDERLINE_TAG + i), 0);
    }

    private static void fB(int i) {
        ai.a("ksadsdk_perf_ranger_v2", "aggregation_launch_delay" + (BundleUtil.UNDERLINE_TAG + i), 0L);
    }

    private static void ft(int i) {
        ai.a("ksadsdk_perf_ranger_v2", "aggregation_sdk" + (BundleUtil.UNDERLINE_TAG + i), 1);
    }

    private static boolean fu(int i) {
        String str = BundleUtil.UNDERLINE_TAG + i;
        StringBuilder sb = new StringBuilder("aggregation_sdk");
        sb.append(str);
        return ai.b("ksadsdk_perf_ranger_v2", sb.toString(), -1) == 1;
    }

    private static com.kwad.sdk.m.b.a.a fv(int i) {
        com.kwad.sdk.m.b.a.a aVar = new com.kwad.sdk.m.b.a.a();
        String str = BundleUtil.UNDERLINE_TAG + i;
        aVar.fD(i);
        aVar.hx(ai.i("ksadsdk_perf_ranger_v2", "aggregation_version" + str, ""));
        aVar.fE(ai.b("ksadsdk_perf_ranger_v2", "crash_times" + str, 0));
        aVar.fF(ai.b("ksadsdk_perf_ranger_v2", "call_ks_union_times" + str, 0));
        aVar.aY(ai.b("ksadsdk_perf_ranger_v2", "ks_launch_delay", -1L));
        aVar.aZ(ai.b("ksadsdk_perf_ranger_v2", "aggregation_launch_delay" + str, -1L));
        return aVar;
    }

    private static void fw(int i) {
        ai.h("ksadsdk_perf_ranger_v2", "aggregation_version" + (BundleUtil.UNDERLINE_TAG + i), "");
    }

    public static void fx(int i) {
        String str = BundleUtil.UNDERLINE_TAG + i;
        ai.a("ksadsdk_perf_ranger_v2", "crash_times" + str, ai.b("ksadsdk_perf_ranger_v2", "crash_times" + str, -1) + 1);
    }

    private static void fy(int i) {
        ai.a("ksadsdk_perf_ranger_v2", "crash_times" + (BundleUtil.UNDERLINE_TAG + i), 0);
    }

    public static void fz(int i) {
        String str = BundleUtil.UNDERLINE_TAG + i;
        ai.a("ksadsdk_perf_ranger_v2", "call_ks_union_times" + str, ai.b("ksadsdk_perf_ranger_v2", "call_ks_union_times" + str, -1) + 1);
    }

    private static boolean ht(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static String[] hu(String str) {
        return str.contains(BundleUtil.UNDERLINE_TAG) ? str.split(BundleUtil.UNDERLINE_TAG) : new String[]{str};
    }

    public final void Tw() {
        boolean z = false;
        for (int i = 0; i < this.blK.size(); i++) {
            com.kwad.sdk.m.a.a aVar = this.blK.get(i);
            if (fu(aVar.bmb)) {
                com.kwad.sdk.commercial.c.v(fv(aVar.bmb));
                z = true;
            }
        }
        if (z) {
            return;
        }
        com.kwad.sdk.commercial.c.v(fv(-1));
    }

    public final void clearAll() {
        for (int i = 0; i < this.blK.size(); i++) {
            fw(i);
            fy(i);
            fA(i);
            Tx();
            fB(i);
        }
    }

    public final void hv(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        GlobalThreadPools.NN().execute(new Runnable() { // from class: com.kwad.sdk.m.b.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (b.this.blK != null && !b.this.blK.isEmpty()) {
                        for (com.kwad.sdk.m.a.a aVar : b.this.blK) {
                            if (b.b(str, aVar.bme)) {
                                b.fx(aVar.bmb);
                            }
                        }
                    }
                } catch (Exception e) {
                    com.kwad.sdk.core.d.c.w(b.TAG, Log.getStackTraceString(e));
                }
            }
        });
    }

    public final void start() {
        Tv();
        List<com.kwad.sdk.m.a.a> list = this.blK;
        if (list == null) {
            com.kwad.sdk.core.d.c.w(TAG, "aggregationCheckConfigList is null");
            return;
        }
        for (com.kwad.sdk.m.a.a aVar : list) {
            try {
                if (T(aVar.bmc)) {
                    ft(aVar.bmb);
                }
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.w(TAG, Log.getStackTraceString(e));
            }
            try {
                if (aVar.bmd != null) {
                    a(aVar);
                }
            } catch (Exception e2) {
                com.kwad.sdk.core.d.c.w(TAG, Log.getStackTraceString(e2));
            }
        }
    }

    private void a(com.kwad.sdk.m.a.a aVar) {
        String a2 = c.Tz().a(aVar.bmd);
        if (TextUtils.isEmpty(a2)) {
            return;
        }
        D(aVar.bmb, a2);
    }

    public final void b(d dVar) {
        List<com.kwad.sdk.m.a.a> list = dVar.blK;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.blK = list;
    }

    public final void c(final StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null || stackTraceElementArr.length == 0) {
            return;
        }
        GlobalThreadPools.NN().execute(new Runnable() { // from class: com.kwad.sdk.m.b.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (b.this.blK != null && !b.this.blK.isEmpty()) {
                        for (com.kwad.sdk.m.a.a aVar : b.this.blK) {
                            if (b.a(stackTraceElementArr, aVar.bmf)) {
                                b.fz(aVar.bmb);
                            }
                        }
                    }
                } catch (Exception e) {
                    com.kwad.sdk.core.d.c.w(b.TAG, Log.getStackTraceString(e));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static boolean a(StackTraceElement[] stackTraceElementArr, List<String> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (String str : list) {
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                if (q.a(stackTraceElement).contains(str)) {
                    break;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(String str, List<String> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!str.contains(it.next())) {
                return false;
            }
        }
        return true;
    }
}
