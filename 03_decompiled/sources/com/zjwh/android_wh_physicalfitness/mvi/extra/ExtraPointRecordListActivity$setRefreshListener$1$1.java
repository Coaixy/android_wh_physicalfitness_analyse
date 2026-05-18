package com.zjwh.android_wh_physicalfitness.mvi.extra;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExtraPointRecordListBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExtraPointRecordListActivity$setRefreshListener$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ExtraPointRecordListActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtraPointRecordListActivity$setRefreshListener$1$1(ExtraPointRecordListActivity extraPointRecordListActivity) {
        super(0);
        this.this$0 = extraPointRecordListActivity;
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
        binding = this.this$0.getBinding();
        binding.srl.finishRefresh();
        binding2 = this.this$0.getBinding();
        binding2.srl.finishLoadMore();
    }
}
