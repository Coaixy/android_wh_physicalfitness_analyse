package com.zjwh.android_wh_physicalfitness.utils.rundata;

import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$uploadUUID$1", f = "RunDataUploadManger.kt", i = {0}, l = {305, 322}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunDataUploadManger$uploadUUID$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<HttpResult.Error, Unit> $failure;
    final /* synthetic */ RunDataEntity $recordEntity;
    final /* synthetic */ String $startTime;
    final /* synthetic */ Function1<String, Unit> $success;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RunDataUploadManger$uploadUUID$1(RunDataEntity runDataEntity, Function1<? super String, Unit> function1, String str, Function1<? super HttpResult.Error, Unit> function12, Continuation<? super RunDataUploadManger$uploadUUID$1> continuation) {
        super(2, continuation);
        this.$recordEntity = runDataEntity;
        this.$success = function1;
        this.$startTime = str;
        this.$failure = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        RunDataUploadManger$uploadUUID$1 runDataUploadManger$uploadUUID$1 = new RunDataUploadManger$uploadUUID$1(this.$recordEntity, this.$success, this.$startTime, this.$failure, continuation);
        runDataUploadManger$uploadUUID$1.L$0 = obj;
        return runDataUploadManger$uploadUUID$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00b5  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$uploadUUID$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RunDataUploadManger$uploadUUID$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
