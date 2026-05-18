package com.zjwh.android_wh_physicalfitness.mvi.register;

import android.text.TextUtils;
import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity;
import com.zjwh.android_wh_physicalfitness.othe.JPushCmdUtils;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.view.dialog.BindAccountDialog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.register.BindAccountActivity$getUserInfo$2", f = "BindAccountActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BindAccountActivity$getUserInfo$2 extends SuspendLambda implements Function2<HttpResult<? extends UserInfo>, Continuation<? super Unit>, Object> {
    final /* synthetic */ UserInfo $userInfo;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BindAccountActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindAccountActivity$getUserInfo$2(BindAccountActivity bindAccountActivity, UserInfo userInfo, Continuation<? super BindAccountActivity$getUserInfo$2> continuation) {
        super(2, continuation);
        this.this$0 = bindAccountActivity;
        this.$userInfo = userInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        BindAccountActivity$getUserInfo$2 bindAccountActivity$getUserInfo$2 = new BindAccountActivity$getUserInfo$2(this.this$0, this.$userInfo, continuation);
        bindAccountActivity$getUserInfo$2.L$0 = obj;
        return bindAccountActivity$getUserInfo$2;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull HttpResult<? extends UserInfo> httpResult, @Nullable Continuation<? super Unit> continuation) {
        return ((BindAccountActivity$getUserInfo$2) create(httpResult, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Unit unit;
        BindAccountDialog bindAccountDialog;
        BindAccountDialog bindAccountDialog2;
        BindAccountDialog bindAccountDialog3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        HttpResult httpResult = (HttpResult) this.L$0;
        if (httpResult instanceof HttpResult.Success) {
            try {
                UserInfo userInfo = (UserInfo) ((HttpResult.Success) httpResult).getResult();
                if (userInfo != null) {
                    UserInfo userInfo2 = this.$userInfo;
                    BindAccountActivity bindAccountActivity = this.this$0;
                    userInfo.setToken(userInfo2.getToken());
                    if (TextUtils.isEmpty(userInfo.getToken())) {
                        Utils.errDataCollection(20001, "");
                    }
                    SPUtils.setParam(MyKey.HTTP_TOKEN, userInfo.getToken());
                    SPUtils.setParam(MyKey.HTTP_UID, Boxing.boxInt(userInfo.getUid()));
                    UserManager.getInstance().setUserInfo(userInfo);
                    bindAccountActivity.getAdItemOpen();
                    if (ActivityStack.INSTANCE.contain(HomeActivity.class)) {
                        AppExtendKt.toast("重启app后生效");
                    } else {
                        HomeActivity.INSTANCE.start(bindAccountActivity);
                        JPushCmdUtils.handleMessage(bindAccountActivity, bindAccountActivity.getIntent().getStringExtra("data"));
                    }
                    bindAccountActivity.finish();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    this.this$0.loginFailure();
                }
            } catch (Exception e) {
                e.printStackTrace();
                this.this$0.loginFailure();
            }
        } else if (httpResult instanceof HttpResult.Error) {
            this.this$0.loginFailure();
        } else if ((httpResult instanceof HttpResult.Loading) && !((HttpResult.Loading) httpResult).isLoading()) {
            bindAccountDialog = this.this$0.mBindAccountDialog;
            if (bindAccountDialog != null) {
                bindAccountDialog.setEnable(true);
            }
            bindAccountDialog2 = this.this$0.mBindAccountDialog;
            if (bindAccountDialog2 != null) {
                bindAccountDialog3 = this.this$0.mBindAccountDialog;
                Intrinsics.checkNotNull(bindAccountDialog3);
                bindAccountDialog3.dismiss();
            }
        }
        return Unit.INSTANCE;
    }
}
