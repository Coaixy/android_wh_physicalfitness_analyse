package com.zjwh.android_wh_physicalfitness.mvi.register;

import android.app.Activity;
import android.text.TextUtils;
import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity;
import com.zjwh.android_wh_physicalfitness.othe.JPushCmdUtils;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.register.TouristAccountViewModel$getUserInfo$2", f = "TouristAccountViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class TouristAccountViewModel$getUserInfo$2 extends SuspendLambda implements Function2<HttpResult<? extends UserInfo>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $context;
    final /* synthetic */ Function1<String, Unit> $onError;
    final /* synthetic */ UserInfo $userInfo;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TouristAccountViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TouristAccountViewModel$getUserInfo$2(Function1<? super String, Unit> function1, UserInfo userInfo, TouristAccountViewModel touristAccountViewModel, Activity activity, Continuation<? super TouristAccountViewModel$getUserInfo$2> continuation) {
        super(2, continuation);
        this.$onError = function1;
        this.$userInfo = userInfo;
        this.this$0 = touristAccountViewModel;
        this.$context = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        TouristAccountViewModel$getUserInfo$2 touristAccountViewModel$getUserInfo$2 = new TouristAccountViewModel$getUserInfo$2(this.$onError, this.$userInfo, this.this$0, this.$context, continuation);
        touristAccountViewModel$getUserInfo$2.L$0 = obj;
        return touristAccountViewModel$getUserInfo$2;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull HttpResult<? extends UserInfo> httpResult, @Nullable Continuation<? super Unit> continuation) {
        return ((TouristAccountViewModel$getUserInfo$2) create(httpResult, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Unit unit;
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
                    TouristAccountViewModel touristAccountViewModel = this.this$0;
                    Activity activity = this.$context;
                    userInfo.setToken(userInfo2.getToken());
                    if (TextUtils.isEmpty(userInfo.getToken())) {
                        Utils.errDataCollection(20001, "");
                    }
                    SPUtils.setParam(MyKey.HTTP_TOKEN, userInfo.getToken());
                    SPUtils.setParam(MyKey.HTTP_UID, Boxing.boxInt(userInfo.getUid()));
                    UserManager.getInstance().setUserInfo(userInfo);
                    touristAccountViewModel.getAdItemOpen();
                    if (!ActivityStack.INSTANCE.contain(HomeActivity.class)) {
                        HomeActivity.INSTANCE.start(activity);
                        JPushCmdUtils.handleMessage(activity, activity.getIntent().getStringExtra("data"));
                    }
                    activity.finish();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    this.$onError.invoke("");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (httpResult instanceof HttpResult.Error) {
            this.$onError.invoke("");
        } else {
            boolean z = httpResult instanceof HttpResult.Loading;
        }
        return Unit.INSTANCE;
    }
}
