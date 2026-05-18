package com.zjwh.android_wh_physicalfitness.mvi.home.plan;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.entity.WeekData;
import com.zjwh.android_wh_physicalfitness.model.RunCalendarModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "configModel", "Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarModel;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunPlanDetailActivity$loadWeekData$1 extends Lambda implements Function1<RunCalendarModel, Unit> {
    final /* synthetic */ WeekData $weekData;
    final /* synthetic */ RunPlanDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunPlanDetailActivity$loadWeekData$1(RunPlanDetailActivity runPlanDetailActivity, WeekData weekData) {
        super(1);
        this.this$0 = runPlanDetailActivity;
        this.$weekData = weekData;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(RunCalendarModel runCalendarModel) {
        invoke2(runCalendarModel);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull RunCalendarModel configModel) {
        Intrinsics.checkNotNullParameter(configModel, "configModel");
        this.this$0.fillWeekData(this.$weekData, configModel);
        final RunPlanDetailActivity runPlanDetailActivity = this.this$0;
        final WeekData weekData = this.$weekData;
        runPlanDetailActivity.getWeekCalendar(weekData, new Function1<RunCalendarModel, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.plan.RunPlanDetailActivity$loadWeekData$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RunCalendarModel runCalendarModel) {
                invoke2(runCalendarModel);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull RunCalendarModel calendarModel) {
                Intrinsics.checkNotNullParameter(calendarModel, "calendarModel");
                WeekData.this.setRunCalendarData(calendarModel);
                runPlanDetailActivity.updateDailyRunningData(WeekData.this, calendarModel);
            }
        });
    }
}
