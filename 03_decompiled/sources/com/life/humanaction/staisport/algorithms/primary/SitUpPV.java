package com.life.humanaction.staisport.algorithms.primary;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u001cH\u0002J(\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u000fH\u0002J&\u0010,\u001a\u00020\u00122\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006H\u0016J\u001e\u00102\u001a\u00020\u00062\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u00103\u001a\u00020\u0006H\u0016J\u0016\u00104\u001a\u0002052\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.H\u0002J\b\u00106\u001a\u00020\u0006H\u0016J\b\u00107\u001a\u00020\u0017H\u0016J\u0016\u00108\u001a\u00020\u00042\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.H\u0016J\u0016\u00109\u001a\u00020\u00042\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.H\u0002J\u0016\u0010:\u001a\u00020\u00042\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/primary/SitUpPV;", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "()V", "bool1", "", "count0", "", "count1", "count11", "count2", "counters", "currentTimestamp", "", "errornum", "height", "", "hipShoulderRes", "isStart", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "kneeHipResX", "kneeX", "lshoulderY", "misAction", "", "personHeight", "personWidth", "shoulderX", "v1", "", "v2", "v3", "v4", "v5", "v6", "var_counter", "width", "calAngle", "vect1", "vect2", "calDistance", "keypoint1X", "keypoints2X", "keypoints1Y", "keypoints2Y", "checkPoseReady", "objectInfoArray", "", "Landroid/graphics/PointF;", "drawViewWidth", "drawViewHeight", "counterNow", "millsec", "fitOrNot", "", "getCounter", "getMis", "isInScreen", "nextState1", "nextState2", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class SitUpPV implements IAlgorithm {
    private boolean bool1;
    private int count0;
    private int count1;
    private int count11;
    private int count2;
    private int counters;
    private long currentTimestamp;
    private int errornum;
    private float height;
    private float hipShoulderRes;
    private float kneeHipResX;
    private float kneeX;
    private float lshoulderY;
    private float personHeight;
    private float personWidth;
    private float shoulderX;
    private int var_counter;
    private float width;

    @NotNull
    private MonitorFrameIn isStart = new MonitorFrameIn(false, false, 3, null);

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
    private final int[] misAction = new int[6];

    private final float calAngle(float[] vect1, float[] vect2) {
        float f = (vect2[0] * vect1[0]) + (vect2[1] * vect1[1]);
        double sqrt = Math.sqrt((r1 * r1) + (r7 * r7));
        float f2 = vect2[0];
        float f3 = vect2[1];
        return f / ((float) (sqrt * Math.sqrt((f2 * f2) + (f3 * f3))));
    }

    private final float calDistance(float keypoint1X, float keypoints2X, float keypoints1Y, float keypoints2Y) {
        return (float) Math.sqrt(Math.pow(keypoint1X - keypoints2X, 2.0d) + Math.pow(keypoints1Y - keypoints2Y, 2.0d));
    }

    private final void fitOrNot(List<PointF> objectInfoArray) {
        this.v3[0] = objectInfoArray.get(8).x - objectInfoArray.get(10).x;
        this.v3[1] = objectInfoArray.get(8).y - objectInfoArray.get(10).y;
        this.v4[0] = objectInfoArray.get(12).x - objectInfoArray.get(10).x;
        this.v4[1] = objectInfoArray.get(12).y - objectInfoArray.get(10).y;
        if (AiSDKExtKt.isBetween(calAngle(this.v3, this.v4), -2.0d, -0.2d)) {
            int i = this.count1 + 1;
            this.count1 = i;
            if (i > 10) {
                this.misAction[1] = 1;
            }
        } else {
            this.misAction[1] = 0;
            this.count1 = 0;
        }
        if (AiSDKExtKt.isBetween(calAngle(this.v3, this.v4), 0.6d, 2.0d)) {
            int i2 = this.count11 + 1;
            this.count11 = i2;
            if (i2 > 10) {
                this.misAction[3] = 1;
            }
        } else {
            this.misAction[3] = 0;
            this.count11 = 0;
        }
        if (objectInfoArray.get(8).x - this.shoulderX <= this.kneeHipResX * 0.3d) {
            this.misAction[2] = 0;
            this.count2 = 0;
            return;
        }
        int i3 = this.count2 + 1;
        this.count2 = i3;
        if (i3 > 10) {
            this.misAction[2] = 1;
        }
    }

    private final boolean nextState1(List<PointF> objectInfoArray) {
        if (objectInfoArray.get(10).y <= 0.0f || objectInfoArray.get(8).y <= 0.0f || objectInfoArray.get(2).y <= 0.0f) {
            return false;
        }
        this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
        this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
        this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
        this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
        return AiSDKExtKt.isBetween(calAngle(this.v1, this.v2), -1.0d, -0.6d);
    }

    private final boolean nextState2(List<PointF> objectInfoArray) {
        if (!AiSDKExtKt.isBetween(objectInfoArray.get(0).x, 0.0d, this.width) || !AiSDKExtKt.isBetween(objectInfoArray.get(6).x, 0.0d, this.width)) {
            int i = this.count0 + 1;
            this.count0 = i;
            if (i > 20) {
                this.misAction[0] = 1;
                this.count0 = 0;
            }
        } else if (AiSDKExtKt.isBetween(calDistance(objectInfoArray.get(6).x, objectInfoArray.get(0).x, objectInfoArray.get(6).y, objectInfoArray.get(0).y), 0.0d, this.hipShoulderRes * 0.4d)) {
            this.misAction[0] = 0;
        }
        if (objectInfoArray.get(10).y <= 0.0f || objectInfoArray.get(8).y <= 0.0f || objectInfoArray.get(2).y <= 0.0f) {
            return false;
        }
        this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
        this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
        this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
        this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
        return AiSDKExtKt.isBetween(calAngle(this.v1, this.v2), -0.56d, 0.0d);
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @NotNull
    public MonitorFrameIn checkPoseReady(@NotNull List<PointF> objectInfoArray, int drawViewWidth, int drawViewHeight) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (objectInfoArray.isEmpty()) {
            return this.isStart;
        }
        double d = drawViewWidth;
        if (AiSDKExtKt.isBetween(objectInfoArray.get(2).x, 0.0d, d) && AiSDKExtKt.isBetween(objectInfoArray.get(8).x, 0.0d, d) && AiSDKExtKt.isBetween(objectInfoArray.get(12).x, 0.0d, d)) {
            this.isStart.setMonitorIn(true);
            if (!this.isStart.getFrameIn()) {
                this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
                this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
                this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
                this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
                this.personHeight = objectInfoArray.get(10).x - objectInfoArray.get(0).x;
                this.personWidth = objectInfoArray.get(2).y - objectInfoArray.get(10).y;
                if (AiSDKExtKt.isBetween(calAngle(this.v1, this.v2), -1.0d, 1.0d) && objectInfoArray.get(8).y > objectInfoArray.get(10).y) {
                    float f = objectInfoArray.get(2).y;
                    float f2 = this.lshoulderY;
                    if (AiSDKExtKt.isBetween(f, f2 * 0.8d, f2 * 1.2d)) {
                        if (this.currentTimestamp == 0) {
                            this.currentTimestamp = System.currentTimeMillis();
                        }
                        if (this.currentTimestamp > 0 && System.currentTimeMillis() - this.currentTimestamp >= 1000) {
                            this.isStart.setMonitorIn(true);
                            this.width = drawViewHeight;
                            this.height = drawViewWidth;
                            this.hipShoulderRes = objectInfoArray.get(8).y - objectInfoArray.get(2).y;
                            this.kneeHipResX = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
                            this.shoulderX = objectInfoArray.get(2).x;
                            this.lshoulderY = objectInfoArray.get(2).y;
                            this.kneeX = objectInfoArray.get(10).y;
                            this.isStart.setFrameIn(true);
                        }
                    }
                }
                this.currentTimestamp = 0L;
                this.hipShoulderRes = objectInfoArray.get(8).y - objectInfoArray.get(2).y;
                this.kneeHipResX = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
                this.lshoulderY = objectInfoArray.get(2).y;
                if (this.currentTimestamp > 0) {
                    this.isStart.setMonitorIn(true);
                    this.width = drawViewHeight;
                    this.height = drawViewWidth;
                    this.hipShoulderRes = objectInfoArray.get(8).y - objectInfoArray.get(2).y;
                    this.kneeHipResX = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
                    this.shoulderX = objectInfoArray.get(2).x;
                    this.lshoulderY = objectInfoArray.get(2).y;
                    this.kneeX = objectInfoArray.get(10).y;
                    this.isStart.setFrameIn(true);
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
        if (objectInfoArray.isEmpty()) {
            return this.var_counter;
        }
        this.personWidth = objectInfoArray.get(8).y - objectInfoArray.get(10).y;
        if (this.isStart.getFrameIn() && AiSDKExtKt.isBetween(this.personWidth / this.width, 0.15d, 0.85d) && objectInfoArray.get(10).y < objectInfoArray.get(8).y) {
            float f = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
            float f2 = this.width;
            if (AiSDKExtKt.isBetween(f, f2 * 0.15d, f2 * 0.4d)) {
                if (objectInfoArray.get(0).x > 0.0f && objectInfoArray.get(6).x > 0.0f && objectInfoArray.get(8).x > 0.0f && objectInfoArray.get(10).x > 0.0f && objectInfoArray.get(12).x > 0.0f) {
                    fitOrNot(objectInfoArray);
                }
                if (nextState1(objectInfoArray) || this.bool1) {
                    this.bool1 = true;
                    this.kneeX = objectInfoArray.get(10).y;
                    if (nextState2(objectInfoArray)) {
                        this.var_counter = 1;
                        this.bool1 = false;
                        this.counters++;
                        return 1;
                    }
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
