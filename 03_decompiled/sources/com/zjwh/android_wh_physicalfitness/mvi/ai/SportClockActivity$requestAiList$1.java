package com.zjwh.android_wh_physicalfitness.mvi.ai;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.adapter.SportClockActivityAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivitySportClockBinding;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportRecord;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportRecord;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportClockActivity$requestAiList$1 extends Lambda implements Function1<SportRecord, Unit> {
    final /* synthetic */ Function1<SportRecord, Job> $request2;
    final /* synthetic */ boolean $today;
    final /* synthetic */ SportClockActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SportClockActivity$requestAiList$1(SportClockActivity sportClockActivity, boolean z, Function1<? super SportRecord, ? extends Job> function1) {
        super(1);
        this.this$0 = sportClockActivity;
        this.$today = z;
        this.$request2 = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SportRecord sportRecord) {
        invoke2(sportRecord);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull SportRecord httpData) {
        ActivitySportClockBinding binding;
        SportClockActivityAdapter sportClockActivityAdapter;
        Intrinsics.checkNotNullParameter(httpData, "$this$httpData");
        binding = this.this$0.getBinding();
        binding.taskRv.setVisibility(0);
        sportClockActivityAdapter = this.this$0.rvAdapter;
        sportClockActivityAdapter.setNewInstance(httpData.getScoreList(), this.$today);
        this.$request2.invoke(httpData);
    }
}
