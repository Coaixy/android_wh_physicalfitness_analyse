package com.zjwh.android_wh_physicalfitness.mvi.run.mode;

import androidx.lifecycle.MutableLiveData;
import com.zjwh.android_wh_physicalfitness.entity.VideoFrameResult;
import com.zjwh.android_wh_physicalfitness.ext.VideoThumbnaiHelperKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$getVideoFrameResult$3", f = "AiMachineViewModel.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiMachineViewModel$getVideoFrameResult$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Long> $frameTimestampRequests;
    int label;
    final /* synthetic */ AiMachineViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiMachineViewModel$getVideoFrameResult$3(AiMachineViewModel aiMachineViewModel, List<Long> list, Continuation<? super AiMachineViewModel$getVideoFrameResult$3> continuation) {
        super(2, continuation);
        this.this$0 = aiMachineViewModel;
        this.$frameTimestampRequests = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AiMachineViewModel$getVideoFrameResult$3(this.this$0, this.$frameTimestampRequests, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        MutableLiveData mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String mVideoPath = this.this$0.getMVideoPath();
            Intrinsics.checkNotNull(mVideoPath);
            List<Long> list = this.$frameTimestampRequests;
            this.label = 1;
            obj = VideoThumbnaiHelperKt.getVideoFrames(mVideoPath, list, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        mutableLiveData = this.this$0._videoFrameResult;
        mutableLiveData.postValue((VideoFrameResult) obj);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((AiMachineViewModel$getVideoFrameResult$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
