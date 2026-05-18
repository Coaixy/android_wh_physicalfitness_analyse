package com.zjwh.android_wh_physicalfitness.wearable.provider.huawei;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider", f = "HuaweiWearableProvider.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE}, m = "readHeartRateSamples-0E7RQCE", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HuaweiWearableProvider$readHeartRateSamples$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HuaweiWearableProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HuaweiWearableProvider$readHeartRateSamples$1(HuaweiWearableProvider huaweiWearableProvider, Continuation<? super HuaweiWearableProvider$readHeartRateSamples$1> continuation) {
        super(continuation);
        this.this$0 = huaweiWearableProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m856readHeartRateSamples0E7RQCE = this.this$0.m856readHeartRateSamples0E7RQCE(0L, 0L, this);
        return m856readHeartRateSamples0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? m856readHeartRateSamples0E7RQCE : Result.m862boximpl(m856readHeartRateSamples0E7RQCE);
    }
}
