package com.zjwh.android_wh_physicalfitness.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import androidx.annotation.RequiresPermission;
import com.geetest.deepknow.DPAPI;
import com.tencent.open.SocialConstants;
import com.umeng.analytics.MobclickAgent;
import com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunActivity;
import com.zjwh.android_wh_physicalfitness.mvi.login.LoginActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunEndActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunFreeActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunRandomActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunSequenceActivity;
import com.zjwh.android_wh_physicalfitness.service.BluetoothService;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0012\u0010\f\u001a\u00020\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000fJ\u0006\u0010\u0010\u001a\u00020\rJ\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0013\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0005J\u0012\u0010\u0013\u001a\u00020\t2\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u000fJ\u0006\u0010\u0016\u001a\u00020\tJ\u0012\u0010\u0017\u001a\u00020\t2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000fJ\u0012\u0010\u0018\u001a\u00020\t2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000fJ\u000e\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0005J\u0010\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u001c\u001a\u00020\tJ\u000e\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0005J\u0012\u0010\u001d\u001a\u00020\t2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000fJ\u000e\u0010\u001e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\u001f\u001a\u00020\tJ\u0010\u0010 \u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/ActivityStack;", "", "()V", "activities", "Ljava/util/LinkedList;", "Landroid/app/Activity;", "stack", "Ljava/util/Stack;", "appExit", "", "context", "Landroid/content/Context;", "contain", "", "activityClass", "Ljava/lang/Class;", "containSport", "currentActivity", "currentTopActivity", "finishActivity", SocialConstants.PARAM_ACT, "cls", "finishCurrentActivity", "moveFirst", "moveFirstInclude", "push", "registerActivity", "activity", "release", "remove", "returnToLogin", "returnToMain", "unRegisterActivity", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ActivityStack {

    @NotNull
    public static final ActivityStack INSTANCE = new ActivityStack();

    @NotNull
    private static final LinkedList<Activity> activities = new LinkedList<>();

    @NotNull
    private static final Stack<Activity> stack = new Stack<>();

    private ActivityStack() {
    }

    @RequiresPermission("android.permission.KILL_BACKGROUND_PROCESSES")
    public final void appExit(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            MobclickAgent.onProfileSignOff();
            MobclickAgent.onKillProcess(context);
            DPAPI.getInstance(context.getApplicationContext()).closeSQL();
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            Log.getInstanceLog().flushAndCloseWriterBuffers();
            SportLogUtils.getInstanceLog().flushAndCloseWriterBuffers();
            context.stopService(new Intent(context, (Class<?>) BluetoothService.class));
            SPUtils.removeParam(DeviceInfo.SP_CACHE_IMEI);
            Object systemService = context.getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ((ActivityManager) systemService).killBackgroundProcesses(context.getPackageName());
            finishActivity();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final boolean contain(@NotNull Class<?> activityClass) {
        Intrinsics.checkNotNullParameter(activityClass, "activityClass");
        LinkedList<Activity> linkedList = activities;
        if (!(!linkedList.isEmpty())) {
            return false;
        }
        Iterator<Activity> it = linkedList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getClass(), activityClass)) {
                return true;
            }
        }
        return false;
    }

    public final boolean containSport() {
        LinkedList<Activity> linkedList = activities;
        if (!(!linkedList.isEmpty())) {
            return false;
        }
        Iterator<Activity> it = linkedList.iterator();
        while (it.hasNext()) {
            Activity next = it.next();
            if (Intrinsics.areEqual(next.getClass(), RunRandomActivity.class) || Intrinsics.areEqual(next.getClass(), RunFreeActivity.class) || Intrinsics.areEqual(next.getClass(), RunSequenceActivity.class) || Intrinsics.areEqual(next.getClass(), RunEndActivity.class) || Intrinsics.areEqual(next.getClass(), ExerciseRunActivity.class)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final Activity currentActivity() {
        LinkedList<Activity> linkedList = activities;
        if (linkedList.size() <= 0) {
            return null;
        }
        Activity first = linkedList.getFirst();
        if (!first.isFinishing()) {
            return first;
        }
        if (linkedList.size() > 1) {
            return linkedList.get(1);
        }
        return null;
    }

    @Nullable
    public final Activity currentTopActivity() {
        try {
            return stack.lastElement();
        } catch (Exception unused) {
            return null;
        }
    }

    public final void finishActivity() {
        try {
            Iterator<Activity> it = activities.iterator();
            while (it.hasNext()) {
                it.next().finish();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        release();
        Process.killProcess(Process.myPid());
        System.exit(0);
    }

    public final void finishCurrentActivity() {
        try {
            Activity pop = stack.pop();
            if (pop != null) {
                pop.finish();
            }
        } catch (Exception unused) {
        }
    }

    public final void moveFirst(@NotNull Class<?> activityClass) {
        Intrinsics.checkNotNullParameter(activityClass, "activityClass");
        LinkedList<Activity> linkedList = activities;
        if (!linkedList.isEmpty()) {
            Iterator<Activity> it = linkedList.iterator();
            while (it.hasNext()) {
                Activity next = it.next();
                if (Intrinsics.areEqual(next.getClass(), activityClass)) {
                    int indexOf = activities.indexOf(next);
                    for (int i = 0; i < indexOf; i++) {
                        activities.get(i).finish();
                    }
                    return;
                }
            }
        }
    }

    public final void moveFirstInclude(@NotNull Class<?> activityClass) {
        Intrinsics.checkNotNullParameter(activityClass, "activityClass");
        LinkedList<Activity> linkedList = activities;
        if (!linkedList.isEmpty()) {
            Iterator<Activity> it = linkedList.iterator();
            while (it.hasNext()) {
                Activity next = it.next();
                if (Intrinsics.areEqual(next.getClass(), activityClass)) {
                    int indexOf = activities.indexOf(next);
                    if (indexOf < 0) {
                        return;
                    }
                    int i = 0;
                    while (true) {
                        activities.get(i).finish();
                        if (i == indexOf) {
                            return;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
    }

    public final void push(@NotNull Activity act) {
        Intrinsics.checkNotNullParameter(act, "act");
        stack.push(act);
    }

    public final void registerActivity(@Nullable Activity activity) {
        LinkedList<Activity> linkedList = activities;
        if (CollectionsKt.contains(linkedList, activity)) {
            return;
        }
        linkedList.addFirst(activity);
    }

    public final void release() {
        LinkedList<Activity> linkedList = activities;
        if (!linkedList.isEmpty()) {
            linkedList.clear();
        }
    }

    public final void remove(@NotNull Class<?> activityClass) {
        Intrinsics.checkNotNullParameter(activityClass, "activityClass");
        LinkedList<Activity> linkedList = activities;
        if (!linkedList.isEmpty()) {
            Iterator<Activity> it = linkedList.iterator();
            while (it.hasNext()) {
                Activity next = it.next();
                if (Intrinsics.areEqual(next.getClass(), activityClass)) {
                    LinkedList<Activity> linkedList2 = activities;
                    int indexOf = linkedList2.indexOf(next);
                    linkedList2.get(indexOf).finish();
                    linkedList2.remove(indexOf);
                    return;
                }
            }
        }
    }

    public final void returnToLogin(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedList<Activity> linkedList = activities;
        if (!linkedList.isEmpty()) {
            int size = linkedList.size();
            for (int i = 0; i < size; i++) {
                Activity activity = activities.get(i);
                Intrinsics.checkNotNullExpressionValue(activity, "get(...)");
                Activity activity2 = activity;
                if (i == r2.size() - 1 && (activity2 instanceof LoginActivity)) {
                    return;
                }
                activity2.finish();
            }
        }
        Intent intent = new Intent(context, (Class<?>) LoginActivity.class);
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    public final void returnToMain() {
        LinkedList<Activity> linkedList = activities;
        if (!linkedList.isEmpty()) {
            Iterator<Activity> it = linkedList.iterator();
            while (it.hasNext()) {
                Activity next = it.next();
                if (!(next instanceof HomeActivity)) {
                    next.finish();
                }
            }
        }
    }

    public final void unRegisterActivity(@Nullable Activity activity) {
        LinkedList<Activity> linkedList = activities;
        TypeIntrinsics.asMutableCollection(linkedList).remove(activity);
        if (linkedList.size() <= 0) {
            SPUtils.removeParam(DeviceInfo.SP_CACHE_IMEI);
        }
    }

    public final void finishActivity(@NotNull Activity act) {
        Intrinsics.checkNotNullParameter(act, "act");
        try {
            stack.remove(act);
            act.finish();
        } catch (Exception unused) {
        }
    }

    public final void remove(@NotNull Activity act) {
        Intrinsics.checkNotNullParameter(act, "act");
        try {
            stack.remove(act);
        } catch (Exception unused) {
        }
    }

    public final void finishActivity(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        Iterator<Activity> it = stack.iterator();
        while (it.hasNext()) {
            Activity next = it.next();
            if (Intrinsics.areEqual(next.getClass(), cls)) {
                Intrinsics.checkNotNull(next);
                finishActivity(next);
            }
        }
    }
}
