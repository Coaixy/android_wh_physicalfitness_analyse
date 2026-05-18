package com.life.humanaction.staisport.algorithms;

import com.life.humanaction.staisport.algorithms.intermediate.ASLRIV;
import com.life.humanaction.staisport.algorithms.intermediate.AbdominalJumpIV;
import com.life.humanaction.staisport.algorithms.intermediate.ArmsRoundIV;
import com.life.humanaction.staisport.algorithms.intermediate.CrunchIV;
import com.life.humanaction.staisport.algorithms.intermediate.DeepSquatIV;
import com.life.humanaction.staisport.algorithms.intermediate.DeepSquatJumpIV;
import com.life.humanaction.staisport.algorithms.intermediate.GluteBridgeIV;
import com.life.humanaction.staisport.algorithms.intermediate.HalfSquatJumpIV;
import com.life.humanaction.staisport.algorithms.intermediate.JumpJackIV;
import com.life.humanaction.staisport.algorithms.intermediate.JumpRopeIV;
import com.life.humanaction.staisport.algorithms.intermediate.OneLegJumpIV;
import com.life.humanaction.staisport.algorithms.intermediate.PulseUpIV;
import com.life.humanaction.staisport.algorithms.intermediate.PushUpIV;
import com.life.humanaction.staisport.algorithms.intermediate.SitAndReachIV;
import com.life.humanaction.staisport.algorithms.intermediate.SitCyclingIV;
import com.life.humanaction.staisport.algorithms.intermediate.SitUpIV;
import com.life.humanaction.staisport.algorithms.intermediate.TwoLegsJumpIV;
import com.life.humanaction.staisport.algorithms.intermediate.UpwardLegIV;
import com.life.humanaction.staisport.algorithms.junior.BurpeeJV;
import com.life.humanaction.staisport.algorithms.junior.PlankJV;
import com.life.humanaction.staisport.algorithms.primary.TestPV;
import com.life.humanaction.staisport.interfaces.IAlgorithmManager;
import com.life.humanaction.staisport.sdk.AiSportEnum;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/IntermediateAlgorithmMangerImpl;", "Lcom/life/humanaction/staisport/interfaces/IAlgorithmManager;", "()V", "getAlgorithm", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "sportEnum", "Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class IntermediateAlgorithmMangerImpl implements IAlgorithmManager {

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
                return new JumpJackIV();
            case 2:
                return new PulseUpIV();
            case 3:
                return new PushUpIV();
            case 4:
                return new SitUpIV();
            case 5:
                return new DeepSquatIV();
            case 6:
                return new JumpRopeIV();
            case 7:
                return new GluteBridgeIV();
            case 8:
                return new OneLegJumpIV();
            case 9:
                return new HalfSquatJumpIV();
            case 10:
                return new DeepSquatJumpIV();
            case 11:
                return new AbdominalJumpIV();
            case 12:
                return new ArmsRoundIV();
            case 13:
                return new TwoLegsJumpIV();
            case 14:
                return new UpwardLegIV();
            case 15:
                return new SitCyclingIV();
            case 16:
                return new ASLRIV();
            case 17:
                return new CrunchIV();
            case 18:
                return new SitAndReachIV();
            case 19:
                return new BurpeeJV();
            case 20:
                return new PlankJV();
            case 21:
                return new TestPV();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
