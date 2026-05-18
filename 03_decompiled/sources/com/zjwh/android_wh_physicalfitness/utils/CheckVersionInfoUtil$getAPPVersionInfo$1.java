package com.zjwh.android_wh_physicalfitness.utils;

import com.zjwh.android_wh_physicalfitness.entity.AppVersion;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.net.CommonServerManager;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryServer;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "Lcom/zjwh/android_wh_physicalfitness/entity/AppVersion;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.CheckVersionInfoUtil$getAPPVersionInfo$1", f = "CheckVersionInfoUtil.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CheckVersionInfoUtil$getAPPVersionInfo$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<AppVersion>>, Object> {
    final /* synthetic */ Integer $unid;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckVersionInfoUtil$getAPPVersionInfo$1(Integer num, Continuation<? super CheckVersionInfoUtil$getAPPVersionInfo$1> continuation) {
        super(1, continuation);
        this.$unid = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new CheckVersionInfoUtil$getAPPVersionInfo$1(this.$unid, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DiscoveryServer discoveryServer = CommonServerManager.INSTANCE.getDiscoveryServer();
            Integer num = this.$unid;
            int intValue = num != null ? num.intValue() : 0;
            this.label = 1;
            obj = discoveryServer.getAppUpdate(intValue, this);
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

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final Object invoke(@Nullable Continuation<? super BasicBean<AppVersion>> continuation) {
        return ((CheckVersionInfoUtil$getAPPVersionInfo$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
