package com.zjwh.android_wh_physicalfitness.mvi.home;

import com.cmic.data.sdk.log.TYRZDataAgent;
import com.cmic.promopush.PromoPush;
import com.tencent.smtt.sdk.TbsMediaPlayer;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.httpmanager.CommonLiveBus;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$getPromoPush$1", f = "HomeActivity.kt", i = {}, l = {TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_NO_VIDEO_DATA, 753}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HomeActivity$getPromoPush$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomeActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$getPromoPush$1(HomeActivity homeActivity, Continuation<? super HomeActivity$getPromoPush$1> continuation) {
        super(2, continuation);
        this.this$0 = homeActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        HomeActivity$getPromoPush$1 homeActivity$getPromoPush$1 = new HomeActivity$getPromoPush$1(this.this$0, continuation);
        homeActivity$getPromoPush$1.L$0 = obj;
        return homeActivity$getPromoPush$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Deferred async$default;
        HomeViewModel viewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            async$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new HomeActivity$getPromoPush$1$openAdDeferred$1(null), 3, null);
            this.label = 1;
            obj = async$default.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Number) obj).intValue() == 1) {
            final HomeActivity homeActivity = this.this$0;
            this.L$0 = homeActivity;
            this.label = 2;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
            viewModel = homeActivity.getViewModel();
            PromoPush cmccInstance = viewModel.getCmccInstance();
            if (cmccInstance != null) {
                cmccInstance.getMobile("wb010023", "运动世界校园APP", "1", "wb", true, new PromoPush.OnMobileCallBack() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$getPromoPush$1$1$1
                    @Override // com.cmic.promopush.PromoPush.OnMobileCallBack
                    public final void onResult(JSONObject jSONObject) {
                        HomeViewModel viewModel2;
                        AppExtendKt.log("移动广告" + jSONObject);
                        String optString = jSONObject.optString("token");
                        DataStoreUtils.INSTANCE.putSyncData("cmccToken", optString);
                        viewModel2 = HomeActivity.this.getViewModel();
                        PromoPush cmccInstance2 = viewModel2.getCmccInstance();
                        if (cmccInstance2 != null) {
                            cmccInstance2.initPush(optString, true);
                        }
                        CommonLiveBus.INSTANCE.getPidUpdated().postValue(Boolean.TRUE);
                        TYRZDataAgent.init(MyApplication.INSTANCE.getMInstance(), Constant.APP_ID, optString, true);
                    }
                });
            }
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            CommonLiveBus.INSTANCE.getPidUpdated().postValue(Boxing.boxBoolean(true));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((HomeActivity$getPromoPush$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
