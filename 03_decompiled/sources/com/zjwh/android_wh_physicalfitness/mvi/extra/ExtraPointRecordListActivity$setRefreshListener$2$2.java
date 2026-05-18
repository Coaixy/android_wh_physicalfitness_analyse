package com.zjwh.android_wh_physicalfitness.mvi.extra;

import com.cdo.oaps.ad.Launcher;
import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExtraPointRecordListBinding;
import com.zjwh.android_wh_physicalfitness.entity.extraPoint.ExtraPointListEntity;
import com.zjwh.android_wh_physicalfitness.entity.extraPoint.ExtraPointListModelEntity;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/ExtraPointListEntity;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtraPointRecordListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtraPointRecordListActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/extra/ExtraPointRecordListActivity$setRefreshListener$2$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExtraPointRecordListActivity$setRefreshListener$2$2 extends Lambda implements Function1<ExtraPointListEntity, Unit> {
    final /* synthetic */ Ref.IntRef $pageIndex;
    final /* synthetic */ Function1<ArrayList<ExtraPointListModelEntity>, Unit> $setAdapter;
    final /* synthetic */ ExtraPointRecordListActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExtraPointRecordListActivity$setRefreshListener$2$2(ExtraPointRecordListActivity extraPointRecordListActivity, Ref.IntRef intRef, Function1<? super ArrayList<ExtraPointListModelEntity>, Unit> function1) {
        super(1);
        this.this$0 = extraPointRecordListActivity;
        this.$pageIndex = intRef;
        this.$setAdapter = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ExtraPointListEntity extraPointListEntity) {
        invoke2(extraPointListEntity);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull ExtraPointListEntity it) {
        ActivityExtraPointRecordListBinding binding;
        Unit unit;
        Intrinsics.checkNotNullParameter(it, "it");
        binding = this.this$0.getBinding();
        binding.srl.finishLoadMore();
        ArrayList<ExtraPointListModelEntity> detailModels = it.getDetailModels();
        if (detailModels != null) {
            this.$setAdapter.invoke(detailModels);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.this$0.isRvEmpty();
        }
        this.$pageIndex.element++;
    }
}
