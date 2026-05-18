package com.zjwh.android_wh_physicalfitness.mvi.extra;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExtraPointRecordListBinding;
import com.zjwh.android_wh_physicalfitness.entity.extraPoint.ExtraPointListEntity;
import com.zjwh.android_wh_physicalfitness.entity.extraPoint.ExtraPointListModelEntity;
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
public final class ExtraPointRecordListActivity$setRefreshListener$3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Ref.IntRef $pageIndex;
    final /* synthetic */ Function1<ArrayList<ExtraPointListModelEntity>, Unit> $setAdapter;
    final /* synthetic */ ExtraPointRecordListActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExtraPointRecordListActivity$setRefreshListener$3(Ref.IntRef intRef, ExtraPointRecordListActivity extraPointRecordListActivity, Function1<? super ArrayList<ExtraPointListModelEntity>, Unit> function1) {
        super(0);
        this.$pageIndex = intRef;
        this.this$0 = extraPointRecordListActivity;
        this.$setAdapter = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$pageIndex.element = 1;
        final ExtraPointRecordListActivity extraPointRecordListActivity = this.this$0;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.extra.ExtraPointRecordListActivity$setRefreshListener$3.1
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
                ActivityExtraPointRecordListBinding binding;
                ActivityExtraPointRecordListBinding binding2;
                binding = ExtraPointRecordListActivity.this.getBinding();
                binding.srl.finishRefresh();
                binding2 = ExtraPointRecordListActivity.this.getBinding();
                binding2.srl.finishLoadMore();
            }
        };
        final ExtraPointRecordListActivity extraPointRecordListActivity2 = this.this$0;
        final Ref.IntRef intRef = this.$pageIndex;
        final Function1<ArrayList<ExtraPointListModelEntity>, Unit> function1 = this.$setAdapter;
        extraPointRecordListActivity.requestData(1, function0, new Function1<ExtraPointListEntity, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.extra.ExtraPointRecordListActivity$setRefreshListener$3.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ExtraPointListEntity extraPointListEntity) {
                invoke2(extraPointListEntity);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ExtraPointListEntity it) {
                Unit unit;
                Intrinsics.checkNotNullParameter(it, "it");
                ArrayList<ExtraPointListModelEntity> detailModels = it.getDetailModels();
                if (detailModels != null) {
                    function1.invoke(detailModels);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    ExtraPointRecordListActivity.this.isRvEmpty();
                }
                intRef.element++;
            }
        });
    }
}
