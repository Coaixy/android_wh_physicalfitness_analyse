package com.life.humanaction.staisport.algorithms.intermediate;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0019\u001a\u00020\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0016J\u001e\u0010\u001f\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010 \u001a\u00020\u0006H\u0016J\b\u0010!\u001a\u00020\u0006H\u0016J\b\u0010\"\u001a\u00020\u0013H\u0016J\u0016\u0010#\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\u0016\u0010$\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/intermediate/SitAndReachIV;", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "()V", "bool1", "", "count1", "", "countB", "countS", "countW", "counters", "errornum", "height", "", "isReady", "isStart", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "knee_ankle", "misAction", "", "v1", "", "v2", "var_counter", "width", "checkPoseReady", "objectInfoArray", "", "Landroid/graphics/PointF;", "drawViewWidth", "drawViewHeight", "counterNow", "millsec", "getCounter", "getMis", "isInScreen", "nextState1", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class SitAndReachIV implements IAlgorithm {
    private final boolean bool1;
    private int count1;
    private int countB;
    private int countS;
    private int countW;
    private final int counters;
    private int errornum;
    private float height;
    private int isReady;
    private float knee_ankle;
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

    private final boolean nextState1(List<PointF> objectInfoArray) {
        if (objectInfoArray.get(6).x > 0.0f) {
            this.v1[0] = objectInfoArray.get(8).x - objectInfoArray.get(10).x;
            this.v1[1] = objectInfoArray.get(8).y - objectInfoArray.get(10).y;
            this.v2[0] = objectInfoArray.get(12).x - objectInfoArray.get(10).x;
            this.v2[1] = objectInfoArray.get(12).y - objectInfoArray.get(10).y;
            float[] fArr = {objectInfoArray.get(6).x - objectInfoArray.get(4).x, objectInfoArray.get(6).y - objectInfoArray.get(4).y};
            float[] fArr2 = {objectInfoArray.get(2).x - objectInfoArray.get(4).x, objectInfoArray.get(2).y - objectInfoArray.get(4).y};
            float[] fArr3 = {objectInfoArray.get(4).x - objectInfoArray.get(2).x, objectInfoArray.get(4).y - objectInfoArray.get(2).y};
            float[] fArr4 = {objectInfoArray.get(8).x - objectInfoArray.get(2).x, objectInfoArray.get(8).y - objectInfoArray.get(2).y};
            float[] fArr5 = {objectInfoArray.get(2).x - objectInfoArray.get(8).x, objectInfoArray.get(2).y - objectInfoArray.get(8).y};
            float[] fArr6 = {objectInfoArray.get(10).x - objectInfoArray.get(8).x, objectInfoArray.get(10).y - objectInfoArray.get(8).y};
            if (AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(fArr3, fArr4), -0.26d, 1.0d) && AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(fArr5, fArr6), 0.0d, 1.0d) && AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v1, this.v2), -1.0d, -0.9d) && AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(fArr, fArr2), -1.0d, -0.9d)) {
                return true;
            }
            AiSDKExtKt.log("第一个" + AiSDKExtKt.calAngle(fArr3, fArr4));
            AiSDKExtKt.log("第二个" + AiSDKExtKt.calAngle(fArr5, fArr6));
            AiSDKExtKt.log("第三个" + AiSDKExtKt.calAngle(this.v1, this.v2));
            AiSDKExtKt.log("第四个" + AiSDKExtKt.calAngle(fArr, fArr2));
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0150  */
    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.life.humanaction.staisport.entity.MonitorFrameIn checkPoseReady(@org.jetbrains.annotations.NotNull java.util.List<android.graphics.PointF> r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.life.humanaction.staisport.algorithms.intermediate.SitAndReachIV.checkPoseReady(java.util.List, int, int):com.life.humanaction.staisport.entity.MonitorFrameIn");
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public int counterNow(@NotNull List<PointF> objectInfoArray, int millsec) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (this.isStart.getFrameIn()) {
            if (nextState1(objectInfoArray)) {
                this.var_counter = 1;
                this.count1 = 0;
            } else {
                int i = this.count1 + 1;
                this.count1 = i;
                if (i > 10) {
                    this.var_counter = 0;
                    this.count1 = 0;
                }
            }
            this.v1[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
            this.v1[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
            this.v2[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
            this.v2[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
            if (AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v1, this.v2), -1.0d, 0.1d)) {
                int i2 = this.countB + 1;
                this.countB = i2;
                if (i2 > 10) {
                    this.misAction[0] = 1;
                }
            } else {
                this.misAction[0] = 0;
                this.countB = 0;
            }
            this.v1[0] = objectInfoArray.get(8).x - objectInfoArray.get(10).x;
            this.v1[1] = objectInfoArray.get(8).y - objectInfoArray.get(10).y;
            this.v2[0] = objectInfoArray.get(12).x - objectInfoArray.get(10).x;
            this.v2[1] = objectInfoArray.get(12).y - objectInfoArray.get(10).y;
            if (AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v1, this.v2), -0.6d, 1.0d)) {
                int i3 = this.countW + 1;
                this.countW = i3;
                if (i3 > 10) {
                    this.misAction[1] = 1;
                }
            } else {
                this.misAction[1] = 0;
                this.countW = 0;
            }
            float[] fArr = {objectInfoArray.get(6).x - objectInfoArray.get(12).x, objectInfoArray.get(6).y - objectInfoArray.get(12).y};
            float f = fArr[0];
            float f2 = fArr[1];
            if (Math.abs((float) Math.sqrt((f * f) + (f2 * f2))) > this.knee_ankle * 0.5d) {
                int i4 = this.countS + 1;
                this.countS = i4;
                if (i4 > 10) {
                    this.misAction[2] = 1;
                }
            } else {
                this.misAction[2] = 0;
                this.countS = 0;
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
