package com.life.humanaction.staisport.algorithms;

import com.life.humanaction.staisport.feed.DefaultFeed;
import com.life.humanaction.staisport.feed.primary.AbdominalJumpingFeedbackPV;
import com.life.humanaction.staisport.feed.primary.DeepSquatJumpingFeedbackPV;
import com.life.humanaction.staisport.feed.primary.DeepSquatingFeedbackPV;
import com.life.humanaction.staisport.feed.primary.HalfSquatJumpingFeedbackPV;
import com.life.humanaction.staisport.feed.primary.JumpingRopeFeedbackPV;
import com.life.humanaction.staisport.feed.primary.OneLegJumpingFeedback;
import com.life.humanaction.staisport.feed.primary.SittingUpFeedbackPV;
import com.life.humanaction.staisport.feed.primary.TwoLegsJumpingFeedbackPV;
import com.life.humanaction.staisport.interfaces.IFeedManager;
import com.life.humanaction.staisport.sdk.AiSportEnum;
import com.life.humanaction.staisport.sdk.IFeedhm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/PrimaryFeedManagerImpl;", "Lcom/life/humanaction/staisport/interfaces/IFeedManager;", "()V", "getAlgorithm", "Lcom/life/humanaction/staisport/sdk/IFeedhm;", "sportEnum", "Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class PrimaryFeedManagerImpl implements IFeedManager {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AiSportEnum.values().length];
            try {
                iArr[AiSportEnum.SitUp.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AiSportEnum.DeepSquat.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AiSportEnum.JumpRope.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AiSportEnum.OneLegJump.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AiSportEnum.HalfSquatJump.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AiSportEnum.DeepSquatJump.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AiSportEnum.AbdominalJump.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AiSportEnum.TwoLegsJump.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.life.humanaction.staisport.interfaces.IFeedManager
    @NotNull
    public IFeedhm getAlgorithm(@NotNull AiSportEnum sportEnum) {
        Intrinsics.checkNotNullParameter(sportEnum, "sportEnum");
        AiSDKExtKt.log(sportEnum.name().toString());
        switch (WhenMappings.$EnumSwitchMapping$0[sportEnum.ordinal()]) {
            case 1:
                return new SittingUpFeedbackPV();
            case 2:
                return new DeepSquatingFeedbackPV();
            case 3:
                return new JumpingRopeFeedbackPV();
            case 4:
                return new OneLegJumpingFeedback();
            case 5:
                return new HalfSquatJumpingFeedbackPV();
            case 6:
                return new DeepSquatJumpingFeedbackPV();
            case 7:
                return new AbdominalJumpingFeedbackPV();
            case 8:
                return new TwoLegsJumpingFeedbackPV();
            default:
                return new DefaultFeed();
        }
    }
}
