package com.byazt.ud;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.byazt.hd.ax;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 240, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static com.byazt.ku.k iy;
    public long ax;
    public long dm;
    public long e;
    public String ek;
    public Context ix;
    public String lg;
    public long m;
    public String mi;
    public long sl;
    public Application st;
    public String t;
    public String v;
    public List<String> l = new ArrayList();
    public List<Long> k = new ArrayList();
    public List<String> eb = new ArrayList();
    public List<Long> re = new ArrayList();
    public int f = 0;
    public boolean q = false;
    public final Application.ActivityLifecycleCallbacks g = new Application.ActivityLifecycleCallbacks() { // from class: com.byazt.ud.ix.1
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            ix.this.mi = ix.iy == null ? activity.getClass().getName() : ix.iy.st(activity);
            ix.this.dm = System.currentTimeMillis();
            ix.this.l.add(ix.this.mi);
            ix.this.k.add(Long.valueOf(ix.this.dm));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            String name = ix.iy == null ? activity.getClass().getName() : ix.iy.st(activity);
            int indexOf = ix.this.l.indexOf(name);
            if (indexOf >= 0 && indexOf < ix.this.l.size()) {
                ix.this.l.remove(indexOf);
                ix.this.k.remove(indexOf);
            }
            ix.this.eb.add(name);
            ix.this.re.add(Long.valueOf(System.currentTimeMillis()));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            ix.this.t = ix.iy == null ? activity.getClass().getName() : ix.iy.st(activity);
            ix.this.ax = System.currentTimeMillis();
            ix.re(ix.this);
            if (ix.this.f <= 0) {
                ix.this.q = false;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            ix.this.v = ix.iy == null ? activity.getClass().getName() : ix.iy.st(activity);
            ix.this.sl = System.currentTimeMillis();
            ix.this.q = true;
            ix.eb(ix.this);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            ix.this.lg = ix.iy == null ? activity.getClass().getName() : ix.iy.st(activity);
            ix.this.m = System.currentTimeMillis();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            ix.this.ek = ix.iy == null ? activity.getClass().getName() : ix.iy.st(activity);
            ix.this.e = System.currentTimeMillis();
        }
    };

    public ix(@NonNull Context context) {
        this.ix = context;
        if (context instanceof Application) {
            this.st = (Application) context;
        }
        eb();
    }

    public static /* synthetic */ int eb(ix ixVar) {
        int i = ixVar.f;
        ixVar.f = i + 1;
        return i;
    }

    public static /* synthetic */ int re(ix ixVar) {
        int i = ixVar.f;
        ixVar.f = i - 1;
        return i;
    }

    private JSONArray mi() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.eb;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < this.eb.size(); i++) {
                try {
                    jSONArray.put(st(this.eb.get(i), this.re.get(i).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    private JSONArray re() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.l;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < this.l.size(); i++) {
                try {
                    jSONArray.put(st(this.l.get(i), this.k.get(i).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    private void eb() {
        Application application = this.st;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(this.g);
        }
    }

    public JSONArray ix() {
        ActivityManager activityManager;
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ComponentName componentName;
        ComponentName componentName2;
        int i;
        ComponentName componentName3;
        ComponentName componentName4;
        JSONArray jSONArray = new JSONArray();
        try {
            activityManager = (ActivityManager) this.ix.getSystemService("activity");
        } catch (Exception unused) {
        }
        if (activityManager == null || (runningTasks = activityManager.getRunningTasks(5)) == null) {
            return jSONArray;
        }
        for (ActivityManager.RunningTaskInfo runningTaskInfo : runningTasks) {
            if (runningTaskInfo != null) {
                componentName = runningTaskInfo.baseActivity;
                if (componentName != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", runningTaskInfo.id);
                        componentName2 = runningTaskInfo.baseActivity;
                        jSONObject.put("package_name", componentName2.getPackageName());
                        jSONObject.put("description", runningTaskInfo.description);
                        i = runningTaskInfo.numActivities;
                        jSONObject.put("number_of_activities", i);
                        jSONObject.put("number_of_running_activities", runningTaskInfo.numRunning);
                        componentName3 = runningTaskInfo.topActivity;
                        jSONObject.put("topActivity", componentName3.toString());
                        componentName4 = runningTaskInfo.baseActivity;
                        jSONObject.put("baseActivity", componentName4.toString());
                        jSONArray.put(jSONObject);
                    } catch (JSONException unused2) {
                    }
                }
            }
        }
        return jSONArray;
    }

    public boolean l() {
        return this.q;
    }

    private JSONObject st(String str, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put(CrashHianalyticsData.TIME, j);
        } catch (JSONException e) {
            ax.st(e);
        }
        return jSONObject;
    }

    public JSONObject st() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("last_create_activity", st(this.mi, this.dm));
            jSONObject.put("last_start_activity", st(this.lg, this.m));
            jSONObject.put("last_resume_activity", st(this.v, this.sl));
            jSONObject.put("last_pause_activity", st(this.t, this.ax));
            jSONObject.put("last_stop_activity", st(this.ek, this.e));
            jSONObject.put("alive_activities", re());
            jSONObject.put("finish_activities", mi());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
