package com.zjwh.android_wh_physicalfitness.mvi.login;

import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.utils.geetst.GeeTestHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel$requestGt4$1", f = "LoginViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class LoginViewModel$requestGt4$1 extends SuspendLambda implements Function2<HttpResult<? extends Boolean>, Continuation<? super Unit>, Object> {
    final /* synthetic */ GeeTestHelper $geeTestHelper;
    final /* synthetic */ int $loginType;
    final /* synthetic */ String $uuid;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LoginViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$requestGt4$1(LoginViewModel loginViewModel, int i, String str, GeeTestHelper geeTestHelper, Continuation<? super LoginViewModel$requestGt4$1> continuation) {
        super(2, continuation);
        this.this$0 = loginViewModel;
        this.$loginType = i;
        this.$uuid = str;
        this.$geeTestHelper = geeTestHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        LoginViewModel$requestGt4$1 loginViewModel$requestGt4$1 = new LoginViewModel$requestGt4$1(this.this$0, this.$loginType, this.$uuid, this.$geeTestHelper, continuation);
        loginViewModel$requestGt4$1.L$0 = obj;
        return loginViewModel$requestGt4$1;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull HttpResult<Boolean> httpResult, @Nullable Continuation<? super Unit> continuation) {
        return ((LoginViewModel$requestGt4$1) create(httpResult, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0090, code lost:
    
        r9 = r8.this$0.mView;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            if (r0 != 0) goto La0
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.L$0
            com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult r9 = (com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult) r9
            boolean r0 = r9 instanceof com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Success
            r1 = 0
            if (r0 == 0) goto L66
            com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult$Success r9 = (com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Success) r9
            java.lang.Object r9 = r9.getResult()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L2c
            com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel r9 = r8.this$0
            int r0 = r8.$loginType
            java.lang.String r1 = r8.$uuid
            r9.requestLogin(r0, r1)
            goto L9d
        L2c:
            com.zjwh.android_wh_physicalfitness.utils.geetst.GeeTestHelper r2 = r8.$geeTestHelper
            if (r2 != 0) goto L40
            com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel r9 = r8.this$0
            com.zjwh.android_wh_physicalfitness.mvi.login.LoginContract r9 = com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel.access$getMView$p(r9)
            if (r9 == 0) goto L3d
            int r0 = com.zjwh.android_wh_physicalfitness.R.string.msg_login_error
            r9.loginFailed(r0, r1)
        L3d:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L40:
            com.zjwh.android_wh_physicalfitness.utils.geetst.GeeTestHelper$Scenario r3 = com.zjwh.android_wh_physicalfitness.utils.geetst.GeeTestHelper.Scenario.LOGIN     // Catch: java.lang.Exception -> L54
            com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel$requestGt4$1$1 r4 = new com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel$requestGt4$1$1     // Catch: java.lang.Exception -> L54
            com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel r9 = r8.this$0     // Catch: java.lang.Exception -> L54
            java.lang.String r0 = r8.$uuid     // Catch: java.lang.Exception -> L54
            int r5 = r8.$loginType     // Catch: java.lang.Exception -> L54
            r4.<init>()     // Catch: java.lang.Exception -> L54
            r6 = 4
            r7 = 0
            r5 = 0
            com.zjwh.android_wh_physicalfitness.utils.geetst.GeeTestHelper.verifyForResult$default(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L54
            goto L9d
        L54:
            r9 = move-exception
            r9.printStackTrace()
            com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel r9 = r8.this$0
            com.zjwh.android_wh_physicalfitness.mvi.login.LoginContract r9 = com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel.access$getMView$p(r9)
            if (r9 == 0) goto L9d
            int r0 = com.zjwh.android_wh_physicalfitness.R.string.msg_login_error
            r9.loginFailed(r0, r1)
            goto L9d
        L66:
            boolean r0 = r9 instanceof com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Loading
            if (r0 == 0) goto L8c
            com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult$Loading r9 = (com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Loading) r9
            boolean r9 = r9.isLoading()
            if (r9 == 0) goto L80
            com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel r9 = r8.this$0
            com.zjwh.android_wh_physicalfitness.mvi.login.LoginContract r9 = com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel.access$getMView$p(r9)
            if (r9 == 0) goto L9d
            int r0 = com.zjwh.android_wh_physicalfitness.R.string.txt_loading
            r9.showLoadingDialog(r0)
            goto L9d
        L80:
            com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel r9 = r8.this$0
            com.zjwh.android_wh_physicalfitness.mvi.login.LoginContract r9 = com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel.access$getMView$p(r9)
            if (r9 == 0) goto L9d
            r9.dismissLoadingDialog()
            goto L9d
        L8c:
            boolean r9 = r9 instanceof com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Error
            if (r9 == 0) goto L9d
            com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel r9 = r8.this$0
            com.zjwh.android_wh_physicalfitness.mvi.login.LoginContract r9 = com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel.access$getMView$p(r9)
            if (r9 == 0) goto L9d
            int r0 = com.zjwh.android_wh_physicalfitness.R.string.msg_login_error
            r9.loginFailed(r0, r1)
        L9d:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        La0:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel$requestGt4$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(HttpResult<? extends Boolean> httpResult, Continuation<? super Unit> continuation) {
        return invoke2((HttpResult<Boolean>) httpResult, continuation);
    }
}
