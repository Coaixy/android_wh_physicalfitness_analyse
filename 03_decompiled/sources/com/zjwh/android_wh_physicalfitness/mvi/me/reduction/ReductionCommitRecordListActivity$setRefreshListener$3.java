package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionCommitRecordListBinding;
import com.zjwh.android_wh_physicalfitness.entity.reduction.CommitRecorderList;
import com.zjwh.android_wh_physicalfitness.entity.reduction.CommitRecorderListItem;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionCommitRecordListViewModel;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionCommitRecordListActivity$setRefreshListener$3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Ref.IntRef $pageIndex;
    final /* synthetic */ Function1<ArrayList<CommitRecorderListItem>, Unit> $setAdapter;
    final /* synthetic */ ReductionCommitRecordListActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ReductionCommitRecordListActivity$setRefreshListener$3(Ref.IntRef intRef, ReductionCommitRecordListActivity reductionCommitRecordListActivity, Function1<? super ArrayList<CommitRecorderListItem>, Unit> function1) {
        super(0);
        this.$pageIndex = intRef;
        this.this$0 = reductionCommitRecordListActivity;
        this.$setAdapter = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ReductionCommitRecordListViewModel viewModel;
        this.$pageIndex.element = 1;
        viewModel = this.this$0.getViewModel();
        int i = this.$pageIndex.element;
        final ReductionCommitRecordListActivity reductionCommitRecordListActivity = this.this$0;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionCommitRecordListActivity$setRefreshListener$3.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ActivityReductionCommitRecordListBinding binding;
                ActivityReductionCommitRecordListBinding binding2;
                binding = ReductionCommitRecordListActivity.this.getBinding();
                binding.srl.finishRefresh();
                binding2 = ReductionCommitRecordListActivity.this.getBinding();
                binding2.srl.finishLoadMore();
            }
        };
        final Function1<ArrayList<CommitRecorderListItem>, Unit> function1 = this.$setAdapter;
        final Ref.IntRef intRef = this.$pageIndex;
        viewModel.requestData(i, function0, new Function1<CommitRecorderList, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionCommitRecordListActivity$setRefreshListener$3.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CommitRecorderList commitRecorderList) {
                invoke2(commitRecorderList);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull CommitRecorderList requestData) {
                Intrinsics.checkNotNullParameter(requestData, "$this$requestData");
                function1.invoke(requestData);
                intRef.element++;
            }
        });
    }
}
