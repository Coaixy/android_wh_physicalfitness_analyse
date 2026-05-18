package com.zjwh.android_wh_physicalfitness.utils.rundata;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger", f = "RunSportUploadManger.kt", i = {0}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_FEED_PACKET_UNTIL_EMPTY}, m = "autoObsData", n = {"threeDaysAgo"}, s = {"J$0"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunSportUploadManger$autoObsData$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RunSportUploadManger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunSportUploadManger$autoObsData$1(RunSportUploadManger runSportUploadManger, Continuation<? super RunSportUploadManger$autoObsData$1> continuation) {
        super(continuation);
        this.this$0 = runSportUploadManger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object autoObsData;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        autoObsData = this.this$0.autoObsData(this);
        return autoObsData;
    }
}
