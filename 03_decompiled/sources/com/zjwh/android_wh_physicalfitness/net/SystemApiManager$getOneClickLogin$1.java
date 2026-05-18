package com.zjwh.android_wh_physicalfitness.net;

import com.zjwh.android_wh_physicalfitness.entity.OneClickLoginEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "Lcom/zjwh/android_wh_physicalfitness/entity/OneClickLoginEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.SystemApiManager$getOneClickLogin$1", f = "SystemApiManager.kt", i = {}, l = {140}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SystemApiManager$getOneClickLogin$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<OneClickLoginEntity>>, Object> {
    final /* synthetic */ String $opToken;
    final /* synthetic */ String $operator;
    final /* synthetic */ String $token;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemApiManager$getOneClickLogin$1(String str, String str2, String str3, Continuation<? super SystemApiManager$getOneClickLogin$1> continuation) {
        super(1, continuation);
        this.$operator = str;
        this.$opToken = str2;
        this.$token = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new SystemApiManager$getOneClickLogin$1(this.$operator, this.$opToken, this.$token, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            HashMap hashMapOf = MapsKt.hashMapOf(TuplesKt.to("operator", this.$operator), TuplesKt.to("opToken", this.$opToken), TuplesKt.to("token", this.$token));
            SystemServer systemServer = CommonServerManager.INSTANCE.getSystemServer();
            RequestBody covertRequestBody = AppExtendKt.covertRequestBody((Map<?, ?>) hashMapOf);
            this.label = 1;
            obj = systemServer.getOneClickLogin(covertRequestBody, this);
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
    public final Object invoke(@Nullable Continuation<? super BasicBean<OneClickLoginEntity>> continuation) {
        return ((SystemApiManager$getOneClickLogin$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
