package com.huawei.hms.availableupdate;

import android.app.Activity;
import com.huawei.hms.support.log.HMSLog;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c {
    public static final c b = new c();

    /* renamed from: a, reason: collision with root package name */
    private WeakReference<Activity> f5476a;

    public void a(Activity activity) {
        HMSLog.i("UpdateAdapterMgr", "onActivityCreate");
        Activity a2 = a();
        if (a2 != null) {
            a2.finish();
            HMSLog.i("UpdateAdapterMgr", "finish old activity.");
        }
        this.f5476a = new WeakReference<>(activity);
    }

    public boolean b() {
        Activity a2 = a();
        if (a2 == null) {
            return true;
        }
        if (a2.isTaskRoot()) {
            return false;
        }
        a2.finish();
        HMSLog.i("UpdateAdapterMgr", " finish old activity.");
        return true;
    }

    public void b(Activity activity) {
        HMSLog.i("UpdateAdapterMgr", "onActivityDestroy");
        Activity a2 = a();
        if (activity == null || !activity.equals(a2)) {
            return;
        }
        HMSLog.i("UpdateAdapterMgr", "reset");
        this.f5476a = null;
    }

    private Activity a() {
        Activity activity;
        WeakReference<Activity> weakReference = this.f5476a;
        if (weakReference == null || (activity = weakReference.get()) == null || activity.isFinishing()) {
            return null;
        }
        return activity;
    }
}
