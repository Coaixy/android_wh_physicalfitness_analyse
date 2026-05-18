package com.life.humanaction.staisport.algorithms.junior;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u001d\u001a\u00020\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H\u0016J\u001e\u0010#\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010$\u001a\u00020\u0006H\u0016J\b\u0010%\u001a\u00020\u0006H\u0016J\b\u0010&\u001a\u00020\u0010H\u0016J\u0016\u0010'\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016J\u0016\u0010(\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/junior/PlankJV;", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "()V", "bool1", "", "counters", "", "errornum", "height", "", "hip_elbow", "isReady", "isStart", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "knee_elbow", "misAction", "", "ratio1", "shoulder_elbow", "upperbody", "v1", "", "v2", "v3", "v4", "v5", "v6", "var_counter", "width", "checkPoseReady", "objectInfoArray", "", "Landroid/graphics/PointF;", "drawViewWidth", "drawViewHeight", "counterNow", "millsec", "getCounter", "getMis", "isInScreen", "nextState1", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class PlankJV implements IAlgorithm {
    private final boolean bool1;
    private final int counters;
    private int errornum;
    private float height;
    private float hip_elbow;
    private int isReady;
    private float knee_elbow;
    private final float ratio1;
    private float shoulder_elbow;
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
    private final float[] v3 = new float[2];

    @NotNull
    private final float[] v4 = new float[2];

    @NotNull
    private final float[] v5 = new float[2];

    @NotNull
    private final float[] v6 = new float[2];

    @NotNull
    private final int[] misAction = new int[5];

    private final boolean nextState1(List<PointF> objectInfoArray) {
        if (AiSDKExtKt.isBetween(objectInfoArray.get(10).x, 0.0d, this.width) && AiSDKExtKt.isBetween(objectInfoArray.get(8).x, 0.0d, this.width) && AiSDKExtKt.isBetween(objectInfoArray.get(2).x, 0.0d, this.width) && AiSDKExtKt.isBetween(objectInfoArray.get(12).x, 0.0d, this.width) && AiSDKExtKt.isBetween(objectInfoArray.get(4).x, 0.0d, this.width)) {
            this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
            this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
            this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
            this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
            this.v3[0] = objectInfoArray.get(8).x - objectInfoArray.get(10).x;
            this.v3[1] = objectInfoArray.get(8).y - objectInfoArray.get(10).y;
            this.v4[0] = objectInfoArray.get(12).x - objectInfoArray.get(10).x;
            this.v4[1] = objectInfoArray.get(12).y - objectInfoArray.get(10).y;
            this.v5[0] = objectInfoArray.get(2).x - objectInfoArray.get(4).x;
            this.v5[1] = objectInfoArray.get(2).y - objectInfoArray.get(4).y;
            this.v6[0] = objectInfoArray.get(8).x - objectInfoArray.get(4).x;
            this.v6[1] = objectInfoArray.get(8).y - objectInfoArray.get(4).y;
            if (AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v1, this.v2), -1.0d, -0.75d) && AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v3, this.v4), -1.0d, -0.75d) && AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v5, this.v6), 0.0d, 0.6d)) {
                float f = objectInfoArray.get(6).y - objectInfoArray.get(2).y;
                float f2 = this.width;
                if (AiSDKExtKt.isBetween(f, f2 * 0.05d, f2 * 0.8d)) {
                    float f3 = objectInfoArray.get(6).y - objectInfoArray.get(8).y;
                    float f4 = this.width;
                    if (AiSDKExtKt.isBetween(f3, f4 * 0.05d, f4 * 0.8d)) {
                        float f5 = objectInfoArray.get(6).y - objectInfoArray.get(10).y;
                        float f6 = this.width;
                        if (AiSDKExtKt.isBetween(f5, f6 * 0.05d, f6 * 0.8d) && objectInfoArray.get(8).y < objectInfoArray.get(12).y) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x019c  */
    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.life.humanaction.staisport.entity.MonitorFrameIn checkPoseReady(@org.jetbrains.annotations.NotNull java.util.List<android.graphics.PointF> r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.life.humanaction.staisport.algorithms.junior.PlankJV.checkPoseReady(java.util.List, int, int):com.life.humanaction.staisport.entity.MonitorFrameIn");
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public int counterNow(@NotNull List<PointF> objectInfoArray, int millsec) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (this.isStart.getFrameIn()) {
            if (nextState1(objectInfoArray)) {
                this.var_counter = 1;
            } else {
                this.var_counter = 0;
            }
        }
        return this.var_counter;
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
