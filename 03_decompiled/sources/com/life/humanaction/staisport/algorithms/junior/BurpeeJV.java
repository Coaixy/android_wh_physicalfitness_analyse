package com.life.humanaction.staisport.algorithms.junior;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0013\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0016J\u001e\u0010\u0019\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u001a\u001a\u00020\u0006H\u0016J\b\u0010\u001b\u001a\u00020\u0006H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0016\u0010\u001e\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J\u0016\u0010\u001f\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J\u0016\u0010 \u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/junior/BurpeeJV;", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "()V", "bool1", "", "counters", "", "height", "", "isReady", "isStart", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "v1", "", "v2", "v3", "v4", "var_counter", "width", "checkPoseReady", "objectInfoArray", "", "Landroid/graphics/PointF;", "drawViewWidth", "drawViewHeight", "counterNow", "millsec", "getCounter", "getMis", "", "isInScreen", "nextState1", "nextState2", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class BurpeeJV implements IAlgorithm {
    private boolean bool1;
    private int counters;
    private float height;
    private int isReady;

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
    private int var_counter;
    private float width;

    private final boolean nextState1(List<PointF> objectInfoArray) {
        if (objectInfoArray.get(2).y > 0.0f && objectInfoArray.get(4).y > 0.0f && objectInfoArray.get(8).y > 0.0f && objectInfoArray.get(10).y > 0.0f && objectInfoArray.get(12).y > 0.0f && objectInfoArray.get(0).y > this.height * 0.4d && objectInfoArray.get(8).y > this.height * 0.5d && objectInfoArray.get(12).y > objectInfoArray.get(10).y && objectInfoArray.get(10).y > objectInfoArray.get(8).y && objectInfoArray.get(8).y > objectInfoArray.get(2).y) {
            this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
            this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
            this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
            this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
            this.v3[0] = objectInfoArray.get(8).x - objectInfoArray.get(10).x;
            this.v3[1] = objectInfoArray.get(8).y - objectInfoArray.get(10).y;
            this.v4[0] = objectInfoArray.get(12).x - objectInfoArray.get(10).x;
            this.v4[1] = objectInfoArray.get(12).y - objectInfoArray.get(10).y;
            if (AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v1, this.v2), -1.0d, -0.75d) && AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v3, this.v4), -1.0d, -0.75d)) {
                return true;
            }
        }
        return false;
    }

    private final boolean nextState2(List<PointF> objectInfoArray) {
        if (objectInfoArray.get(2).y > 0.0f && objectInfoArray.get(4).y > 0.0f && objectInfoArray.get(8).y > 0.0f && objectInfoArray.get(10).y > 0.0f && objectInfoArray.get(12).y > 0.0f && objectInfoArray.get(0).y < this.height * 0.5d && AiSDKExtKt.isBetween((float) Math.sqrt(Math.pow(objectInfoArray.get(6).y - objectInfoArray.get(7).y, 2.0d) + Math.pow(objectInfoArray.get(6).x - objectInfoArray.get(7).x, 2.0d)), 0.0d, this.width * 0.08d) && objectInfoArray.get(6).y < objectInfoArray.get(0).y) {
            this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
            this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
            this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
            this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
            this.v3[0] = objectInfoArray.get(8).x - objectInfoArray.get(10).x;
            this.v3[1] = objectInfoArray.get(8).y - objectInfoArray.get(10).y;
            this.v4[0] = objectInfoArray.get(12).x - objectInfoArray.get(10).x;
            this.v4[1] = objectInfoArray.get(12).y - objectInfoArray.get(10).y;
            if (AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v1, this.v2), -1.0d, -0.75d) && AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v3, this.v4), -1.0d, -0.75d)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @NotNull
    public MonitorFrameIn checkPoseReady(@NotNull List<PointF> objectInfoArray, int drawViewWidth, int drawViewHeight) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (objectInfoArray.get(2).y <= 0.0f || objectInfoArray.get(6).y <= 0.0f || objectInfoArray.get(8).y <= 0.0f || objectInfoArray.get(10).y <= 0.0f) {
            this.isStart.setMonitorIn(false);
        } else {
            this.isStart.setMonitorIn(true);
            if (!this.isStart.getFrameIn()) {
                if (objectInfoArray.get(2).y <= objectInfoArray.get(0).y || objectInfoArray.get(4).y <= objectInfoArray.get(2).y || objectInfoArray.get(6).y <= objectInfoArray.get(4).y || objectInfoArray.get(8).y <= objectInfoArray.get(4).y || objectInfoArray.get(10).y <= objectInfoArray.get(8).y || objectInfoArray.get(12).y <= objectInfoArray.get(10).y || objectInfoArray.get(0).y >= drawViewHeight * 0.5d) {
                    this.isReady = 0;
                } else {
                    this.isReady++;
                }
                if (this.isReady >= 5) {
                    this.isStart.setFrameIn(true);
                    this.width = drawViewWidth;
                    this.height = drawViewHeight;
                }
            }
        }
        return this.isStart;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public int counterNow(@NotNull List<PointF> objectInfoArray, int millsec) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (this.isStart.getFrameIn() && objectInfoArray.get(2).y > 0.0f && objectInfoArray.get(8).y > 0.0f && objectInfoArray.get(10).y > 0.0f && objectInfoArray.get(0).y > 0.0f && (nextState1(objectInfoArray) || this.bool1)) {
            this.bool1 = true;
            if (nextState2(objectInfoArray)) {
                this.bool1 = false;
                this.var_counter = 1;
                this.counters++;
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
