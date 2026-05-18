package com.heytap.mspsdk.core.crash;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.heytap.mspsdk.constants.Constants;
import com.heytap.mspsdk.log.MspLog;
import com.heytap.mspsdk.util.e;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static Map<String, List<c>> f4898a;
    private static b b = new b();

    /* renamed from: com.heytap.mspsdk.core.crash.a$a, reason: collision with other inner class name */
    public static class C0442a {

        /* renamed from: a, reason: collision with root package name */
        private static final a f4899a = new a();
    }

    public static a a() {
        return C0442a.f4899a;
    }

    private void b(final Context context) {
        com.heytap.mspsdk.executor.b.a().a(new Runnable() { // from class: com.heytap.mspsdk.core.crash.OooO0OO
            @Override // java.lang.Runnable
            public final void run() {
                a.this.e(context);
            }
        });
    }

    private synchronized void c(final Context context) {
        com.heytap.mspsdk.executor.b.a().a(new Runnable() { // from class: com.heytap.mspsdk.core.crash.OooO00o
            @Override // java.lang.Runnable
            public final void run() {
                a.d(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(Context context) {
        try {
            new e(context, Constants.SP_COMMON_FILE, 0).a("key_version_code").a("key_version_name").a("key_crash_count").a("key_launch_count").a("key_process_name").a();
        } catch (Exception e) {
            MspLog.e("AppCrashManager", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(Context context) {
        int intValue = ((Integer) new e(context, Constants.SP_COMMON_FILE, 0).a("key_version_code", 0)).intValue();
        if (intValue > 0) {
            com.heytap.mspsdk.core.b a2 = com.heytap.mspsdk.core.b.a(context);
            int e = a2.e();
            String d = a2.d();
            if (e > intValue) {
                a(context, e, d);
            }
        }
    }

    public static String a(Context context, String str) {
        return str.contains("com.heytap.htms") ? str.replace("com.heytap.htms", com.heytap.mspsdk.core.b.a(context).f()) : str;
    }

    private synchronized void b(final Context context, final String str, final int i, final int i2, final int i3, final String str2) {
        com.heytap.mspsdk.executor.b.a().a(new Runnable() { // from class: com.heytap.mspsdk.core.crash.OooO0O0
            @Override // java.lang.Runnable
            public final void run() {
                a.c(context, str, i, i2, i3, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Context context, String str, int i, int i2, int i3, String str2) {
        try {
            e eVar = new e(context, Constants.SP_COMMON_FILE, 0);
            eVar.b("key_process_name", str);
            eVar.b("key_crash_count", Integer.valueOf(i));
            eVar.b("key_launch_count", Integer.valueOf(i2));
            eVar.b("key_version_code", Integer.valueOf(i3));
            eVar.b("key_version_name", str2);
            eVar.a();
        } catch (Exception e) {
            MspLog.e("AppCrashManager", e);
        }
    }

    public void a(Context context) {
        MspLog.d("AppCrashManager", "registerCrashReceiver");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.heytap.htms.sub_process_crash");
        int i = Build.VERSION.SDK_INT;
        Context applicationContext = context.getApplicationContext();
        if (i >= 33) {
            applicationContext.registerReceiver(b, intentFilter, 4);
        } else {
            applicationContext.registerReceiver(b, intentFilter);
        }
    }

    public synchronized void a(Context context, int i, String str) {
        c(context);
        for (String str2 : f4898a.keySet()) {
            List<c> list = f4898a.get(str2);
            if (list != null && list.size() > 0) {
                Iterator<c> it = list.iterator();
                while (it.hasNext()) {
                    it.next().a(str2, i, str);
                }
            }
        }
    }

    public synchronized void a(Context context, String str, int i, int i2, int i3, String str2) {
        b(context, str, i, i2, i3, str2);
        if (f4898a.containsKey(str)) {
            List<c> list = f4898a.get(str);
            if (list != null && list.size() > 0) {
                Iterator<c> it = list.iterator();
                while (it.hasNext()) {
                    it.next().a(i2, i, str, i3, str2);
                }
            }
        }
    }

    public synchronized void a(Context context, String str, c cVar) {
        try {
            MspLog.d("AppCrashManager", "addMspProcessCrashListener:" + str);
            if (f4898a == null) {
                a(new ConcurrentHashMap());
            }
            List<c> list = f4898a.containsKey(str) ? f4898a.get(str) : null;
            if (list == null) {
                list = new CopyOnWriteArrayList<>();
            }
            if (list.size() > 10) {
                return;
            }
            list.add(cVar);
            f4898a.put(str, list);
            b(context);
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void a(Map<String, List<c>> map) {
        f4898a = map;
    }
}
