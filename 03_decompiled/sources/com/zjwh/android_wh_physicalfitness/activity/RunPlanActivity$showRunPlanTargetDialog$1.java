package com.zjwh.android_wh_physicalfitness.activity;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityRunPlanBinding;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "distance", "", "weekdays", "", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class RunPlanActivity$showRunPlanTargetDialog$1 extends Lambda implements Function2<String, List<? extends Integer>, Unit> {
    final /* synthetic */ RunPlanActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunPlanActivity$showRunPlanTargetDialog$1(RunPlanActivity runPlanActivity) {
        super(2);
        this.this$0 = runPlanActivity;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull String distance, @NotNull List<Integer> weekdays) {
        int i;
        int i2;
        ActivityRunPlanBinding binding;
        Intrinsics.checkNotNullParameter(distance, "distance");
        Intrinsics.checkNotNullParameter(weekdays, "weekdays");
        i = this.this$0.dailyDistance;
        this.this$0.dailyDistance = Integer.parseInt(StringsKt.replace$default(distance, "km", "", false, 4, (Object) null));
        i2 = this.this$0.dailyDistance;
        AppExtendKt.log("showRunPlanTargetDialog回调 - dailyDistance从 " + i + " 更新为 " + i2);
        this.this$0.weeklyFrequency = weekdays;
        this.this$0.updateTargetDisplay();
        binding = this.this$0.getBinding();
        binding.runPlanWeeklyFrequencyValue.setText(String.valueOf(weekdays.size()));
        this.this$0.checkPlanAchievability();
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, List<? extends Integer> list) {
        invoke2(str, (List<Integer>) list);
        return Unit.INSTANCE;
    }
}
