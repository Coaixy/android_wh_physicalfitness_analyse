package com.zjwh.android_wh_physicalfitness.mvi.sport;

import androidx.exifinterface.media.ExifInterface;
import com.zjwh.android_wh_physicalfitness.entity.RunFaceCheckConfigDTO;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecord;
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

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunContract$IView;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$uploadEntity$2", f = "BaseRunPImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nBaseRunPImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseRunPImpl.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunPImpl$uploadEntity$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1698:1\n1747#2,3:1699\n*S KotlinDebug\n*F\n+ 1 BaseRunPImpl.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunPImpl$uploadEntity$2\n*L\n707#1:1699,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BaseRunPImpl$uploadEntity$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RunFaceCheckConfigDTO $runFaceCheckConfigDTO;
    final /* synthetic */ SportRecord $sportRecord;
    int label;
    final /* synthetic */ BaseRunPImpl<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRunPImpl$uploadEntity$2(SportRecord sportRecord, RunFaceCheckConfigDTO runFaceCheckConfigDTO, BaseRunPImpl<T> baseRunPImpl, Continuation<? super BaseRunPImpl$uploadEntity$2> continuation) {
        super(2, continuation);
        this.$sportRecord = sportRecord;
        this.$runFaceCheckConfigDTO = runFaceCheckConfigDTO;
        this.this$0 = baseRunPImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new BaseRunPImpl$uploadEntity$2(this.$sportRecord, this.$runFaceCheckConfigDTO, this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x008b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            if (r0 != 0) goto L91
            kotlin.ResultKt.throwOnFailure(r7)
            com.zjwh.android_wh_physicalfitness.utils.rundata.RunFaceCheckDatabase$Companion r7 = com.zjwh.android_wh_physicalfitness.utils.rundata.RunFaceCheckDatabase.INSTANCE
            com.zjwh.android_wh_physicalfitness.application.MyApplication$Companion r0 = com.zjwh.android_wh_physicalfitness.application.MyApplication.INSTANCE
            com.zjwh.android_wh_physicalfitness.application.MyApplication r0 = r0.getMInstance()
            com.zjwh.android_wh_physicalfitness.utils.rundata.RunFaceCheckDatabase r7 = r7.getDatabase(r0)
            com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao r0 = r7.runFaceCheckDao()
            com.zjwh.android_wh_physicalfitness.entity.database.SportRecord r7 = r6.$sportRecord
            long r2 = r7.getTimestamp()
            r4 = 1
            r5 = 0
            r1 = 0
            java.util.List r7 = com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao.DefaultImpls.queryRecord$default(r0, r1, r2, r4, r5)
            com.zjwh.android_wh_physicalfitness.entity.RunFaceCheckConfigDTO r0 = r6.$runFaceCheckConfigDTO
            if (r0 == 0) goto L31
            java.util.List r0 = r0.getType()
            if (r0 != 0) goto L35
        L31:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L35:
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 == 0) goto L3e
        L3c:
            r2 = r1
            goto L72
        L3e:
            r0 = r7
            java.util.Collection r0 = (java.util.Collection) r0
            r2 = 0
            if (r0 == 0) goto L72
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L4b
            goto L72
        L4b:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            boolean r0 = r7 instanceof java.util.Collection
            if (r0 == 0) goto L5b
            r0 = r7
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            goto L3c
        L5b:
            java.util.Iterator r7 = r7.iterator()
        L5f:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r7.next()
            com.zjwh.android_wh_physicalfitness.entity.rundata.RunFaceCheckEntity r0 = (com.zjwh.android_wh_physicalfitness.entity.rundata.RunFaceCheckEntity) r0
            boolean r0 = r0.getCheckStatus()
            r0 = r0 ^ r1
            if (r0 == 0) goto L5f
        L72:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "查看是否存在"
            r7.append(r0)
            r7.append(r2)
            java.lang.String r7 = r7.toString()
            com.zjwh.android_wh_physicalfitness.utils.AppExtendKt.log(r7)
            com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl<T> r7 = r6.this$0
            if (r2 == 0) goto L8b
            goto L8c
        L8b:
            r1 = 2
        L8c:
            r7.checkStatus = r1
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L91:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$uploadEntity$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((BaseRunPImpl$uploadEntity$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
