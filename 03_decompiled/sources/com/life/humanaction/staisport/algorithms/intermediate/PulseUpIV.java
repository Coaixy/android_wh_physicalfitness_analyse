package com.life.humanaction.staisport.algorithms.intermediate;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0014\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\u001e\u0010\u001a\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u001b\u001a\u00020\u0006H\u0016J\b\u0010\u001c\u001a\u00020\u0006H\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0016\u0010\u001f\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J\u0016\u0010 \u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002J\u0016\u0010!\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/life/humanaction/staisport/algorithms/intermediate/PulseUpIV;", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "()V", "bool1", "", "counters", "", "height", "", "isReady", "isStart", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "kneeX", "v1", "", "v2", "v3", "v4", "var_counter", "width", "checkPoseReady", "objectInfoArray", "", "Landroid/graphics/PointF;", "drawViewWidth", "drawViewHeight", "counterNow", "millsec", "getCounter", "getMis", "", "isInScreen", "nextState1", "nextState2", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class PulseUpIV implements IAlgorithm {
    private boolean bool1;
    private int counters;
    private float height;
    private int isReady;
    private float kneeX;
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

    private final boolean nextState1(List<PointF> objectInfoArray) {
        if (objectInfoArray.get(10).y > 0.0f && objectInfoArray.get(8).y > 0.0f && objectInfoArray.get(2).y > 0.0f) {
            this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
            this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
            this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
            this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
            this.v3[0] = objectInfoArray.get(8).x - objectInfoArray.get(10).x;
            this.v3[1] = objectInfoArray.get(8).y - objectInfoArray.get(10).y;
            this.v4[0] = objectInfoArray.get(12).x - objectInfoArray.get(10).x;
            this.v4[1] = objectInfoArray.get(12).y - objectInfoArray.get(10).y;
            if (AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v1, this.v2), -1.0d, -0.8d) && AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v3, this.v4), -1.0d, -0.8d)) {
                return true;
            }
            AiSDKExtKt.log("第一个 " + AiSDKExtKt.calAngle(this.v1, this.v2) + "  " + AiSDKExtKt.calAngle(this.v3, this.v4));
        }
        return false;
    }

    private final boolean nextState2(List<PointF> objectInfoArray) {
        this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
        this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
        this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
        this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
        this.v3[0] = objectInfoArray.get(8).x - objectInfoArray.get(10).x;
        this.v3[1] = objectInfoArray.get(8).y - objectInfoArray.get(10).y;
        this.v4[0] = objectInfoArray.get(12).x - objectInfoArray.get(10).x;
        this.v4[1] = objectInfoArray.get(12).y - objectInfoArray.get(10).y;
        if (AiSDKExtKt.isBetween(objectInfoArray.get(8).x, objectInfoArray.get(12).x - (this.width * 0.2d), objectInfoArray.get(12).x + (this.width * 0.2d)) && AiSDKExtKt.isBetween(objectInfoArray.get(8).y, objectInfoArray.get(12).y - (this.height * 0.2d), objectInfoArray.get(12).x + (this.height * 0.2d)) && AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v1, this.v2), 0.1d, 1.0d) && AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v3, this.v4), -1.0d, -0.8d) && objectInfoArray.get(10).y < this.kneeX + (this.width * 0.12d)) {
            return true;
        }
        AiSDKExtKt.log("第二个 " + AiSDKExtKt.calAngle(this.v1, this.v2) + "  " + AiSDKExtKt.calAngle(this.v3, this.v4));
        return false;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @NotNull
    public MonitorFrameIn checkPoseReady(@NotNull List<PointF> objectInfoArray, int drawViewWidth, int drawViewHeight) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (objectInfoArray.isEmpty()) {
            return this.isStart;
        }
        if (objectInfoArray.get(2).y <= 0.0f || objectInfoArray.get(4).y <= 0.0f || objectInfoArray.get(8).y <= 0.0f || objectInfoArray.get(10).y <= 0.0f) {
            this.isStart.setMonitorIn(false);
        } else {
            this.isStart.setMonitorIn(true);
            if (!this.isStart.getFrameIn()) {
                this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
                this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
                this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
                this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
                this.v3[0] = objectInfoArray.get(8).x - objectInfoArray.get(10).x;
                this.v3[1] = objectInfoArray.get(8).y - objectInfoArray.get(10).y;
                this.v4[0] = objectInfoArray.get(12).x - objectInfoArray.get(10).x;
                this.v4[1] = objectInfoArray.get(12).y - objectInfoArray.get(10).y;
                if (AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v1, this.v2), -1.0d, -0.8d) && AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v3, this.v4), -1.0d, -0.8d)) {
                    this.isReady++;
                } else {
                    this.isReady = 0;
                }
                if (this.isReady >= 5) {
                    this.width = drawViewWidth;
                    this.height = drawViewHeight;
                    this.kneeX = objectInfoArray.get(10).y;
                    this.isStart.setFrameIn(true);
                }
            }
        }
        return this.isStart;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public int counterNow(@NotNull List<PointF> objectInfoArray, int millsec) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (this.isStart.getFrameIn() && objectInfoArray.get(2).x > 0.0f && objectInfoArray.get(4).x > 0.0f && objectInfoArray.get(6).x > 0.0f && objectInfoArray.get(10).x > 0.0f && objectInfoArray.get(12).x > 0.0f && (nextState1(objectInfoArray) || this.bool1)) {
            this.bool1 = true;
            if (nextState2(objectInfoArray)) {
                this.bool1 = false;
                this.counters++;
                this.var_counter = 1;
                return 1;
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
    /* renamed from: getMis */
    public int[] getMisAction() {
        return new int[5];
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public boolean isInScreen(@NotNull List<PointF> objectInfoArray) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        this.isStart.setMonitorIn(objectInfoArray.get(2).y > 0.0f && objectInfoArray.get(4).y > 0.0f && objectInfoArray.get(8).y > 0.0f && objectInfoArray.get(10).y > 0.0f);
        return this.isStart.getMonitorIn();
    }
}
