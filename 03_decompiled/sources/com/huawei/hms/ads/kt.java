package com.huawei.hms.ads;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsSession;
import com.huawei.hms.ads.base.R;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class kt {
    private static final int B = 1;
    private static final int C = 110002100;
    private static final String Code = "HwCustomTabsHelper";
    private static final String D = "com.huawei.browser.cct_page_can_go_back";
    private static final String F = "com.huawei.browser.cct_only_show_title";
    private static final String I = "com.android.browser";
    private static final String L = "com.huawei.browser.cct_horizontal_menu_items";
    private static final int S = 110008300;
    private static final String V = "com.huawei.browser";
    private static final String Z = "cct_extension_version";

    /* renamed from: a, reason: collision with root package name */
    private static final String f5402a = "com.huawei.browser.cct_vertical_menu_items";
    private static final String b = "com.huawei.browser.cct_auto_refresh";
    private static final String c = "com.huawei.browser.cct_emui_style";
    private static final String d = "com.huawei.browser.cct_enable_pps";
    private static final String e = "com.huawei.browser.cct_show_open_in_browser_menu";
    private static final String f = "com.huawei.browser.cct_copy_link";
    private static final String g = "com.huawei.browser.cct_tranlate_disable";
    private static final kt h = new kt();

    private kt() {
    }

    private static boolean B(@NonNull Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return false;
        }
        if (!Code(context, "com.android.browser", S)) {
            fh.V(Code, "isSupportAndroidCustomizedCustom current browser no support");
            return false;
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo("com.android.browser", 128);
            if (applicationInfo != null) {
                Bundle bundle = applicationInfo.metaData;
                int i = bundle != null ? bundle.getInt(Z, 0) : 0;
                fh.V(Code, "isSupportAndroidCustomizedCustom: " + i);
                return i >= 1;
            }
        } catch (Throwable unused) {
            fh.Z(Code, "getApplicationInfo failed due to name not found");
        }
        return false;
    }

    private CustomTabsIntent Code(@NonNull Activity activity, boolean z) {
        CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder(V());
        CustomTabsIntent build = builder.build();
        builder.setCloseButtonIcon(BitmapFactory.decodeResource(activity.getResources(), R.drawable.hiad_hm_close_btn));
        builder.addDefaultShareMenuItem();
        build.intent.putExtra(F, true);
        build.intent.putExtra(D, true);
        build.intent.putExtra(b, true);
        build.intent.putExtra(c, true);
        build.intent.putExtra(e, false);
        build.intent.putExtra(d, z);
        build.intent.putExtra(f, true);
        build.intent.putExtra(g, true);
        ArrayList<String> arrayList = new ArrayList<>(10);
        arrayList.add(ku.REFRESH.Code());
        build.intent.putStringArrayListExtra(f5402a, arrayList);
        build.intent.putStringArrayListExtra(L, new ArrayList<>(10));
        return build;
    }

    private static boolean I(@NonNull Context context) {
        ArrayList arrayList = new ArrayList(10);
        arrayList.add("com.huawei.browser");
        return "com.huawei.browser".equals(CustomTabsClient.getPackageName(context, arrayList, true)) && Code(context, "com.huawei.browser", C);
    }

    private static Activity V(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return V(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    private static boolean Z(@NonNull Context context) {
        ArrayList arrayList = new ArrayList(10);
        arrayList.add("com.android.browser");
        return "com.android.browser".equals(CustomTabsClient.getPackageName(context, arrayList, true)) && B(context);
    }

    public static synchronized kt Code() {
        kt ktVar;
        synchronized (kt.class) {
            ktVar = h;
        }
        return ktVar;
    }

    public CustomTabsSession V() {
        return null;
    }

    public void Code(@NonNull Context context, @NonNull Uri uri, boolean z) {
        fh.Code(Code, "openCustomTab begin");
        Activity V2 = V(context);
        boolean I2 = I(V2);
        CustomTabsIntent Code2 = Code(V2, z);
        Code2.intent.setPackage(I2 ? "com.huawei.browser" : "com.android.browser");
        Code2.intent.setData(uri);
        try {
            if (Code2.intent != null) {
                Code2.intent.setClipData(com.huawei.openalliance.ad.constant.x.cU);
            }
            V2.startActivityForResult(Code2.intent, 0);
        } catch (ActivityNotFoundException unused) {
            fh.Z(Code, "openCustomTab ActivityNotFoundException");
        }
    }

    public static boolean Code(@NonNull Context context) {
        try {
            if (!I(context)) {
                if (!Z(context)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            fh.I(Code, "not support customTab");
            return false;
        }
    }

    private static boolean Code(@NonNull Context context, String str, int i) {
        PackageManager packageManager;
        if (TextUtils.isEmpty(str) || (packageManager = context.getPackageManager()) == null) {
            return false;
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 16384);
            return (packageInfo != null ? packageInfo.versionCode : 0) >= i;
        } catch (PackageManager.NameNotFoundException unused) {
            fh.Z(Code, "getTargetApkInfo failed due to name not found");
            return false;
        } catch (Throwable th) {
            fh.I(Code, "getTargetApkInfo ex: %s", th.getClass().getSimpleName());
            return false;
        }
    }
}
