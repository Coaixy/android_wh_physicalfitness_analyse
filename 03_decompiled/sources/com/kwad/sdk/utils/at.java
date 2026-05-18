package com.kwad.sdk.utils;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.framework.common.BundleUtil;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.widget.e;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class at {
    private static Handler bfY = new Handler(Looper.getMainLooper());
    private com.kwad.sdk.core.config.d boM;

    public static final class a {
        private static final at boQ = new at();
    }

    public static at VE() {
        return a.boQ;
    }

    private com.kwad.sdk.core.config.d VF() {
        if (this.boM == null) {
            this.boM = new com.kwad.sdk.core.config.d();
        }
        return this.boM;
    }

    private static boolean VH() {
        return k.Up() || k.Uq();
    }

    private static int VI() {
        String i = ai.i("ksadsdk_perf", "install_permission_times_per_day", "");
        if (TextUtils.isEmpty(i)) {
            return 0;
        }
        String[] split = i.split(BundleUtil.UNDERLINE_TAG);
        try {
            if (split[0].equals(VM())) {
                return Integer.parseInt(split[1]);
            }
            return 0;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.w("PackageInstallHelper", Log.getStackTraceString(e));
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void VJ() {
        try {
            String i = ai.i("ksadsdk_perf", "install_permission_times_per_day", "");
            if (TextUtils.isEmpty(i)) {
                ai.h("ksadsdk_perf", "install_permission_times_per_day", VM() + "_1");
                return;
            }
            String[] split = i.split(BundleUtil.UNDERLINE_TAG);
            if (!split[0].equals(VM())) {
                ai.h("ksadsdk_perf", "install_permission_times_per_day", VM() + "_1");
                return;
            }
            ai.h("ksadsdk_perf", "install_permission_times_per_day", VM() + BundleUtil.UNDERLINE_TAG + (Integer.parseInt(split[1]) + 1));
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.w("PackageInstallHelper", Log.getStackTraceString(e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void VK() {
        try {
            ai.a("ksadsdk_perf", "install_permission_times", ai.b("ksadsdk_perf", "install_permission_times", 0) + 1);
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.w("PackageInstallHelper", Log.getStackTraceString(e));
        }
    }

    private static int VL() {
        try {
            return ai.b("ksadsdk_perf", "install_permission_times", 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    private static String VM() {
        return new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
    }

    public static com.kwad.sdk.core.config.d hT(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            com.kwad.sdk.core.config.d dVar = new com.kwad.sdk.core.config.d();
            dVar.parseJson(jSONObject);
            return dVar;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.w("PackageInstallHelper", e);
            return null;
        }
    }

    private static boolean t(Activity activity) {
        return activity.getPackageManager().canRequestPackageInstalls();
    }

    public final void VG() {
        try {
            com.kwad.sdk.core.c.b.LQ();
            com.kwad.sdk.core.c.b.a(new com.kwad.sdk.core.c.d() { // from class: com.kwad.sdk.utils.at.2
                @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
                /* renamed from: onActivityStopped */
                public final void f(Activity activity) {
                    super.f(activity);
                    com.kwad.sdk.core.d.c.d("PackageInstallHelper", "onActivityStopped:" + activity);
                    if (at.bfY != null) {
                        at.bfY.removeCallbacksAndMessages(null);
                    }
                }

                @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
                public final void onBackToBackground() {
                    super.onBackToBackground();
                    com.kwad.sdk.core.d.c.d("PackageInstallHelper", "onBackToBackground:");
                    if (at.bfY != null) {
                        at.bfY.removeCallbacksAndMessages(null);
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public final void dA(final String str) {
        GlobalThreadPools.NY().execute(new Runnable() { // from class: com.kwad.sdk.utils.at.1
            @Override // java.lang.Runnable
            public final void run() {
                com.kwad.sdk.core.d.c.d("PackageInstallHelper", "init configStr:" + str);
                if (TextUtils.isEmpty(str)) {
                    com.kwad.sdk.core.d.c.w("PackageInstallHelper", "config is empty");
                } else {
                    at.this.boM = at.hT(str);
                }
            }
        });
    }

    public final void s(final Activity activity) {
        com.kwad.sdk.core.config.d VF = VF();
        if (VF == null || VF.aQd == 0) {
            com.kwad.sdk.core.d.c.d("PackageInstallHelper", "config is null or enableDialog is false");
            return;
        }
        int i = VF.aQe;
        if (i < 0) {
            return;
        }
        if (!VH()) {
            com.kwad.sdk.core.d.c.d("PackageInstallHelper", "not support");
            return;
        }
        if (a(VF)) {
            return;
        }
        if (VL() >= VF.aQg) {
            com.kwad.sdk.core.d.c.d("PackageInstallHelper", "show times is over max");
            return;
        }
        if (t(activity)) {
            com.kwad.sdk.core.d.c.d("PackageInstallHelper", "has install permission");
            return;
        }
        Handler handler = bfY;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            bfY.postDelayed(new Runnable() { // from class: com.kwad.sdk.utils.at.3
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        final Activity activity2 = (Activity) com.kwad.sdk.wrapper.m.wrapContextIfNeed(activity);
                        if (activity2.isFinishing() || activity2.isDestroyed()) {
                            return;
                        }
                        com.kwad.sdk.core.d.c.d("PackageInstallHelper", "show dialog");
                        e.a aVar = new e.a(activity2);
                        aVar.iA("去授权").iB("残忍拒绝").iz("需要授予安装其他应用权限");
                        aVar.a(new e.b() { // from class: com.kwad.sdk.utils.at.3.1
                            @Override // com.kwad.sdk.widget.e.b
                            public final void a(DialogInterface dialogInterface) {
                                by.e(dialogInterface);
                                k.cU(activity2);
                            }

                            @Override // com.kwad.sdk.widget.e.b
                            public final void b(DialogInterface dialogInterface) {
                                by.e(dialogInterface);
                            }

                            @Override // com.kwad.sdk.widget.e.b
                            public final void c(DialogInterface dialogInterface) {
                                by.e(dialogInterface);
                            }
                        });
                        try {
                            aVar.Xz().show();
                            at atVar = at.this;
                            at.VJ();
                            at atVar2 = at.this;
                            at.VK();
                        } catch (Exception unused) {
                        }
                    } catch (Exception e) {
                        ServiceProvider.reportSdkCaughtException(e);
                    }
                }
            }, i);
        }
    }

    private boolean a(com.kwad.sdk.core.config.d dVar) {
        int VI = VI();
        if (VI <= dVar.aQf) {
            return false;
        }
        com.kwad.sdk.core.d.c.d("PackageInstallHelper", "todayShow:" + VI + " > showTimesPerDay:" + dVar.aQf);
        return true;
    }
}
