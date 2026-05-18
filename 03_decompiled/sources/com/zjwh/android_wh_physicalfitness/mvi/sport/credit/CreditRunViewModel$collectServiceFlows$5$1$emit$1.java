package com.zjwh.android_wh_physicalfitness.mvi.sport.credit;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$collectServiceFlows$5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$collectServiceFlows$5$1", f = "CreditRunViewModel.kt", i = {0, 0}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_RES_FINSIH_TIME}, m = "emit", n = {"this", "location"}, s = {"L$0", "L$1"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CreditRunViewModel$collectServiceFlows$5$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CreditRunViewModel$collectServiceFlows$5.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CreditRunViewModel$collectServiceFlows$5$1$emit$1(CreditRunViewModel$collectServiceFlows$5.AnonymousClass1<? super T> anonymousClass1, Continuation<? super CreditRunViewModel$collectServiceFlows$5$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((MyLocation) null, (Continuation<? super Unit>) this);
    }
}
