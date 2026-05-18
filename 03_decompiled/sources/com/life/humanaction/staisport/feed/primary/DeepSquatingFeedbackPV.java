package com.life.humanaction.staisport.feed.primary;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.FeedCallbackParams;
import com.life.humanaction.staisport.feed.FeedbackState;
import com.life.humanaction.staisport.feed.typic.DeepSquatingTypicAnkleSpace;
import com.life.humanaction.staisport.feed.typic.DeepSquatingTypicSquatRange;
import com.life.humanaction.staisport.sdk.IFeedhm;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J(\u0010\u0014\u001a\u0004\u0018\u00010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00172\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r`\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/life/humanaction/staisport/feed/primary/DeepSquatingFeedbackPV;", "Lcom/life/humanaction/staisport/sdk/IFeedhm;", "()V", "ankleSpace", "Lcom/life/humanaction/staisport/feed/typic/DeepSquatingTypicAnkleSpace;", "originKeyPoints", "", "Landroid/graphics/PointF;", "squatRange", "Lcom/life/humanaction/staisport/feed/typic/DeepSquatingTypicSquatRange;", "trunkDic", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "trunkIndex", "trunkState", "Lkotlin/Pair;", "checkTrunk", "keyPoints", "counterNow", "Lcom/life/humanaction/staisport/entity/FeedCallbackParams;", "objectInfoArray", "", "var_counter", "misState", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeepSquatingFeedbackPV.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeepSquatingFeedbackPV.kt\ncom/life/humanaction/staisport/feed/primary/DeepSquatingFeedbackPV\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class DeepSquatingFeedbackPV implements IFeedhm {

    @Nullable
    private List<? extends PointF> originKeyPoints;
    private int trunkIndex;

    @NotNull
    private Pair<Integer, Integer> trunkState = new Pair<>(0, 0);

    @NotNull
    private HashMap<Integer, float[]> trunkDic = MapsKt.hashMapOf(TuplesKt.to(2, new float[]{0.0f, 0.0f, 0.0f}), TuplesKt.to(3, new float[]{0.0f, 0.0f, 0.0f}), TuplesKt.to(10, new float[]{0.0f, 0.0f, 0.0f}), TuplesKt.to(11, new float[]{0.0f, 0.0f, 0.0f}), TuplesKt.to(12, new float[]{0.0f, 0.0f, 0.0f}), TuplesKt.to(13, new float[]{0.0f, 0.0f, 0.0f}));

    @NotNull
    private final DeepSquatingTypicSquatRange squatRange = new DeepSquatingTypicSquatRange();

    @NotNull
    private final DeepSquatingTypicAnkleSpace ankleSpace = new DeepSquatingTypicAnkleSpace();

    private final int checkTrunk(List<? extends PointF> keyPoints) {
        float[] fArr = this.trunkDic.get(2);
        if (fArr != null) {
            fArr[this.trunkIndex] = keyPoints.get(2).y;
        }
        float[] fArr2 = this.trunkDic.get(3);
        if (fArr2 != null) {
            fArr2[this.trunkIndex] = keyPoints.get(3).y;
        }
        float[] fArr3 = this.trunkDic.get(10);
        if (fArr3 != null) {
            fArr3[this.trunkIndex] = keyPoints.get(10).y;
        }
        float[] fArr4 = this.trunkDic.get(11);
        if (fArr4 != null) {
            fArr4[this.trunkIndex] = keyPoints.get(11).y;
        }
        float[] fArr5 = this.trunkDic.get(12);
        if (fArr5 != null) {
            fArr5[this.trunkIndex] = keyPoints.get(12).y;
        }
        float[] fArr6 = this.trunkDic.get(13);
        if (fArr6 != null) {
            fArr6[this.trunkIndex] = keyPoints.get(13).y;
        }
        int i = this.trunkIndex;
        int i2 = (i + 1) % 3;
        this.trunkIndex = i2;
        float[] fArr7 = this.trunkDic.get(2);
        if (Intrinsics.areEqual(fArr7 != null ? Float.valueOf(fArr7[i2]) : null, 0.0f)) {
            return 0;
        }
        DeepSquatingFeedbackPV$checkTrunk$isValueBetween$1 deepSquatingFeedbackPV$checkTrunk$isValueBetween$1 = new Function3<Float, Float, Float, Boolean>() { // from class: com.life.humanaction.staisport.feed.primary.DeepSquatingFeedbackPV$checkTrunk$isValueBetween$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Boolean invoke(Float f, Float f2, Float f3) {
                return invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
            }

            @NotNull
            public final Boolean invoke(float f, float f2, float f3) {
                boolean z = false;
                if (f2 <= f && f <= f3) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        };
        float[] fArr8 = this.trunkDic.get(2);
        Float valueOf = fArr8 != null ? Float.valueOf(fArr8[i2]) : null;
        Intrinsics.checkNotNull(valueOf);
        float floatValue = valueOf.floatValue();
        float[] fArr9 = this.trunkDic.get(2);
        Float valueOf2 = fArr9 != null ? Float.valueOf(fArr9[i]) : null;
        Intrinsics.checkNotNull(valueOf2);
        float f = 1;
        if (floatValue < valueOf2.floatValue() - f) {
            float[] fArr10 = this.trunkDic.get(2);
            Float valueOf3 = fArr10 != null ? Float.valueOf(fArr10[i2]) : null;
            Intrinsics.checkNotNull(valueOf3);
            float floatValue2 = valueOf3.floatValue();
            float[] fArr11 = this.trunkDic.get(3);
            Float valueOf4 = fArr11 != null ? Float.valueOf(fArr11[i]) : null;
            Intrinsics.checkNotNull(valueOf4);
            if (floatValue2 < valueOf4.floatValue() - f) {
                float[] fArr12 = this.trunkDic.get(10);
                Float valueOf5 = fArr12 != null ? Float.valueOf(fArr12[i2]) : null;
                Intrinsics.checkNotNull(valueOf5);
                float floatValue3 = valueOf5.floatValue();
                float[] fArr13 = this.trunkDic.get(10);
                Float valueOf6 = fArr13 != null ? Float.valueOf(fArr13[i]) : null;
                Intrinsics.checkNotNull(valueOf6);
                if (floatValue3 < valueOf6.floatValue() - f) {
                    float[] fArr14 = this.trunkDic.get(11);
                    Float valueOf7 = fArr14 != null ? Float.valueOf(fArr14[i2]) : null;
                    Intrinsics.checkNotNull(valueOf7);
                    float floatValue4 = valueOf7.floatValue();
                    float[] fArr15 = this.trunkDic.get(11);
                    Float valueOf8 = fArr15 != null ? Float.valueOf(fArr15[i]) : null;
                    Intrinsics.checkNotNull(valueOf8);
                    if (floatValue4 < valueOf8.floatValue() - f) {
                        float[] fArr16 = this.trunkDic.get(12);
                        Float valueOf9 = fArr16 != null ? Float.valueOf(fArr16[i]) : null;
                        Intrinsics.checkNotNull(valueOf9);
                        float[] fArr17 = this.trunkDic.get(12);
                        Float valueOf10 = fArr17 != null ? Float.valueOf(fArr17[i2]) : null;
                        Intrinsics.checkNotNull(valueOf10);
                        Float valueOf11 = Float.valueOf(valueOf10.floatValue() * 0.8f);
                        float[] fArr18 = this.trunkDic.get(12);
                        Float valueOf12 = fArr18 != null ? Float.valueOf(fArr18[i2]) : null;
                        Intrinsics.checkNotNull(valueOf12);
                        if (deepSquatingFeedbackPV$checkTrunk$isValueBetween$1.invoke((DeepSquatingFeedbackPV$checkTrunk$isValueBetween$1) valueOf9, valueOf11, Float.valueOf(valueOf12.floatValue() * 1.2f)).booleanValue()) {
                            float[] fArr19 = this.trunkDic.get(13);
                            Float valueOf13 = fArr19 != null ? Float.valueOf(fArr19[i]) : null;
                            Intrinsics.checkNotNull(valueOf13);
                            float[] fArr20 = this.trunkDic.get(13);
                            Float valueOf14 = fArr20 != null ? Float.valueOf(fArr20[i2]) : null;
                            Intrinsics.checkNotNull(valueOf14);
                            Float valueOf15 = Float.valueOf(valueOf14.floatValue() * 0.8f);
                            float[] fArr21 = this.trunkDic.get(13);
                            Float valueOf16 = fArr21 != null ? Float.valueOf(fArr21[i2]) : null;
                            Intrinsics.checkNotNull(valueOf16);
                            if (deepSquatingFeedbackPV$checkTrunk$isValueBetween$1.invoke((DeepSquatingFeedbackPV$checkTrunk$isValueBetween$1) valueOf13, valueOf15, Float.valueOf(valueOf16.floatValue() * 1.2f)).booleanValue()) {
                                return -1;
                            }
                        }
                    }
                }
            }
        }
        float[] fArr22 = this.trunkDic.get(2);
        Float valueOf17 = fArr22 != null ? Float.valueOf(fArr22[i2]) : null;
        Intrinsics.checkNotNull(valueOf17);
        float floatValue5 = valueOf17.floatValue();
        float[] fArr23 = this.trunkDic.get(2);
        Float valueOf18 = fArr23 != null ? Float.valueOf(fArr23[i]) : null;
        Intrinsics.checkNotNull(valueOf18);
        if (floatValue5 <= valueOf18.floatValue() + f) {
            return 0;
        }
        float[] fArr24 = this.trunkDic.get(3);
        Float valueOf19 = fArr24 != null ? Float.valueOf(fArr24[i2]) : null;
        Intrinsics.checkNotNull(valueOf19);
        float floatValue6 = valueOf19.floatValue();
        float[] fArr25 = this.trunkDic.get(3);
        Float valueOf20 = fArr25 != null ? Float.valueOf(fArr25[i]) : null;
        Intrinsics.checkNotNull(valueOf20);
        if (floatValue6 <= valueOf20.floatValue() + f) {
            return 0;
        }
        float[] fArr26 = this.trunkDic.get(10);
        Float valueOf21 = fArr26 != null ? Float.valueOf(fArr26[i2]) : null;
        Intrinsics.checkNotNull(valueOf21);
        float floatValue7 = valueOf21.floatValue();
        float[] fArr27 = this.trunkDic.get(10);
        Float valueOf22 = fArr27 != null ? Float.valueOf(fArr27[i]) : null;
        Intrinsics.checkNotNull(valueOf22);
        if (floatValue7 <= valueOf22.floatValue() + f) {
            return 0;
        }
        float[] fArr28 = this.trunkDic.get(11);
        Float valueOf23 = fArr28 != null ? Float.valueOf(fArr28[i2]) : null;
        Intrinsics.checkNotNull(valueOf23);
        float floatValue8 = valueOf23.floatValue();
        float[] fArr29 = this.trunkDic.get(11);
        Float valueOf24 = fArr29 != null ? Float.valueOf(fArr29[i]) : null;
        Intrinsics.checkNotNull(valueOf24);
        if (floatValue8 <= valueOf24.floatValue() + f) {
            return 0;
        }
        float[] fArr30 = this.trunkDic.get(12);
        Float valueOf25 = fArr30 != null ? Float.valueOf(fArr30[i]) : null;
        Intrinsics.checkNotNull(valueOf25);
        float[] fArr31 = this.trunkDic.get(12);
        Float valueOf26 = fArr31 != null ? Float.valueOf(fArr31[i2]) : null;
        Intrinsics.checkNotNull(valueOf26);
        Float valueOf27 = Float.valueOf(valueOf26.floatValue() * 0.8f);
        float[] fArr32 = this.trunkDic.get(12);
        Float valueOf28 = fArr32 != null ? Float.valueOf(fArr32[i2]) : null;
        Intrinsics.checkNotNull(valueOf28);
        if (!deepSquatingFeedbackPV$checkTrunk$isValueBetween$1.invoke((DeepSquatingFeedbackPV$checkTrunk$isValueBetween$1) valueOf25, valueOf27, Float.valueOf(valueOf28.floatValue() * 1.2f)).booleanValue()) {
            return 0;
        }
        float[] fArr33 = this.trunkDic.get(13);
        Float valueOf29 = fArr33 != null ? Float.valueOf(fArr33[i]) : null;
        Intrinsics.checkNotNull(valueOf29);
        float[] fArr34 = this.trunkDic.get(13);
        Float valueOf30 = fArr34 != null ? Float.valueOf(fArr34[i2]) : null;
        Intrinsics.checkNotNull(valueOf30);
        Float valueOf31 = Float.valueOf(valueOf30.floatValue() * 0.8f);
        float[] fArr35 = this.trunkDic.get(13);
        Float valueOf32 = fArr35 != null ? Float.valueOf(fArr35[i2]) : null;
        Intrinsics.checkNotNull(valueOf32);
        return deepSquatingFeedbackPV$checkTrunk$isValueBetween$1.invoke((DeepSquatingFeedbackPV$checkTrunk$isValueBetween$1) valueOf29, valueOf31, Float.valueOf(valueOf32.floatValue() * 1.2f)).booleanValue() ? 1 : 0;
    }

    @Override // com.life.humanaction.staisport.sdk.IFeedhm
    @Nullable
    public FeedCallbackParams counterNow(@NotNull List<PointF> objectInfoArray, int var_counter, int misState) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        int checkTrunk = checkTrunk(objectInfoArray);
        if (checkTrunk == -1) {
            if (this.trunkState.getFirst().intValue() > 0) {
                this.trunkState = new Pair<>(0, 0);
                DeepSquatingTypicSquatRange deepSquatingTypicSquatRange = this.squatRange;
                FeedbackState feedbackState = FeedbackState.WRONG;
                deepSquatingTypicSquatRange.setState(feedbackState);
                this.ankleSpace.setState(feedbackState);
                this.originKeyPoints = new ArrayList(objectInfoArray);
            }
            this.trunkState = new Pair<>(this.trunkState.getFirst(), Integer.valueOf(this.trunkState.getSecond().intValue() + 1));
            List<? extends PointF> list = this.originKeyPoints;
            if (list != null) {
                DeepSquatingTypicSquatRange deepSquatingTypicSquatRange2 = this.squatRange;
                ArrayList arrayList = list != null ? new ArrayList(list) : null;
                Intrinsics.checkNotNull(arrayList);
                deepSquatingTypicSquatRange2.setOriginKeyPoints(arrayList);
            }
            this.squatRange.checkTypic(objectInfoArray);
            this.ankleSpace.checkTypic(objectInfoArray);
        } else if (checkTrunk == 1) {
            this.trunkState = new Pair<>(Integer.valueOf(this.trunkState.getFirst().intValue() + 1), this.trunkState.getSecond());
        }
        if (this.trunkState.getFirst().intValue() > 2 && this.trunkState.getSecond().intValue() > 2) {
            this.trunkState = new Pair<>(0, 0);
            FeedbackState state = this.squatRange.getState();
            FeedbackState feedbackState2 = FeedbackState.ORDINARY;
            if (state == feedbackState2) {
                return new FeedCallbackParams(1, this.squatRange.getTips(), MapsKt.hashMapOf(TuplesKt.to(6, 1), TuplesKt.to(7, 1), TuplesKt.to(8, 1), TuplesKt.to(9, 1)), this.squatRange.getSound().getRes());
            }
            if (this.ankleSpace.getState() == feedbackState2) {
                return new FeedCallbackParams(3, this.ankleSpace.getTips(), MapsKt.hashMapOf(TuplesKt.to(6, 1), TuplesKt.to(7, 1), TuplesKt.to(8, 1), TuplesKt.to(9, 1)), this.ankleSpace.getSound().getRes());
            }
        }
        return null;
    }
}
