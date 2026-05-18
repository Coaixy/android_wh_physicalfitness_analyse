package com.zjwh.android_wh_physicalfitness.othe;

import com.zjwh.android_wh_physicalfitness.entity.ai.VideoRecordEntity;
import com.zjwh.android_wh_physicalfitness.manager.ObsClient;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.othe.VideoRecordUploadManger$uploadAliOSS$1", f = "VideoRecordUploadManger.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VideoRecordUploadManger$uploadAliOSS$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ File $file;
    final /* synthetic */ VideoRecordEntity $recordEntity;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoRecordUploadManger$uploadAliOSS$1(File file, VideoRecordEntity videoRecordEntity, Continuation<? super VideoRecordUploadManger$uploadAliOSS$1> continuation) {
        super(2, continuation);
        this.$file = file;
        this.$recordEntity = videoRecordEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new VideoRecordUploadManger$uploadAliOSS$1(this.$file, this.$recordEntity, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ObsClient obsClient = ObsClient.INSTANCE;
            File file = this.$file;
            final VideoRecordEntity videoRecordEntity = this.$recordEntity;
            Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.othe.VideoRecordUploadManger$uploadAliOSS$1.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    VideoRecordEntity.this.setRemotePath(it);
                    VideoRecordUploadManger.INSTANCE.commitSever(VideoRecordEntity.this);
                }
            };
            final VideoRecordEntity videoRecordEntity2 = this.$recordEntity;
            Function1<Exception, Unit> function12 = new Function1<Exception, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.othe.VideoRecordUploadManger$uploadAliOSS$1.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                    invoke2(exc);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Exception it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    VideoRecordUploadManger.uploadComplete$default(VideoRecordUploadManger.INSTANCE, VideoRecordEntity.this, false, false, 4, null);
                }
            };
            this.label = 1;
            if (obsClient.uploadVideoFile(file, function1, function12, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((VideoRecordUploadManger$uploadAliOSS$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
