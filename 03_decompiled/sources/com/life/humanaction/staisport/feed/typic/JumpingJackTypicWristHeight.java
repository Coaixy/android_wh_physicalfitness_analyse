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

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0004H\u0016R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/life/humanaction/staisport/feed/typic/JumpingJackTypicWristHeight;", "Lcom/life/humanaction/staisport/feed/FeedbackTypicality;", "()V", "bodyParts", "", "", "getBodyParts", "()Ljava/util/List;", RemoteMessageConst.Notification.SOUND, "Lcom/life/humanaction/staisport/entity/BuiltinSound;", "getSound", "()Lcom/life/humanaction/staisport/entity/BuiltinSound;", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "Lcom/life/humanaction/staisport/feed/FeedbackState;", "getState", "()Lcom/life/humanaction/staisport/feed/FeedbackState;", "setState", "(Lcom/life/humanaction/staisport/feed/FeedbackState;)V", "tips", "", "getTips", "()Ljava/lang/String;", "checkTypic", "", "keyPoints", "Landroid/graphics/PointF;", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class JumpingJackTypicWristHeight implements FeedbackTypicality {

    @NotNull
    private final BuiltinSound sound = BuiltinSound.jumpingJackHands.INSTANCE;

    @NotNull
    private final String tips = "双手未举过头顶";

    @NotNull
    private final List<Integer> bodyParts = CollectionsKt.toList(new IntRange(5, 9));

    @NotNull
    private FeedbackState state = FeedbackState.WRONG;

    @Override // com.life.humanaction.staisport.feed.FeedbackTypicality
    public void checkTypic(@NotNull List<? extends PointF> keyPoints) {
        Intrinsics.checkNotNullParameter(keyPoints, "keyPoints");
        FeedbackState state = getState();
        FeedbackState feedbackState = FeedbackState.STANDARD;
        if (state == feedbackState) {
            return;
        }
        float f = keyPoints.get(3).x - keyPoints.get(2).x;
        float f2 = keyPoints.get(8).y;
        float f3 = keyPoints.get(2).y;
        float f4 = keyPoints.get(9).y;
        float f5 = keyPoints.get(3).y;
        if (keyPoints.get(6).y > keyPoints.get(0).y || keyPoints.get(7).y > keyPoints.get(0).y || !AiSDKExtKt.isBetween(keyPoints.get(7).x - keyPoints.get(6).x, 0.0d, f * 2.0d)) {
            setState(FeedbackState.ORDINARY);
        } else {
            setState(feedbackState);
        }
    }

    @Override // com.life.humanaction.staisport.feed.FeedbackTypicality
    @NotNull
    public List<Integer> getBodyParts() {
        return this.bodyParts;
    }

    @Override // com.life.humanaction.staisport.feed.FeedbackTypicality
    @NotNull
    public BuiltinSound getSound() {
        return this.sound;
    }

    @Override // com.life.humanaction.staisport.feed.FeedbackTypicality
    @NotNull
    public FeedbackState getState() {
        return this.state;
    }

    @Override // com.life.humanaction.staisport.feed.FeedbackTypicality
    @NotNull
    public String getTips() {
        return this.tips;
    }

    @Override // com.life.humanaction.staisport.feed.FeedbackTypicality
    public void setState(@NotNull FeedbackState feedbackState) {
        Intrinsics.checkNotNullParameter(feedbackState, "<set-?>");
        this.state = feedbackState;
    }
}
