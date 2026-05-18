package com.life.humanaction.staisport.feed.typic;

import android.graphics.PointF;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.life.humanaction.staisport.entity.BuiltinSound;
import com.life.humanaction.staisport.feed.FeedbackState;
import com.life.humanaction.staisport.feed.FeedbackTypicality;
import com.life.humanaction.staisport.utils.BodyPart;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0016R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/life/humanaction/staisport/feed/typic/AbdominalJumpingTypicJumpHigh;", "Lcom/life/humanaction/staisport/feed/FeedbackTypicality;", "()V", "bodyParts", "", "", "getBodyParts", "()Ljava/util/List;", "originKeyPoints", "Landroid/graphics/PointF;", "getOriginKeyPoints", "setOriginKeyPoints", "(Ljava/util/List;)V", RemoteMessageConst.Notification.SOUND, "Lcom/life/humanaction/staisport/entity/BuiltinSound;", "getSound", "()Lcom/life/humanaction/staisport/entity/BuiltinSound;", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "Lcom/life/humanaction/staisport/feed/FeedbackState;", "getState", "()Lcom/life/humanaction/staisport/feed/FeedbackState;", "setState", "(Lcom/life/humanaction/staisport/feed/FeedbackState;)V", "tips", "", "getTips", "()Ljava/lang/String;", "checkTypic", "", "keyPoints", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class AbdominalJumpingTypicJumpHigh implements FeedbackTypicality {

    @NotNull
    private final BuiltinSound sound = BuiltinSound.DeepSquatJumpingHigh.INSTANCE;

    @NotNull
    private final String tips = "跳起的高度不够";

    @NotNull
    private final List<Integer> bodyParts = CollectionsKt.toList(new IntRange(10, 13));

    @NotNull
    private FeedbackState state = FeedbackState.WRONG;

    @NotNull
    private List<? extends PointF> originKeyPoints = new ArrayList();

    @Override // com.life.humanaction.staisport.feed.FeedbackTypicality
    public void checkTypic(@NotNull List<? extends PointF> keyPoints) {
        Intrinsics.checkNotNullParameter(keyPoints, "keyPoints");
        if (this.originKeyPoints.size() <= keyPoints.size()) {
            return;
        }
        List<? extends PointF> list = this.originKeyPoints;
        BodyPart bodyPart = BodyPart.LEFT_ANKLE;
        float f = list.get(bodyPart.getPosition()).y;
        List<? extends PointF> list2 = this.originKeyPoints;
        BodyPart bodyPart2 = BodyPart.LEFT_SHOULDER;
        float f2 = f - list2.get(bodyPart2.getPosition()).y;
        List<? extends PointF> list3 = this.originKeyPoints;
        BodyPart bodyPart3 = BodyPart.RIGHT_ANKLE;
        float f3 = list3.get(bodyPart3.getPosition()).y;
        List<? extends PointF> list4 = this.originKeyPoints;
        BodyPart bodyPart4 = BodyPart.RIGHT_SHOULDER;
        float f4 = f3 - list4.get(bodyPart4.getPosition()).y;
        float f5 = keyPoints.get(bodyPart.getPosition()).y - keyPoints.get(bodyPart2.getPosition()).y;
        float f6 = keyPoints.get(bodyPart3.getPosition()).y - keyPoints.get(bodyPart4.getPosition()).y;
        if (this.originKeyPoints.size() < keyPoints.size() || f2 <= f5 * 1.05d || f4 <= f6 * 1.05d || this.originKeyPoints.size() < keyPoints.size() || this.originKeyPoints.get(bodyPart2.getPosition()).y <= keyPoints.get(bodyPart2.getPosition()).y || this.originKeyPoints.get(bodyPart4.getPosition()).y <= keyPoints.get(bodyPart4.getPosition()).y) {
            setState(FeedbackState.ORDINARY);
        } else {
            setState(FeedbackState.STANDARD);
        }
    }

    @Override // com.life.humanaction.staisport.feed.FeedbackTypicality
    @NotNull
    public List<Integer> getBodyParts() {
        return this.bodyParts;
    }

    @NotNull
    public final List<PointF> getOriginKeyPoints() {
        return this.originKeyPoints;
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

    public final void setOriginKeyPoints(@NotNull List<? extends PointF> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.originKeyPoints = list;
    }

    @Override // com.life.humanaction.staisport.feed.FeedbackTypicality
    public void setState(@NotNull FeedbackState feedbackState) {
        Intrinsics.checkNotNullParameter(feedbackState, "<set-?>");
        this.state = feedbackState;
    }
}
