package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import androidx.recyclerview.widget.RecyclerView;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.adapter.ReductionCommitRecordListAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionCommitRecordListBinding;
import com.zjwh.android_wh_physicalfitness.entity.reduction.CommitRecorderListItem;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "data", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/CommitRecorderListItem;", "Lkotlin/collections/ArrayList;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionCommitRecordListActivity$setRefreshListener$setAdapter$1 extends Lambda implements Function1<ArrayList<CommitRecorderListItem>, Unit> {
    final /* synthetic */ Ref.IntRef $pageIndex;
    final /* synthetic */ ReductionCommitRecordListActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReductionCommitRecordListActivity$setRefreshListener$setAdapter$1(Ref.IntRef intRef, ReductionCommitRecordListActivity reductionCommitRecordListActivity) {
        super(1);
        this.$pageIndex = intRef;
        this.this$0 = reductionCommitRecordListActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ArrayList<CommitRecorderListItem> arrayList) {
        invoke2(arrayList);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull ArrayList<CommitRecorderListItem> data) {
        ReductionCommitRecordListAdapter reductionCommitRecordListAdapter;
        ActivityReductionCommitRecordListBinding binding;
        ReductionCommitRecordListAdapter reductionCommitRecordListAdapter2;
        ReductionCommitRecordListAdapter reductionCommitRecordListAdapter3;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.$pageIndex.element == 1) {
            reductionCommitRecordListAdapter3 = this.this$0.adapter;
            reductionCommitRecordListAdapter3.setNewInstance(data);
        } else {
            reductionCommitRecordListAdapter = this.this$0.adapter;
            reductionCommitRecordListAdapter.addData((Collection) data);
        }
        this.this$0.isRvEmpty();
        binding = this.this$0.getBinding();
        RecyclerView recyclerView = binding.rvList;
        reductionCommitRecordListAdapter2 = this.this$0.adapter;
        recyclerView.setVisibility(reductionCommitRecordListAdapter2.getData().isEmpty() ^ true ? 0 : 8);
    }
}
