package com.life.humanaction.staisport.feed.primary;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.ArmState;
import com.life.humanaction.staisport.entity.FeedCallbackParams;
import com.life.humanaction.staisport.feed.FeedbackState;
import com.life.humanaction.staisport.feed.typic.UpwardingLegTypicRiseLeft;
import com.life.humanaction.staisport.feed.typic.UpwardingLegTypicRiseRight;
import com.life.humanaction.staisport.feed.typic.UpwardingLegTypicTimeLong;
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

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010!\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0017\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\u0016\u0010\u001b\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J(\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00152\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/life/humanaction/staisport/feed/primary/UpwardingLegFeedbackPV;", "Lcom/life/humanaction/staisport/sdk/IFeedhm;", "()V", "frameCount", "", "isFirstLeg", "", "leftIndex", "leftState", "Lcom/life/humanaction/staisport/entity/ArmState;", "legIndex", "rightIndex", "rightState", "riseLeft", "Lcom/life/humanaction/staisport/feed/typic/UpwardingLegTypicRiseLeft;", "riseRight", "Lcom/life/humanaction/staisport/feed/typic/UpwardingLegTypicRiseRight;", "timeLong", "Lcom/life/humanaction/staisport/feed/typic/UpwardingLegTypicTimeLong;", "trunkDic", "", "", "", "checkLeftLeg", "keyPoints", "", "Landroid/graphics/PointF;", "checkRightLeg", "counterNow", "Lcom/life/humanaction/staisport/entity/FeedCallbackParams;", "objectInfoArray", "var_counter", "misState", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class UpwardingLegFeedbackPV implements IFeedhm {
    private int frameCount;
    private int leftIndex;
    private int legIndex;
    private int rightIndex;

    @NotNull
    private UpwardingLegTypicRiseLeft riseLeft;

    @NotNull
    private UpwardingLegTypicRiseRight riseRight;

    @NotNull
    private UpwardingLegTypicTimeLong timeLong;

    @NotNull
    private Map<Integer, List<Float>> trunkDic;
    private boolean isFirstLeg = true;

    @NotNull
    private ArmState leftState = new ArmState(0, 0, 0);

    @NotNull
    private ArmState rightState = new ArmState(0, 0, 0);

    public UpwardingLegFeedbackPV() {
        Float valueOf = Float.valueOf(0.0f);
        this.trunkDic = MapsKt.mutableMapOf(TuplesKt.to(10, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(11, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(12, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(13, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)));
        this.riseLeft = new UpwardingLegTypicRiseLeft();
        this.riseRight = new UpwardingLegTypicRiseRight();
        this.timeLong = new UpwardingLegTypicTimeLong();
    }

    private final int checkLeftLeg(List<? extends PointF> keyPoints) {
        List<Float> list = this.trunkDic.get(10);
        if (list != null) {
            list.set(this.leftIndex, Float.valueOf(keyPoints.get(10).y));
        }
        List<Float> list2 = this.trunkDic.get(12);
        if (list2 != null) {
            list2.set(this.leftIndex, Float.valueOf(keyPoints.get(12).y));
        }
        int i = this.leftIndex;
        int i2 = (i + 1) % 3;
        this.leftIndex = i2;
        List<Float> list3 = this.trunkDic.get(10);
        if (Intrinsics.areEqual(list3 != null ? list3.get(i2) : null, 0.0f)) {
            return 0;
        }
        List<Float> list4 = this.trunkDic.get(10);
        Float f = list4 != null ? list4.get(i2) : null;
        Intrinsics.checkNotNull(f);
        float floatValue = f.floatValue();
        List<Float> list5 = this.trunkDic.get(10);
        Float f2 = list5 != null ? list5.get(i) : null;
        Intrinsics.checkNotNull(f2);
        float f3 = 2;
        if (floatValue > f2.floatValue() + f3) {
            List<Float> list6 = this.trunkDic.get(12);
            Float f4 = list6 != null ? list6.get(i2) : null;
            Intrinsics.checkNotNull(f4);
            float floatValue2 = f4.floatValue();
            List<Float> list7 = this.trunkDic.get(12);
            Float f5 = list7 != null ? list7.get(i) : null;
            Intrinsics.checkNotNull(f5);
            if (floatValue2 > f5.floatValue() + f3) {
                return 1;
            }
        }
        List<Float> list8 = this.trunkDic.get(10);
        Float f6 = list8 != null ? list8.get(i2) : null;
        Intrinsics.checkNotNull(f6);
        float floatValue3 = f6.floatValue();
        List<Float> list9 = this.trunkDic.get(10);
        Float f7 = list9 != null ? list9.get(i) : null;
        Intrinsics.checkNotNull(f7);
        if (floatValue3 < f7.floatValue() - f3) {
            List<Float> list10 = this.trunkDic.get(12);
            Float f8 = list10 != null ? list10.get(i2) : null;
            Intrinsics.checkNotNull(f8);
            float floatValue4 = f8.floatValue();
            List<Float> list11 = this.trunkDic.get(12);
            Float f9 = list11 != null ? list11.get(i) : null;
            Intrinsics.checkNotNull(f9);
            if (floatValue4 < f9.floatValue() - f3) {
                return -1;
            }
        }
        return 0;
    }

    private final int checkRightLeg(List<? extends PointF> keyPoints) {
        List<Float> list = this.trunkDic.get(11);
        if (list != null) {
            list.set(this.rightIndex, Float.valueOf(keyPoints.get(11).y));
        }
        List<Float> list2 = this.trunkDic.get(13);
        if (list2 != null) {
            list2.set(this.rightIndex, Float.valueOf(keyPoints.get(13).y));
        }
        int i = this.rightIndex;
        int i2 = (i + 1) % 3;
        this.rightIndex = i2;
        List<Float> list3 = this.trunkDic.get(11);
        if (Intrinsics.areEqual(list3 != null ? list3.get(i2) : null, 0.0f)) {
            return 0;
        }
        List<Float> list4 = this.trunkDic.get(11);
        Float f = list4 != null ? list4.get(i2) : null;
        Intrinsics.checkNotNull(f);
        float floatValue = f.floatValue();
        List<Float> list5 = this.trunkDic.get(11);
        Float f2 = list5 != null ? list5.get(i) : null;
        Intrinsics.checkNotNull(f2);
        float f3 = 2;
        if (floatValue > f2.floatValue() + f3) {
            List<Float> list6 = this.trunkDic.get(13);
            Float f4 = list6 != null ? list6.get(i2) : null;
            Intrinsics.checkNotNull(f4);
            float floatValue2 = f4.floatValue();
            List<Float> list7 = this.trunkDic.get(13);
            Float f5 = list7 != null ? list7.get(i) : null;
            Intrinsics.checkNotNull(f5);
            if (floatValue2 > f5.floatValue() + f3) {
                return 1;
            }
        }
        List<Float> list8 = this.trunkDic.get(11);
        Float f6 = list8 != null ? list8.get(i2) : null;
        Intrinsics.checkNotNull(f6);
        float floatValue3 = f6.floatValue();
        List<Float> list9 = this.trunkDic.get(11);
        Float f7 = list9 != null ? list9.get(i) : null;
        Intrinsics.checkNotNull(f7);
        if (floatValue3 < f7.floatValue() - f3) {
            List<Float> list10 = this.trunkDic.get(13);
            Float f8 = list10 != null ? list10.get(i2) : null;
            Intrinsics.checkNotNull(f8);
            float floatValue4 = f8.floatValue();
            List<Float> list11 = this.trunkDic.get(13);
            Float f9 = list11 != null ? list11.get(i) : null;
            Intrinsics.checkNotNull(f9);
            if (floatValue4 < f9.floatValue() - f3) {
                return -1;
            }
        }
        return 0;
    }

    @Override // com.life.humanaction.staisport.sdk.IFeedhm
    @Nullable
    public FeedCallbackParams counterNow(@NotNull List<PointF> objectInfoArray, int var_counter, int misState) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        int i = this.frameCount + 1;
        this.frameCount = i;
        if (this.isFirstLeg) {
            this.frameCount = 0;
        } else if (i > 60) {
            this.isFirstLeg = true;
        }
        int checkLeftLeg = checkLeftLeg(objectInfoArray);
        int checkRightLeg = checkRightLeg(objectInfoArray);
        if (checkLeftLeg == -1) {
            ArmState armState = this.leftState;
            armState.setFallen(armState.getFallen() + 1);
        } else if (checkLeftLeg == 1) {
            if (this.leftState.getFallen() > 2) {
                this.leftState.setRisen(0);
                this.leftState.setFallen(0);
                this.riseLeft.setState(FeedbackState.WRONG);
            }
            ArmState armState2 = this.leftState;
            armState2.setRisen(armState2.getRisen() + 1);
            this.riseLeft.checkTypic(objectInfoArray);
        }
        if (checkRightLeg == -1) {
            ArmState armState3 = this.rightState;
            armState3.setFallen(armState3.getFallen() + 1);
        } else if (checkRightLeg == 1) {
            if (this.rightState.getFallen() > 2) {
                this.rightState.setRisen(0);
                this.rightState.setFallen(0);
                this.riseRight.setState(FeedbackState.WRONG);
            }
            ArmState armState4 = this.rightState;
            armState4.setRisen(armState4.getRisen() + 1);
            this.riseRight.checkTypic(objectInfoArray);
        }
        if (this.leftState.getRisen() > 2 && this.leftState.getFallen() > 2) {
            ArmState armState5 = this.leftState;
            armState5.setFallen(armState5.getFallen() + 1);
            this.leftState.setRisen(0);
            if (this.riseLeft.getState() == FeedbackState.ORDINARY) {
                this.legIndex = 0;
                this.frameCount = 0;
                return new FeedCallbackParams(1, this.riseLeft.getTips(), MapsKt.hashMapOf(TuplesKt.to(6, 1), TuplesKt.to(7, 1), TuplesKt.to(8, 1), TuplesKt.to(9, 1)), this.riseLeft.getSound().getRes());
            }
            if (this.legIndex == 1 && this.frameCount > 30) {
                this.legIndex = 0;
                this.frameCount = 0;
                this.isFirstLeg = false;
                return new FeedCallbackParams(1, this.timeLong.getTips(), MapsKt.hashMapOf(TuplesKt.to(6, 1), TuplesKt.to(7, 1), TuplesKt.to(8, 1), TuplesKt.to(9, 1)), this.timeLong.getSound().getRes());
            }
        }
        if (this.rightState.getRisen() <= 2 || this.rightState.getFallen() <= 2) {
            return null;
        }
        this.rightState.setRisen(0);
        if (this.riseRight.getState() == FeedbackState.ORDINARY) {
            this.legIndex = 1;
            this.frameCount = 0;
            return new FeedCallbackParams(1, this.riseRight.getTips(), MapsKt.hashMapOf(TuplesKt.to(6, 1), TuplesKt.to(7, 1), TuplesKt.to(8, 1), TuplesKt.to(9, 1)), this.riseRight.getSound().getRes());
        }
        if (this.legIndex != 0 || this.frameCount <= 30) {
            return null;
        }
        this.legIndex = 1;
        this.frameCount = 0;
        this.isFirstLeg = false;
        return new FeedCallbackParams(1, this.timeLong.getTips(), MapsKt.hashMapOf(TuplesKt.to(6, 1), TuplesKt.to(7, 1), TuplesKt.to(8, 1), TuplesKt.to(9, 1)), this.timeLong.getSound().getRes());
    }
}
