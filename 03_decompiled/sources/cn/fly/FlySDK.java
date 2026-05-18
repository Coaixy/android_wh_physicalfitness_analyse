package cn.fly;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import cn.fly.commons.C1257r;
import cn.fly.commons.CSCenter;
import cn.fly.commons.FlyProduct;
import cn.fly.commons.InternationalDomain;
import cn.fly.commons.aa;
import cn.fly.commons.c;
import cn.fly.commons.o;
import cn.fly.commons.q;
import cn.fly.commons.x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.PublicMemberKeeper;
import com.alibaba.idst.nui.FileUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class FlySDK implements PublicMemberKeeper {
    public static final int CHANNEL_APICLOUD = 5;
    public static final int CHANNEL_COCOS = 1;
    public static final int CHANNEL_FLUTTER = 4;
    public static final int CHANNEL_JS = 3;
    public static final int CHANNEL_NATIVE = 0;
    public static final int CHANNEL_QUICKSDK = 6;
    public static final int CHANNEL_REACT_NATIVE = 8;
    public static final int CHANNEL_UNIAPP = 7;
    public static final int CHANNEL_UNITY = 2;
    public static final int SDK_VERSION_CODE;
    public static final String SDK_VERSION_NAME;

    /* renamed from: a, reason: collision with root package name */
    private static volatile Context f1126a;

    static {
        int i;
        String str = "1.0.0";
        try {
            str = "2026-03-10".replace("-", FileUtil.FILE_EXTENSION_SEPARATOR);
            i = Integer.parseInt("2026-03-10".replace("-", ""));
        } catch (Throwable unused) {
            i = 1;
        }
        SDK_VERSION_CODE = i;
        SDK_VERSION_NAME = str;
    }

    public static boolean checkFH(boolean z) {
        return z ? x.g : !x.f ? ((Integer) c.a("hs", 1)).intValue() == 1 : x.f;
    }

    public static boolean checkForceHttps() {
        return checkFH(false);
    }

    public static boolean checkV6() {
        return x.h;
    }

    public static String getAppSecret() {
        return TextUtils.isEmpty(x.b) ? x.d : x.b;
    }

    public static String getAppkey() {
        if (aa.h()) {
            return q.a();
        }
        return null;
    }

    public static Context getContext() {
        if (f1126a == null) {
            try {
                Context a2 = C1257r.a();
                if (a2 != null) {
                    init(a2);
                }
            } catch (Throwable unused) {
            }
        }
        return f1126a;
    }

    public static Context getContextSafely() {
        return f1126a;
    }

    public static boolean getDefaultPrivacy() {
        return true;
    }

    public static InternationalDomain getDmn() {
        return x.e == null ? InternationalDomain.DEFAULT : x.e;
    }

    public static int getPrivacyGrantedStatus() {
        return aa.c();
    }

    public static synchronized void init(Context context) {
        synchronized (FlySDK.class) {
            init(context, null, null);
        }
    }

    public static final int isAuth() {
        return q.b();
    }

    public static final boolean isFly() {
        return q.c();
    }

    public static final boolean isForb() {
        return q.d();
    }

    public static final boolean isGppVer() {
        return x.j;
    }

    public static void setChannel(FlyProduct flyProduct, int i) {
        if (isForb()) {
            FlyLog.getInstance().d("isForb: true", new Object[0]);
        } else {
            o.a().a(flyProduct, i);
        }
    }

    public static void submitPolicyGrantResult(boolean z) {
        aa.b(z);
    }

    public static String syncGetBSDM(String str, String str2, String str3, boolean z) {
        return q.a(str, str2, str3, z);
    }

    public static void updateFlyCustomController(FlyCustomController flyCustomController) {
        CSCenter.getInstance().updateCustomController(flyCustomController);
    }

    public static void submitPolicyGrantResult(FlyCustomController flyCustomController, boolean z) {
        submitPolicyGrantResult(z);
        updateFlyCustomController(flyCustomController);
    }

    public static synchronized void init(Context context, String str) {
        synchronized (FlySDK.class) {
            init(context, str, null);
        }
    }

    public static synchronized void init(Context context, String str, String str2) {
        synchronized (FlySDK.class) {
            if (context == null) {
                Log.e("SDK", "Init error, context is null");
                return;
            }
            if (f1126a == null) {
                f1126a = context.getApplicationContext();
                x.f1297a = str;
                x.b = str2;
                q.a(false);
            } else if (!TextUtils.isEmpty(str) && !str.equals(x.f1297a)) {
                x.f1297a = str;
                x.b = str2;
                q.a(true);
            }
        }
    }
}
