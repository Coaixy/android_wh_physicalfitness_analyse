package com.life.humanaction.staisport.algorithms.junior;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import com.yfanads.android.utils.YFAdsConst;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0017\u001a\u00020\n2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J&\u0010\u001b\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0016J\u001e\u0010\u001e\u001a\u00020\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001f\u001a\u00020\u0007H\u0016J\b\u0010 \u001a\u00020\u0007H\u0016J\b\u0010!\u001a\u00020\"H\u0016J\u0016\u0010#\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u001e\u0010$\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010%\u001a\u00020\u0004H\u0002J\u001e\u0010&\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u001e\u0010'\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u001e\u0010(\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0003\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/junior/GluteBridgeJV;", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "()V", "bool1", "", "bool2", "counters", "", "errornum", "exHipX", "", "exHipY", "isReady", "isStart", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "ratio1", "upperBody", "v1", "", "v2", "v3", "v4", "var_counter", "calculateHipShoulder", "objectInfoArray", "", "Landroid/graphics/PointF;", "checkPoseReady", "drawViewWidth", "drawViewHeight", "counterNow", "millsec", "getCounter", "getMis", "", "isInScreen", "nextState1", YFAdsConst.REPORT_EX, "nextState2", "nextState3", "nextState4", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class GluteBridgeJV implements IAlgorithm {
    private boolean bool1;
    private boolean bool2;
    private int counters;
    private int errornum;
    private float exHipX;
    private float exHipY;
    private int isReady;
    private float ratio1;
    private float upperBody;
    private int var_counter;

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

    private final float calculateHipShoulder(List<PointF> objectInfoArray) {
        return Math.abs((objectInfoArray.get(8).y - objectInfoArray.get(2).y) / (objectInfoArray.get(8).x - objectInfoArray.get(2).x));
    }

    private final boolean nextState1(List<PointF> objectInfoArray, boolean ex) {
        float calculateHipShoulder = calculateHipShoulder(objectInfoArray);
        float f = this.ratio1;
        if (!AiSDKExtKt.isBetween(calculateHipShoulder, f * 0.1d, f * 0.4d) || !ex || Math.abs(objectInfoArray.get(8).x - this.exHipX) >= this.upperBody * 0.3d || Math.abs(objectInfoArray.get(8).y - this.exHipY) >= this.upperBody * 0.3d) {
            return false;
        }
        this.exHipX = objectInfoArray.get(8).x;
        this.exHipY = objectInfoArray.get(8).y;
        return true;
    }

    private final boolean nextState2(List<PointF> objectInfoArray, boolean bool1) {
        float calculateHipShoulder = calculateHipShoulder(objectInfoArray);
        float f = this.ratio1;
        if (!AiSDKExtKt.isBetween(calculateHipShoulder, f * 0.5d, f * 1.1d) || !bool1 || Math.abs(objectInfoArray.get(8).x - this.exHipX) >= this.upperBody * 0.3d || Math.abs(objectInfoArray.get(8).y - this.exHipY) >= this.upperBody * 0.3d) {
            return false;
        }
        this.exHipX = objectInfoArray.get(8).x;
        this.exHipY = objectInfoArray.get(8).y;
        return true;
    }

    private final boolean nextState3(List<PointF> objectInfoArray, boolean bool1) {
        this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
        this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
        this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
        this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
        if (objectInfoArray.get(10).x > objectInfoArray.get(8).x || objectInfoArray.get(11).x > objectInfoArray.get(9).x) {
            return (objectInfoArray.get(10).y < objectInfoArray.get(8).y || objectInfoArray.get(11).y < objectInfoArray.get(9).y) && ((double) AiSDKExtKt.calAngle(this.v1, this.v2)) <= -0.95d && bool1;
        }
        return false;
    }

    private final boolean nextState4(List<PointF> objectInfoArray, boolean bool1) {
        this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
        this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
        this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
        this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
        this.v3[0] = objectInfoArray.get(8).x - objectInfoArray.get(10).x;
        this.v3[1] = objectInfoArray.get(8).y - objectInfoArray.get(10).y;
        this.v4[0] = objectInfoArray.get(12).x - objectInfoArray.get(10).x;
        this.v4[1] = objectInfoArray.get(12).y - objectInfoArray.get(10).y;
        if (objectInfoArray.get(10).x > objectInfoArray.get(8).x || objectInfoArray.get(11).x > objectInfoArray.get(9).x) {
            return (objectInfoArray.get(10).y < objectInfoArray.get(8).y || objectInfoArray.get(11).y < objectInfoArray.get(9).y) && AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v1, this.v2), -0.8d, 0.0d) && AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v3, this.v4), -0.5d, 1.0d) && bool1;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0133  */
    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.life.humanaction.staisport.entity.MonitorFrameIn checkPoseReady(@org.jetbrains.annotations.NotNull java.util.List<android.graphics.PointF> r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.life.humanaction.staisport.algorithms.junior.GluteBridgeJV.checkPoseReady(java.util.List, int, int):com.life.humanaction.staisport.entity.MonitorFrameIn");
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public int counterNow(@NotNull List<PointF> objectInfoArray, int millsec) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (this.isStart.getFrameIn() && (nextState4(objectInfoArray, true) || this.bool1)) {
            this.bool1 = true;
            if (nextState3(objectInfoArray, true) || this.bool2) {
                this.bool2 = true;
                if (nextState4(objectInfoArray, true)) {
                    this.bool1 = false;
                    this.bool2 = false;
                    this.counters++;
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
