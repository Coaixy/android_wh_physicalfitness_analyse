package com.zjwh.android_wh_physicalfitness.utils.rundata;

import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$queryUUID$2", f = "RunDataUploadManger.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunDataUploadManger$queryUUID$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RunDataEntity>, Object> {
    final /* synthetic */ Ref.ObjectRef<RunDataEntity> $data;
    final /* synthetic */ String $recordId;
    final /* synthetic */ String $uid;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunDataUploadManger$queryUUID$2(String str, String str2, Ref.ObjectRef<RunDataEntity> objectRef, Continuation<? super RunDataUploadManger$queryUUID$2> continuation) {
        super(2, continuation);
        this.$recordId = str;
        this.$uid = str2;
        this.$data = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunDataUploadManger$queryUUID$2(this.$recordId, this.$uid, this.$data, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        if (new java.io.File(r3).exists() == false) goto L8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
        /*
            r4 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            if (r0 != 0) goto L40
            kotlin.ResultKt.throwOnFailure(r5)
            com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger r5 = com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger.INSTANCE
            com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao r5 = com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger.access$getVideoDao(r5)
            java.lang.String r0 = r4.$recordId
            java.lang.String r1 = r4.$uid
            com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity r5 = r5.queryUUID(r0, r1)
            if (r5 == 0) goto L3b
            kotlin.jvm.internal.Ref$ObjectRef<com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity> r0 = r4.$data
            java.lang.String r1 = r5.getFile()
            r2 = 0
            if (r1 != 0) goto L25
        L23:
            r5 = r2
            goto L39
        L25:
            java.io.File r1 = new java.io.File
            java.lang.String r3 = r5.getFile()
            if (r3 != 0) goto L2f
            java.lang.String r3 = ""
        L2f:
            r1.<init>(r3)
            boolean r1 = r1.exists()
            if (r1 != 0) goto L39
            goto L23
        L39:
            r0.element = r5
        L3b:
            kotlin.jvm.internal.Ref$ObjectRef<com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity> r5 = r4.$data
            T r5 = r5.element
            return r5
        L40:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$queryUUID$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super RunDataEntity> continuation) {
        return ((RunDataUploadManger$queryUUID$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
