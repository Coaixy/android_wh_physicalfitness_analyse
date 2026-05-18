package com.life.humanaction.staisport.feed.primary;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.ArmState;
import com.life.humanaction.staisport.entity.FeedCallbackParams;
import com.life.humanaction.staisport.feed.FeedbackState;
import com.life.humanaction.staisport.feed.typic.PushingUpTypicDownHigh;
import com.life.humanaction.staisport.feed.typic.PushingUpTypicHipsHigh;
import com.life.humanaction.staisport.sdk.IFeedhm;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010!\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0010\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J(\u0010\u0014\u001a\u0004\u0018\u00010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nH\u0016J\u0016\u0010\u0019\u001a\u00020\u001a2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/life/humanaction/staisport/feed/primary/PushingUpFeedbackPV;", "Lcom/life/humanaction/staisport/sdk/IFeedhm;", "()V", "downHigh", "Lcom/life/humanaction/staisport/feed/typic/PushingUpTypicDownHigh;", "hipsFallen", "Lcom/life/humanaction/staisport/feed/typic/PushingUpTypicHipsHigh;", "hipsRisen", "trunkDic", "", "", "", "", "trunkIndex", "trunkState", "Lcom/life/humanaction/staisport/entity/ArmState;", "checkTrunk", "keyPoints", "", "Landroid/graphics/PointF;", "counterNow", "Lcom/life/humanaction/staisport/entity/FeedCallbackParams;", "objectInfoArray", "var_counter", "misState", "isBodyLand", "", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class PushingUpFeedbackPV implements IFeedhm {

    @NotNull
    private final PushingUpTypicDownHigh downHigh;

    @NotNull
    private final PushingUpTypicHipsHigh hipsFallen;

    @NotNull
    private final PushingUpTypicHipsHigh hipsRisen;

    @NotNull
    private Map<Integer, List<Float>> trunkDic;
    private int trunkIndex;

    @NotNull
    private ArmState trunkState = new ArmState(0, 0, 0);

    public PushingUpFeedbackPV() {
        Float valueOf = Float.valueOf(0.0f);
        this.trunkDic = MapsKt.mutableMapOf(TuplesKt.to(2, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(3, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(6, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(7, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(8, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)), TuplesKt.to(9, CollectionsKt.mutableListOf(valueOf, valueOf, valueOf)));
        this.hipsRisen = new PushingUpTypicHipsHigh();
        this.hipsFallen = new PushingUpTypicHipsHigh();
        this.downHigh = new PushingUpTypicDownHigh();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02f8 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0253  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int checkTrunk(java.util.List<? extends android.graphics.PointF> r21) {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.life.humanaction.staisport.feed.primary.PushingUpFeedbackPV.checkTrunk(java.util.List):int");
    }

    private final boolean isBodyLand(List<? extends PointF> keyPoints) {
        return keyPoints.get(2).y > 0.0f && keyPoints.get(4).y > 0.0f && keyPoints.get(8).y > 0.0f && keyPoints.get(10).y > 0.0f && keyPoints.get(12).y > 0.0f && keyPoints.get(13).y > keyPoints.get(10).y && keyPoints.get(10).y > keyPoints.get(8).y && keyPoints.get(8).y > keyPoints.get(2).y;
    }

    @Override // com.life.humanaction.staisport.sdk.IFeedhm
    @Nullable
    public FeedCallbackParams counterNow(@NotNull List<PointF> objectInfoArray, int var_counter, int misState) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (!isBodyLand(objectInfoArray)) {
            return null;
        }
        int checkTrunk = checkTrunk(objectInfoArray);
        if (checkTrunk == -1) {
            if (this.trunkState.getRisen() > 2) {
                this.trunkState.setRisen(0);
                this.trunkState.setFallen(0);
                PushingUpTypicHipsHigh pushingUpTypicHipsHigh = this.hipsFallen;
                FeedbackState feedbackState = FeedbackState.WRONG;
                pushingUpTypicHipsHigh.setState(feedbackState);
                this.downHigh.setState(feedbackState);
            }
            ArmState armState = this.trunkState;
            armState.setFallen(armState.getFallen() + 1);
            this.hipsFallen.checkTypic(objectInfoArray);
            this.downHigh.checkTypic(objectInfoArray);
        } else if (checkTrunk == 1) {
            if (this.trunkState.getRisen() == 0) {
                this.hipsRisen.setState(FeedbackState.WRONG);
            }
            ArmState armState2 = this.trunkState;
            armState2.setRisen(armState2.getRisen() + 1);
            this.hipsRisen.checkTypic(objectInfoArray);
        }
        if (this.trunkState.getFallen() > 2 && this.trunkState.getCycle() == 1) {
            this.trunkState.setCycle(0);
            return this.hipsRisen.getState() == FeedbackState.ORDINARY ? new FeedCallbackParams(3, this.hipsRisen.getTips(), MapsKt.hashMapOf(TuplesKt.to(0, 1), TuplesKt.to(1, 1), TuplesKt.to(2, 1), TuplesKt.to(3, 1), TuplesKt.to(4, 1), TuplesKt.to(5, 1), TuplesKt.to(6, 1), TuplesKt.to(7, 1), TuplesKt.to(8, 1), TuplesKt.to(9, 1), TuplesKt.to(10, 1), TuplesKt.to(11, 1), TuplesKt.to(12, 1)), this.hipsRisen.getSound().getRes()) : new FeedCallbackParams(0, "", new HashMap(), 0);
        }
        if (this.trunkState.getFallen() <= 2 || this.trunkState.getRisen() <= 2 || this.trunkState.getCycle() != 0) {
            return null;
        }
        this.trunkState.setFallen(0);
        this.trunkState.setCycle(1);
        FeedbackState state = this.hipsFallen.getState();
        FeedbackState feedbackState2 = FeedbackState.ORDINARY;
        return state == feedbackState2 ? new FeedCallbackParams(3, this.hipsFallen.getTips(), MapsKt.hashMapOf(TuplesKt.to(0, 1), TuplesKt.to(1, 1), TuplesKt.to(2, 1), TuplesKt.to(3, 1), TuplesKt.to(4, 1), TuplesKt.to(5, 1), TuplesKt.to(6, 1), TuplesKt.to(7, 1), TuplesKt.to(8, 1), TuplesKt.to(9, 1), TuplesKt.to(10, 1), TuplesKt.to(11, 1), TuplesKt.to(12, 1)), this.hipsFallen.getSound().getRes()) : this.downHigh.getState() == feedbackState2 ? new FeedCallbackParams(3, this.downHigh.getTips(), MapsKt.hashMapOf(TuplesKt.to(0, 1), TuplesKt.to(1, 1), TuplesKt.to(2, 1), TuplesKt.to(3, 1), TuplesKt.to(4, 1), TuplesKt.to(5, 1), TuplesKt.to(6, 1), TuplesKt.to(7, 1), TuplesKt.to(8, 1), TuplesKt.to(9, 1), TuplesKt.to(10, 1), TuplesKt.to(11, 1), TuplesKt.to(12, 1)), this.downHigh.getSound().getRes()) : new FeedCallbackParams(0, "", new HashMap(), 0);
    }
}
