package com.life.humanaction.staisport.algorithms;

import com.life.humanaction.staisport.algorithms.junior.JumpJackJV;
import com.life.humanaction.staisport.algorithms.primary.ASLRPV;
import com.life.humanaction.staisport.algorithms.primary.AbdominalJumpPV;
import com.life.humanaction.staisport.algorithms.primary.ArmsRoundPV;
import com.life.humanaction.staisport.algorithms.primary.BurpeePV;
import com.life.humanaction.staisport.algorithms.primary.CrunchPV;
import com.life.humanaction.staisport.algorithms.primary.DeepSquatJumpPV;
import com.life.humanaction.staisport.algorithms.primary.DeepSquatPV;
import com.life.humanaction.staisport.algorithms.primary.GluteBridgePV;
import com.life.humanaction.staisport.algorithms.primary.HalfSquatJumpPV;
import com.life.humanaction.staisport.algorithms.primary.JumpJackPV;
import com.life.humanaction.staisport.algorithms.primary.JumpRopePV;
import com.life.humanaction.staisport.algorithms.primary.OneLegJumpPV;
import com.life.humanaction.staisport.algorithms.primary.PlankPV;
import com.life.humanaction.staisport.algorithms.primary.PulseUpPV;
import com.life.humanaction.staisport.algorithms.primary.PushUpPV;
import com.life.humanaction.staisport.algorithms.primary.SitAndReachPV;
import com.life.humanaction.staisport.algorithms.primary.SitCyclingPV;
import com.life.humanaction.staisport.algorithms.primary.SitUpPV;
import com.life.humanaction.staisport.algorithms.primary.TwoLegsJumpPV;
import com.life.humanaction.staisport.algorithms.primary.UpwardLegPV;
import com.life.humanaction.staisport.interfaces.IAlgorithmManager;
import com.life.humanaction.staisport.sdk.AiSportEnum;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/PrimaryAlgorithmManagerImpl;", "Lcom/life/humanaction/staisport/interfaces/IAlgorithmManager;", "()V", "getAlgorithm", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "sportEnum", "Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class PrimaryAlgorithmManagerImpl implements IAlgorithmManager {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AiSportEnum.values().length];
            try {
                iArr[AiSportEnum.JumpJack.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AiSportEnum.PulseUp.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AiSportEnum.PushUp.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AiSportEnum.SitUp.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AiSportEnum.DeepSquat.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AiSportEnum.JumpRope.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AiSportEnum.GluteBridge.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AiSportEnum.OneLegJump.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AiSportEnum.HalfSquatJump.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AiSportEnum.DeepSquatJump.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AiSportEnum.AbdominalJump.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[AiSportEnum.ArmsRound.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[AiSportEnum.TwoLegsJump.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[AiSportEnum.UpwardLeg.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[AiSportEnum.SitCycling.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[AiSportEnum.ASLR.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[AiSportEnum.Crunch.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[AiSportEnum.SitAndReach.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[AiSportEnum.Burpee.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[AiSportEnum.Plank.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[AiSportEnum.Test.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.life.humanaction.staisport.interfaces.IAlgorithmManager
    @NotNull
    public IAlgorithm getAlgorithm(@NotNull AiSportEnum sportEnum) {
        Intrinsics.checkNotNullParameter(sportEnum, "sportEnum");
        switch (WhenMappings.$EnumSwitchMapping$0[sportEnum.ordinal()]) {
            case 1:
                return new JumpJackPV();
            case 2:
                return new PulseUpPV();
            case 3:
                return new PushUpPV();
            case 4:
                return new SitUpPV();
            case 5:
                return new DeepSquatPV();
            case 6:
                return new JumpRopePV();
            case 7:
                return new GluteBridgePV();
            case 8:
                return new OneLegJumpPV();
            case 9:
                return new HalfSquatJumpPV();
            case 10:
                return new DeepSquatJumpPV();
            case 11:
                return new AbdominalJumpPV();
            case 12:
                return new ArmsRoundPV();
            case 13:
                return new TwoLegsJumpPV();
            case 14:
                return new UpwardLegPV();
            case 15:
                return new SitCyclingPV();
            case 16:
                return new ASLRPV();
            case 17:
                return new CrunchPV();
            case 18:
                return new SitAndReachPV();
            case 19:
                return new BurpeePV();
            case 20:
                return new PlankPV();
            case 21:
                return new JumpJackJV();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
