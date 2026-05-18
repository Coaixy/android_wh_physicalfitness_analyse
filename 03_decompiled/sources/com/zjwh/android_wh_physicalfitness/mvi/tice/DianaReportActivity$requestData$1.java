package com.zjwh.android_wh_physicalfitness.mvi.tice;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.adapter.DianaReportAdapter;
import com.zjwh.android_wh_physicalfitness.entity.DianaReportEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "dataList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/DianaReportEntity;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DianaReportActivity$requestData$1 extends Lambda implements Function1<List<DianaReportEntity>, Unit> {
    final /* synthetic */ DianaReportActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DianaReportActivity$requestData$1(DianaReportActivity dianaReportActivity) {
        super(1);
        this.this$0 = dianaReportActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<DianaReportEntity> list) {
        invoke2(list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull List<DianaReportEntity> dataList) {
        DianaReportAdapter dianaReportAdapter;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        dianaReportAdapter = this.this$0.adapter;
        dianaReportAdapter.setList(dataList);
    }
}
