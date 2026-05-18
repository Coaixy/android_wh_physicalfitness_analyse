package com.zjwh.android_wh_physicalfitness.utils.rundata;

import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.manager.ObsClient;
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
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$uploadAliOSS$1", f = "RunDataUploadManger.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunDataUploadManger$uploadAliOSS$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RunDataEntity $recordEntity;
    final /* synthetic */ String $startTime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunDataUploadManger$uploadAliOSS$1(String str, RunDataEntity runDataEntity, Continuation<? super RunDataUploadManger$uploadAliOSS$1> continuation) {
        super(2, continuation);
        this.$startTime = str;
        this.$recordEntity = runDataEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunDataUploadManger$uploadAliOSS$1(this.$startTime, this.$recordEntity, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ObsClient obsClient = ObsClient.INSTANCE;
            String str = this.$startTime;
            final RunDataEntity runDataEntity = this.$recordEntity;
            Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$uploadAliOSS$1.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                    invoke2(str2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    RunDataUploadManger.uploadComplete$default(RunDataUploadManger.INSTANCE, RunDataEntity.this, true, false, 4, null);
                }
            };
            final RunDataEntity runDataEntity2 = this.$recordEntity;
            Function1<HttpResult.Error, Unit> function12 = new Function1<HttpResult.Error, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$uploadAliOSS$1.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(HttpResult.Error error) {
                    invoke2(error);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull HttpResult.Error it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    RunDataUploadManger.uploadComplete$default(RunDataUploadManger.INSTANCE, RunDataEntity.this, false, false, 4, null);
                }
            };
            this.label = 1;
            if (obsClient.uploadStartTimeRunData(str, runDataEntity, function1, function12, this) == coroutine_suspended) {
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
        return ((RunDataUploadManger$uploadAliOSS$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
