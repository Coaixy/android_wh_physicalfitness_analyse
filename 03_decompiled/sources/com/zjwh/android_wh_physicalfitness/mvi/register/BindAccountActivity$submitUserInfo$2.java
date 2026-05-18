package com.zjwh.android_wh_physicalfitness.mvi.register;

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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.register.BindAccountActivity$submitUserInfo$2", f = "BindAccountActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BindAccountActivity$submitUserInfo$2 extends SuspendLambda implements Function2<HttpResult<? extends String>, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BindAccountActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindAccountActivity$submitUserInfo$2(BindAccountActivity bindAccountActivity, Continuation<? super BindAccountActivity$submitUserInfo$2> continuation) {
        super(2, continuation);
        this.this$0 = bindAccountActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        BindAccountActivity$submitUserInfo$2 bindAccountActivity$submitUserInfo$2 = new BindAccountActivity$submitUserInfo$2(this.this$0, continuation);
        bindAccountActivity$submitUserInfo$2.L$0 = obj;
        return bindAccountActivity$submitUserInfo$2;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull HttpResult<String> httpResult, @Nullable Continuation<? super Unit> continuation) {
        return ((BindAccountActivity$submitUserInfo$2) create(httpResult, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        UserInfo userInfo;
        UserInfo userInfo2;
        UserInfo userInfo3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        HttpResult httpResult = (HttpResult) this.L$0;
        if (httpResult instanceof HttpResult.Success) {
            userInfo = this.this$0.mUserInfo;
            Intrinsics.checkNotNull(userInfo);
            userInfo.setInfoComplete(true);
            userInfo2 = this.this$0.mUserInfo;
            Intrinsics.checkNotNull(userInfo2);
            userInfo2.setLogout(false);
            UserManager userManager = UserManager.getInstance();
            userInfo3 = this.this$0.mUserInfo;
            userManager.setUserInfo(userInfo3);
            this.this$0.getUserInfo();
        } else if (httpResult instanceof HttpResult.Error) {
            BindAccountActivity bindAccountActivity = this.this$0;
            String message = ((HttpResult.Error) httpResult).getException().getMessage();
            if (message == null) {
                message = "网络错误请重试";
            }
            bindAccountActivity.showToast(message);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(HttpResult<? extends String> httpResult, Continuation<? super Unit> continuation) {
        return invoke2((HttpResult<String>) httpResult, continuation);
    }
}
