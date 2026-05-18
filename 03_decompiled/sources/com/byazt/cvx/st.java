package com.byazt.cvx;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.byazt.pw.BaseConstants;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.x;
import com.igexin.push.core.b;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

@com.byazt.od.st(st = {0, 1, 294, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {

    @com.byazt.od.st(st = {0, 1, 294, 230})
    /* renamed from: com.byazt.cvx.st$st, reason: collision with other inner class name */
    public static class C0144st implements InvocationHandler {
        public Object st;

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                if ("startActivity".contains(method.getName())) {
                    st.st(objArr);
                }
            } catch (Throwable unused) {
            }
            return method.invoke(this.st, objArr);
        }

        private C0144st(Object obj) {
            this.st = obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l() {
        try {
            Field declaredField = Class.forName("android.app.ActivityManager").getDeclaredField("IActivityManagerSingleton");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Field declaredField2 = Class.forName("android.util.Singleton").getDeclaredField("mInstance");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (obj2 == null) {
                return;
            }
            Class<?> cls = Class.forName("android.app.IActivityManager");
            declaredField2.set(obj, Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls}, new C0144st(obj2)));
        } catch (Throwable unused) {
        }
    }

    public static String st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return com.byazt.nnq.l.st(new File(str));
    }

    public static String ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = com.byazt.yyx.sl.getContext().getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                return applicationInfo.sourceDir;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static int st(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return 5;
        }
        return com.byazt.nnq.l.st(str, new File(str2));
    }

    public static void st() {
        if (com.byazt.yyx.sl.lg().optInt("hook", 0) != 1) {
            return;
        }
        com.byazt.mk.eb.st().st(new Runnable() { // from class: com.byazt.cvx.st.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.ho.eb.dm();
                st.l();
            }
        }, 10000L);
    }

    public static void st(Object[] objArr) {
        if (com.byazt.yyx.sl.lg().optInt("hook", 0) == 1 && (objArr[1] instanceof String)) {
            Object obj = objArr[2];
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                if (CommonConstant.ACTION.HWID_SCHEME_URL.equals(intent.getAction()) && com.byazt.oqj.eb.st.equals(intent.getType())) {
                    if (com.byazt.ho.eb.k()) {
                        String optString = com.byazt.yyx.sl.lg().optString("hook_vivo_arg", "com.android.settings");
                        if (b.m.equals(optString)) {
                            return;
                        }
                        objArr[1] = optString;
                        return;
                    }
                    if (com.byazt.ho.eb.eb()) {
                        String optString2 = com.byazt.yyx.sl.lg().optString("hook_kllk_arg1", "com." + com.byazt.oqj.eb.l + ".market");
                        if (!b.m.equals(optString2)) {
                            objArr[1] = optString2;
                        }
                        String optString3 = com.byazt.yyx.sl.lg().optString("hook_kllk_arg2", BaseConstants.KLLK_PROMOTION_NORMAL_PKG_INFO);
                        String optString4 = com.byazt.yyx.sl.lg().optString("hook_kllk_arg3", "m.store." + com.byazt.oqj.eb.l + "mobile.com");
                        intent.putExtra(com.byazt.oqj.eb.l + "_extra_pkg_name", optString3);
                        intent.putExtra("refererHost", optString4);
                        if (com.byazt.yyx.sl.lg().optInt("hook_kllk_arg4", 0) == 1) {
                            Intent intent2 = new Intent();
                            intent2.putExtra(com.byazt.oqj.eb.l + "_extra_pkg_name", optString3);
                            intent2.putExtra("refererHost", optString4);
                            intent.putExtra("android.intent.extra.INTENT", intent2);
                            return;
                        }
                        return;
                    }
                    if (com.byazt.ho.eb.st()) {
                        String optString5 = com.byazt.yyx.sl.lg().optString("hook_huawei_arg1", x.af);
                        if (!b.m.equals(optString5)) {
                            objArr[1] = optString5;
                        }
                        intent.putExtra("caller_package", com.byazt.yyx.sl.lg().optString("hook_huawei_arg2", x.af));
                    }
                }
            }
        }
    }
}
