package com.heytap.mspsdk.common;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.heytap.mspsdk.log.MspLog;
import com.yfanads.android.qapp.Val;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    private Activity f4893a;

    /* renamed from: com.heytap.mspsdk.common.a$a, reason: collision with other inner class name */
    public static class C0441a {

        /* renamed from: a, reason: collision with root package name */
        private static final a f4894a = new a();
    }

    private a() {
    }

    public static a a() {
        return C0441a.f4894a;
    }

    private static Activity c() {
        StringBuilder sb;
        MspLog.d("ActivityLifeCallBack", "get activity from reflect");
        try {
            Class<?> cls = Class.forName(Val.AT);
            Object invoke = cls.getMethod(Val.CAT, null).invoke(null, null);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            for (Object obj : ((Map) declaredField.get(invoke)).values()) {
                Class<?> cls2 = obj.getClass();
                Field declaredField2 = cls2.getDeclaredField("paused");
                declaredField2.setAccessible(true);
                if (!declaredField2.getBoolean(obj)) {
                    Field declaredField3 = cls2.getDeclaredField("activity");
                    declaredField3.setAccessible(true);
                    return (Activity) declaredField3.get(obj);
                }
            }
        } catch (ClassNotFoundException e) {
            e = e;
            sb = new StringBuilder();
            sb.append("getActivityReflect: ");
            sb.append(e.getMessage());
            MspLog.e("ActivityLifeCallBack", sb.toString());
            return null;
        } catch (IllegalAccessException e2) {
            e = e2;
            sb = new StringBuilder();
            sb.append("getActivityReflect: ");
            sb.append(e.getMessage());
            MspLog.e("ActivityLifeCallBack", sb.toString());
            return null;
        } catch (NoSuchFieldException e3) {
            e = e3;
            sb = new StringBuilder();
            sb.append("getActivityReflect: ");
            sb.append(e.getMessage());
            MspLog.e("ActivityLifeCallBack", sb.toString());
            return null;
        } catch (NoSuchMethodException e4) {
            e = e4;
            sb = new StringBuilder();
            sb.append("getActivityReflect: ");
            sb.append(e.getMessage());
            MspLog.e("ActivityLifeCallBack", sb.toString());
            return null;
        } catch (InvocationTargetException e5) {
            e = e5;
            sb = new StringBuilder();
            sb.append("getActivityReflect: ");
            sb.append(e.getMessage());
            MspLog.e("ActivityLifeCallBack", sb.toString());
            return null;
        }
        return null;
    }

    public Activity b() {
        Activity activity = this.f4893a;
        return activity == null ? c() : activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        MspLog.iIgnore("ActivityLifeCallBack", "onActivityCreated " + activity.getClass().getSimpleName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f4893a = null;
        MspLog.iIgnore("ActivityLifeCallBack", "onActivityPaused " + activity.getClass().getSimpleName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f4893a = activity;
        MspLog.iIgnore("ActivityLifeCallBack", "onActivityResumed " + activity.getClass().getSimpleName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        MspLog.iIgnore("ActivityLifeCallBack", "onActivityStopped " + activity.getClass().getSimpleName());
    }
}
