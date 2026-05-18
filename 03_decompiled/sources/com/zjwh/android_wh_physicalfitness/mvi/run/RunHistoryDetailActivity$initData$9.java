package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.widget.TextView;
import com.cdo.oaps.ad.Launcher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunHistoryDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunHistoryDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/RunHistoryDetailActivity$initData$9\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1998:1\n256#2,2:1999\n*S KotlinDebug\n*F\n+ 1 RunHistoryDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/RunHistoryDetailActivity$initData$9\n*L\n438#1:1999,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailActivity$initData$9 extends Lambda implements Function0<Unit> {
    final /* synthetic */ RunHistoryDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunHistoryDetailActivity$initData$9(RunHistoryDetailActivity runHistoryDetailActivity) {
        super(0);
        this.this$0 = runHistoryDetailActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        TextView tvStretchTip = RunHistoryDetailActivity.access$getBinding(this.this$0).tvStretchTip;
        Intrinsics.checkNotNullExpressionValue(tvStretchTip, "tvStretchTip");
        tvStretchTip.setVisibility(8);
    }
}
