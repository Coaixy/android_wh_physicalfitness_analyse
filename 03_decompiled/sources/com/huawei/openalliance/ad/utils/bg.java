package com.huawei.openalliance.ad.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.KeyguardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.ImageView;
import com.acse.ottn.p3;
import com.huawei.hms.ads.base.R;
import com.huawei.hms.ads.cp;
import com.huawei.hms.ads.cq;
import com.huawei.hms.ads.db;
import com.huawei.hms.ads.ej;
import com.huawei.hms.ads.fh;
import com.huawei.hms.ads.gc;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@com.huawei.openalliance.ad.annotations.b
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class bg {
    private static final int B = 33;
    private static final int C = 100002;
    public static final String Code = "zh-CN";
    private static final String I = "display_notch_status";
    private static final int S = 10;
    private static final String V = "bg";
    private static final int Z = 0;

    public static boolean B() {
        String Code2 = Code("ro.product.locale.region");
        if (!TextUtils.isEmpty(Code2)) {
            return "cn".equalsIgnoreCase(Code2);
        }
        String Code3 = Code("ro.product.locale");
        if (!TextUtils.isEmpty(Code3)) {
            return Code3.toLowerCase(Locale.ENGLISH).contains("cn");
        }
        String Z2 = Z();
        if (TextUtils.isEmpty(Z2)) {
            return false;
        }
        return "cn".equalsIgnoreCase(Z2);
    }

    public static int C(Context context) {
        int S2 = S(context);
        if (S2 > 0) {
            return S2 / 2;
        }
        return 36;
    }

    private static int Code(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 9;
        }
        return i == 3 ? 8 : 1;
    }

    public static boolean D(Context context) {
        if (!(context instanceof Activity)) {
            return true;
        }
        Activity activity = (Activity) context;
        return activity.isFinishing() || activity.isDestroyed();
    }

    public static boolean F(Context context) {
        try {
            return cq.Code(context).Code();
        } catch (Throwable th) {
            fh.I(V, "isInMultiWindowMode " + th.getClass().getSimpleName());
            return false;
        }
    }

    private static int I(int i) {
        return (i == 2 || i == 3) ? 8 : 0;
    }

    public static int L(Context context) {
        Resources resources;
        Configuration configuration;
        if (context == null || (resources = context.getResources()) == null || (configuration = resources.getConfiguration()) == null) {
            return 1;
        }
        return configuration.orientation;
    }

    public static int S(Context context) {
        Resources resources;
        int identifier;
        if (context != null && (identifier = (resources = context.getResources()).getIdentifier("navigation_bar_height", "dimen", "android")) > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private static int V(int i) {
        return (i == 1 || i == 2) ? 9 : 1;
    }

    public static int Z(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static boolean a(Context context) {
        try {
            return context.getPackageManager().canRequestPackageInstalls();
        } catch (Throwable th) {
            fh.I(V, "canInstallPackage exception %s", th.getClass().getSimpleName());
            return true;
        }
    }

    public static int b(Context context) {
        String str;
        String str2;
        if (!cp.Code(context).S()) {
            return 0;
        }
        try {
            return 1 - Settings.Secure.getInt(context.getContentResolver(), "pure_mode_state");
        } catch (Settings.SettingNotFoundException unused) {
            str = V;
            str2 = "get pureModeState error, setting not found.";
            fh.Z(str, str2);
            return 0;
        } catch (Throwable unused2) {
            str = V;
            str2 = "get pureModeState error.";
            fh.Z(str, str2);
            return 0;
        }
    }

    public static int c(Context context) {
        Display defaultDisplay;
        if (context == null) {
            return 1;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            fh.Z(V, "Failed to get display orientation info.");
            return context.getResources().getConfiguration().orientation == 2 ? 0 : 1;
        }
        int rotation = defaultDisplay.getRotation();
        return m(context) ? Code(windowManager, rotation) : Code(rotation);
    }

    public static boolean d(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            return as.Code(context, "android.permission.POST_NOTIFICATIONS");
        }
        return true;
    }

    public static int e(Context context) {
        try {
            int identifier = context.getResources().getIdentifier("hw_multiwindow_height_of_drag_bar", "dimen", "androidhwext");
            if (identifier > 0) {
                return context.getResources().getDimensionPixelSize(identifier);
            }
            return 0;
        } catch (Throwable th) {
            fh.I(V, "getMultiWindowDragBarHeight " + th.getClass().getSimpleName());
            return 0;
        }
    }

    public static boolean f(Context context) {
        return Build.VERSION.SDK_INT == 28 && h(context);
    }

    public static Activity g(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static boolean h(Context context) {
        return context != null && com.huawei.openalliance.ad.constant.x.dC.equalsIgnoreCase(i(context));
    }

    public static String i(Context context) {
        if (context == null) {
            return null;
        }
        try {
            int color = context.getResources().getColor(R.color.hiad_dark_mode_tag_color);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("#");
            String hexString = Integer.toHexString(Color.alpha(color));
            String hexString2 = Integer.toHexString(Color.red(color));
            String hexString3 = Integer.toHexString(Color.green(color));
            String hexString4 = Integer.toHexString(Color.blue(color));
            String V2 = V(hexString);
            String V3 = V(hexString2);
            String V4 = V(hexString3);
            String V5 = V(hexString4);
            stringBuffer.append(V2);
            stringBuffer.append(V3);
            stringBuffer.append(V4);
            stringBuffer.append(V5);
            fh.Code(V, " color=" + stringBuffer.toString());
            return stringBuffer.toString().toUpperCase(Locale.ENGLISH);
        } catch (Exception e) {
            fh.V(V, "catch theme color exception:" + e.getClass().getName());
            return null;
        }
    }

    public static boolean j(Context context) {
        boolean z;
        if (context != null) {
            try {
                if (!bc.Code(context.getPackageName())) {
                    String packageName = context.getPackageName();
                    if (Code("hw_sc.build.platform.version") == null) {
                        return true;
                    }
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    Class<?> cls = Class.forName("com.huawei.android.app.AppOpsManagerEx");
                    Class cls2 = Integer.TYPE;
                    Method method = cls.getMethod("checkHwOpNoThrow", AppOpsManager.class, cls2, cls2, String.class);
                    if (method == null) {
                        fh.I(V, "judgeHwOpIsAllow, method is null.");
                        return true;
                    }
                    Integer num = (Integer) method.invoke(cls, appOpsManager, 100002, Integer.valueOf(V(context, packageName)), packageName);
                    int intValue = num.intValue();
                    if (intValue != 0 && intValue != 3) {
                        z = false;
                        fh.V(V, "judgeHwOpIsAllow, result is %s, per is %s", num, Boolean.valueOf(z));
                        return z;
                    }
                    z = true;
                    fh.V(V, "judgeHwOpIsAllow, result is %s, per is %s", num, Boolean.valueOf(z));
                    return z;
                }
            } catch (Throwable th) {
                fh.I(V, "JudgeHwOpIsAllow err: %s", th.getClass().getSimpleName());
                return true;
            }
        }
        fh.I(V, "judgeHwOpIsAllow, param is invalid");
        return true;
    }

    private static boolean k(Context context) {
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            int b = d.b(context);
            fh.Code(V, "isGesture: %s", Integer.valueOf(b));
            if (b != 0) {
                return false;
            }
        } else {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
            boolean z = identifier > 0 ? resources.getBoolean(identifier) : false;
            String Code2 = Code("qemu.hw.mainkeys");
            if ("1".equals(Code2)) {
                return false;
            }
            if (!"0".equals(Code2)) {
                return z;
            }
        }
        return true;
    }

    private static boolean l(Context context) {
        WindowManager windowManager;
        if (context == null || (windowManager = (WindowManager) context.getSystemService("window")) == null) {
            return false;
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        int i = displayMetrics.heightPixels;
        int i2 = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics2);
        return i2 - displayMetrics2.widthPixels > 0 || i - displayMetrics2.heightPixels > 0;
    }

    private static boolean m(Context context) {
        String Code2 = q.Code();
        int indexOf = Code2.indexOf("-");
        if (indexOf != -1) {
            Code2 = Code2.substring(0, indexOf + 1);
        }
        String str = V;
        fh.Code(str, "Current model is %s", Code2);
        String F = ej.Code(context).F(com.huawei.openalliance.ad.constant.w.aE);
        if (bc.Code(F)) {
            F = com.huawei.openalliance.ad.constant.x.dW;
        }
        fh.Code(str, "modelStr is %s", F);
        if (bc.Code(F)) {
            return false;
        }
        return Arrays.asList(F.split(",")).contains(Code2);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x003c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean B(android.content.Context r4) {
        /*
            r0 = 0
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Throwable -> Lc android.provider.Settings.SettingNotFoundException -> Le
            java.lang.String r1 = "display_notch_status"
            int r4 = android.provider.Settings.Secure.getInt(r4, r1)     // Catch: java.lang.Throwable -> Lc android.provider.Settings.SettingNotFoundException -> Le
            goto L3a
        Lc:
            r4 = move-exception
            goto L10
        Le:
            r4 = move-exception
            goto L2f
        L10:
            java.lang.String r1 = com.huawei.openalliance.ad.utils.bg.V
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "isNotchEnable Throwable:"
        L19:
            r2.append(r3)
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getSimpleName()
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            com.huawei.hms.ads.fh.V(r1, r4)
            goto L39
        L2f:
            java.lang.String r1 = com.huawei.openalliance.ad.utils.bg.V
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "isNotchEnable error:"
            goto L19
        L39:
            r4 = r0
        L3a:
            if (r4 != 0) goto L3d
            r0 = 1
        L3d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.openalliance.ad.utils.bg.B(android.content.Context):boolean");
    }

    public static boolean C() {
        return I() && !com.huawei.openalliance.ad.constant.x.cT.equalsIgnoreCase(Locale.getDefault().getLanguage());
    }

    private static int Code(WindowManager windowManager, int i) {
        if (Math.abs(windowManager.getDefaultDisplay().getWidth()) < Math.abs(windowManager.getDefaultDisplay().getHeight())) {
            if (fh.Code()) {
                fh.Code(V, "getRealOrientation, width < height, return portrait.");
            }
            return V(i);
        }
        if (fh.Code()) {
            fh.Code(V, "getRealOrientation, width >= height, return landscape.");
        }
        return I(i);
    }

    public static int I(Context context) {
        Resources resources;
        int identifier;
        if (context != null && (identifier = (resources = context.getResources()).getIdentifier("navigation_bar_height", "dimen", "android")) > 0 && k(context) && l(context)) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static int V(Context context, String str) {
        if (context == null || bc.Code(str)) {
            return -1;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return -1;
            }
            return packageManager.getApplicationInfo(str, 0).uid;
        } catch (Throwable th) {
            fh.I(V, "getUidByPackageName err: %s", th.getClass().getSimpleName());
            return -1;
        }
    }

    public static String Z() {
        Locale locale = Locale.getDefault();
        return locale != null ? locale.getCountry() : "";
    }

    public static int[] B(View view) {
        return !I(view) ? new int[0] : new int[]{view.getMeasuredWidth(), view.getMeasuredHeight()};
    }

    public static int Code(boolean z) {
        return z ? R.drawable.hiad_video_mute : R.drawable.hiad_video_unmute;
    }

    @com.huawei.openalliance.ad.annotations.b
    public static boolean I() {
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
    }

    private static String V(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.length() != 1) {
            return str;
        }
        return "0" + str;
    }

    public static int[] Z(View view) {
        if (!I(view)) {
            return new int[0];
        }
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        return iArr;
    }

    public static String Code(Context context, String str) {
        PackageManager packageManager;
        String str2;
        StringBuilder sb;
        if (context == null || (packageManager = context.getPackageManager()) == null) {
            return "";
        }
        try {
            Bundle bundle = packageManager.getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null) {
                return bundle.getString(str);
            }
        } catch (PackageManager.NameNotFoundException e) {
            e = e;
            str2 = V;
            sb = new StringBuilder();
            sb.append("getMetaDataInfo ");
            sb.append(e.getClass().getSimpleName());
            fh.I(str2, sb.toString());
            return "";
        } catch (Throwable th) {
            e = th;
            str2 = V;
            sb = new StringBuilder();
            sb.append("getMetaDataInfo ");
            sb.append(e.getClass().getSimpleName());
            fh.I(str2, sb.toString());
            return "";
        }
        return "";
    }

    public static boolean I(View view) {
        return view != null && view.getVisibility() == 0;
    }

    public static boolean V() {
        return Build.VERSION.SDK_INT >= 28;
    }

    public static String Code(View view) {
        int[] V2 = V(view);
        return String.format("%s,%s", Integer.valueOf(V2[0]), Integer.valueOf(V2[1]));
    }

    public static boolean V(Activity activity) {
        ComponentName componentName;
        ComponentName componentName2;
        ComponentName componentName3;
        ComponentName componentName4;
        if (activity == null) {
            fh.Code(V, "activity is null, not foreground");
            return false;
        }
        try {
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) activity.getSystemService("activity")).getRunningTasks(10);
            if (runningTasks == null || runningTasks.size() <= 0) {
                fh.Code(V, "taskInfoList is empty, not foreground");
                return false;
            }
            ActivityManager.RunningTaskInfo runningTaskInfo = runningTasks.get(0);
            if (runningTaskInfo != null) {
                componentName = runningTaskInfo.topActivity;
                if (componentName != null) {
                    componentName2 = runningTaskInfo.topActivity;
                    if (!componentName2.getPackageName().equals(activity.getPackageName())) {
                        return false;
                    }
                    String str = V;
                    componentName3 = runningTaskInfo.topActivity;
                    fh.Code(str, "topActivity: %s, checkActivity: %s", componentName3.getClassName(), activity.getClass().getName());
                    componentName4 = runningTaskInfo.topActivity;
                    return bc.Code(componentName4.getClassName(), activity.getClass().getName());
                }
            }
            fh.Code(V, "taskInfo is null, not foreground");
            return false;
        } catch (Throwable th) {
            fh.I(V, "isActivityForeground ex: %s", th.getClass().getSimpleName());
            return false;
        }
    }

    public static String Code(gc gcVar) {
        int[] V2 = V(gcVar);
        return String.format("%s,%s", Integer.valueOf(V2[0]), Integer.valueOf(V2[1]));
    }

    public static boolean V(Context context) {
        KeyguardManager keyguardManager;
        if (context == null || (keyguardManager = (KeyguardManager) context.getSystemService("keyguard")) == null) {
            return false;
        }
        return keyguardManager.inKeyguardRestrictedInputMode();
    }

    public static String Code(String str) {
        String str2;
        StringBuilder sb;
        String str3;
        Class<?> cls;
        try {
            if (Build.VERSION.SDK_INT >= 27) {
                try {
                    cls = Class.forName(d.I() ? "com.hihonor.android.os.SystemPropertiesEx" : "com.huawei.android.os.SystemPropertiesEx");
                } catch (ClassNotFoundException unused) {
                }
                return (String) cls.getMethod(p3.f, String.class).invoke(cls, str);
            }
            cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(p3.f, String.class).invoke(cls, str);
        } catch (RuntimeException e) {
            e = e;
            str2 = V;
            sb = new StringBuilder();
            str3 = "getSystemProperties RuntimeException:";
            sb.append(str3);
            sb.append(e.getClass().getSimpleName());
            fh.I(str2, sb.toString());
            return null;
        } catch (Throwable th) {
            e = th;
            str2 = V;
            sb = new StringBuilder();
            str3 = "getSystemProperties Exception:";
            sb.append(str3);
            sb.append(e.getClass().getSimpleName());
            fh.I(str2, sb.toString());
            return null;
        }
    }

    public static int[] V(View view) {
        int[] iArr = new int[2];
        if (view != null) {
            view.getLocationOnScreen(iArr);
        }
        return iArr;
    }

    public static void Code(Activity activity, Context context) {
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (context == null || activity == null) {
            fh.I(V, "para is null");
            return;
        }
        Activity g = g(context);
        if (g == null) {
            fh.I(V, "parent activity is null");
            return;
        }
        Window window = g.getWindow();
        Window window2 = activity.getWindow();
        if (window == null || window2 == null) {
            fh.I(V, "window is null");
            return;
        }
        WindowManager.LayoutParams attributes = window2.getAttributes();
        WindowManager.LayoutParams attributes2 = window.getAttributes();
        attributes.flags = attributes2.flags | 67108864;
        if (i2 >= 28) {
            i = attributes2.layoutInDisplayCutoutMode;
            attributes.layoutInDisplayCutoutMode = i;
        }
        window2.setAttributes(attributes);
        window2.setNavigationBarColor(window.getNavigationBarColor());
        View decorView = window.getDecorView();
        View decorView2 = window2.getDecorView();
        if (decorView == null || decorView2 == null) {
            fh.I(V, "decorView is null");
        } else {
            decorView2.setSystemUiVisibility(decorView.getSystemUiVisibility());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int[] V(gc gcVar) {
        return V(gcVar instanceof View ? (View) gcVar : null);
    }

    public static void Code(Activity activity, final com.huawei.openalliance.ad.views.i iVar) {
        if (activity == null || !cp.B(activity)) {
            return;
        }
        Window window = activity.getWindow();
        if (window == null) {
            fh.I(V, "get safe padding, window is null");
            return;
        }
        try {
            final db Code2 = cq.Code(activity);
            Code2.Code(window.getAttributes());
            window.getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.huawei.openalliance.ad.utils.bg.2
                @Override // android.view.View.OnApplyWindowInsetsListener
                public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    com.huawei.openalliance.ad.views.i iVar2;
                    try {
                        Rect Code3 = db.this.Code(windowInsets);
                        if (fh.Code()) {
                            fh.Code(bg.V, "got safe padding: %s", Integer.valueOf(Code3 == null ? 0 : Code3.right));
                        }
                        if (Code3 != null && (iVar2 = iVar) != null) {
                            iVar2.Code(Code3.right);
                        }
                    } catch (NoSuchMethodError unused) {
                        fh.I(bg.V, "getRingScreenSafePadding NoSuchMethodError getDisplaySideRegion");
                    } catch (Throwable th) {
                        fh.I(bg.V, "getRingScreenSafePadding error:" + th.getClass().getSimpleName());
                    }
                    return windowInsets;
                }
            });
        } catch (Throwable th) {
            fh.I(V, "getSafePadding ex: %s", th.getClass().getSimpleName());
        }
    }

    public static void Code(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        try {
            intent.setClipData(com.huawei.openalliance.ad.constant.x.cU);
            context.startActivity(intent);
        } catch (Throwable unused) {
            fh.I(V, "start activity error");
        }
    }

    public static void Code(final View view, Activity activity) {
        String str;
        String str2;
        if (activity == null) {
            str = V;
            str2 = "has no activity";
        } else if (!cp.B(activity)) {
            str = V;
            str2 = "not huawei phone";
        } else if (view == null) {
            str = V;
            str2 = "has no rootview";
        } else if (Code(activity)) {
            str = V;
            str2 = "freedom window";
        } else {
            Window window = activity.getWindow();
            if (window != null) {
                try {
                    final db Code2 = cq.Code(activity);
                    Code2.Code(window.getAttributes());
                    window.getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.huawei.openalliance.ad.utils.bg.1
                        @Override // android.view.View.OnApplyWindowInsetsListener
                        public WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                            View view3;
                            try {
                                Rect Code3 = db.this.Code(windowInsets);
                                if (Code3 != null && (view3 = view) != null) {
                                    view3.setPadding(Code3.left, 0, Code3.right, 0);
                                }
                            } catch (NoSuchMethodError unused) {
                                fh.I(bg.V, "initOnApplyWindowInsets NoSuchMethodError getDisplaySideRegion");
                            } catch (Throwable th) {
                                fh.I(bg.V, "initOnApplyWindowInsets error:" + th.getClass().getSimpleName());
                            }
                            return windowInsets;
                        }
                    });
                    return;
                } catch (NoSuchMethodError unused) {
                    fh.I(V, "adaptRingScreen NoSuchMethodError setDisplaySideMode");
                    return;
                } catch (Throwable th) {
                    fh.I(V, "adaptRingScreen error:" + th.getClass().getSimpleName());
                    return;
                }
            }
            str = V;
            str2 = "has no window";
        }
        fh.I(str, str2);
    }

    public static void Code(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        imageView.setScaleX(I() ? -1.0f : 1.0f);
    }

    public static boolean Code() {
        return true;
    }

    public static boolean Code(Activity activity) {
        if (activity == null) {
            return false;
        }
        return cq.Code(activity.getApplicationContext()).Code(activity);
    }

    public static boolean Code(Context context) {
        PowerManager powerManager;
        if (context != null && (powerManager = (PowerManager) context.getSystemService("power")) != null) {
            try {
                return powerManager.isInteractive();
            } catch (Exception unused) {
                fh.I(V, "isScreenInteractive has exception");
                return true;
            }
        }
        return true;
    }
}
