package com.zjwh.android_wh_physicalfitness.mvi.tourist;

import android.app.Activity;
import android.content.Intent;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.gyf.immersionbar.ImmersionBar;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.activity.mine.AboutUsActivity;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentGuestMeBinding;
import com.zjwh.android_wh_physicalfitness.manager.UmengManger;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.mvi.tourist.GuestMeFragment;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.GlideCacheUtil;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014J\b\u0010\u0006\u001a\u00020\u0005H\u0014¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/tourist/GuestMeFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentGuestMeBinding;", "()V", "initView", "", "loadData", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GuestMeFragment extends BaseFragment<FragmentGuestMeBinding> {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1$lambda$0(CompoundButton compoundButton, boolean z) {
        if (z) {
            ToastUtil.INSTANCE.show("推送服务已打开");
        } else {
            ToastUtil.INSTANCE.show("推送服务已关闭");
        }
        UmengManger.INSTANCE.changeSeverStatus(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3$lambda$2(CompoundButton compoundButton, boolean z) {
        if (z) {
            AppExtendKt.toast("服务已开启");
        } else {
            AppExtendKt.toast("服务已关闭");
        }
        SPUtils.setParam("buglySever", Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5$lambda$4(CompoundButton compoundButton, boolean z) {
        if (z) {
            AppExtendKt.toast("服务已开启");
        } else {
            AppExtendKt.toast("服务已关闭");
        }
        SPUtils.setParam("umStaticsServer", Boolean.valueOf(z));
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        ImmersionBar.setTitleBar(this, getBinding().isLoginLayout);
        LinearLayout rlClear = getBinding().rlClear;
        Intrinsics.checkNotNullExpressionValue(rlClear, "rlClear");
        AppExtendKt.setOnClickListen$default(rlClear, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tourist.GuestMeFragment$initView$1

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
            @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.tourist.GuestMeFragment$initView$1$1", f = "GuestMeFragment.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.tourist.GuestMeFragment$initView$1$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ GuestMeFragment this$0;

                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.tourist.GuestMeFragment$initView$1$1$1", f = "GuestMeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.tourist.GuestMeFragment$initView$1$1$1, reason: invalid class name and collision with other inner class name */
                public static final class C12111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    int label;
                    final /* synthetic */ GuestMeFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C12111(GuestMeFragment guestMeFragment, Continuation<? super C12111> continuation) {
                        super(2, continuation);
                        this.this$0 = guestMeFragment;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new C12111(this.this$0, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        FragmentGuestMeBinding binding;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        binding = this.this$0.getBinding();
                        binding.tvCacheSize.setText(GlideCacheUtil.getInstance().getCacheSize(this.this$0.requireContext()));
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                        return ((C12111) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(GuestMeFragment guestMeFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = guestMeFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        GlideCacheUtil.getInstance().clearImageAllCache(this.this$0.requireActivity());
                        GSYVideoManager.instance().clearAllDefaultCache(this.this$0.requireActivity());
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        C12111 c12111 = new C12111(this.this$0, null);
                        this.label = 1;
                        if (BuildersKt.withContext(main, c12111, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(GuestMeFragment.this), Dispatchers.getIO(), null, new AnonymousClass1(GuestMeFragment.this, null), 2, null);
            }
        }, 1, null);
        boolean isOpen = UmengManger.INSTANCE.isOpen();
        Switch r1 = getBinding().swNotifyService;
        r1.setChecked(isOpen);
        r1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: hs
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                GuestMeFragment.initView$lambda$1$lambda$0(compoundButton, z);
            }
        });
        Object param = SPUtils.getParam("buglySever", Boolean.TRUE);
        Intrinsics.checkNotNull(param, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) param).booleanValue();
        Switch r2 = getBinding().swBuglyService;
        r2.setChecked(booleanValue);
        r2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: is
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                GuestMeFragment.initView$lambda$3$lambda$2(compoundButton, z);
            }
        });
        Object param2 = SPUtils.getParam("umStaticsServer", Boolean.FALSE);
        Intrinsics.checkNotNull(param2, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue2 = ((Boolean) param2).booleanValue();
        Switch r12 = getBinding().swUmStatisticsServer;
        r12.setChecked(booleanValue2);
        r12.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: js
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                GuestMeFragment.initView$lambda$5$lambda$4(compoundButton, z);
            }
        });
        TextView tvRoleHelp = getBinding().tvRoleHelp;
        Intrinsics.checkNotNullExpressionValue(tvRoleHelp, "tvRoleHelp");
        AppExtendKt.setOnClickListen$default(tvRoleHelp, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tourist.GuestMeFragment$initView$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
                FragmentActivity requireActivity = GuestMeFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                companion.start(requireActivity, GuestMeFragment.this.getString(R.string.rule_help_url));
            }
        }, 1, null);
        TextView tvPrivacy = getBinding().tvPrivacy;
        Intrinsics.checkNotNullExpressionValue(tvPrivacy, "tvPrivacy");
        AppExtendKt.setOnClickListen$default(tvPrivacy, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tourist.GuestMeFragment$initView$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
                Activity scanForActivity = Utils.scanForActivity(GuestMeFragment.this.requireContext());
                Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
                companion.start(scanForActivity, GuestMeFragment.this.getString(R.string.secret_url));
            }
        }, 1, null);
        TextView tvChildPrivacy = getBinding().tvChildPrivacy;
        Intrinsics.checkNotNullExpressionValue(tvChildPrivacy, "tvChildPrivacy");
        AppExtendKt.setOnClickListen$default(tvChildPrivacy, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tourist.GuestMeFragment$initView$7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
                Activity scanForActivity = Utils.scanForActivity(GuestMeFragment.this.requireContext());
                Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
                companion.start(scanForActivity, GuestMeFragment.this.getString(R.string.child_secret_url));
            }
        }, 1, null);
        TextView tvAboutUs = getBinding().tvAboutUs;
        Intrinsics.checkNotNullExpressionValue(tvAboutUs, "tvAboutUs");
        AppExtendKt.setOnClickListen$default(tvAboutUs, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tourist.GuestMeFragment$initView$8
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                GuestMeFragment.this.requireActivity().startActivity(new Intent(GuestMeFragment.this.getContext(), (Class<?>) AboutUsActivity.class));
            }
        }, 1, null);
        TextView tvExpandService = getBinding().tvExpandService;
        Intrinsics.checkNotNullExpressionValue(tvExpandService, "tvExpandService");
        AppExtendKt.setOnClickListen$default(tvExpandService, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tourist.GuestMeFragment$initView$9
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
                Activity scanForActivity = Utils.scanForActivity(GuestMeFragment.this.requireContext());
                Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
                companion.start(scanForActivity, GuestMeFragment.this.getString(R.string.expand_server_info));
            }
        }, 1, null);
        TextView tvCollectUserInfo = getBinding().tvCollectUserInfo;
        Intrinsics.checkNotNullExpressionValue(tvCollectUserInfo, "tvCollectUserInfo");
        AppExtendKt.setOnClickListen$default(tvCollectUserInfo, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tourist.GuestMeFragment$initView$10
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
                Activity scanForActivity = Utils.scanForActivity(GuestMeFragment.this.requireContext());
                Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
                companion.start(scanForActivity, GuestMeFragment.this.getString(R.string.collect_user_info));
            }
        }, 1, null);
        TextView isLogin = getBinding().isLogin;
        Intrinsics.checkNotNullExpressionValue(isLogin, "isLogin");
        AppExtendKt.setOnClickListen$default(isLogin, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tourist.GuestMeFragment$initView$11
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Boolean bool = Boolean.FALSE;
                Object param3 = SPUtils.getParam(SpKey.SP_ALLOW_SECRET, bool);
                Intrinsics.checkNotNull(param3, "null cannot be cast to non-null type kotlin.Boolean");
                if (!((Boolean) param3).booleanValue()) {
                    SPUtils.setParam(SpKey.SP_NO_ALLOW_SECRET, bool);
                    GuestMeFragment.this.startActivity(new Intent(GuestMeFragment.this.requireContext(), (Class<?>) SpKey.class));
                }
                GuestMeFragment.this.requireActivity().finish();
            }
        }, 1, null);
        TextView tvPrivacyAbstract = getBinding().tvPrivacyAbstract;
        Intrinsics.checkNotNullExpressionValue(tvPrivacyAbstract, "tvPrivacyAbstract");
        AppExtendKt.setOnClickListen$default(tvPrivacyAbstract, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tourist.GuestMeFragment$initView$12
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
                Activity scanForActivity = Utils.scanForActivity(GuestMeFragment.this.requireContext());
                Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
                companion.start(scanForActivity, GuestMeFragment.this.getString(R.string.privacy_abstract));
            }
        }, 1, null);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
    }
}
