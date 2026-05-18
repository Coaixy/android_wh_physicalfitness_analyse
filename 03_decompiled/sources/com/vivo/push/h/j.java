package com.vivo.push.h;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class j extends com.vivo.push.s {
    public j(com.vivo.push.v vVar) {
        super(vVar);
    }

    private static List<ResolveInfo> a(Context context) {
        List<ResolveInfo> list;
        Intent intent = new Intent("com.vivo.pushservice.action.RECEIVE");
        intent.setPackage(context.getPackageName());
        try {
            list = context.getPackageManager().queryBroadcastReceivers(intent, 576);
        } catch (Exception unused) {
            list = null;
        }
        if (list != null && list.size() > 0) {
            return list;
        }
        Intent intent2 = new Intent("com.vivo.pushclient.action.RECEIVE");
        intent2.setPackage(context.getPackageName());
        try {
            return context.getPackageManager().queryBroadcastReceivers(intent2, 576);
        } catch (Exception unused2) {
            return list;
        }
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        String str;
        String str2;
        if (this.f11701a.getPackageName().equals(com.vivo.push.util.aa.a(this.f11701a))) {
            return;
        }
        com.vivo.push.b.j jVar = (com.vivo.push.b.j) vVar;
        int e = jVar.e();
        int f = jVar.f();
        com.vivo.push.util.t.d("OnChangePushStatusTask", "OnChangePushStatusTask serviceStatus is " + e + " ; receiverStatus is " + f);
        if (e == 2) {
            Context context = this.f11701a;
            Intent intent = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 576);
            if (queryIntentServices == null || queryIntentServices.size() <= 0) {
                str = "disableService error: can not find push service.";
                com.vivo.push.util.t.a("OnChangePushStatusTask", str);
            } else {
                PackageManager packageManager = context.getPackageManager();
                ComponentName componentName = new ComponentName(context, queryIntentServices.get(0).serviceInfo.name);
                if (packageManager.getComponentEnabledSetting(componentName) != 2) {
                    packageManager.setComponentEnabledSetting(componentName, 2, 1);
                    str2 = "disableService push service.";
                } else {
                    str2 = "push service has disabled";
                }
                com.vivo.push.util.t.d("OnChangePushStatusTask", str2);
            }
        } else if (e == 1) {
            Context context2 = this.f11701a;
            Intent intent2 = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
            intent2.setPackage(context2.getPackageName());
            List<ResolveInfo> queryIntentServices2 = context2.getPackageManager().queryIntentServices(intent2, 576);
            if (queryIntentServices2 == null || queryIntentServices2.size() <= 0) {
                str = "enableService error: can not find push service.";
                com.vivo.push.util.t.a("OnChangePushStatusTask", str);
            } else {
                PackageManager packageManager2 = context2.getPackageManager();
                ComponentName componentName2 = new ComponentName(context2, queryIntentServices2.get(0).serviceInfo.name);
                if (packageManager2.getComponentEnabledSetting(componentName2) != 1) {
                    packageManager2.setComponentEnabledSetting(componentName2, 1, 1);
                    str2 = "enableService push service.";
                } else {
                    str2 = "push service has enabled";
                }
                com.vivo.push.util.t.d("OnChangePushStatusTask", str2);
            }
        } else if (e == 0) {
            Context context3 = this.f11701a;
            Intent intent3 = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
            intent3.setPackage(context3.getPackageName());
            List<ResolveInfo> queryIntentServices3 = context3.getPackageManager().queryIntentServices(intent3, 576);
            if (queryIntentServices3 == null || queryIntentServices3.size() <= 0) {
                str = "defaultService error: can not find push service.";
                com.vivo.push.util.t.a("OnChangePushStatusTask", str);
            } else {
                PackageManager packageManager3 = context3.getPackageManager();
                ComponentName componentName3 = new ComponentName(context3, queryIntentServices3.get(0).serviceInfo.name);
                if (packageManager3.getComponentEnabledSetting(componentName3) != 0) {
                    packageManager3.setComponentEnabledSetting(componentName3, 0, 1);
                    str2 = "defaultService push service.";
                    com.vivo.push.util.t.d("OnChangePushStatusTask", str2);
                } else {
                    com.vivo.push.util.t.d("OnChangePushStatusTask", "push service has defaulted");
                }
            }
        }
        if (f == 2) {
            Context context4 = this.f11701a;
            List<ResolveInfo> a2 = a(context4);
            if (a2 == null || a2.size() <= 0) {
                com.vivo.push.util.t.a("OnChangePushStatusTask", "disableReceiver error: can not find push service.");
                return;
            }
            String str3 = a2.get(0).activityInfo.name;
            if (TextUtils.isEmpty(str3)) {
                com.vivo.push.util.t.d("OnChangePushStatusTask", "disableReceiver error: className is null. ");
                return;
            }
            PackageManager packageManager4 = context4.getPackageManager();
            ComponentName componentName4 = new ComponentName(context4, str3);
            if (packageManager4.getComponentEnabledSetting(componentName4) == 2) {
                com.vivo.push.util.t.d("OnChangePushStatusTask", "push service has disableReceiver ");
                return;
            } else {
                packageManager4.setComponentEnabledSetting(componentName4, 2, 1);
                com.vivo.push.util.t.d("OnChangePushStatusTask", "push service disableReceiver ");
                return;
            }
        }
        if (f == 1) {
            Context context5 = this.f11701a;
            List<ResolveInfo> a3 = a(context5);
            if (a3 == null || a3.size() <= 0) {
                com.vivo.push.util.t.a("OnChangePushStatusTask", "enableReceiver error: can not find push service.");
                return;
            }
            String str4 = a3.get(0).activityInfo.name;
            if (TextUtils.isEmpty(str4)) {
                com.vivo.push.util.t.d("OnChangePushStatusTask", "enableReceiver error: className is null. ");
                return;
            }
            PackageManager packageManager5 = context5.getPackageManager();
            ComponentName componentName5 = new ComponentName(context5, str4);
            if (packageManager5.getComponentEnabledSetting(componentName5) == 1) {
                com.vivo.push.util.t.d("OnChangePushStatusTask", "push service has enableReceiver ");
                return;
            } else {
                packageManager5.setComponentEnabledSetting(componentName5, 1, 1);
                com.vivo.push.util.t.d("OnChangePushStatusTask", "push service enableReceiver ");
                return;
            }
        }
        if (f == 0) {
            Context context6 = this.f11701a;
            List<ResolveInfo> a4 = a(context6);
            if (a4 == null || a4.size() <= 0) {
                com.vivo.push.util.t.a("OnChangePushStatusTask", "defaultReceiver error: can not find push service.");
                return;
            }
            String str5 = a4.get(0).activityInfo.name;
            if (TextUtils.isEmpty(str5)) {
                com.vivo.push.util.t.d("OnChangePushStatusTask", "defaultReceiver error: className is null. ");
                return;
            }
            PackageManager packageManager6 = context6.getPackageManager();
            ComponentName componentName6 = new ComponentName(context6, str5);
            if (packageManager6.getComponentEnabledSetting(componentName6) == 0) {
                com.vivo.push.util.t.d("OnChangePushStatusTask", "push service has defaulted");
            } else {
                packageManager6.setComponentEnabledSetting(componentName6, 0, 1);
                com.vivo.push.util.t.d("OnChangePushStatusTask", "push service defaultReceiver ");
            }
        }
    }
}
