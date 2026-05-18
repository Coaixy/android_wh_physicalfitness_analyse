package com.life.humanaction.staisport.feed.primary;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.ArmState;
import com.life.humanaction.staisport.entity.FeedCallbackParams;
import com.life.humanaction.staisport.feed.FeedbackState;
import com.life.humanaction.staisport.feed.typic.HalfSquatJumpingTypicJumpHigh;
import com.life.humanaction.staisport.feed.typic.HalfSquatJumpingTypicSquatRange;
import com.life.humanaction.staisport.sdk.IFeedhm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010!\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000f\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J(\u0010\u0013\u001a\u0004\u0018\u00010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/life/humanaction/staisport/feed/primary/HalfSquatJumpingFeedbackPV;", "Lcom/life/humanaction/staisport/sdk/IFeedhm;", "()V", "jumpHigh", "Lcom/life/humanaction/staisport/feed/typic/HalfSquatJumpingTypicJumpHigh;", "squatRange", "Lcom/life/humanaction/staisport/feed/typic/HalfSquatJumpingTypicSquatRange;", "trunkDic", "", "", "", "", "trunkIndex", "trunkState", "Lcom/life/humanaction/staisport/entity/ArmState;", "checkTrunk", "keyPoints", "", "Landroid/graphics/PointF;", "counterNow", "Lcom/life/humanaction/staisport/entity/FeedCallbackParams;", "objectInfoArray", "var_counter", "misState", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class HalfSquatJumpingFeedbackPV implements IFeedhm {

    @NotNull
    private HalfSquatJumpingTypicJumpHigh jumpHigh;

    @NotNull
    private HalfSquatJumpingTypicSquatRange squatRange;

    @NotNull
    private Map<Integer, List<Float>> trunkDic;
    private int trunkIndex;

    @NotNull
    private ArmState trunkState = new ArmState(0, 0, 0);

    public HalfSquatJumpingFeedbackPV() {
        Float valueOf = Float.valueOf(0.0f);
        this.trunkDic = MapsKt.mutableMapOf(TuplesKt.to(2, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(3, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(8, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(9, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(12, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(13, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)));
        this.squatRange = new HalfSquatJumpingTypicSquatRange();
        this.jumpHigh = new HalfSquatJumpingTypicJumpHigh();
    }

    private final int checkTrunk(List<? extends PointF> keyPoints) {
        List<Float> list = this.trunkDic.get(2);
        Intrinsics.checkNotNull(list);
        list.set(this.trunkIndex, Float.valueOf(keyPoints.get(2).y));
        List<Float> list2 = this.trunkDic.get(3);
        Intrinsics.checkNotNull(list2);
        list2.set(this.trunkIndex, Float.valueOf(keyPoints.get(3).y));
        List<Float> list3 = this.trunkDic.get(8);
        Intrinsics.checkNotNull(list3);
        list3.set(this.trunkIndex, Float.valueOf(keyPoints.get(8).y));
        List<Float> list4 = this.trunkDic.get(9);
        Intrinsics.checkNotNull(list4);
        list4.set(this.trunkIndex, Float.valueOf(keyPoints.get(9).y));
        List<Float> list5 = this.trunkDic.get(12);
        Intrinsics.checkNotNull(list5);
        list5.set(this.trunkIndex, Float.valueOf(keyPoints.get(12).y));
        List<Float> list6 = this.trunkDic.get(13);
        Intrinsics.checkNotNull(list6);
        list6.set(this.trunkIndex, Float.valueOf(keyPoints.get(13).y));
        int i = this.trunkIndex;
        int i2 = (i + 1) % 3;
        this.trunkIndex = i2;
        List<Float> list7 = this.trunkDic.get(2);
        if (Intrinsics.areEqual(list7 != null ? list7.get(i2) : null, 0.0f)) {
            return 0;
        }
        List<Float> list8 = this.trunkDic.get(2);
        Intrinsics.checkNotNull(list8);
        float floatValue = list8.get(i2).floatValue();
        List<Float> list9 = this.trunkDic.get(2);
        Intrinsics.checkNotNull(list9);
        float f = 1;
        if (floatValue < list9.get(i).floatValue() - f) {
            List<Float> list10 = this.trunkDic.get(3);
            Intrinsics.checkNotNull(list10);
            float floatValue2 = list10.get(i2).floatValue();
            List<Float> list11 = this.trunkDic.get(3);
            Intrinsics.checkNotNull(list11);
            if (floatValue2 < list11.get(i).floatValue() - f) {
                List<Float> list12 = this.trunkDic.get(8);
                Intrinsics.checkNotNull(list12);
                float floatValue3 = list12.get(i2).floatValue();
                List<Float> list13 = this.trunkDic.get(8);
                Intrinsics.checkNotNull(list13);
                if (floatValue3 < list13.get(i).floatValue() - f) {
                    List<Float> list14 = this.trunkDic.get(9);
                    Intrinsics.checkNotNull(list14);
                    float floatValue4 = list14.get(i2).floatValue();
                    List<Float> list15 = this.trunkDic.get(9);
                    Intrinsics.checkNotNull(list15);
                    if (floatValue4 < list15.get(i).floatValue() - f) {
                        List<Float> list16 = this.trunkDic.get(12);
                        Intrinsics.checkNotNull(list16);
                        float floatValue5 = list16.get(i2).floatValue();
                        List<Float> list17 = this.trunkDic.get(12);
                        Intrinsics.checkNotNull(list17);
                        if (floatValue5 >= list17.get(i).floatValue() - f) {
                            List<Float> list18 = this.trunkDic.get(13);
                            Intrinsics.checkNotNull(list18);
                            float floatValue6 = list18.get(i2).floatValue();
                            List<Float> list19 = this.trunkDic.get(13);
                            Intrinsics.checkNotNull(list19);
                            if (floatValue6 >= list19.get(i).floatValue() - f) {
                                return -1;
                            }
                        }
                    }
                }
            }
        }
        List<Float> list20 = this.trunkDic.get(2);
        Intrinsics.checkNotNull(list20);
        float floatValue7 = list20.get(i2).floatValue();
        List<Float> list21 = this.trunkDic.get(2);
        Intrinsics.checkNotNull(list21);
        if (floatValue7 > list21.get(i).floatValue() + f) {
            List<Float> list22 = this.trunkDic.get(3);
            Intrinsics.checkNotNull(list22);
            float floatValue8 = list22.get(i2).floatValue();
            List<Float> list23 = this.trunkDic.get(3);
            Intrinsics.checkNotNull(list23);
            if (floatValue8 > list23.get(i).floatValue() + f) {
                List<Float> list24 = this.trunkDic.get(8);
                Intrinsics.checkNotNull(list24);
                float floatValue9 = list24.get(i2).floatValue();
                List<Float> list25 = this.trunkDic.get(8);
                Intrinsics.checkNotNull(list25);
                if (floatValue9 > list25.get(i).floatValue() + f) {
                    List<Float> list26 = this.trunkDic.get(9);
                    Intrinsics.checkNotNull(list26);
                    float floatValue10 = list26.get(i2).floatValue();
                    List<Float> list27 = this.trunkDic.get(9);
                    Intrinsics.checkNotNull(list27);
                    if (floatValue10 > list27.get(i).floatValue() + f) {
                        List<Float> list28 = this.trunkDic.get(12);
                        Intrinsics.checkNotNull(list28);
                        float floatValue11 = list28.get(i2).floatValue();
                        List<Float> list29 = this.trunkDic.get(12);
                        Intrinsics.checkNotNull(list29);
                        if (floatValue11 > list29.get(i).floatValue() + f) {
                            List<Float> list30 = this.trunkDic.get(13);
                            Intrinsics.checkNotNull(list30);
                            float floatValue12 = list30.get(i2).floatValue();
                            List<Float> list31 = this.trunkDic.get(13);
                            Intrinsics.checkNotNull(list31);
                            if (floatValue12 > list31.get(i).floatValue() + f) {
                                return 1;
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
            if (this.trunkState.getRisen() > 2) {
                this.trunkState.setRisen(0);
                this.trunkState.setFallen(0);
                this.squatRange.setState(FeedbackState.WRONG);
                this.squatRange.setOriginKeyPoints(CollectionsKt.toList(objectInfoArray));
            }
            ArmState armState = this.trunkState;
            armState.setFallen(armState.getFallen() + 1);
            this.squatRange.checkTypic(objectInfoArray);
            AiSDKExtKt.log(this.trunkState.getCycle() + "---------------------" + this.trunkState.getRisen() + "---------------------" + this.trunkState.getFallen());
        } else if (checkTrunk == 1) {
            if (this.trunkState.getRisen() == 0) {
                this.jumpHigh.setState(FeedbackState.WRONG);
                this.jumpHigh.setOriginKeyPoints(CollectionsKt.toList(objectInfoArray));
            }
            ArmState armState2 = this.trunkState;
            armState2.setRisen(armState2.getRisen() + 1);
            this.jumpHigh.checkTypic(objectInfoArray);
            AiSDKExtKt.log(this.trunkState.getCycle() + "=============" + this.trunkState.getRisen() + "===================" + this.trunkState.getFallen());
        }
        if (this.trunkState.getFallen() > 2 && this.trunkState.getCycle() == 1) {
            this.trunkState.setCycle(0);
            if (this.jumpHigh.getState() == FeedbackState.ORDINARY) {
                return new FeedCallbackParams(1, this.jumpHigh.getTips(), MapsKt.hashMapOf(TuplesKt.to(6, 1), TuplesKt.to(7, 1), TuplesKt.to(8, 1), TuplesKt.to(9, 1)), this.jumpHigh.getSound().getRes());
            }
        }
        if (this.trunkState.getFallen() <= 2 || this.trunkState.getRisen() <= 2 || this.trunkState.getCycle() != 0) {
            return null;
        }
        this.trunkState.setFallen(0);
        this.trunkState.setCycle(1);
        if (this.squatRange.getState() == FeedbackState.ORDINARY) {
            return new FeedCallbackParams(1, this.squatRange.getTips(), MapsKt.hashMapOf(TuplesKt.to(6, 1), TuplesKt.to(7, 1), TuplesKt.to(8, 1), TuplesKt.to(9, 1)), this.squatRange.getSound().getRes());
        }
        return null;
    }
}
