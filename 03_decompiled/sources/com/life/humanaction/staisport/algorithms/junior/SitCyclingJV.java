package com.life.humanaction.staisport.algorithms.junior;

import android.graphics.PointF;
import com.hihonor.adsdk.base.g.j.e.a;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u001d\u001a\u00020\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0007H\u0016J\u001e\u0010#\u001a\u00020\u00072\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010$\u001a\u00020\u0007H\u0016J\b\u0010%\u001a\u00020\u0007H\u0016J\b\u0010&\u001a\u00020'H\u0016J\u0016\u0010(\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016J\u0016\u0010)\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u0016\u0010*\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u0016\u0010+\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u0016\u0010,\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u0016\u0010-\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u0016\u0010.\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/junior/SitCyclingJV;", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "()V", "bool1", "", "bool2", a.Q0, "", "counters", "errornum", "exidx", "height", "", "idx", "isReady", "isStart", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "ratio1", "reskneehip", "statenum1", "statenum2", "upperbody", "v1", "", "v2", "v3", "v4", "var_counter", "width", "checkPoseReady", "objectInfoArray", "", "Landroid/graphics/PointF;", "drawViewWidth", "drawViewHeight", "counterNow", "millsec", "getCounter", "getMis", "", "isInScreen", "nextState1", "nextState2", "nextState3", "nextState4", "nextState5", "nextState6", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class SitCyclingJV implements IAlgorithm {
    private int count;
    private int counters;
    private int errornum;
    private int exidx;
    private float height;
    private int idx;
    private int isReady;
    private float ratio1;
    private float reskneehip;
    private int statenum1;
    private int statenum2;
    private float upperbody;
    private int var_counter;
    private float width;

    @NotNull
    private MonitorFrameIn isStart = new MonitorFrameIn(false, false, 3, null);
    private boolean bool1 = true;
    private boolean bool2 = true;

    @NotNull
    private final float[] v1 = new float[2];

    @NotNull
    private final float[] v2 = new float[2];

    @NotNull
    private final float[] v3 = new float[2];

    @NotNull
    private final float[] v4 = new float[2];

    private final boolean nextState1(List<PointF> objectInfoArray) {
        if (objectInfoArray.get(10).y <= 0.0f || objectInfoArray.get(8).y <= 0.0f || objectInfoArray.get(11).y <= 0.0f || objectInfoArray.get(7).y <= 0.0f) {
            return false;
        }
        float f = objectInfoArray.get(11).x - objectInfoArray.get(3).x;
        float f2 = this.upperbody;
        return AiSDKExtKt.isBetween(f, ((double) f2) * 0.2d, ((double) f2) * 1.2d);
    }

    private final boolean nextState2(List<PointF> objectInfoArray) {
        if (objectInfoArray.get(12).x <= 0.0f || objectInfoArray.get(8).x <= 0.0f || objectInfoArray.get(13).x <= 0.0f) {
            return false;
        }
        float f = objectInfoArray.get(11).x - objectInfoArray.get(3).x;
        float f2 = this.upperbody;
        if (!AiSDKExtKt.isBetween(f, f2 * 1.2d, f2 * 2.0d)) {
            return false;
        }
        float f3 = objectInfoArray.get(10).x - objectInfoArray.get(2).x;
        float f4 = this.upperbody;
        return AiSDKExtKt.isBetween(f3, ((double) f4) * 0.2d, ((double) f4) * 1.0d);
    }

    private final boolean nextState3(List<PointF> objectInfoArray) {
        return objectInfoArray.get(12).x > 0.0f && objectInfoArray.get(8).x > 0.0f && objectInfoArray.get(13).x > 0.0f && objectInfoArray.get(10).x < objectInfoArray.get(8).x && objectInfoArray.get(11).x < objectInfoArray.get(9).x && objectInfoArray.get(8).y > objectInfoArray.get(10).y && objectInfoArray.get(9).y > objectInfoArray.get(11).y;
    }

    private final boolean nextState4(List<PointF> objectInfoArray) {
        return objectInfoArray.get(12).x > 0.0f && objectInfoArray.get(8).x > 0.0f && objectInfoArray.get(13).x > 0.0f && objectInfoArray.get(10).x > objectInfoArray.get(8).x && objectInfoArray.get(11).x > objectInfoArray.get(9).x && objectInfoArray.get(8).y > objectInfoArray.get(10).y && objectInfoArray.get(9).y > objectInfoArray.get(11).y;
    }

    private final boolean nextState5(List<PointF> objectInfoArray) {
        if (objectInfoArray.get(0).y > 0.0f && objectInfoArray.get(2).y > 0.0f && objectInfoArray.get(3).y > 0.0f) {
            if (objectInfoArray.get(12).x - objectInfoArray.get(13).x > this.reskneehip * 0.3d && objectInfoArray.get(11).x - objectInfoArray.get(9).x < this.reskneehip * 0.4d) {
                this.idx = 0;
                this.count++;
                return true;
            }
            if (objectInfoArray.get(13).x - objectInfoArray.get(12).x > this.reskneehip * 0.3d && objectInfoArray.get(10).x - objectInfoArray.get(8).x < this.reskneehip * 0.4d) {
                this.idx = 1;
                this.count++;
                return true;
            }
        }
        return false;
    }

    private final boolean nextState6(List<PointF> objectInfoArray) {
        if (objectInfoArray.get(8).y - objectInfoArray.get(2).y <= (objectInfoArray.get(9).y - objectInfoArray.get(3).y) * 0.5d) {
            float f = objectInfoArray.get(10).x - objectInfoArray.get(2).x;
            float f2 = this.upperbody;
            if (AiSDKExtKt.isBetween(f, f2 * 1.0d, f2 * 2.0d)) {
                float f3 = objectInfoArray.get(11).x - objectInfoArray.get(3).x;
                float f4 = this.upperbody;
                if (AiSDKExtKt.isBetween(f3, f4 * 0.4d, f4 * 0.8d)) {
                    this.idx = 0;
                    this.count++;
                    return true;
                }
            }
        }
        if (objectInfoArray.get(8).y - objectInfoArray.get(2).y > (objectInfoArray.get(9).y - objectInfoArray.get(3).y) * 0.5d) {
            return false;
        }
        float f5 = objectInfoArray.get(10).x - objectInfoArray.get(2).x;
        float f6 = this.upperbody;
        if (!AiSDKExtKt.isBetween(f5, f6 * 0.4d, f6 * 0.8d)) {
            return false;
        }
        float f7 = objectInfoArray.get(11).x - objectInfoArray.get(3).x;
        float f8 = this.upperbody;
        if (!AiSDKExtKt.isBetween(f7, f8 * 1.0d, f8 * 2.0d) || objectInfoArray.get(11).x <= objectInfoArray.get(9).x) {
            return false;
        }
        this.idx = 1;
        this.count++;
        return true;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @NotNull
    public MonitorFrameIn checkPoseReady(@NotNull List<PointF> objectInfoArray, int drawViewWidth, int drawViewHeight) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (objectInfoArray.get(2).x <= 0.0f || objectInfoArray.get(8).x <= 0.0f || objectInfoArray.get(8).y <= 0.0f || objectInfoArray.get(12).x <= 0.0f) {
            this.isStart.setFrameIn(false);
        } else {
            this.isStart.setMonitorIn(true);
            this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
            this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
            this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
            this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
            if (!this.isStart.getFrameIn()) {
                if (AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v1, this.v2), -1.0d, -0.5d)) {
                    this.isReady++;
                } else {
                    this.isReady = 0;
                    this.ratio1 = Math.abs((objectInfoArray.get(10).x - objectInfoArray.get(2).x) / (objectInfoArray.get(10).y - objectInfoArray.get(2).y));
                }
                if (this.isReady >= 5) {
                    this.ratio1 = Math.abs((objectInfoArray.get(10).x - objectInfoArray.get(2).x) / (objectInfoArray.get(10).y - objectInfoArray.get(2).y));
                    this.upperbody = objectInfoArray.get(8).x - objectInfoArray.get(2).x;
                    this.reskneehip = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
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
        int i;
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (this.isStart.getFrameIn() && objectInfoArray.get(2).x < this.width * 0.5d) {
            this.reskneehip = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
            if (nextState6(objectInfoArray)) {
                int i2 = this.count;
                if (i2 == 0) {
                    this.counters++;
                    this.var_counter = 1;
                    this.exidx = this.idx;
                    return 1;
                }
                if (i2 >= 1 && (i = this.idx) != this.exidx) {
                    this.counters++;
                    this.exidx = i;
                    this.var_counter = 1;
                    return 1;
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
    /* renamed from: getMis */
    public int[] getMisAction() {
        return new int[5];
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public boolean isInScreen(@NotNull List<PointF> objectInfoArray) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (objectInfoArray.get(2).x <= 0.0f || objectInfoArray.get(8).x <= 0.0f) {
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
