package com.life.humanaction.staisport.feed.typic;

import android.graphics.PointF;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.life.humanaction.staisport.entity.BuiltinSound;
import com.life.humanaction.staisport.feed.FeedbackState;
import com.life.humanaction.staisport.feed.FeedbackTypicality;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0004H\u0016R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/life/humanaction/staisport/feed/typic/PushingUpTypicHipsHigh;", "Lcom/life/humanaction/staisport/feed/FeedbackTypicality;", "()V", "bodyParts", "", "", "getBodyParts", "()Ljava/util/List;", RemoteMessageConst.Notification.SOUND, "Lcom/life/humanaction/staisport/entity/BuiltinSound;", "getSound", "()Lcom/life/humanaction/staisport/entity/BuiltinSound;", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "Lcom/life/humanaction/staisport/feed/FeedbackState;", "getState", "()Lcom/life/humanaction/staisport/feed/FeedbackState;", "setState", "(Lcom/life/humanaction/staisport/feed/FeedbackState;)V", "tips", "", "getTips", "()Ljava/lang/String;", "v1", "", "v2", "v3", "v4", "checkTypic", "", "keyPoints", "Landroid/graphics/PointF;", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class PushingUpTypicHipsHigh implements FeedbackTypicality {

    @NotNull
    private FeedbackState state = FeedbackState.WRONG;

    @NotNull
    private final float[] v1 = new float[2];

    @NotNull
    private final float[] v2 = new float[2];

    @NotNull
    private final float[] v3 = new float[2];

    @NotNull
    private final float[] v4 = new float[2];

    @Override // com.life.humanaction.staisport.feed.FeedbackTypicality
    public void checkTypic(@NotNull List<? extends PointF> keyPoints) {
        Intrinsics.checkNotNullParameter(keyPoints, "keyPoints");
        FeedbackState state = getState();
        FeedbackState feedbackState = FeedbackState.STANDARD;
        if (state == feedbackState) {
            return;
        }
        this.v1[0] = keyPoints.get(10).x - keyPoints.get(8).x;
        this.v1[1] = keyPoints.get(10).y - keyPoints.get(8).y;
        this.v2[0] = keyPoints.get(2).x - keyPoints.get(8).x;
        this.v2[1] = keyPoints.get(2).y - keyPoints.get(8).y;
        this.v3[0] = keyPoints.get(11).x - keyPoints.get(9).x;
        this.v3[1] = keyPoints.get(11).y - keyPoints.get(9).y;
        this.v4[0] = keyPoints.get(3).x - keyPoints.get(9).x;
        this.v4[1] = keyPoints.get(3).y - keyPoints.get(9).y;
        if (AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v1, this.v2), -1.0d, -0.7d) && AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v3, this.v4), -1.0d, -0.7d)) {
            setState(feedbackState);
        } else {
            setState(FeedbackState.ORDINARY);
        }
    }

    @Override // com.life.humanaction.staisport.feed.FeedbackTypicality
    @NotNull
    public List<Integer> getBodyParts() {
        return CollectionsKt.toList(new IntRange(10, 13));
    }

    @Override // com.life.humanaction.staisport.feed.FeedbackTypicality
    @NotNull
    public BuiltinSound getSound() {
        return BuiltinSound.PushingUpHipsHigh.INSTANCE;
    }

    @Override // com.life.humanaction.staisport.feed.FeedbackTypicality
    @NotNull
    public FeedbackState getState() {
        return this.state;
    }

    @Override // com.life.humanaction.staisport.feed.FeedbackTypicality
    @NotNull
    public String getTips() {
        return "臀部过高";
    }

    @Override // com.life.humanaction.staisport.feed.FeedbackTypicality
    public void setState(@NotNull FeedbackState feedbackState) {
        Intrinsics.checkNotNullParameter(feedbackState, "<set-?>");
        this.state = feedbackState;
    }
}
