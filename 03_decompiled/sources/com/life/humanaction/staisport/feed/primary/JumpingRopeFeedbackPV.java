package com.life.humanaction.staisport.feed.primary;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.FeedCallbackParams;
import com.life.humanaction.staisport.feed.FeedbackState;
import com.life.humanaction.staisport.feed.typic.JumpingRopeTypicArmsClose;
import com.life.humanaction.staisport.feed.typic.JumpingRopeTypicFeetClose;
import com.life.humanaction.staisport.feed.typic.JumpingRopeTypicJumpHigh;
import com.life.humanaction.staisport.sdk.IFeedhm;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010!\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0013\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015H\u0002J(\u0010\u0016\u001a\u0004\u0018\u00010\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/life/humanaction/staisport/feed/primary/JumpingRopeFeedbackPV;", "Lcom/life/humanaction/staisport/sdk/IFeedhm;", "()V", "armIndex", "", "armState", "Lkotlin/Pair;", "armsClose", "Lcom/life/humanaction/staisport/feed/typic/JumpingRopeTypicArmsClose;", "armsDic", "", "", "", "feetClose", "Lcom/life/humanaction/staisport/feed/typic/JumpingRopeTypicFeetClose;", "jumpHigh", "Lcom/life/humanaction/staisport/feed/typic/JumpingRopeTypicJumpHigh;", "originKeyPoints", "Landroid/graphics/PointF;", "checkBody", "keyPoints", "", "counterNow", "Lcom/life/humanaction/staisport/entity/FeedCallbackParams;", "objectInfoArray", "var_counter", "misState", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class JumpingRopeFeedbackPV implements IFeedhm {
    private int armIndex;

    @NotNull
    private Pair<Integer, Integer> armState = new Pair<>(0, 0);

    @NotNull
    private JumpingRopeTypicArmsClose armsClose;

    @NotNull
    private Map<Integer, List<Float>> armsDic;

    @NotNull
    private JumpingRopeTypicFeetClose feetClose;

    @NotNull
    private JumpingRopeTypicJumpHigh jumpHigh;

    @Nullable
    private List<PointF> originKeyPoints;

    public JumpingRopeFeedbackPV() {
        Float valueOf = Float.valueOf(0.0f);
        this.armsDic = MapsKt.mutableMapOf(TuplesKt.to(2, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(3, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(8, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(9, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(12, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(13, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)));
        this.jumpHigh = new JumpingRopeTypicJumpHigh();
        this.feetClose = new JumpingRopeTypicFeetClose();
        this.armsClose = new JumpingRopeTypicArmsClose();
    }

    private final int checkBody(List<? extends PointF> keyPoints) {
        List<Float> list = this.armsDic.get(2);
        if (list != null) {
            list.set(this.armIndex, Float.valueOf(keyPoints.get(2).y));
        }
        List<Float> list2 = this.armsDic.get(3);
        if (list2 != null) {
            list2.set(this.armIndex, Float.valueOf(keyPoints.get(3).y));
        }
        List<Float> list3 = this.armsDic.get(8);
        if (list3 != null) {
            list3.set(this.armIndex, Float.valueOf(keyPoints.get(8).y));
        }
        List<Float> list4 = this.armsDic.get(9);
        if (list4 != null) {
            list4.set(this.armIndex, Float.valueOf(keyPoints.get(9).y));
        }
        List<Float> list5 = this.armsDic.get(12);
        if (list5 != null) {
            list5.set(this.armIndex, Float.valueOf(keyPoints.get(12).y));
        }
        List<Float> list6 = this.armsDic.get(13);
        if (list6 != null) {
            list6.set(this.armIndex, Float.valueOf(keyPoints.get(13).y));
        }
        int i = this.armIndex;
        int i2 = (i + 1) % 3;
        this.armIndex = i2;
        List<Float> list7 = this.armsDic.get(2);
        if (Intrinsics.areEqual(list7 != null ? list7.get(i2) : null, 0.0f)) {
            return 0;
        }
        List<Float> list8 = this.armsDic.get(2);
        float floatValue = list8 != null ? list8.get(i2).floatValue() : 0.0f;
        List<Float> list9 = this.armsDic.get(2);
        if (floatValue > (list9 != null ? list9.get(i).floatValue() + 1 : 0.0f)) {
            List<Float> list10 = this.armsDic.get(3);
            float floatValue2 = list10 != null ? list10.get(i2).floatValue() : 0.0f;
            List<Float> list11 = this.armsDic.get(3);
            if (floatValue2 > (list11 != null ? list11.get(i).floatValue() + 1 : 0.0f)) {
                List<Float> list12 = this.armsDic.get(8);
                float floatValue3 = list12 != null ? list12.get(i2).floatValue() : 0.0f;
                List<Float> list13 = this.armsDic.get(8);
                if (floatValue3 > (list13 != null ? list13.get(i).floatValue() + 1 : 0.0f)) {
                    List<Float> list14 = this.armsDic.get(9);
                    float floatValue4 = list14 != null ? list14.get(i2).floatValue() : 0.0f;
                    List<Float> list15 = this.armsDic.get(9);
                    if (floatValue4 > (list15 != null ? list15.get(i).floatValue() + 1 : 0.0f)) {
                        List<Float> list16 = this.armsDic.get(12);
                        float floatValue5 = list16 != null ? list16.get(i2).floatValue() : 0.0f;
                        List<Float> list17 = this.armsDic.get(12);
                        if (floatValue5 > (list17 != null ? list17.get(i).floatValue() + 1 : 0.0f)) {
                            List<Float> list18 = this.armsDic.get(13);
                            float floatValue6 = list18 != null ? list18.get(i2).floatValue() : 0.0f;
                            List<Float> list19 = this.armsDic.get(13);
                            if (floatValue6 > (list19 != null ? list19.get(i).floatValue() + 1 : 0.0f)) {
                                return 1;
                            }
                        }
                    }
                }
            }
        }
        List<Float> list20 = this.armsDic.get(2);
        float floatValue7 = list20 != null ? list20.get(i2).floatValue() : 0.0f;
        List<Float> list21 = this.armsDic.get(2);
        if (floatValue7 < (list21 != null ? list21.get(i).floatValue() - 1 : 0.0f)) {
            List<Float> list22 = this.armsDic.get(3);
            float floatValue8 = list22 != null ? list22.get(i2).floatValue() : 0.0f;
            List<Float> list23 = this.armsDic.get(3);
            if (floatValue8 < (list23 != null ? list23.get(i).floatValue() - 1 : 0.0f)) {
                List<Float> list24 = this.armsDic.get(8);
                float floatValue9 = list24 != null ? list24.get(i2).floatValue() : 0.0f;
                List<Float> list25 = this.armsDic.get(8);
                if (floatValue9 < (list25 != null ? list25.get(i).floatValue() - 1 : 0.0f)) {
                    List<Float> list26 = this.armsDic.get(9);
                    float floatValue10 = list26 != null ? list26.get(i2).floatValue() : 0.0f;
                    List<Float> list27 = this.armsDic.get(9);
                    if (floatValue10 < (list27 != null ? list27.get(i).floatValue() - 1 : 0.0f)) {
                        List<Float> list28 = this.armsDic.get(12);
                        float floatValue11 = list28 != null ? list28.get(i2).floatValue() : 0.0f;
                        List<Float> list29 = this.armsDic.get(12);
                        if (floatValue11 < (list29 != null ? list29.get(i).floatValue() - 1 : 0.0f)) {
                            List<Float> list30 = this.armsDic.get(13);
                            float floatValue12 = list30 != null ? list30.get(i2).floatValue() : 0.0f;
                            List<Float> list31 = this.armsDic.get(13);
                            if (floatValue12 < (list31 != null ? list31.get(i).floatValue() - 1 : 0.0f)) {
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
        int checkBody = checkBody(objectInfoArray);
        if (checkBody == -1) {
            this.armState = new Pair<>(this.armState.getFirst(), Integer.valueOf(this.armState.getSecond().intValue() + 1));
        } else if (checkBody == 1) {
            if (this.armState.getSecond().intValue() > 1) {
                this.armState = new Pair<>(0, 0);
                JumpingRopeTypicJumpHigh jumpingRopeTypicJumpHigh = this.jumpHigh;
                FeedbackState feedbackState = FeedbackState.WRONG;
                jumpingRopeTypicJumpHigh.setState(feedbackState);
                this.feetClose.setState(feedbackState);
                this.armsClose.setState(feedbackState);
                this.originKeyPoints = new ArrayList(objectInfoArray);
            }
            this.armState = new Pair<>(Integer.valueOf(this.armState.getFirst().intValue() + 1), this.armState.getSecond());
            if (this.originKeyPoints != null) {
                JumpingRopeTypicJumpHigh jumpingRopeTypicJumpHigh2 = this.jumpHigh;
                List<PointF> list = this.originKeyPoints;
                Intrinsics.checkNotNull(list);
                jumpingRopeTypicJumpHigh2.setOriginKeyPoints(new ArrayList(list));
            }
            this.jumpHigh.checkTypic(objectInfoArray);
            this.feetClose.checkTypic(objectInfoArray);
            this.armsClose.checkTypic(objectInfoArray);
        }
        if (this.armState.getFirst().intValue() <= 1 || this.armState.getSecond().intValue() <= 1) {
            return null;
        }
        this.armState = new Pair<>(0, this.armState.getSecond());
        FeedbackState state = this.feetClose.getState();
        FeedbackState feedbackState2 = FeedbackState.ORDINARY;
        if (state == feedbackState2) {
            return new FeedCallbackParams(1, this.feetClose.getTips(), MapsKt.hashMapOf(TuplesKt.to(6, 1), TuplesKt.to(7, 1), TuplesKt.to(8, 1), TuplesKt.to(9, 1)), this.feetClose.getSound().getRes());
        }
        if (this.jumpHigh.getState() == feedbackState2) {
            return new FeedCallbackParams(3, this.jumpHigh.getTips(), MapsKt.hashMapOf(TuplesKt.to(6, 1), TuplesKt.to(7, 1), TuplesKt.to(8, 1), TuplesKt.to(9, 1)), this.jumpHigh.getSound().getRes());
        }
        if (this.armsClose.getState() == feedbackState2) {
            return new FeedCallbackParams(2, this.armsClose.getTips(), MapsKt.hashMapOf(TuplesKt.to(1, 1), TuplesKt.to(2, 1), TuplesKt.to(3, 1), TuplesKt.to(4, 1), TuplesKt.to(10, 1)), this.armsClose.getSound().getRes());
        }
        return null;
    }
}
