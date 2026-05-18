package com.life.humanaction.staisport.feed.primary;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.ArmState;
import com.life.humanaction.staisport.entity.FeedCallbackParams;
import com.life.humanaction.staisport.feed.FeedbackState;
import com.life.humanaction.staisport.feed.typic.AbdominalJumpingTypicBendKnee;
import com.life.humanaction.staisport.feed.typic.AbdominalJumpingTypicJumpHigh;
import com.life.humanaction.staisport.sdk.IFeedhm;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010!\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000f\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J(\u0010\u0013\u001a\u0004\u0018\u00010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/life/humanaction/staisport/feed/primary/AbdominalJumpingFeedbackPV;", "Lcom/life/humanaction/staisport/sdk/IFeedhm;", "()V", "bendKnee", "Lcom/life/humanaction/staisport/feed/typic/AbdominalJumpingTypicBendKnee;", "jumpHigh", "Lcom/life/humanaction/staisport/feed/typic/AbdominalJumpingTypicJumpHigh;", "trunkDic", "", "", "", "", "trunkIndex", "trunkState", "Lcom/life/humanaction/staisport/entity/ArmState;", "checkTrunk", "keyPoints", "", "Landroid/graphics/PointF;", "counterNow", "Lcom/life/humanaction/staisport/entity/FeedCallbackParams;", "objectInfoArray", "var_counter", "misState", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class AbdominalJumpingFeedbackPV implements IFeedhm {

    @NotNull
    private AbdominalJumpingTypicBendKnee bendKnee;

    @NotNull
    private AbdominalJumpingTypicJumpHigh jumpHigh;

    @NotNull
    private Map<Integer, List<Float>> trunkDic;
    private int trunkIndex;

    @NotNull
    private ArmState trunkState = new ArmState(0, 0, 0);

    public AbdominalJumpingFeedbackPV() {
        Float valueOf = Float.valueOf(0.0f);
        this.trunkDic = MapsKt.mutableMapOf(TuplesKt.to(2, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(3, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(8, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(9, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(12, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(13, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)));
        this.bendKnee = new AbdominalJumpingTypicBendKnee();
        this.jumpHigh = new AbdominalJumpingTypicJumpHigh();
    }

    private final int checkTrunk(List<? extends PointF> keyPoints) {
        List<Float> list = this.trunkDic.get(2);
        if (list != null) {
            list.set(this.trunkIndex, Float.valueOf(keyPoints.get(2).y));
        }
        List<Float> list2 = this.trunkDic.get(3);
        if (list2 != null) {
            list2.set(this.trunkIndex, Float.valueOf(keyPoints.get(3).y));
        }
        List<Float> list3 = this.trunkDic.get(8);
        if (list3 != null) {
            list3.set(this.trunkIndex, Float.valueOf(keyPoints.get(8).y));
        }
        List<Float> list4 = this.trunkDic.get(9);
        if (list4 != null) {
            list4.set(this.trunkIndex, Float.valueOf(keyPoints.get(9).y));
        }
        List<Float> list5 = this.trunkDic.get(12);
        if (list5 != null) {
            list5.set(this.trunkIndex, Float.valueOf(keyPoints.get(12).y));
        }
        List<Float> list6 = this.trunkDic.get(13);
        if (list6 != null) {
            list6.set(this.trunkIndex, Float.valueOf(keyPoints.get(13).y));
        }
        int i = this.trunkIndex;
        int i2 = (i + 1) % 3;
        this.trunkIndex = i2;
        List<Float> list7 = this.trunkDic.get(2);
        if (Intrinsics.areEqual(list7 != null ? list7.get(i2) : null, 0.0f)) {
            return 0;
        }
        List<Float> list8 = this.trunkDic.get(2);
        Float f = list8 != null ? list8.get(i2) : null;
        Intrinsics.checkNotNull(f);
        float floatValue = f.floatValue();
        List<Float> list9 = this.trunkDic.get(2);
        Float f2 = list9 != null ? list9.get(i) : null;
        Intrinsics.checkNotNull(f2);
        float f3 = 1;
        if (floatValue > f2.floatValue() + f3) {
            List<Float> list10 = this.trunkDic.get(3);
            Float f4 = list10 != null ? list10.get(i2) : null;
            Intrinsics.checkNotNull(f4);
            float floatValue2 = f4.floatValue();
            List<Float> list11 = this.trunkDic.get(3);
            Float f5 = list11 != null ? list11.get(i) : null;
            Intrinsics.checkNotNull(f5);
            if (floatValue2 > f5.floatValue() + f3) {
                List<Float> list12 = this.trunkDic.get(8);
                Float f6 = list12 != null ? list12.get(i2) : null;
                Intrinsics.checkNotNull(f6);
                float floatValue3 = f6.floatValue();
                List<Float> list13 = this.trunkDic.get(8);
                Float f7 = list13 != null ? list13.get(i) : null;
                Intrinsics.checkNotNull(f7);
                if (floatValue3 > f7.floatValue() + f3) {
                    List<Float> list14 = this.trunkDic.get(9);
                    Float f8 = list14 != null ? list14.get(i2) : null;
                    Intrinsics.checkNotNull(f8);
                    float floatValue4 = f8.floatValue();
                    List<Float> list15 = this.trunkDic.get(9);
                    Float f9 = list15 != null ? list15.get(i) : null;
                    Intrinsics.checkNotNull(f9);
                    if (floatValue4 > f9.floatValue() + f3) {
                        List<Float> list16 = this.trunkDic.get(12);
                        Float f10 = list16 != null ? list16.get(i2) : null;
                        Intrinsics.checkNotNull(f10);
                        float floatValue5 = f10.floatValue();
                        List<Float> list17 = this.trunkDic.get(12);
                        Float f11 = list17 != null ? list17.get(i) : null;
                        Intrinsics.checkNotNull(f11);
                        if (floatValue5 > f11.floatValue() + f3) {
                            List<Float> list18 = this.trunkDic.get(13);
                            Float f12 = list18 != null ? list18.get(i2) : null;
                            Intrinsics.checkNotNull(f12);
                            float floatValue6 = f12.floatValue();
                            List<Float> list19 = this.trunkDic.get(13);
                            Float f13 = list19 != null ? list19.get(i) : null;
                            Intrinsics.checkNotNull(f13);
                            if (floatValue6 > f13.floatValue() + f3) {
                                return 1;
                            }
                        }
                    }
                }
            }
        }
        List<Float> list20 = this.trunkDic.get(2);
        Float f14 = list20 != null ? list20.get(i2) : null;
        Intrinsics.checkNotNull(f14);
        float floatValue7 = f14.floatValue();
        List<Float> list21 = this.trunkDic.get(2);
        Float f15 = list21 != null ? list21.get(i) : null;
        Intrinsics.checkNotNull(f15);
        if (floatValue7 < f15.floatValue() - f3) {
            List<Float> list22 = this.trunkDic.get(3);
            Float f16 = list22 != null ? list22.get(i2) : null;
            Intrinsics.checkNotNull(f16);
            float floatValue8 = f16.floatValue();
            List<Float> list23 = this.trunkDic.get(3);
            Float f17 = list23 != null ? list23.get(i) : null;
            Intrinsics.checkNotNull(f17);
            if (floatValue8 < f17.floatValue() - f3) {
                List<Float> list24 = this.trunkDic.get(8);
                Float f18 = list24 != null ? list24.get(i2) : null;
                Intrinsics.checkNotNull(f18);
                float floatValue9 = f18.floatValue();
                List<Float> list25 = this.trunkDic.get(8);
                Float f19 = list25 != null ? list25.get(i) : null;
                Intrinsics.checkNotNull(f19);
                if (floatValue9 < f19.floatValue() - f3) {
                    List<Float> list26 = this.trunkDic.get(9);
                    Float f20 = list26 != null ? list26.get(i2) : null;
                    Intrinsics.checkNotNull(f20);
                    float floatValue10 = f20.floatValue();
                    List<Float> list27 = this.trunkDic.get(9);
                    Float f21 = list27 != null ? list27.get(i) : null;
                    Intrinsics.checkNotNull(f21);
                    if (floatValue10 < f21.floatValue() - f3) {
                        List<Float> list28 = this.trunkDic.get(12);
                        Float f22 = list28 != null ? list28.get(i2) : null;
                        Intrinsics.checkNotNull(f22);
                        float floatValue11 = f22.floatValue();
                        List<Float> list29 = this.trunkDic.get(12);
                        Float f23 = list29 != null ? list29.get(i) : null;
                        Intrinsics.checkNotNull(f23);
                        if (floatValue11 < f23.floatValue() - f3) {
                            List<Float> list30 = this.trunkDic.get(13);
                            Float f24 = list30 != null ? list30.get(i2) : null;
                            Intrinsics.checkNotNull(f24);
                            float floatValue12 = f24.floatValue();
                            List<Float> list31 = this.trunkDic.get(13);
                            Float f25 = list31 != null ? list31.get(i) : null;
                            Intrinsics.checkNotNull(f25);
                            if (floatValue12 < f25.floatValue() - f3) {
                                return -1;
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // com.life.humanaction.staisport.sdk.IFeedhm
    @Nullable
    public FeedCallbackParams counterNow(@NotNull List<PointF> objectInfoArray, int var_counter, int misState) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        int checkTrunk = checkTrunk(objectInfoArray);
        if (checkTrunk == -1) {
            ArmState armState = this.trunkState;
            armState.setFallen(armState.getFallen() + 1);
            if (this.trunkState.getRisen() <= 2 || this.trunkState.getFallen() <= 2) {
                return null;
            }
            this.trunkState.setRisen(0);
            FeedbackState state = this.bendKnee.getState();
            FeedbackState feedbackState = FeedbackState.ORDINARY;
            if (state == feedbackState) {
                return new FeedCallbackParams(1, this.bendKnee.getTips(), MapsKt.hashMapOf(TuplesKt.to(6, 1), TuplesKt.to(7, 1), TuplesKt.to(8, 1), TuplesKt.to(9, 1)), this.bendKnee.getSound().getRes());
            }
            if (this.jumpHigh.getState() == feedbackState) {
                return new FeedCallbackParams(1, this.jumpHigh.getTips(), MapsKt.hashMapOf(TuplesKt.to(6, 1), TuplesKt.to(7, 1), TuplesKt.to(8, 1), TuplesKt.to(9, 1)), this.jumpHigh.getSound().getRes());
            }
            return null;
        }
        if (checkTrunk != 1) {
            return null;
        }
        if (this.trunkState.getFallen() > 2) {
            this.trunkState.setRisen(0);
            this.trunkState.setFallen(0);
            AbdominalJumpingTypicBendKnee abdominalJumpingTypicBendKnee = this.bendKnee;
            FeedbackState feedbackState2 = FeedbackState.WRONG;
            abdominalJumpingTypicBendKnee.setState(feedbackState2);
            List<PointF> list = objectInfoArray;
            this.bendKnee.setOriginKeyPoints(CollectionsKt.toList(list));
            this.jumpHigh.setState(feedbackState2);
            this.jumpHigh.setOriginKeyPoints(CollectionsKt.toList(list));
        }
        ArmState armState2 = this.trunkState;
        armState2.setRisen(armState2.getRisen() + 1);
        this.bendKnee.checkTypic(objectInfoArray);
        this.jumpHigh.checkTypic(objectInfoArray);
        return null;
    }
}
