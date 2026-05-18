package com.zjwh.android_wh_physicalfitness.mvi.run;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.mvi.appeal.AppealActivity;
import com.zjwh.android_wh_physicalfitness.mvi.appeal.MyAppealInfoActivity;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailActivity$initData$3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ RunHistoryDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunHistoryDetailActivity$initData$3(RunHistoryDetailActivity runHistoryDetailActivity) {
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
        if (this.this$0.getPresenter().getAppealStatus() == 1) {
            AppealActivity.Companion companion = AppealActivity.INSTANCE;
            RunHistoryDetailActivity runHistoryDetailActivity = this.this$0;
            companion.start(runHistoryDetailActivity, runHistoryDetailActivity.getPresenter().getRRID());
        } else if (this.this$0.getPresenter().getAppealStatus() == 4) {
            MyAppealInfoActivity.Companion companion2 = MyAppealInfoActivity.INSTANCE;
            RunHistoryDetailActivity runHistoryDetailActivity2 = this.this$0;
            companion2.start(runHistoryDetailActivity2, runHistoryDetailActivity2.getPresenter().getRRID());
        } else if (this.this$0.getPresenter().getAppealStatus() == 2) {
            AppExtendKt.toast("已提交异议");
        }
    }
}
