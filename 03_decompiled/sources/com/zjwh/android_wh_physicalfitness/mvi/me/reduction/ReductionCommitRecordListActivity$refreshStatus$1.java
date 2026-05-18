package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionCommitRecordListBinding;
import com.zjwh.android_wh_physicalfitness.entity.reduction.ReduceBtnStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/ReduceBtnStatus;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionCommitRecordListActivity$refreshStatus$1 extends Lambda implements Function1<ReduceBtnStatus, Unit> {
    final /* synthetic */ ReductionCommitRecordListActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReductionCommitRecordListActivity$refreshStatus$1(ReductionCommitRecordListActivity reductionCommitRecordListActivity) {
        super(1);
        this.this$0 = reductionCommitRecordListActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ReduceBtnStatus reduceBtnStatus) {
        invoke2(reduceBtnStatus);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull ReduceBtnStatus btnReductionStatus) {
        ActivityReductionCommitRecordListBinding binding;
        ActivityReductionCommitRecordListBinding binding2;
        ActivityReductionCommitRecordListBinding binding3;
        Intrinsics.checkNotNullParameter(btnReductionStatus, "$this$btnReductionStatus");
        binding = this.this$0.getBinding();
        binding.tvUnderReview.setVisibility(btnReductionStatus.underReview() ? 0 : 8);
        binding2 = this.this$0.getBinding();
        binding2.tvUnSelectTeacher.setVisibility(btnReductionStatus.unSelectTeacher() ? 0 : 8);
        binding3 = this.this$0.getBinding();
        binding3.tvEndOfSemester.setVisibility(btnReductionStatus.endOfSemester() ? 0 : 8);
    }
}
