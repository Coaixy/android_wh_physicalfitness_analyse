package com.zjwh.android_wh_physicalfitness.mvi.home;

import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.CheckVersionInfoUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.net.ConnectivityObserver;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/utils/net/ConnectivityObserver$Status;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$getNetState$1", f = "HomeActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HomeActivity$getNetState$1 extends SuspendLambda implements Function2<ConnectivityObserver.Status, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomeActivity this$0;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConnectivityObserver.Status.values().length];
            try {
                iArr[ConnectivityObserver.Status.Available.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConnectivityObserver.Status.Losing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ConnectivityObserver.Status.Lost.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ConnectivityObserver.Status.Unavailable.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$getNetState$1(HomeActivity homeActivity, Continuation<? super HomeActivity$getNetState$1> continuation) {
        super(2, continuation);
        this.this$0 = homeActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        HomeActivity$getNetState$1 homeActivity$getNetState$1 = new HomeActivity$getNetState$1(this.this$0, continuation);
        homeActivity$getNetState$1.L$0 = obj;
        return homeActivity$getNetState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ConnectivityObserver.Status status, @Nullable Continuation<? super Unit> continuation) {
        return ((HomeActivity$getNetState$1) create(status, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        HomeViewModel viewModel;
        HomeViewModel viewModel2;
        HomeViewModel viewModel3;
        HomeViewModel viewModel4;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int i = WhenMappings.$EnumSwitchMapping$0[((ConnectivityObserver.Status) this.L$0).ordinal()];
        if (i == 1) {
            viewModel = this.this$0.getViewModel();
            viewModel.setNetworkAvailable(true);
            CheckVersionInfoUtil.setApiResponseReceived(false);
            WeakReference weakReference = new WeakReference(this.this$0);
            UserInfo userInfo = UserManager.getInstance().getUserInfo();
            CheckVersionInfoUtil.getAPPVersionInfo$default(weakReference, true, userInfo != null ? Boxing.boxInt(userInfo.getUnid()) : null, null, 8, null);
            AppExtendKt.log("当前网络可用");
        } else if (i == 2) {
            viewModel2 = this.this$0.getViewModel();
            viewModel2.setNetworkAvailable(false);
            AppExtendKt.log("当前网络正在丢失");
        } else if (i == 3) {
            viewModel3 = this.this$0.getViewModel();
            viewModel3.setNetworkAvailable(false);
            AppExtendKt.log("当前网络丢失");
        } else if (i == 4) {
            viewModel4 = this.this$0.getViewModel();
            viewModel4.setNetworkAvailable(false);
            AppExtendKt.log("当前网络不可用");
        }
        return Unit.INSTANCE;
    }
}
