package com.life.humanaction.staisport.algorithms.primary;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010$\u001a\u00020\u00132\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007H\u0016J\u001e\u0010*\u001a\u00020\u00072\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010+\u001a\u00020\u0007H\u0016J\b\u0010,\u001a\u00020\u0007H\u0016J\b\u0010-\u001a\u00020\u0015H\u0016J&\u0010.\u001a\u00020/2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u00100\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\u001aH\u0002J\u0016\u00102\u001a\u00020\u00042\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&H\u0016J\u0016\u00103\u001a\u00020\u00042\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002J\u0016\u00104\u001a\u00020\u00042\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002J\u001e\u00105\u001a\u00020\u00042\f\u00106\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u00107\u001a\u00020\u0007H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/primary/PushUpPV;", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "()V", "bool1", "", "bool2", "count0", "", "count1", "count2", "counters", "currentTimestamp", "", "errornum", "frequency", "height", "", "isReady", "isStart", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "misAction", "", "personHeight", "personWidth", "shoulderResWrist", "v1", "", "v2", "v3", "v4", "v5", "v6", "v7", "v8", "var_counter", "width", "checkPoseReady", "objectInfoArray", "", "Landroid/graphics/PointF;", "drawViewWidth", "drawViewHeight", "counterNow", "millsec", "getCounter", "getMis", "hipCheck", "", "v1temp", "v2temp", "isInScreen", "nextState1", "nextState2", "setFeedback", "keyPoints", "index", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class PushUpPV implements IAlgorithm {
    private boolean bool1;
    private boolean bool2;
    private int count0;
    private int count1;
    private int count2;
    private int counters;
    private long currentTimestamp;
    private int errornum;
    private int frequency;
    private float height;
    private int isReady;
    private float personHeight;
    private float personWidth;
    private float shoulderResWrist;
    private int var_counter;
    private float width;

    @NotNull
    private MonitorFrameIn isStart = new MonitorFrameIn(false, false, 3, null);

    @NotNull
    private final int[] misAction = new int[5];

    @NotNull
    private final float[] v1 = new float[2];

    @NotNull
    private final float[] v2 = new float[2];

    @NotNull
    private final float[] v3 = new float[2];

    @NotNull
    private final float[] v4 = new float[2];

    @NotNull
    private final float[] v5 = new float[2];

    @NotNull
    private final float[] v6 = new float[2];

    @NotNull
    private final float[] v7 = new float[2];

    @NotNull
    private final float[] v8 = new float[2];

    private final void hipCheck(List<PointF> objectInfoArray, float[] v1temp, float[] v2temp) {
        if (!AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(v1temp, v2temp), -0.8d, 2.0d) || objectInfoArray.get(8).y <= (objectInfoArray.get(6).y - objectInfoArray.get(2).y) * 1.1d) {
            this.misAction[1] = 0;
            this.count1 = 0;
            return;
        }
        int i = this.count1 + 1;
        this.count1 = i;
        if (i > 20) {
            this.misAction[1] = 1;
            this.count1 = 0;
        }
    }

    private final boolean nextState1(List<PointF> objectInfoArray) {
        if (objectInfoArray.get(2).y > 0.0f && objectInfoArray.get(6).y > 0.0f && objectInfoArray.get(8).y > 0.0f && objectInfoArray.get(10).y > 0.0f && objectInfoArray.get(12).y > 0.0f && objectInfoArray.get(12).y > objectInfoArray.get(10).y && objectInfoArray.get(10).y > objectInfoArray.get(8).y && objectInfoArray.get(8).y > objectInfoArray.get(2).y) {
            this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
            this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
            this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
            this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
            this.v3[0] = objectInfoArray.get(8).x - objectInfoArray.get(10).x;
            this.v3[1] = objectInfoArray.get(8).y - objectInfoArray.get(10).y;
            this.v4[0] = objectInfoArray.get(12).x - objectInfoArray.get(10).x;
            this.v4[1] = objectInfoArray.get(12).y - objectInfoArray.get(10).y;
            this.v5[0] = objectInfoArray.get(9).x - objectInfoArray.get(11).x;
            this.v5[1] = objectInfoArray.get(9).y - objectInfoArray.get(11).y;
            this.v6[0] = objectInfoArray.get(13).x - objectInfoArray.get(11).x;
            this.v6[1] = objectInfoArray.get(13).y - objectInfoArray.get(11).y;
            hipCheck(objectInfoArray, this.v1, this.v2);
            if (AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v1, this.v2), -1.0d, -0.7d) && AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v3, this.v4), -1.0d, -0.7d)) {
                setFeedback(objectInfoArray, 0);
                setFeedback(objectInfoArray, 1);
                if (objectInfoArray.get(6).y - objectInfoArray.get(2).y > this.shoulderResWrist * 0.7d) {
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean nextState2(List<PointF> objectInfoArray) {
        if (objectInfoArray.get(2).y > 0.0f && objectInfoArray.get(6).y > 0.0f && objectInfoArray.get(8).y > 0.0f && objectInfoArray.get(10).y > 0.0f && objectInfoArray.get(12).y > 0.0f && objectInfoArray.get(12).y > objectInfoArray.get(10).y && objectInfoArray.get(10).y > objectInfoArray.get(8).y && objectInfoArray.get(8).y > objectInfoArray.get(2).y) {
            this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
            this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
            this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
            this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
            this.v3[0] = objectInfoArray.get(8).x - objectInfoArray.get(10).x;
            this.v3[1] = objectInfoArray.get(8).y - objectInfoArray.get(10).y;
            this.v4[0] = objectInfoArray.get(12).x - objectInfoArray.get(10).x;
            this.v4[1] = objectInfoArray.get(12).y - objectInfoArray.get(10).y;
            this.v5[0] = objectInfoArray.get(7).x - objectInfoArray.get(11).x;
            this.v5[1] = objectInfoArray.get(7).y - objectInfoArray.get(11).y;
            this.v6[0] = objectInfoArray.get(13).x - objectInfoArray.get(11).x;
            this.v6[1] = objectInfoArray.get(13).y - objectInfoArray.get(11).y;
            this.v7[0] = objectInfoArray.get(9).x - objectInfoArray.get(1).x;
            this.v7[1] = objectInfoArray.get(9).y - objectInfoArray.get(1).y;
            this.v8[0] = objectInfoArray.get(13).x - objectInfoArray.get(1).x;
            this.v8[1] = objectInfoArray.get(13).y - objectInfoArray.get(1).y;
            hipCheck(objectInfoArray, this.v1, this.v2);
            if (AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v5, this.v6), -1.0d, -0.7d) && AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v3, this.v4), -1.0d, -0.7d)) {
                setFeedback(objectInfoArray, 2);
                setFeedback(objectInfoArray, 3);
                if (Math.abs(objectInfoArray.get(6).y - objectInfoArray.get(2).y) < this.shoulderResWrist * 0.8d) {
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean setFeedback(List<PointF> keyPoints, int index) {
        if (index != 0) {
            if (index != 1) {
                if (index != 2) {
                    if (index == 3 && (keyPoints.get(6).y <= 0.0f || keyPoints.get(8).y - keyPoints.get(6).y <= (keyPoints.get(2).y - keyPoints.get(6).y) * 1.2d)) {
                        return false;
                    }
                } else if (keyPoints.get(2).y - keyPoints.get(6).y < this.shoulderResWrist * 0.8d || keyPoints.get(3).y - keyPoints.get(7).y < this.shoulderResWrist * 0.8d) {
                    return false;
                }
            } else if (keyPoints.get(6).y <= 0.0f || keyPoints.get(8).y - keyPoints.get(6).y <= (keyPoints.get(2).y - keyPoints.get(6).y) * 1.2d) {
                return false;
            }
        } else if (keyPoints.get(2).y - keyPoints.get(6).y > this.shoulderResWrist * 0.7d || keyPoints.get(3).y - keyPoints.get(5).y > this.shoulderResWrist * 0.7d) {
            return false;
        }
        return true;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @NotNull
    public MonitorFrameIn checkPoseReady(@NotNull List<PointF> objectInfoArray, int drawViewWidth, int drawViewHeight) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (objectInfoArray.isEmpty()) {
            return this.isStart;
        }
        double d = drawViewWidth;
        if (AiSDKExtKt.isBetween(objectInfoArray.get(2).x, 0.0d, d) && AiSDKExtKt.isBetween(objectInfoArray.get(4).x, 0.0d, d) && AiSDKExtKt.isBetween(objectInfoArray.get(6).x, 0.0d, d) && AiSDKExtKt.isBetween(objectInfoArray.get(8).x, 0.0d, d) && AiSDKExtKt.isBetween(objectInfoArray.get(10).x, 0.0d, d) && AiSDKExtKt.isBetween(objectInfoArray.get(12).x, 0.0d, d)) {
            this.isStart.setMonitorIn(true);
            if (!this.isStart.getFrameIn()) {
                this.personHeight = objectInfoArray.get(12).x - objectInfoArray.get(0).x;
                this.personWidth = objectInfoArray.get(6).y - objectInfoArray.get(2).y;
                if (objectInfoArray.get(12).y <= objectInfoArray.get(10).y || objectInfoArray.get(8).y >= objectInfoArray.get(10).y) {
                    this.currentTimestamp = 0L;
                } else {
                    float f = objectInfoArray.get(6).y - objectInfoArray.get(2).y;
                    float f2 = this.shoulderResWrist;
                    if (!AiSDKExtKt.isBetween(f, f2 * 0.9d, f2 * 1.1d)) {
                        this.isReady = 0;
                        this.shoulderResWrist = objectInfoArray.get(6).y - objectInfoArray.get(2).y;
                        this.currentTimestamp = 0L;
                    } else if (this.currentTimestamp == 0) {
                        this.currentTimestamp = System.currentTimeMillis();
                    }
                    if (this.currentTimestamp > 0 && System.currentTimeMillis() - this.currentTimestamp >= 1000) {
                        this.width = drawViewWidth;
                        this.height = drawViewHeight;
                        this.isStart.setFrameIn(true);
                    }
                }
            }
        } else {
            this.isStart.setFrameIn(false);
        }
        return this.isStart;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public int counterNow(@NotNull List<PointF> objectInfoArray, int millsec) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        this.personHeight = objectInfoArray.get(12).x - objectInfoArray.get(0).x;
        this.personWidth = objectInfoArray.get(6).y - objectInfoArray.get(2).y;
        if (this.isStart.getFrameIn()) {
            this.frequency++;
            if (nextState1(objectInfoArray)) {
                this.bool1 = true;
            }
            if (this.bool1 && (nextState2(objectInfoArray) || this.bool2)) {
                this.bool2 = true;
                if (nextState1(objectInfoArray)) {
                    this.bool1 = false;
                    this.bool2 = false;
                    if (this.frequency > 10) {
                        this.counters++;
                        this.var_counter = 1;
                    }
                    this.frequency = 0;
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
        if (objectInfoArray.get(2).y <= 0.0f || objectInfoArray.get(4).y <= 0.0f || objectInfoArray.get(6).y <= 0.0f || objectInfoArray.get(8).y <= 0.0f || objectInfoArray.get(10).y <= 0.0f || objectInfoArray.get(12).y <= 0.0f) {
            int i = this.errornum + 1;
            this.errornum = i;
            if (i >= 60) {
                this.isStart.setMonitorIn(true);
                this.errornum = 0;
            }
        } else {
            this.isStart.setMonitorIn(true);
            this.errornum = 0;
        }
        return this.isStart.getMonitorIn();
    }
}
