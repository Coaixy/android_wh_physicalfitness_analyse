package com.zjwh.android_wh_physicalfitness.mvi.me;

import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.me.VipPayActivity$payDoneStatusReturn$1", f = "VipPayActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VipPayActivity$payDoneStatusReturn$1 extends SuspendLambda implements Function2<HttpResult<? extends UserInfo>, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;

    public VipPayActivity$payDoneStatusReturn$1(Continuation<? super VipPayActivity$payDoneStatusReturn$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        VipPayActivity$payDoneStatusReturn$1 vipPayActivity$payDoneStatusReturn$1 = new VipPayActivity$payDoneStatusReturn$1(continuation);
        vipPayActivity$payDoneStatusReturn$1.L$0 = obj;
        return vipPayActivity$payDoneStatusReturn$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull HttpResult<? extends UserInfo> httpResult, @Nullable Continuation<? super Unit> continuation) {
        return ((VipPayActivity$payDoneStatusReturn$1) create(httpResult, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        HttpResult httpResult = (HttpResult) this.L$0;
        if (httpResult instanceof HttpResult.Success) {
            UserInfo userInfo = (UserInfo) ((HttpResult.Success) httpResult).getResult();
            if (userInfo != null) {
                UserManager.getInstance().setUserInfo(userInfo);
            }
        } else {
            boolean z = httpResult instanceof HttpResult.Loading;
        }
        return Unit.INSTANCE;
    }
}
