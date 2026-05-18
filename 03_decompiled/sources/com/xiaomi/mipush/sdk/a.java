package com.xiaomi.mipush.sdk;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.push.dt;
import com.xiaomi.push.du;
import com.xiaomi.push.gg;
import com.xiaomi.push.gq;
import com.xiaomi.push.hf;
import com.xiaomi.push.service.an;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@TargetApi(14)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with other field name */
    private final ConcurrentHashMap<String, ConcurrentHashMap<String, String>> f72a = new ConcurrentHashMap<>();

    /* renamed from: a, reason: collision with root package name */
    private final Set<String> f11807a = new HashSet();

    /* renamed from: a, reason: collision with other field name */
    private final ScheduledExecutorService f73a = Executors.newScheduledThreadPool(0);

    /* JADX INFO: Access modifiers changed from: private */
    public String a(ComponentName componentName, String str) {
        if (componentName == null || TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m131a("component｜type is null when create component key");
            return null;
        }
        return componentName.hashCode() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + str;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        a(activity, "32");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        a(activity, "10");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        try {
            Intent intent = activity.getIntent();
            if (intent == null) {
                return;
            }
            String stringExtra = intent.getStringExtra("messageId");
            int intExtra = intent.getIntExtra("eventMessageType", -1);
            if (TextUtils.isEmpty(stringExtra) || intExtra <= 0 || this.f11807a.contains(stringExtra)) {
                return;
            }
            this.f11807a.add(stringExtra);
            if (intExtra == 3000) {
                du.a(activity.getApplicationContext()).a(activity.getPackageName(), dt.m440a(intExtra), stringExtra, MspSdkCode.CODE_DOWNLOADING_OR_INSTALLING, null);
            } else if (intExtra == 1000) {
                du.a(activity.getApplicationContext()).a(activity.getPackageName(), dt.m440a(intExtra), stringExtra, 1008, null);
            }
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.d("An error occurred in onActivityResumed method: ".concat(String.valueOf(th)));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    private void a(Activity activity, final String str) {
        final long currentTimeMillis = System.currentTimeMillis();
        if (activity == null || TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m131a("activity|type is null when record lifecycle");
            return;
        }
        final Context applicationContext = activity.getApplicationContext();
        final Intent intent = activity.getIntent();
        final ComponentName componentName = activity.getComponentName();
        if (applicationContext == null || intent == null || componentName == null) {
            com.xiaomi.channel.commonutils.logger.b.m131a("ctx|intent|componentName is null when record lifecycle");
        } else {
            this.f73a.submit(new Runnable() { // from class: com.xiaomi.mipush.sdk.a.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (a.this.m157a(applicationContext)) {
                            final String stringExtra = intent.getStringExtra("messageId");
                            if (TextUtils.isEmpty(stringExtra)) {
                                return;
                            }
                            int i = 0;
                            if (intent.getBooleanExtra("mipush_notified", false)) {
                                boolean booleanExtra = intent.getBooleanExtra("pushTargetComponent", false);
                                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) a.this.f72a.get(stringExtra);
                                if (concurrentHashMap == null) {
                                    concurrentHashMap = new ConcurrentHashMap();
                                    a.this.f72a.put(stringExtra, concurrentHashMap);
                                }
                                String a2 = a.this.a(componentName, str);
                                if (TextUtils.isEmpty(a2)) {
                                    com.xiaomi.channel.commonutils.logger.b.m131a("component Key is null when record lifecycle");
                                    return;
                                }
                                concurrentHashMap.put(a2, String.valueOf(currentTimeMillis));
                                boolean equals = TextUtils.equals("10", str);
                                if (!booleanExtra) {
                                    i = 5;
                                } else if (equals) {
                                    i = 3;
                                }
                                a.this.f73a.schedule(new Runnable() { // from class: com.xiaomi.mipush.sdk.a.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                        a.this.a(applicationContext, stringExtra);
                                    }
                                }, i, TimeUnit.SECONDS);
                            }
                        }
                    } catch (Throwable th) {
                        com.xiaomi.channel.commonutils.logger.b.d("an error occurred in lifecycle event: ".concat(String.valueOf(th)));
                    }
                }
            });
        }
    }

    private static void a(Application application) {
        application.registerActivityLifecycleCallbacks(new a());
    }

    public static void a(Context context) {
        a((Application) context.getApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str) {
        try {
            if (context == null) {
                com.xiaomi.channel.commonutils.logger.b.m131a("ctx is null when report activity lifecycle");
                return;
            }
            if (TextUtils.isEmpty(str)) {
                com.xiaomi.channel.commonutils.logger.b.m131a("msgId is null when report activity lifecycle");
                return;
            }
            String packageName = context.getPackageName();
            if (TextUtils.isEmpty(packageName)) {
                com.xiaomi.channel.commonutils.logger.b.m131a("pkg is null when report activity lifecycle");
                return;
            }
            ConcurrentHashMap<String, String> remove = this.f72a.remove(str);
            if (remove != null && !remove.isEmpty()) {
                String m159a = b.m158a(context).m159a();
                hf hfVar = new hf(str, false);
                hfVar.c(gq.SDK_START_ACTIVITY_LIFECYCLE.f569a);
                hfVar.b(m159a);
                hfVar.d(packageName);
                HashMap hashMap = new HashMap();
                hfVar.f708a = hashMap;
                hashMap.putAll(remove);
                u.a(context).a(hfVar, gg.Notification, false, false, null, true, packageName, m159a, true, false, an.p);
            }
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.d("an error occurred in send lifecycle event : ".concat(String.valueOf(th)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: collision with other method in class */
    public boolean m157a(Context context) {
        return !com.xiaomi.push.j.m708a(context) && com.xiaomi.push.j.m707a();
    }
}
