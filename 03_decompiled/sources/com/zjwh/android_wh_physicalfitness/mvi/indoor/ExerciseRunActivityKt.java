package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import android.app.Activity;
import com.flyjingfish.android_aop_annotation.aop_anno.AopKeep;
import com.flyjingfish.android_aop_annotation.utils.InvokeMethod;
import com.flyjingfish.android_aop_annotation.utils.JoinPointLock;
import com.hjq.permissions.Permission;
import com.zjwh.android_wh_physicalfitness.aop.Permissions;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"startExerciseRunActivity", "", "activity", "Landroid/app/Activity;", "startTime", "", "(Landroid/app/Activity;Ljava/lang/Long;)V", "sportsword_1_3_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseRunActivityKt {
    private static final JoinPointLock startExerciseRunActivity$$ec827af1e460c04a28beef6db5aa7153$$AndroidAOPField = new JoinPointLock();

    public class Invokedad04fa204ce4d8e440d3726c0b623b5 implements InvokeMethod {
        @Override // com.flyjingfish.android_aop_annotation.utils.InvokeMethod
        public native Object invoke(Object obj, Object[] objArr);
    }

    @Permissions(requestCode = {"用户获取步数传感器，提供记步补偿", "用于获取用户的精准定位，生成跑步轨迹", "用于获取用户的粗略定位", "用于记录用户定位信息", "用户获取步数传感器，提供记步补偿", "用于后台使用传感器，避免灭屏后传感器不工作"}, value = {Permission.ACTIVITY_RECOGNITION, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", Permission.MANAGE_EXTERNAL_STORAGE, Permission.BODY_SENSORS, Permission.BODY_SENSORS_BACKGROUND})
    @AopKeep
    public static final native void startExerciseRunActivity(@NotNull Activity activity, @Nullable Long l);

    @AopKeep
    public static final native void startExerciseRunActivity$$ec827af1e460c04a28beef6db5aa7153$$AndroidAOP(@NotNull Activity activity, @Nullable Long l);

    public static /* synthetic */ void startExerciseRunActivity$default(Activity activity, Long l, int i, Object obj) {
        if ((i & 2) != 0) {
            l = null;
        }
        startExerciseRunActivity(activity, l);
    }
}
