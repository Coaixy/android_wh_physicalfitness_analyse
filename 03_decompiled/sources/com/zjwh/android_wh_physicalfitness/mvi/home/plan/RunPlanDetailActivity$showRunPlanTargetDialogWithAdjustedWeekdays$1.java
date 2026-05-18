package com.zjwh.android_wh_physicalfitness.mvi.home.plan;

import com.cdo.oaps.ad.Launcher;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "distance", "", "weekdays", "", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunPlanDetailActivity$showRunPlanTargetDialogWithAdjustedWeekdays$1 extends Lambda implements Function2<String, List<? extends Integer>, Unit> {
    final /* synthetic */ RunPlanDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunPlanDetailActivity$showRunPlanTargetDialogWithAdjustedWeekdays$1(RunPlanDetailActivity runPlanDetailActivity) {
        super(2);
        this.this$0 = runPlanDetailActivity;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull String distance, @NotNull List<Integer> weekdays) {
        Intrinsics.checkNotNullParameter(distance, "distance");
        Intrinsics.checkNotNullParameter(weekdays, "weekdays");
        this.this$0.updateRunWeekdays(weekdays);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, List<? extends Integer> list) {
        invoke2(str, (List<Integer>) list);
        return Unit.INSTANCE;
    }
}
