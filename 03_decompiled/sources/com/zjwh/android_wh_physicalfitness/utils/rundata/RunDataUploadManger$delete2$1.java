package com.zjwh.android_wh_physicalfitness.utils.rundata;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$delete2$1", f = "RunDataUploadManger.kt", i = {1}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 188, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED}, m = "invokeSuspend", n = {"runData"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nRunDataUploadManger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunDataUploadManger.kt\ncom/zjwh/android_wh_physicalfitness/utils/rundata/RunDataUploadManger$delete2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,334:1\n1#2:335\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunDataUploadManger$delete2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $recordId;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunDataUploadManger$delete2$1(long j, Continuation<? super RunDataUploadManger$delete2$1> continuation) {
        super(2, continuation);
        this.$recordId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunDataUploadManger$delete2$1(this.$recordId, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0084 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            java.lang.String r2 = "------"
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2b
            if (r1 == r5) goto L27
            if (r1 == r4) goto L1f
            if (r1 != r3) goto L17
            kotlin.ResultKt.throwOnFailure(r9)
            goto L85
        L17:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1f:
            java.lang.Object r1 = r8.L$0
            com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity r1 = (com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L53
        L27:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L3b
        L2b:
            kotlin.ResultKt.throwOnFailure(r9)
            com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger r9 = com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger.INSTANCE
            long r6 = r8.$recordId
            r8.label = r5
            java.lang.Object r9 = r9.queryUUID(r6, r8)
            if (r9 != r0) goto L3b
            return r0
        L3b:
            r1 = r9
            com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity r1 = (com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity) r1
            if (r1 != 0) goto L41
            goto L44
        L41:
            r1.setUpload_success(r5)
        L44:
            com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger r9 = com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger.INSTANCE
            long r5 = r8.$recordId
            r8.L$0 = r1
            r8.label = r4
            java.lang.Object r9 = r9.queryUUID(r5, r8)
            if (r9 != r0) goto L53
            return r0
        L53:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "-------开始删除记录 "
            r4.append(r5)
            r4.append(r9)
            r4.append(r2)
            java.lang.String r9 = r4.toString()
            com.zjwh.android_wh_physicalfitness.utils.AppExtendKt.log(r9)
            if (r1 == 0) goto L75
            com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger r9 = com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger.INSTANCE
            com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao r9 = com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger.access$getVideoDao(r9)
            r9.update(r1)
        L75:
            com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger r9 = com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger.INSTANCE
            long r4 = r8.$recordId
            r1 = 0
            r8.L$0 = r1
            r8.label = r3
            java.lang.Object r9 = r9.queryUUID(r4, r8)
            if (r9 != r0) goto L85
            return r0
        L85:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "------记录删除完毕 "
            r0.append(r1)
            r0.append(r9)
            r0.append(r2)
            java.lang.String r9 = r0.toString()
            com.zjwh.android_wh_physicalfitness.utils.AppExtendKt.log(r9)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$delete2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RunDataUploadManger$delete2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
