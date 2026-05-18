package com.zjwh.android_wh_physicalfitness.mvi.run;

import com.cdo.oaps.ad.Launcher;
import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.entity.VideoFrameResult;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/entity/VideoFrameResult;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiMachineDetailActivity$observeLiveData$1 extends Lambda implements Function1<VideoFrameResult, Unit> {
    final /* synthetic */ AiMachineDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiMachineDetailActivity$observeLiveData$1(AiMachineDetailActivity aiMachineDetailActivity) {
        super(1);
        this.this$0 = aiMachineDetailActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(VideoFrameResult videoFrameResult) {
        invoke2(videoFrameResult);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable VideoFrameResult videoFrameResult) {
        AppExtendKt.log("SportVideoPlaybackFragment videoFrameResult observeLiveData " + videoFrameResult);
        if (videoFrameResult != null) {
            this.this$0.initInvalidVideoView(videoFrameResult);
        }
    }
}
