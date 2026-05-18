package com.zjwh.android_wh_physicalfitness.utils;

import android.app.Activity;
import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.entity.AppVersion;
import com.zjwh.android_wh_physicalfitness.entity.sport.HomeDialogBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.manager.DialogManager;
import com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialog;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "Lcom/zjwh/android_wh_physicalfitness/entity/AppVersion;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.CheckVersionInfoUtil$getAPPVersionInfo$2", f = "CheckVersionInfoUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CheckVersionInfoUtil$getAPPVersionInfo$2 extends SuspendLambda implements Function2<HttpResult<? extends AppVersion>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ boolean $isShowUpdateDialog;
    final /* synthetic */ Function1<String, Unit> $onSuccessListener;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CheckVersionInfoUtil$getAPPVersionInfo$2(Function1<? super String, Unit> function1, boolean z, Activity activity, Continuation<? super CheckVersionInfoUtil$getAPPVersionInfo$2> continuation) {
        super(2, continuation);
        this.$onSuccessListener = function1;
        this.$isShowUpdateDialog = z;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        CheckVersionInfoUtil$getAPPVersionInfo$2 checkVersionInfoUtil$getAPPVersionInfo$2 = new CheckVersionInfoUtil$getAPPVersionInfo$2(this.$onSuccessListener, this.$isShowUpdateDialog, this.$activity, continuation);
        checkVersionInfoUtil$getAPPVersionInfo$2.L$0 = obj;
        return checkVersionInfoUtil$getAPPVersionInfo$2;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull HttpResult<AppVersion> httpResult, @Nullable Continuation<? super Unit> continuation) {
        return ((CheckVersionInfoUtil$getAPPVersionInfo$2) create(httpResult, continuation)).invokeSuspend(Unit.INSTANCE);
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
            AppVersion appVersion = (AppVersion) ((HttpResult.Success) httpResult).getResult();
            if (appVersion != null) {
                boolean z = this.$isShowUpdateDialog;
                Activity activity = this.$activity;
                Function1<String, Unit> function1 = this.$onSuccessListener;
                if (z) {
                    CheckVersionInfoUtil.INSTANCE.showUpdateDialog(appVersion, activity, function1);
                } else {
                    BaseDialog create = new UpdateDialog.Builder(activity, null, 2, null).setForced(appVersion.isForse() == 1).downloadApkDirect(appVersion).create();
                    DialogManager.Companion companion = DialogManager.INSTANCE;
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.common.BaseActivity<*>");
                    companion.getInstance((BaseActivity) activity).addShow(new HomeDialogBean(create, 300));
                }
            }
        } else if (httpResult instanceof HttpResult.Error) {
            CheckVersionInfoUtil checkVersionInfoUtil = CheckVersionInfoUtil.INSTANCE;
            CheckVersionInfoUtil.isApiResponseReceived = false;
            Function1<String, Unit> function12 = this.$onSuccessListener;
            if (function12 != null) {
                function12.invoke("-1");
            }
        } else if ((httpResult instanceof HttpResult.Loading) && !((HttpResult.Loading) httpResult).isLoading()) {
            CheckVersionInfoUtil checkVersionInfoUtil2 = CheckVersionInfoUtil.INSTANCE;
            CheckVersionInfoUtil.isApiResponseReceived = true;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(HttpResult<? extends AppVersion> httpResult, Continuation<? super Unit> continuation) {
        return invoke2((HttpResult<AppVersion>) httpResult, continuation);
    }
}
