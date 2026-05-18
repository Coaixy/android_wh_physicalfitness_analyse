package com.life.humanaction.staisport.feed.primary;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.ArmState;
import com.life.humanaction.staisport.entity.FeedCallbackParams;
import com.life.humanaction.staisport.entity.LegState;
import com.life.humanaction.staisport.feed.FeedbackState;
import com.life.humanaction.staisport.feed.typic.JumpingJackTypicAnkleGather;
import com.life.humanaction.staisport.feed.typic.JumpingJackTypicAnkleSpace;
import com.life.humanaction.staisport.feed.typic.JumpingJackTypicArmStraight;
import com.life.humanaction.staisport.feed.typic.JumpingJackTypicArmsLower;
import com.life.humanaction.staisport.feed.typic.JumpingJackTypicWristHeight;
import com.life.humanaction.staisport.sdk.IFeedhm;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\"\u001a\u00020\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002J\u0016\u0010&\u001a\u00020\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002J(\u0010'\u001a\u0004\u0018\u00010(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120\u0011j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0012`\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120\u0011j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0012`\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/life/humanaction/staisport/feed/primary/JumpJackFeedPV;", "Lcom/life/humanaction/staisport/sdk/IFeedhm;", "()V", "ankleGather", "Lcom/life/humanaction/staisport/feed/typic/JumpingJackTypicAnkleGather;", "ankleSpace", "Lcom/life/humanaction/staisport/feed/typic/JumpingJackTypicAnkleSpace;", "armIndex", "", "armMotionQueue", "Ljava/util/ArrayDeque;", "armMotionQueueSize", "armState", "Lcom/life/humanaction/staisport/entity/ArmState;", "armStraight", "Lcom/life/humanaction/staisport/feed/typic/JumpingJackTypicArmStraight;", "armsDic", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "armsLower", "Lcom/life/humanaction/staisport/feed/typic/JumpingJackTypicArmsLower;", "lastArmMotion", "lastLegsMotion", "legIndex", "legIndex2", "legState", "Lcom/life/humanaction/staisport/entity/LegState;", "legsDic", "legsMotionQueue", "legsMotionQueueSize", "nestArmMotion", "wristHeight", "Lcom/life/humanaction/staisport/feed/typic/JumpingJackTypicWristHeight;", "checkArms", "keyPoints", "", "Landroid/graphics/PointF;", "checkLegs", "counterNow", "Lcom/life/humanaction/staisport/entity/FeedCallbackParams;", "objectInfoArray", "var_counter", "misState", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class JumpJackFeedPV implements IFeedhm {

    @NotNull
    private JumpingJackTypicAnkleGather ankleGather;

    @NotNull
    private JumpingJackTypicAnkleSpace ankleSpace;
    private int armIndex;

    @NotNull
    private final ArrayDeque<Integer> armMotionQueue;
    private final int armMotionQueueSize;

    @NotNull
    private ArmState armState = new ArmState(0, 0, 0);

    @NotNull
    private JumpingJackTypicArmStraight armStraight;

    @NotNull
    private HashMap<Integer, float[]> armsDic;

    @NotNull
    private JumpingJackTypicArmsLower armsLower;
    private int lastArmMotion;
    private int lastLegsMotion;
    private int legIndex;
    private int legIndex2;

    @NotNull
    private LegState legState;

    @NotNull
    private HashMap<Integer, float[]> legsDic;

    @NotNull
    private final ArrayDeque<Integer> legsMotionQueue;
    private final int legsMotionQueueSize;
    private int nestArmMotion;

    @NotNull
    private JumpingJackTypicWristHeight wristHeight;

    public JumpJackFeedPV() {
        Float valueOf = Float.valueOf(0.0f);
        this.armsDic = MapsKt.hashMapOf(TuplesKt.to(4, ArraysKt.toFloatArray(new Float[]{valueOf, valueOf, valueOf})), TuplesKt.to(5, ArraysKt.toFloatArray(new Float[]{valueOf, valueOf, valueOf})), TuplesKt.to(6, ArraysKt.toFloatArray(new Float[]{valueOf, valueOf, valueOf})), TuplesKt.to(7, ArraysKt.toFloatArray(new Float[]{valueOf, valueOf, valueOf})));
        this.legState = new LegState(0, 0, 0);
        Float valueOf2 = Float.valueOf(Float.MIN_VALUE);
        this.legsDic = MapsKt.hashMapOf(TuplesKt.to(10, ArraysKt.toFloatArray(new Float[]{valueOf2, valueOf2, valueOf2})), TuplesKt.to(11, ArraysKt.toFloatArray(new Float[]{valueOf2, valueOf2, valueOf2})), TuplesKt.to(12, ArraysKt.toFloatArray(new Float[]{valueOf2, valueOf2, valueOf2})), TuplesKt.to(13, ArraysKt.toFloatArray(new Float[]{valueOf2, valueOf2, valueOf2})));
        this.ankleSpace = new JumpingJackTypicAnkleSpace();
        this.wristHeight = new JumpingJackTypicWristHeight();
        this.ankleGather = new JumpingJackTypicAnkleGather();
        this.armsLower = new JumpingJackTypicArmsLower();
        this.armStraight = new JumpingJackTypicArmStraight();
        this.legsMotionQueueSize = 3;
        this.legsMotionQueue = new ArrayDeque<>();
        this.armMotionQueueSize = 3;
        this.armMotionQueue = new ArrayDeque<>();
        this.nestArmMotion = -1;
    }

    private final int checkArms(List<PointF> keyPoints) {
        float[] fArr = this.armsDic.get(4);
        if (fArr != null) {
            fArr[this.armIndex] = keyPoints.get(4).y - keyPoints.get(2).y;
        }
        float[] fArr2 = this.armsDic.get(5);
        if (fArr2 != null) {
            fArr2[this.armIndex] = keyPoints.get(5).y - keyPoints.get(3).y;
        }
        float[] fArr3 = this.armsDic.get(6);
        if (fArr3 != null) {
            fArr3[this.armIndex] = keyPoints.get(6).y - keyPoints.get(2).y;
        }
        float[] fArr4 = this.armsDic.get(7);
        if (fArr4 != null) {
            fArr4[this.armIndex] = keyPoints.get(7).y - keyPoints.get(3).y;
        }
        int i = this.armIndex;
        int i2 = (i + 1) % 3;
        this.armIndex = i2;
        float[] fArr5 = this.armsDic.get(6);
        if (Intrinsics.areEqual(fArr5 != null ? Float.valueOf(fArr5[i2]) : null, Float.MIN_VALUE)) {
            return 0;
        }
        float[] fArr6 = this.armsDic.get(4);
        Float valueOf = fArr6 != null ? Float.valueOf(fArr6[i2]) : null;
        Intrinsics.checkNotNull(valueOf);
        float floatValue = valueOf.floatValue();
        float[] fArr7 = this.armsDic.get(4);
        Float valueOf2 = fArr7 != null ? Float.valueOf(fArr7[i]) : null;
        Intrinsics.checkNotNull(valueOf2);
        float f = 3;
        if (floatValue > valueOf2.floatValue() + f) {
            float[] fArr8 = this.armsDic.get(5);
            Float valueOf3 = fArr8 != null ? Float.valueOf(fArr8[i2]) : null;
            Intrinsics.checkNotNull(valueOf3);
            float floatValue2 = valueOf3.floatValue();
            float[] fArr9 = this.armsDic.get(5);
            Float valueOf4 = fArr9 != null ? Float.valueOf(fArr9[i]) : null;
            Intrinsics.checkNotNull(valueOf4);
            if (floatValue2 > valueOf4.floatValue() + f) {
                float[] fArr10 = this.armsDic.get(6);
                Float valueOf5 = fArr10 != null ? Float.valueOf(fArr10[i2]) : null;
                Intrinsics.checkNotNull(valueOf5);
                float floatValue3 = valueOf5.floatValue();
                float[] fArr11 = this.armsDic.get(6);
                Float valueOf6 = fArr11 != null ? Float.valueOf(fArr11[i]) : null;
                Intrinsics.checkNotNull(valueOf6);
                if (floatValue3 > valueOf6.floatValue() + f) {
                    float[] fArr12 = this.armsDic.get(7);
                    Float valueOf7 = fArr12 != null ? Float.valueOf(fArr12[i2]) : null;
                    Intrinsics.checkNotNull(valueOf7);
                    float floatValue4 = valueOf7.floatValue();
                    float[] fArr13 = this.armsDic.get(7);
                    Float valueOf8 = fArr13 != null ? Float.valueOf(fArr13[i]) : null;
                    Intrinsics.checkNotNull(valueOf8);
                    if (floatValue4 > valueOf8.floatValue() + f) {
                        return 1;
                    }
                }
            }
        }
        float[] fArr14 = this.armsDic.get(4);
        Float valueOf9 = fArr14 != null ? Float.valueOf(fArr14[i2]) : null;
        Intrinsics.checkNotNull(valueOf9);
        float floatValue5 = valueOf9.floatValue();
        float[] fArr15 = this.armsDic.get(4);
        Float valueOf10 = fArr15 != null ? Float.valueOf(fArr15[i]) : null;
        Intrinsics.checkNotNull(valueOf10);
        if (floatValue5 >= valueOf10.floatValue() - f) {
            return 0;
        }
        float[] fArr16 = this.armsDic.get(5);
        Float valueOf11 = fArr16 != null ? Float.valueOf(fArr16[i2]) : null;
        Intrinsics.checkNotNull(valueOf11);
        float floatValue6 = valueOf11.floatValue();
        float[] fArr17 = this.armsDic.get(5);
        Float valueOf12 = fArr17 != null ? Float.valueOf(fArr17[i]) : null;
        Intrinsics.checkNotNull(valueOf12);
        if (floatValue6 >= valueOf12.floatValue() - f) {
            return 0;
        }
        float[] fArr18 = this.armsDic.get(6);
        Float valueOf13 = fArr18 != null ? Float.valueOf(fArr18[i2]) : null;
        Intrinsics.checkNotNull(valueOf13);
        float floatValue7 = valueOf13.floatValue();
        float[] fArr19 = this.armsDic.get(6);
        Float valueOf14 = fArr19 != null ? Float.valueOf(fArr19[i]) : null;
        Intrinsics.checkNotNull(valueOf14);
        if (floatValue7 >= valueOf14.floatValue() - f) {
            return 0;
        }
        float[] fArr20 = this.armsDic.get(7);
        Float valueOf15 = fArr20 != null ? Float.valueOf(fArr20[i2]) : null;
        Intrinsics.checkNotNull(valueOf15);
        float floatValue8 = valueOf15.floatValue();
        float[] fArr21 = this.armsDic.get(7);
        Float valueOf16 = fArr21 != null ? Float.valueOf(fArr21[i]) : null;
        Intrinsics.checkNotNull(valueOf16);
        return floatValue8 < valueOf16.floatValue() - f ? -1 : 0;
    }

    private final int checkLegs(List<PointF> keyPoints) {
        float[] fArr = this.legsDic.get(10);
        if (fArr != null) {
            fArr[this.legIndex] = keyPoints.get(10).x;
        }
        float[] fArr2 = this.legsDic.get(11);
        if (fArr2 != null) {
            fArr2[this.legIndex] = keyPoints.get(11).x;
        }
        float[] fArr3 = this.legsDic.get(12);
        if (fArr3 != null) {
            fArr3[this.legIndex] = keyPoints.get(12).x;
        }
        float[] fArr4 = this.legsDic.get(13);
        if (fArr4 != null) {
            fArr4[this.legIndex] = keyPoints.get(13).x;
        }
        int i = this.legIndex;
        int i2 = (i + 1) % 3;
        this.legIndex = i2;
        float[] fArr5 = this.legsDic.get(10);
        if (fArr5 != null && ((int) fArr5[this.legIndex]) == 0) {
            return 0;
        }
        float[] fArr6 = this.legsDic.get(10);
        Float valueOf = fArr6 != null ? Float.valueOf(fArr6[i2]) : null;
        Intrinsics.checkNotNull(valueOf);
        float floatValue = valueOf.floatValue();
        float[] fArr7 = this.legsDic.get(10);
        Float valueOf2 = fArr7 != null ? Float.valueOf(fArr7[i]) : null;
        Intrinsics.checkNotNull(valueOf2);
        float f = 3;
        if (floatValue < valueOf2.floatValue() - f) {
            float[] fArr8 = this.legsDic.get(11);
            Float valueOf3 = fArr8 != null ? Float.valueOf(fArr8[i2]) : null;
            Intrinsics.checkNotNull(valueOf3);
            float floatValue2 = valueOf3.floatValue();
            float[] fArr9 = this.legsDic.get(11);
            Float valueOf4 = fArr9 != null ? Float.valueOf(fArr9[i]) : null;
            Intrinsics.checkNotNull(valueOf4);
            if (floatValue2 > valueOf4.floatValue() + f) {
                float[] fArr10 = this.legsDic.get(12);
                Float valueOf5 = fArr10 != null ? Float.valueOf(fArr10[i2]) : null;
                Intrinsics.checkNotNull(valueOf5);
                float floatValue3 = valueOf5.floatValue();
                float[] fArr11 = this.legsDic.get(12);
                Float valueOf6 = fArr11 != null ? Float.valueOf(fArr11[i]) : null;
                Intrinsics.checkNotNull(valueOf6);
                if (floatValue3 < valueOf6.floatValue() - f) {
                    float[] fArr12 = this.legsDic.get(13);
                    Float valueOf7 = fArr12 != null ? Float.valueOf(fArr12[i2]) : null;
                    Intrinsics.checkNotNull(valueOf7);
                    float floatValue4 = valueOf7.floatValue();
                    float[] fArr13 = this.legsDic.get(13);
                    Float valueOf8 = fArr13 != null ? Float.valueOf(fArr13[i]) : null;
                    Intrinsics.checkNotNull(valueOf8);
                    if (floatValue4 > valueOf8.floatValue() + f) {
                        return -1;
                    }
                }
            }
        }
        float[] fArr14 = this.legsDic.get(10);
        Float valueOf9 = fArr14 != null ? Float.valueOf(fArr14[i2]) : null;
        Intrinsics.checkNotNull(valueOf9);
        float floatValue5 = valueOf9.floatValue();
        float[] fArr15 = this.legsDic.get(10);
        Float valueOf10 = fArr15 != null ? Float.valueOf(fArr15[i]) : null;
        Intrinsics.checkNotNull(valueOf10);
        if (floatValue5 <= valueOf10.floatValue() + f) {
            return 0;
        }
        float[] fArr16 = this.legsDic.get(11);
        Float valueOf11 = fArr16 != null ? Float.valueOf(fArr16[i2]) : null;
        Intrinsics.checkNotNull(valueOf11);
        float floatValue6 = valueOf11.floatValue();
        float[] fArr17 = this.legsDic.get(11);
        Float valueOf12 = fArr17 != null ? Float.valueOf(fArr17[i]) : null;
        Intrinsics.checkNotNull(valueOf12);
        if (floatValue6 >= valueOf12.floatValue() - f) {
            return 0;
        }
        float[] fArr18 = this.legsDic.get(12);
        Float valueOf13 = fArr18 != null ? Float.valueOf(fArr18[i2]) : null;
        Intrinsics.checkNotNull(valueOf13);
        float floatValue7 = valueOf13.floatValue();
        float[] fArr19 = this.legsDic.get(12);
        Float valueOf14 = fArr19 != null ? Float.valueOf(fArr19[i]) : null;
        Intrinsics.checkNotNull(valueOf14);
        if (floatValue7 <= valueOf14.floatValue() + f) {
            return 0;
        }
        float[] fArr20 = this.legsDic.get(13);
        Float valueOf15 = fArr20 != null ? Float.valueOf(fArr20[i2]) : null;
        Intrinsics.checkNotNull(valueOf15);
        float floatValue8 = valueOf15.floatValue();
        float[] fArr21 = this.legsDic.get(13);
        Float valueOf16 = fArr21 != null ? Float.valueOf(fArr21[i]) : null;
        Intrinsics.checkNotNull(valueOf16);
        return floatValue8 < valueOf16.floatValue() - f ? 1 : 0;
    }

    @Override // com.life.humanaction.staisport.sdk.IFeedhm
    @Nullable
    public FeedCallbackParams counterNow(@NotNull List<PointF> objectInfoArray, int var_counter, int misState) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        int checkLegs = checkLegs(objectInfoArray);
        if (checkLegs == -1) {
            if (this.legState.getClosed() == 0) {
                JumpingJackTypicAnkleGather jumpingJackTypicAnkleGather = this.ankleGather;
                FeedbackState feedbackState = FeedbackState.WRONG;
                jumpingJackTypicAnkleGather.setState(feedbackState);
                this.armsLower.setState(feedbackState);
            }
            LegState legState = this.legState;
            legState.setClosed(legState.getClosed() + 1);
            this.ankleGather.checkTypic(objectInfoArray);
            this.armsLower.checkTypic(objectInfoArray);
        } else if (checkLegs == 1) {
            if (this.legState.getClosed() > 2) {
                this.legState.setSplayed(0);
                this.legState.setClosed(0);
                JumpingJackTypicAnkleSpace jumpingJackTypicAnkleSpace = this.ankleSpace;
                FeedbackState feedbackState2 = FeedbackState.WRONG;
                jumpingJackTypicAnkleSpace.setState(feedbackState2);
                this.wristHeight.setState(feedbackState2);
                this.armStraight.setState(feedbackState2);
            }
            LegState legState2 = this.legState;
            legState2.setSplayed(legState2.getSplayed() + 1);
            this.ankleSpace.checkTypic(objectInfoArray);
            this.wristHeight.checkTypic(objectInfoArray);
            this.armStraight.checkTypic(objectInfoArray);
        }
        int checkArms = checkArms(objectInfoArray);
        if (checkArms == -1) {
            if (this.armState.getFallen() == 0) {
                JumpingJackTypicAnkleGather jumpingJackTypicAnkleGather2 = this.ankleGather;
                FeedbackState feedbackState3 = FeedbackState.WRONG;
                jumpingJackTypicAnkleGather2.setState(feedbackState3);
                this.armsLower.setState(feedbackState3);
            }
            ArmState armState = this.armState;
            armState.setFallen(armState.getFallen() + 1);
            this.ankleGather.checkTypic(objectInfoArray);
            this.armsLower.checkTypic(objectInfoArray);
        } else if (checkArms == 1) {
            if (this.armState.getFallen() > 2) {
                this.armState.setRisen(0);
                this.armState.setFallen(0);
                JumpingJackTypicAnkleSpace jumpingJackTypicAnkleSpace2 = this.ankleSpace;
                FeedbackState feedbackState4 = FeedbackState.WRONG;
                jumpingJackTypicAnkleSpace2.setState(feedbackState4);
                this.wristHeight.setState(feedbackState4);
                this.armStraight.setState(feedbackState4);
            }
            ArmState armState2 = this.armState;
            armState2.setRisen(armState2.getRisen() + 1);
            this.ankleSpace.checkTypic(objectInfoArray);
            this.wristHeight.checkTypic(objectInfoArray);
            this.armStraight.checkTypic(objectInfoArray);
        }
        if ((this.legState.getSplayed() > 2 && this.legState.getCycle() == 1) || (this.armState.getRisen() > 2 && this.armState.getCycle() == 1)) {
            this.legState.setCycle(0);
            this.armState.setCycle(0);
            FeedbackState state = this.ankleGather.getState();
            FeedbackState feedbackState5 = FeedbackState.ORDINARY;
            return state == feedbackState5 ? new FeedCallbackParams(3, this.ankleGather.getTips(), MapsKt.hashMapOf(TuplesKt.to(6, 1), TuplesKt.to(7, 1), TuplesKt.to(8, 1), TuplesKt.to(9, 1)), this.ankleGather.getSound().getRes()) : this.armsLower.getState() == feedbackState5 ? new FeedCallbackParams(4, this.armsLower.getTips(), MapsKt.hashMapOf(TuplesKt.to(1, 1), TuplesKt.to(2, 1), TuplesKt.to(3, 1), TuplesKt.to(4, 1), TuplesKt.to(10, 1)), this.armsLower.getSound().getRes()) : new FeedCallbackParams(0, "", new HashMap(), 0);
        }
        if ((this.legState.getSplayed() <= 2 || this.legState.getClosed() <= 2 || this.legState.getCycle() != 0) && (this.armState.getRisen() <= 2 || this.armState.getFallen() <= 2 || this.armState.getCycle() != 0)) {
            return null;
        }
        this.legState.setSplayed(0);
        this.legState.setCycle(1);
        this.armState.setRisen(0);
        this.armState.setCycle(1);
        FeedbackState state2 = this.ankleSpace.getState();
        FeedbackState feedbackState6 = FeedbackState.STANDARD;
        return state2 != feedbackState6 ? new FeedCallbackParams(1, this.ankleSpace.getTips(), MapsKt.hashMapOf(TuplesKt.to(6, 1), TuplesKt.to(7, 1), TuplesKt.to(8, 1), TuplesKt.to(9, 1)), this.ankleSpace.getSound().getRes()) : this.wristHeight.getState() != feedbackState6 ? new FeedCallbackParams(2, this.wristHeight.getTips(), MapsKt.hashMapOf(TuplesKt.to(1, 1), TuplesKt.to(2, 1), TuplesKt.to(3, 1), TuplesKt.to(4, 1), TuplesKt.to(10, 1)), this.wristHeight.getSound().getRes()) : this.armStraight.getState() != feedbackState6 ? new FeedCallbackParams(5, this.armStraight.getTips(), MapsKt.hashMapOf(TuplesKt.to(1, 1), TuplesKt.to(2, 1), TuplesKt.to(3, 1), TuplesKt.to(4, 1), TuplesKt.to(10, 1)), this.armStraight.getSound().getRes()) : new FeedCallbackParams(0, "", new HashMap(), 0);
    }
}
