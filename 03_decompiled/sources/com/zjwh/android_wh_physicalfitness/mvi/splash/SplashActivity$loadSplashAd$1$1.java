package com.zjwh.android_wh_physicalfitness.mvi.splash;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.zjwh.android_wh_physicalfitness.advertise.AdPosition;
import com.zjwh.android_wh_physicalfitness.advertise.IAdCallback;
import com.zjwh.android_wh_physicalfitness.advertise.guandian.GuandianAdProvider;
import com.zjwh.android_wh_physicalfitness.databinding.ActivitySplashBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JC\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u000eJC\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u000eJC\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u000eJ;\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u0012J;\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u0012JM\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u0016JM\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u0016JC\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u000e¨\u0006\u0019"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/splash/SplashActivity$loadSplashAd$1$1", "Lcom/zjwh/android_wh_physicalfitness/advertise/IAdCallback;", "onAdClicked", "", "position", "Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;", "adType", "", "adId", "", "strategyId", "", "crowdId", "matchSourceType", "(Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "onAdDismiss", "onAdExposed", "onAdOff", "(Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "onAdTimeNot", "onRenderFailed", MediationConstant.KEY_ERROR_MSG, "(Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "onRequestFailed", "onRequestSucceeded", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SplashActivity$loadSplashAd$1$1 implements IAdCallback {
    final /* synthetic */ SplashActivity this$0;

    public SplashActivity$loadSplashAd$1$1(SplashActivity splashActivity) {
        this.this$0 = splashActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdCallback, com.zjwh.android_wh_physicalfitness.advertise.IAdDisplayCallback
    public void onAdClicked(@NotNull AdPosition position, int adType, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        SplashViewModel viewModel;
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(adId, "adId");
        IAdCallback.DefaultImpls.onAdClicked(this, position, adType, adId, strategyId, crowdId, matchSourceType);
        viewModel = this.this$0.getViewModel();
        viewModel.setClicked(true);
    }

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdCallback, com.zjwh.android_wh_physicalfitness.advertise.IAdDisplayCallback
    public void onAdDismiss(@NotNull AdPosition position, int adType, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        SplashViewModel viewModel;
        SplashViewModel viewModel2;
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(adId, "adId");
        IAdCallback.DefaultImpls.onAdDismiss(this, position, adType, adId, strategyId, crowdId, matchSourceType);
        viewModel = this.this$0.getViewModel();
        viewModel.setAdDismiss(true);
        viewModel2 = this.this$0.getViewModel();
        if (viewModel2.getIsLeftActivity()) {
            return;
        }
        this.this$0.startJump();
    }

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdCallback, com.zjwh.android_wh_physicalfitness.advertise.IAdDisplayCallback
    public void onAdExposed(@NotNull AdPosition position, int adType, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(adId, "adId");
        IAdCallback.DefaultImpls.onAdExposed(this, position, adType, adId, strategyId, crowdId, matchSourceType);
        this.this$0.adShowSuccess();
    }

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdCallback, com.zjwh.android_wh_physicalfitness.advertise.IAdDisplayCallback
    public void onAdOff(@NotNull AdPosition position, int adType, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        Intrinsics.checkNotNullParameter(position, "position");
        IAdCallback.DefaultImpls.onAdOff(this, position, adType, strategyId, crowdId, matchSourceType);
        this.this$0.startJump();
    }

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdCallback, com.zjwh.android_wh_physicalfitness.advertise.IAdDisplayCallback
    public void onAdTimeNot(@NotNull AdPosition position, int adType, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        Intrinsics.checkNotNullParameter(position, "position");
        IAdCallback.DefaultImpls.onAdTimeNot(this, position, adType, strategyId, crowdId, matchSourceType);
        this.this$0.startJump();
    }

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdCallback, com.zjwh.android_wh_physicalfitness.advertise.IAdRenderCallback
    public void onRenderFailed(@NotNull AdPosition position, @Nullable String errorMsg, int adType, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(adId, "adId");
        IAdCallback.DefaultImpls.onRenderFailed(this, position, errorMsg, adType, adId, strategyId, crowdId, matchSourceType);
        this.this$0.startJump();
    }

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdCallback, com.zjwh.android_wh_physicalfitness.advertise.IAdRenderCallback
    public void onRenderSucceeded(@NotNull AdPosition adPosition, int i, @NotNull String str, @Nullable Long l, @Nullable Long l2, @Nullable Integer num) {
        IAdCallback.DefaultImpls.onRenderSucceeded(this, adPosition, i, str, l, l2, num);
    }

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdCallback, com.zjwh.android_wh_physicalfitness.advertise.IAdRequestCallback
    public void onRequestFailed(@NotNull AdPosition position, @Nullable String errorMsg, int adType, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(adId, "adId");
        IAdCallback.DefaultImpls.onRequestFailed(this, position, errorMsg, adType, adId, strategyId, crowdId, matchSourceType);
        this.this$0.startJump();
    }

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdCallback, com.zjwh.android_wh_physicalfitness.advertise.IAdRequestCallback
    public void onRequestSucceeded(@NotNull AdPosition position, int adType, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        SplashViewModel viewModel;
        ActivitySplashBinding binding;
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(adId, "adId");
        IAdCallback.DefaultImpls.onRequestSucceeded(this, position, adType, adId, strategyId, crowdId, matchSourceType);
        viewModel = this.this$0.getViewModel();
        if (viewModel.getIsLeftActivity()) {
            return;
        }
        GuandianAdProvider guandianAdProvider = GuandianAdProvider.INSTANCE;
        SplashActivity splashActivity = this.this$0;
        binding = splashActivity.getBinding();
        FrameLayout flContainer = binding.flContainer;
        Intrinsics.checkNotNullExpressionValue(flContainer, "flContainer");
        guandianAdProvider.splashShowAd(splashActivity, flContainer, AdPosition.SPLASH);
    }
}
