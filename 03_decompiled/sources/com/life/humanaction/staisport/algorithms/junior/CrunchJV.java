package com.life.humanaction.staisport.algorithms.junior;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0002J&\u0010\u001e\u001a\u00020\u000f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\bH\u0016J\u001e\u0010$\u001a\u00020\b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010%\u001a\u00020\bH\u0016J\b\u0010&\u001a\u00020\bH\u0016J\b\u0010'\u001a\u00020\u0011H\u0016J\u0016\u0010(\u001a\u00020\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0016J\u0016\u0010)\u001a\u00020\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\u0016\u0010*\u001a\u00020\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/junior/CrunchJV;", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "()V", "bool1", "", "cos1", "", "counters", "", "errornum", "frequency", "height", "hipShoulderRes", "isReady", "isStart", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "misAction", "", "ratio1", "upperbody", "v1", "", "v2", "var_counter", "width", "calDistance", "keypoint1X", "keypoints2X", "keypoints1Y", "keypoints2Y", "checkPoseReady", "objectInfoArray", "", "Landroid/graphics/PointF;", "drawViewWidth", "drawViewHeight", "counterNow", "millsec", "getCounter", "getMis", "isInScreen", "nextState1", "nextState2", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class CrunchJV implements IAlgorithm {
    private boolean bool1;
    private float cos1;
    private int counters;
    private int errornum;
    private int frequency;
    private float height;
    private float hipShoulderRes;
    private int isReady;
    private float ratio1;
    private float upperbody;
    private int var_counter;
    private float width;

    @NotNull
    private MonitorFrameIn isStart = new MonitorFrameIn(false, false, 3, null);

    @NotNull
    private final float[] v1 = new float[2];

    @NotNull
    private final float[] v2 = new float[2];

    @NotNull
    private final int[] misAction = new int[5];

    private final float calDistance(float keypoint1X, float keypoints2X, float keypoints1Y, float keypoints2Y) {
        return (float) Math.sqrt(Math.pow(keypoint1X - keypoints2X, 2.0d) + Math.pow(keypoints1Y - keypoints2Y, 2.0d));
    }

    private final boolean nextState1(List<PointF> objectInfoArray) {
        if (objectInfoArray.get(10).y > 0.0f && objectInfoArray.get(8).y > 0.0f && objectInfoArray.get(2).y > 0.0f) {
            this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
            this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
            this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
            this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
            if (AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v1, this.v2), -1.0d, -0.7d)) {
                return true;
            }
            AiSDKExtKt.log("第一" + AiSDKExtKt.calAngle(this.v1, this.v2));
        }
        return false;
    }

    private final boolean nextState2(List<PointF> objectInfoArray) {
        if (objectInfoArray.get(10).y > 0.0f && objectInfoArray.get(8).y > 0.0f && objectInfoArray.get(2).y > 0.0f) {
            this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
            this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
            this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
            this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
            if (AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v1, this.v2), -0.56d, 0.0d)) {
                return true;
            }
            AiSDKExtKt.log("第二" + AiSDKExtKt.calAngle(this.v1, this.v2));
        }
        return false;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @NotNull
    public MonitorFrameIn checkPoseReady(@NotNull List<PointF> objectInfoArray, int drawViewWidth, int drawViewHeight) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (objectInfoArray.isEmpty()) {
            return this.isStart;
        }
        if (objectInfoArray.get(2).x <= 0.0f || objectInfoArray.get(8).x <= 0.0f || objectInfoArray.get(8).y <= 0.0f || objectInfoArray.get(10).x <= 0.0f) {
            this.isStart.setMonitorIn(false);
        } else {
            this.isStart.setMonitorIn(true);
            if (!this.isStart.getFrameIn()) {
                this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
                this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
                this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
                this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
                if (!AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v1, this.v2), -1.0d, 1.0d) || objectInfoArray.get(8).y <= objectInfoArray.get(10).y) {
                    this.isReady = 0;
                    this.ratio1 = (objectInfoArray.get(10).x - objectInfoArray.get(2).x) / (objectInfoArray.get(10).y - objectInfoArray.get(2).y);
                } else {
                    this.isReady++;
                }
                if (this.isReady >= 5) {
                    this.ratio1 = (objectInfoArray.get(10).x - objectInfoArray.get(2).x) / (objectInfoArray.get(10).y - objectInfoArray.get(2).y);
                    this.cos1 = AiSDKExtKt.calAngle(this.v1, this.v2);
                    this.width = drawViewWidth;
                    this.height = drawViewHeight;
                    this.upperbody = objectInfoArray.get(8).x - objectInfoArray.get(2).x;
                    this.hipShoulderRes = objectInfoArray.get(8).y - objectInfoArray.get(2).y;
                    this.isStart.setFrameIn(true);
                }
            }
        }
        return this.isStart;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public int counterNow(@NotNull List<PointF> objectInfoArray, int millsec) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (this.isStart.getFrameIn() && objectInfoArray.get(2).y > 0.0f && objectInfoArray.get(10).y < objectInfoArray.get(8).y) {
            this.frequency++;
            float f = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
            float f2 = this.width;
            if (AiSDKExtKt.isBetween(f, f2 * 0.15d, f2 * 0.4d) && (nextState1(objectInfoArray) || this.bool1)) {
                this.bool1 = true;
                if (nextState2(objectInfoArray)) {
                    this.bool1 = false;
                    if (this.frequency > 10) {
                        this.var_counter = 1;
                        this.counters++;
                    }
                    return this.var_counter;
                }
            }
        }
        this.var_counter = 0;
        return 0;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    /* renamed from: getCounter, reason: from getter */
    public int getCounters() {
        return this.counters;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @NotNull
    /* renamed from: getMis, reason: from getter */
    public int[] getMisAction() {
        return this.misAction;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public boolean isInScreen(@NotNull List<PointF> objectInfoArray) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (objectInfoArray.get(0).y <= 0.0f || objectInfoArray.get(2).y <= 0.0f || objectInfoArray.get(3).y <= 0.0f) {
            int i = this.errornum + 1;
            this.errornum = i;
            if (i >= 60) {
                this.isStart.setMonitorIn(false);
                this.errornum = 0;
            }
        } else {
            this.isStart.setMonitorIn(true);
            this.errornum = 0;
        }
        return this.isStart.getMonitorIn();
    }
}
