package com.zjwh.android_wh_physicalfitness.othe;

import com.zjwh.android_wh_physicalfitness.entity.ai.VideoRecordEntity;
import com.zjwh.android_wh_physicalfitness.entity.room.VideoRecordDao;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.othe.VideoRecordUploadManger$add$1", f = "VideoRecordUploadManger.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VideoRecordUploadManger$add$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ VideoRecordEntity $recordEntity;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoRecordUploadManger$add$1(VideoRecordEntity videoRecordEntity, Continuation<? super VideoRecordUploadManger$add$1> continuation) {
        super(2, continuation);
        this.$recordEntity = videoRecordEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new VideoRecordUploadManger$add$1(this.$recordEntity, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        VideoRecordDao videoDao;
        VideoRecordDao videoDao2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        VideoRecordUploadManger videoRecordUploadManger = VideoRecordUploadManger.INSTANCE;
        videoDao = videoRecordUploadManger.getVideoDao();
        if (videoDao.queryRecord(this.$recordEntity.getRecordId(), this.$recordEntity.getUserId()) != null) {
            return Unit.INSTANCE;
        }
        videoDao2 = videoRecordUploadManger.getVideoDao();
        videoDao2.addRecord(this.$recordEntity);
        videoRecordUploadManger.uploadRecord(this.$recordEntity);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((VideoRecordUploadManger$add$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
