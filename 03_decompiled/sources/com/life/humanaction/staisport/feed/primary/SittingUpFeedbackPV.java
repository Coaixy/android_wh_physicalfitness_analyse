package com.life.humanaction.staisport.feed.primary;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.FeedCallbackParams;
import com.life.humanaction.staisport.feed.FeedbackState;
import com.life.humanaction.staisport.feed.FeedbackTypicalityKt;
import com.life.humanaction.staisport.feed.typic.SittingUpTypicLieDown;
import com.life.humanaction.staisport.feed.typic.SittingUpTypicTrunkHigh;
import com.life.humanaction.staisport.sdk.IFeedhm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010!\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000f\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\bH\u0002J(\u0010\u0012\u001a\u0004\u0018\u00010\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\b2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/life/humanaction/staisport/feed/primary/SittingUpFeedbackPV;", "Lcom/life/humanaction/staisport/sdk/IFeedhm;", "()V", "lieDown", "Lcom/life/humanaction/staisport/feed/typic/SittingUpTypicLieDown;", "trunkDic", "", "", "", "", "trunkHigh", "Lcom/life/humanaction/staisport/feed/typic/SittingUpTypicTrunkHigh;", "trunkIndex", "trunkState", "Lkotlin/Triple;", "checkTrunk", "keyPoints", "Landroid/graphics/PointF;", "counterNow", "Lcom/life/humanaction/staisport/entity/FeedCallbackParams;", "objectInfoArray", "var_counter", "misState", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class SittingUpFeedbackPV implements IFeedhm {

    @NotNull
    private SittingUpTypicLieDown lieDown;

    @NotNull
    private Map<Integer, List<Float>> trunkDic;

    @NotNull
    private SittingUpTypicTrunkHigh trunkHigh;
    private int trunkIndex;

    @NotNull
    private Triple<Integer, Integer, Integer> trunkState = new Triple<>(0, 0, 0);

    public SittingUpFeedbackPV() {
        Float valueOf = Float.valueOf(0.0f);
        this.trunkDic = MapsKt.mutableMapOf(TuplesKt.to(2, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(3, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(8, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(9, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)));
        this.trunkHigh = new SittingUpTypicTrunkHigh();
        this.lieDown = new SittingUpTypicLieDown();
    }

    private final int checkTrunk(List<PointF> keyPoints) {
        int i = this.trunkIndex;
        List<Float> list = this.trunkDic.get(2);
        if (list != null) {
            list.set(i, Float.valueOf(keyPoints.get(2).x));
        }
        List<Float> list2 = this.trunkDic.get(3);
        if (list2 != null) {
            list2.set(i, Float.valueOf(keyPoints.get(3).x));
        }
        List<Float> list3 = this.trunkDic.get(8);
        if (list3 != null) {
            list3.set(i, Float.valueOf(keyPoints.get(8).x));
        }
        List<Float> list4 = this.trunkDic.get(9);
        if (list4 != null) {
            list4.set(i, Float.valueOf(keyPoints.get(9).x));
        }
        int i2 = (this.trunkIndex + 1) % 3;
        this.trunkIndex = i2;
        List<Float> list5 = this.trunkDic.get(2);
        if (Intrinsics.areEqual(list5 != null ? list5.get(i2) : null, 0.0f)) {
            return 0;
        }
        List<Float> list6 = this.trunkDic.get(2);
        Float f = list6 != null ? list6.get(i2) : null;
        Intrinsics.checkNotNull(f);
        float floatValue = f.floatValue();
        List<Float> list7 = this.trunkDic.get(2);
        Float f2 = list7 != null ? list7.get(i) : null;
        Intrinsics.checkNotNull(f2);
        float f3 = 3;
        if (floatValue < f2.floatValue() - f3) {
            List<Float> list8 = this.trunkDic.get(3);
            Float f4 = list8 != null ? list8.get(i2) : null;
            Intrinsics.checkNotNull(f4);
            float floatValue2 = f4.floatValue();
            List<Float> list9 = this.trunkDic.get(3);
            Float f5 = list9 != null ? list9.get(i) : null;
            Intrinsics.checkNotNull(f5);
            if (floatValue2 < f5.floatValue() - f3) {
                List<Float> list10 = this.trunkDic.get(8);
                Float f6 = list10 != null ? list10.get(i) : null;
                Intrinsics.checkNotNull(f6);
                float floatValue3 = f6.floatValue();
                List<Float> list11 = this.trunkDic.get(8);
                Float f7 = list11 != null ? list11.get(i2) : null;
                Intrinsics.checkNotNull(f7);
                float floatValue4 = f7.floatValue() * 0.8f;
                List<Float> list12 = this.trunkDic.get(8);
                Float f8 = list12 != null ? list12.get(i2) : null;
                Intrinsics.checkNotNull(f8);
                if (FeedbackTypicalityKt.isThis(floatValue3, floatValue4, f8.floatValue() * 1.2f)) {
                    List<Float> list13 = this.trunkDic.get(9);
                    Float f9 = list13 != null ? list13.get(i) : null;
                    Intrinsics.checkNotNull(f9);
                    float floatValue5 = f9.floatValue();
                    List<Float> list14 = this.trunkDic.get(9);
                    Float f10 = list14 != null ? list14.get(i2) : null;
                    Intrinsics.checkNotNull(f10);
                    float floatValue6 = f10.floatValue() * 0.8f;
                    List<Float> list15 = this.trunkDic.get(9);
                    Float f11 = list15 != null ? list15.get(i2) : null;
                    Intrinsics.checkNotNull(f11);
                    if (FeedbackTypicalityKt.isThis(floatValue5, floatValue6, f11.floatValue() * 1.2f)) {
                        return 1;
                    }
                }
            }
        }
        List<Float> list16 = this.trunkDic.get(2);
        Float f12 = list16 != null ? list16.get(i2) : null;
        Intrinsics.checkNotNull(f12);
        float floatValue7 = f12.floatValue();
        List<Float> list17 = this.trunkDic.get(2);
        Float f13 = list17 != null ? list17.get(i) : null;
        Intrinsics.checkNotNull(f13);
        if (floatValue7 > f13.floatValue() + f3) {
            List<Float> list18 = this.trunkDic.get(3);
            Float f14 = list18 != null ? list18.get(i2) : null;
            Intrinsics.checkNotNull(f14);
            float floatValue8 = f14.floatValue();
            List<Float> list19 = this.trunkDic.get(3);
            Float f15 = list19 != null ? list19.get(i) : null;
            Intrinsics.checkNotNull(f15);
            if (floatValue8 > f15.floatValue() + f3) {
                List<Float> list20 = this.trunkDic.get(8);
                Float f16 = list20 != null ? list20.get(i) : null;
                Intrinsics.checkNotNull(f16);
                float floatValue9 = f16.floatValue();
                List<Float> list21 = this.trunkDic.get(8);
                Float f17 = list21 != null ? list21.get(i2) : null;
                Intrinsics.checkNotNull(f17);
                float floatValue10 = f17.floatValue() * 0.8f;
                List<Float> list22 = this.trunkDic.get(8);
                Float f18 = list22 != null ? list22.get(i2) : null;
                Intrinsics.checkNotNull(f18);
                if (FeedbackTypicalityKt.isThis(floatValue9, floatValue10, f18.floatValue() * 1.2f)) {
                    List<Float> list23 = this.trunkDic.get(9);
                    Float f19 = list23 != null ? list23.get(i) : null;
                    Intrinsics.checkNotNull(f19);
                    float floatValue11 = f19.floatValue();
                    List<Float> list24 = this.trunkDic.get(9);
                    Float f20 = list24 != null ? list24.get(i2) : null;
                    Intrinsics.checkNotNull(f20);
                    float floatValue12 = f20.floatValue() * 0.8f;
                    List<Float> list25 = this.trunkDic.get(9);
                    Float f21 = list25 != null ? list25.get(i2) : null;
                    Intrinsics.checkNotNull(f21);
                    if (FeedbackTypicalityKt.isThis(floatValue11, floatValue12, f21.floatValue() * 1.2f)) {
                        return -1;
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
            if (this.trunkState.getSecond().intValue() == 0) {
                this.lieDown.setState(FeedbackState.WRONG);
            }
            this.trunkState = new Triple<>(this.trunkState.getFirst(), Integer.valueOf(this.trunkState.getSecond().intValue() + 1), this.trunkState.getThird());
            this.lieDown.checkTypic(objectInfoArray);
        } else if (checkTrunk == 1) {
            if (this.trunkState.getSecond().intValue() > 2) {
                this.trunkState = Triple.copy$default(this.trunkState, 0, 0, null, 4, null);
                this.trunkHigh.setState(FeedbackState.WRONG);
            }
            this.trunkState = new Triple<>(Integer.valueOf(this.trunkState.getFirst().intValue() + 1), this.trunkState.getSecond(), this.trunkState.getThird());
            this.trunkHigh.checkTypic(objectInfoArray);
        }
        if (this.trunkState.getFirst().intValue() > 2 && this.trunkState.getThird().intValue() == 1) {
            AiSDKExtKt.log("上升 " + this.lieDown.getState());
            this.trunkState = new Triple<>(this.trunkState.getFirst(), this.trunkState.getSecond(), 0);
            if (this.lieDown.getState() == FeedbackState.ORDINARY) {
                return new FeedCallbackParams(3, this.lieDown.getTips(), MapsKt.hashMapOf(TuplesKt.to(0, 1), TuplesKt.to(1, 1), TuplesKt.to(2, 1), TuplesKt.to(3, 1), TuplesKt.to(4, 1), TuplesKt.to(5, 1), TuplesKt.to(10, 1), TuplesKt.to(11, 1), TuplesKt.to(12, 1)), this.lieDown.getSound().getRes());
            }
        }
        if (this.trunkState.getFirst().intValue() <= 2 || this.trunkState.getSecond().intValue() <= 2 || this.trunkState.getThird().intValue() != 0) {
            return null;
        }
        AiSDKExtKt.log("下降时提示" + this.trunkHigh.getState());
        this.trunkState = new Triple<>(0, this.trunkState.getSecond(), 1);
        if (this.trunkHigh.getState() == FeedbackState.ORDINARY) {
            return new FeedCallbackParams(3, this.trunkHigh.getTips(), MapsKt.hashMapOf(TuplesKt.to(0, 1), TuplesKt.to(1, 1), TuplesKt.to(2, 1), TuplesKt.to(3, 1), TuplesKt.to(4, 1), TuplesKt.to(5, 1), TuplesKt.to(10, 1), TuplesKt.to(11, 1), TuplesKt.to(12, 1)), this.trunkHigh.getSound().getRes());
        }
        return null;
    }
}
