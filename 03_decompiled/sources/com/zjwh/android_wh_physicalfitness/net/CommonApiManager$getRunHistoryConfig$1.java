package com.zjwh.android_wh_physicalfitness.net;

import com.zjwh.android_wh_physicalfitness.entity.config.RunHistoryConfig;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/config/RunHistoryConfig;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.CommonApiManager$getRunHistoryConfig$1", f = "CommonApiManager.kt", i = {}, l = {1299}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CommonApiManager$getRunHistoryConfig$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<List<? extends RunHistoryConfig>>>, Object> {
    final /* synthetic */ String $endTime;
    final /* synthetic */ Integer $sid;
    final /* synthetic */ String $startTime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonApiManager$getRunHistoryConfig$1(String str, String str2, Integer num, Continuation<? super CommonApiManager$getRunHistoryConfig$1> continuation) {
        super(1, continuation);
        this.$startTime = str;
        this.$endTime = str2;
        this.$sid = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new CommonApiManager$getRunHistoryConfig$1(this.$startTime, this.$endTime, this.$sid, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super BasicBean<List<? extends RunHistoryConfig>>> continuation) {
        return invoke2((Continuation<? super BasicBean<List<RunHistoryConfig>>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CommonServer commonServer = CommonServerManager.INSTANCE.getCommonServer();
            String str = this.$startTime;
            String str2 = this.$endTime;
            Integer num = this.$sid;
            this.label = 1;
            obj = commonServer.getRunHistoryConfig(str, str2, num, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@Nullable Continuation<? super BasicBean<List<RunHistoryConfig>>> continuation) {
        return ((CommonApiManager$getRunHistoryConfig$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
