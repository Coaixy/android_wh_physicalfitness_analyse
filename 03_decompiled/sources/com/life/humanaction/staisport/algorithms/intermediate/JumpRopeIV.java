package com.life.humanaction.staisport.algorithms.intermediate;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020$2\u0006\u0010,\u001a\u00020$H\u0002J&\u0010-\u001a\u00020\u00172\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\rH\u0016J\u001e\u00103\u001a\u00020\r2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u00104\u001a\u00020\rH\u0016J\u001e\u00105\u001a\u0002062\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u00104\u001a\u00020\rH\u0002J\b\u00107\u001a\u00020\rH\u0016J\b\u00108\u001a\u00020\u001cH\u0016J\u0016\u00109\u001a\u00020\u000b2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/H\u0016J\b\u0010:\u001a\u00020\u000bH\u0002J\u0010\u0010;\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\rH\u0002R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/intermediate/JumpRopeIV;", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "()V", "allObjectInfo0", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "allObjectInfo12", "allObjectInfo2", "ankle_kneeY", "bool1", "", "counters", "", "currentTimestamp", "", "errornum", "filteredObjectInfo0", "filteredObjectInfo12", "filteredObjectInfo2", "frequency", "height", "isStart", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "knee_hipY", "lelbowY", "lshoulderY", "misAction", "", "personHeight1", "personHeight2", "refD", "relbowY", "rshoulderY", "shoulderRes", "v1", "", "v2", "v3", "v4", "var_counter", "width", "calAngle", "vect1", "vect2", "checkPoseReady", "objectInfoArray", "", "Landroid/graphics/PointF;", "drawViewWidth", "drawViewHeight", "counterNow", "millsec", "fitOrNot", "", "getCounter", "getMis", "isInScreen", "nextState1", "nextState2", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class JumpRopeIV implements IAlgorithm {
    private float ankle_kneeY;
    private boolean bool1;
    private int counters;
    private long currentTimestamp;
    private int errornum;
    private int frequency;
    private int height;
    private float knee_hipY;
    private float lelbowY;
    private float lshoulderY;
    private float personHeight1;
    private float personHeight2;
    private float refD;
    private float relbowY;
    private float rshoulderY;
    private float shoulderRes;
    private int var_counter;
    private int width;

    @NotNull
    private MonitorFrameIn isStart = new MonitorFrameIn(false, false, 3, null);

    @NotNull
    private final ArrayList<Float> allObjectInfo0 = new ArrayList<>();

    @NotNull
    private final ArrayList<Float> allObjectInfo2 = new ArrayList<>();

    @NotNull
    private final ArrayList<Float> allObjectInfo12 = new ArrayList<>();

    @NotNull
    private final ArrayList<Float> filteredObjectInfo0 = new ArrayList<>();

    @NotNull
    private final ArrayList<Float> filteredObjectInfo2 = new ArrayList<>();

    @NotNull
    private final ArrayList<Float> filteredObjectInfo12 = new ArrayList<>();

    @NotNull
    private final int[] misAction = new int[8];

    @NotNull
    private final float[] v1 = new float[2];

    @NotNull
    private final float[] v2 = new float[2];

    @NotNull
    private final float[] v3 = new float[2];

    @NotNull
    private final float[] v4 = new float[2];

    private final float calAngle(float[] vect1, float[] vect2) {
        float f = (vect2[0] * vect1[0]) + (vect2[1] * vect1[1]);
        double sqrt = Math.sqrt((r1 * r1) + (r7 * r7));
        float f2 = vect2[0];
        float f3 = vect2[1];
        return f / ((float) (sqrt * Math.sqrt((f2 * f2) + (f3 * f3))));
    }

    private final void fitOrNot(List<PointF> objectInfoArray, int millsec) {
        if (objectInfoArray.get(12).y <= 0.0f || objectInfoArray.get(13).y <= 0.0f || objectInfoArray.get(10).y <= 0.0f || objectInfoArray.get(11).y <= 0.0f) {
            return;
        }
        if (objectInfoArray.get(12).y - objectInfoArray.get(10).y < this.ankle_kneeY * 0.6d || objectInfoArray.get(13).y - objectInfoArray.get(11).y < this.ankle_kneeY * 0.6d || objectInfoArray.get(11).y - objectInfoArray.get(9).y < this.knee_hipY * 0.6d) {
            this.misAction[0] = 1;
        } else {
            this.misAction[0] = 0;
        }
        if (objectInfoArray.get(13).x - objectInfoArray.get(12).x > this.shoulderRes * 1.0d) {
            this.misAction[1] = 1;
        } else {
            this.misAction[1] = 0;
        }
        this.v1[0] = objectInfoArray.get(4).x - objectInfoArray.get(2).x;
        this.v1[1] = objectInfoArray.get(4).y - objectInfoArray.get(2).y;
        this.v2[0] = objectInfoArray.get(5).x - objectInfoArray.get(2).x;
        this.v2[1] = objectInfoArray.get(5).y - objectInfoArray.get(2).y;
        this.v3[0] = objectInfoArray.get(5).x - objectInfoArray.get(3).x;
        this.v3[1] = objectInfoArray.get(5).y - objectInfoArray.get(3).y;
        this.v4[0] = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
        this.v4[1] = objectInfoArray.get(2).y - objectInfoArray.get(3).y;
        if (AiSDKExtKt.isBetween(calAngle(this.v1, this.v2), -1.0d, -0.866d) || AiSDKExtKt.isBetween(calAngle(this.v3, this.v4), -1.0d, -0.866d)) {
            this.misAction[2] = 1;
        } else {
            this.misAction[2] = 0;
        }
        int size = this.filteredObjectInfo2.size();
        if (millsec != 0) {
            if (this.filteredObjectInfo12.get(size - 1).floatValue() > this.filteredObjectInfo12.get(size - 2).doubleValue() + (((this.refD * 0.17d) * millsec) / 20)) {
                this.misAction[3] = 1;
            } else {
                this.misAction[3] = 0;
            }
        }
    }

    private final boolean nextState1() {
        int size = this.filteredObjectInfo0.size();
        int i = size - 1;
        int i2 = size - 2;
        return ((double) this.filteredObjectInfo0.get(i).floatValue()) > this.filteredObjectInfo0.get(i2).doubleValue() + (((double) this.refD) * 0.02d) && ((double) this.filteredObjectInfo2.get(i).floatValue()) > this.filteredObjectInfo2.get(i2).doubleValue() + (((double) this.refD) * 0.02d);
    }

    private final boolean nextState2(int millsec) {
        int size = this.filteredObjectInfo0.size();
        int i = size - 1;
        int i2 = size - 2;
        return this.filteredObjectInfo0.get(i).doubleValue() + (((double) this.refD) * 0.03d) < ((double) this.filteredObjectInfo0.get(i2).floatValue()) && this.filteredObjectInfo2.get(i).doubleValue() + (((double) this.refD) * 0.03d) < ((double) this.filteredObjectInfo2.get(i2).floatValue());
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @NotNull
    public MonitorFrameIn checkPoseReady(@NotNull List<PointF> objectInfoArray, int drawViewWidth, int drawViewHeight) {
        long j;
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (objectInfoArray.isEmpty()) {
            return this.isStart;
        }
        if (objectInfoArray.get(1).y <= 0.0f || objectInfoArray.get(2).y <= 0.0f || objectInfoArray.get(3).y <= 0.0f || objectInfoArray.get(4).y <= 0.0f || objectInfoArray.get(5).y <= 0.0f || objectInfoArray.get(10).y <= 0.0f || objectInfoArray.get(11).y <= 0.0f) {
            this.isStart.setMonitorIn(false);
        } else {
            this.isStart.setMonitorIn(true);
            if (!this.isStart.getFrameIn()) {
                if (objectInfoArray.get(1).x <= 0.0f || objectInfoArray.get(2).x <= 0.0f || objectInfoArray.get(3).x <= 0.0f || objectInfoArray.get(4).x <= 0.0f || objectInfoArray.get(5).x <= 0.0f || objectInfoArray.get(10).x <= 0.0f || objectInfoArray.get(11).x <= 0.0f) {
                    j = 0;
                    this.currentTimestamp = 0L;
                } else {
                    this.personHeight1 = objectInfoArray.get(12).y - objectInfoArray.get(1).y;
                    this.personHeight2 = objectInfoArray.get(13).y - objectInfoArray.get(1).y;
                    this.shoulderRes = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
                    float f = drawViewHeight;
                    if (AiSDKExtKt.isBetween(this.personHeight1 / f, 0.3d, 0.85d) && AiSDKExtKt.isBetween(this.personHeight2 / f, 0.3d, 0.85d) && AiSDKExtKt.isBetween(this.shoulderRes / drawViewWidth, 0.15d, 0.85d) && objectInfoArray.get(3).x > objectInfoArray.get(2).x && objectInfoArray.get(6).y > objectInfoArray.get(2).y && objectInfoArray.get(7).y > objectInfoArray.get(3).y) {
                        float f2 = objectInfoArray.get(5).y;
                        float f3 = this.lelbowY;
                        if (AiSDKExtKt.isBetween(f2, f3 * 0.8d, f3 * 1.2d)) {
                            float f4 = objectInfoArray.get(6).y;
                            float f5 = this.relbowY;
                            if (AiSDKExtKt.isBetween(f4, f5 * 0.8d, f5 * 1.2d)) {
                                float f6 = objectInfoArray.get(2).y;
                                float f7 = this.lshoulderY;
                                if (AiSDKExtKt.isBetween(f6, f7 * 0.8d, f7 * 1.2d)) {
                                    float f8 = objectInfoArray.get(3).y;
                                    float f9 = this.lshoulderY;
                                    if (AiSDKExtKt.isBetween(f8, f9 * 0.8d, f9 * 1.2d)) {
                                        float f10 = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
                                        float f11 = this.shoulderRes;
                                        if (AiSDKExtKt.isBetween(f10, f11 * 0.8d, f11 * 1.2d)) {
                                            double d = drawViewWidth;
                                            if (AiSDKExtKt.isBetween(objectInfoArray.get(7).x - objectInfoArray.get(6).x, 0.2d * d, d)) {
                                                if (this.currentTimestamp == 0) {
                                                    this.currentTimestamp = System.currentTimeMillis();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        this.lelbowY = objectInfoArray.get(5).y;
                        this.relbowY = objectInfoArray.get(6).y;
                        this.lshoulderY = objectInfoArray.get(2).y;
                        this.rshoulderY = objectInfoArray.get(3).y;
                        this.shoulderRes = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
                        this.ankle_kneeY = objectInfoArray.get(12).y - objectInfoArray.get(10).y;
                        this.knee_hipY = objectInfoArray.get(13).y - objectInfoArray.get(11).y;
                        j = 0;
                        this.currentTimestamp = 0L;
                    }
                    j = 0;
                }
                if (this.currentTimestamp > j && System.currentTimeMillis() - this.currentTimestamp >= 1000) {
                    this.width = drawViewWidth;
                    this.height = drawViewHeight;
                    this.isStart.setFrameIn(true);
                }
            }
        }
        return this.isStart;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public int counterNow(@NotNull List<PointF> objectInfoArray, int millsec) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (objectInfoArray.isEmpty()) {
            return 0;
        }
        this.personHeight1 = objectInfoArray.get(10).y - objectInfoArray.get(0).y;
        this.personHeight2 = objectInfoArray.get(11).y - objectInfoArray.get(0).y;
        this.shoulderRes = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
        if (this.isStart.getFrameIn() && AiSDKExtKt.isBetween(objectInfoArray.get(5).x, 0.0d, this.width) && AiSDKExtKt.isBetween(objectInfoArray.get(6).x, 0.0d, this.width) && AiSDKExtKt.isBetween(objectInfoArray.get(2).x, 0.0d, this.width) && AiSDKExtKt.isBetween(objectInfoArray.get(3).x, 0.0d, this.width) && AiSDKExtKt.isBetween(objectInfoArray.get(1).x, 0.0d, this.width)) {
            this.allObjectInfo0.add(Float.valueOf(objectInfoArray.get(0).y));
            this.allObjectInfo2.add(Float.valueOf(objectInfoArray.get(2).y));
            this.allObjectInfo12.add(Float.valueOf(objectInfoArray.get(12).y));
            if (this.allObjectInfo0.size() >= 3) {
                AiSDKExtKt.filter(this.allObjectInfo0, this.filteredObjectInfo0, 2.0f, 1.0f, 0.0f);
                AiSDKExtKt.filter(this.allObjectInfo2, this.filteredObjectInfo2, 2.0f, 1.0f, 0.0f);
                AiSDKExtKt.filter(this.allObjectInfo12, this.filteredObjectInfo12, 2.0f, 1.0f, 0.0f);
                if (this.filteredObjectInfo0.size() >= 2) {
                    if (objectInfoArray.get(3).x - objectInfoArray.get(2).x > 120.0f) {
                        this.refD = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
                    }
                    this.shoulderRes = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
                    if (AiSDKExtKt.isBetween(this.personHeight1 / this.height, 0.3d, 0.85d) && AiSDKExtKt.isBetween(this.personHeight2 / this.height, 0.3d, 0.85d) && AiSDKExtKt.isBetween(this.refD / this.width, 0.15d, 0.85d)) {
                        fitOrNot(objectInfoArray, millsec);
                    }
                    if (nextState2(millsec) || this.bool1) {
                        this.bool1 = true;
                        this.frequency++;
                        if (nextState1()) {
                            this.bool1 = false;
                            if (this.frequency < 15 && (objectInfoArray.get(6).x < objectInfoArray.get(4).x + (this.shoulderRes * 0.1d) || objectInfoArray.get(7).x > objectInfoArray.get(5).x - (this.shoulderRes * 0.1d))) {
                                this.var_counter = 1;
                                this.counters++;
                                this.misAction[7] = this.frequency;
                                this.frequency = 0;
                                return 1;
                            }
                            this.frequency = 0;
                        }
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
        if (objectInfoArray.get(0).y <= 0.0f || objectInfoArray.get(2).y <= 0.0f || objectInfoArray.get(3).y <= 0.0f || objectInfoArray.get(4).y <= 0.0f || objectInfoArray.get(5).y <= 0.0f || objectInfoArray.get(10).y <= 0.0f || objectInfoArray.get(11).y <= 0.0f) {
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
