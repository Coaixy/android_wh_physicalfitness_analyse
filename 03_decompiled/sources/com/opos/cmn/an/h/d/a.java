package com.opos.cmn.an.h.d;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static PackageManager f7263a;
    private static final String b = "com." + com.opos.cmn.an.b.a.c + ".feature.screen.heteromorphism";

    public static PackageManager a(Context context) {
        if (f7263a == null && context != null) {
            f7263a = context.getApplicationContext().getPackageManager();
        }
        return f7263a;
    }

    public static int b(Context context, String str) {
        try {
            PackageManager a2 = a(context);
            if (a2 == null || com.opos.cmn.an.d.a.a(str)) {
                return -1;
            }
            try {
                return a2.getPackageInfo(str, 0).versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                com.opos.cmn.an.f.a.c("PkgMgrTool", "getAppVerCode", e);
                return -1;
            }
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.c("PkgMgrTool", "", e2);
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String c(android.content.Context r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "PkgMgrTool"
            java.lang.String r1 = ""
            android.content.pm.PackageManager r3 = a(r3)     // Catch: java.lang.Exception -> L18
            if (r3 == 0) goto L24
            boolean r2 = com.opos.cmn.an.d.a.a(r4)     // Catch: java.lang.Exception -> L18
            if (r2 != 0) goto L24
            r2 = 0
            android.content.pm.PackageInfo r3 = r3.getPackageInfo(r4, r2)     // Catch: java.lang.Exception -> L18 android.content.pm.PackageManager.NameNotFoundException -> L1a
            java.lang.String r3 = r3.versionName     // Catch: java.lang.Exception -> L18 android.content.pm.PackageManager.NameNotFoundException -> L1a
            goto L25
        L18:
            r3 = move-exception
            goto L21
        L1a:
            r3 = move-exception
            java.lang.String r4 = "getAppVerCode"
            com.opos.cmn.an.f.a.c(r0, r4, r3)     // Catch: java.lang.Exception -> L18
            goto L24
        L21:
            com.opos.cmn.an.f.a.c(r0, r1, r3)
        L24:
            r3 = r1
        L25:
            if (r3 == 0) goto L28
            r1 = r3
        L28:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.cmn.an.h.d.a.c(android.content.Context, java.lang.String):java.lang.String");
    }

    public static boolean d(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            if (com.opos.cmn.an.d.a.a(str)) {
                return false;
            }
            PackageManager a2 = a(context);
            if (a2 == null) {
                return false;
            }
            try {
                return a2.getApplicationInfo(str, 128) != null;
            } catch (Exception unused) {
                return false;
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("PkgMgrTool", "", e);
            return false;
        }
    }

    public static boolean e(Context context, String str) {
        PackageManager a2;
        boolean z = false;
        if (context != null) {
            try {
                if (!com.opos.cmn.an.d.a.a(str) && (a2 = a(context)) != null) {
                    try {
                        Intent launchIntentForPackage = a2.getLaunchIntentForPackage(str);
                        if (launchIntentForPackage != null) {
                            launchIntentForPackage.addFlags(268435456);
                            context.startActivity(launchIntentForPackage);
                            z = true;
                        }
                    } catch (Exception e) {
                        com.opos.cmn.an.f.a.c("PkgMgrTool", "", e);
                    }
                }
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.c("PkgMgrTool", "", e2);
            }
        }
        return z;
    }

    public static Drawable f(Context context, String str) {
        try {
            PackageManager a2 = a(context);
            if (a2 == null || com.opos.cmn.an.d.a.a(str)) {
                return null;
            }
            try {
                return a2.getApplicationIcon(str);
            } catch (PackageManager.NameNotFoundException e) {
                com.opos.cmn.an.f.a.c("PkgMgrTool", "getAppVerCode", e);
                return null;
            }
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.c("PkgMgrTool", "", e2);
            return null;
        }
    }

    public static String g(Context context, String str) {
        PackageManager a2;
        String str2 = "";
        if (context != null) {
            try {
                if (!com.opos.cmn.an.d.a.a(str) && (a2 = a(context)) != null) {
                    try {
                        ApplicationInfo applicationInfo = a2.getApplicationInfo(str, 128);
                        if (applicationInfo != null) {
                            str2 = applicationInfo.loadLabel(a2).toString();
                        }
                    } catch (Exception e) {
                        com.opos.cmn.an.f.a.c("PkgMgrTool", "", e);
                    }
                }
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.c("PkgMgrTool", str2, e2);
            }
        }
        return str2;
    }

    public static ApplicationInfo h(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            if (com.opos.cmn.an.d.a.a(str)) {
                return null;
            }
            PackageManager a2 = a(context);
            if (a2 == null) {
                return null;
            }
            try {
                return a2.getApplicationInfo(str, 128);
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("PkgMgrTool", "", e);
            return null;
        }
    }

    public static boolean a(Context context, Intent intent) {
        if (context == null || intent == null) {
            return false;
        }
        try {
            return a(context).resolveActivity(intent, 65536) != null;
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("PkgMgrTool", "", e);
            return false;
        }
    }

    @Deprecated
    public static List<String> b(Context context) {
        return null;
    }

    public static boolean a(Context context, View view) {
        WindowInsets rootWindowInsets;
        DisplayCutout displayCutout;
        boolean z = false;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                if (view != null && (rootWindowInsets = view.getRootWindowInsets()) != null) {
                    displayCutout = rootWindowInsets.getDisplayCutout();
                    if (displayCutout != null) {
                        z = true;
                    }
                }
            } else if (context != null) {
                z = a(context).hasSystemFeature(b);
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("PkgMgrTool", "", e);
        }
        return z;
    }

    public static boolean a(Context context, String str) {
        if (context != null) {
            try {
                if (com.opos.cmn.an.d.a.a(str)) {
                    return false;
                }
                return context.checkCallingOrSelfPermission(str) == 0;
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("PkgMgrTool", "", e);
                return false;
            }
        }
        return false;
    }
}
