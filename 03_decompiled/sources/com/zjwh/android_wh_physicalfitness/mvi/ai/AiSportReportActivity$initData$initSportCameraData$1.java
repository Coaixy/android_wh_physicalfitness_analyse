package com.zjwh.android_wh_physicalfitness.mvi.ai;

import com.cdo.oaps.ad.Launcher;
import com.life.humanaction.staisport.entity.AiSportSealed;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiCameraParamSealed;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiSportReportActivity$initData$initSportCameraData$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ AiSportReportActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSportReportActivity$initData$initSportCameraData$1(AiSportReportActivity aiSportReportActivity) {
        super(0);
        this.this$0 = aiSportReportActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AiSportReportViewModel aiSportReportViewModel;
        AiSportReportViewModel aiSportReportViewModel2;
        AiSportReportViewModel aiSportReportViewModel3;
        AiSportReportViewModel aiSportReportViewModel4;
        AiSportReportViewModel aiSportReportViewModel5;
        aiSportReportViewModel = this.this$0.viewModel;
        Serializable serializableExtra = this.this$0.getIntent().getSerializableExtra("intentSportDataKey");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.entity.ai.AiCameraParamSealed");
        aiSportReportViewModel.setAiCameraNeed((AiCameraParamSealed) serializableExtra);
        aiSportReportViewModel2 = this.this$0.viewModel;
        Serializable serializableExtra2 = this.this$0.getIntent().getSerializableExtra("intentDataKey");
        Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type com.life.humanaction.staisport.entity.AiSportSealed");
        aiSportReportViewModel2.setSportData((AiSportSealed) serializableExtra2);
        aiSportReportViewModel3 = this.this$0.viewModel;
        aiSportReportViewModel3.setScoreDate(this.this$0.getIntent().getLongExtra("intentSportStartTimeKey", 0L));
        aiSportReportViewModel4 = this.this$0.viewModel;
        aiSportReportViewModel4.initConvertData();
        aiSportReportViewModel5 = this.this$0.viewModel;
        aiSportReportViewModel5.saveSportData(this.this$0);
        this.this$0.compressVideo();
    }
}
