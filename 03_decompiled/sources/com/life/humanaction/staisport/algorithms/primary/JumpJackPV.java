package com.life.humanaction.staisport.algorithms.primary;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u001d\u001a\u00020\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H\u0016J\u001e\u0010#\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010$\u001a\u00020\u0006H\u0017J\b\u0010%\u001a\u00020\u0006H\u0016J\b\u0010&\u001a\u00020\u0011H\u0016J\u0016\u0010'\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016J\u0016\u0010(\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u0016\u0010)\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/primary/JumpJackPV;", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "()V", "bool1", "", "counters", "", "currentTimestamp", "", "errornum", "height", "", "isStart", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "kneeRes", "lwristY", "misAction", "", "personHeight1", "personHeight2", "rwristX", "rwristY", "shoulderRes", "temp1", "temp2", "tempMisAction3", "tempind", "var_counter", "width", "checkPoseReady", "objectInfoArray", "", "Landroid/graphics/PointF;", "drawViewWidth", "drawViewHeight", "counterNow", "millsec", "getCounter", "getMis", "isInScreen", "nextState1", "nextState3", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class JumpJackPV implements IAlgorithm {
    private boolean bool1;
    private int counters;
    private long currentTimestamp;
    private int errornum;
    private float height;
    private float kneeRes;
    private float lwristY;
    private float personHeight1;
    private float personHeight2;
    private float rwristX;
    private float rwristY;
    private float shoulderRes;
    private int tempMisAction3;
    private int tempind;
    private int var_counter;
    private float width;

    @NotNull
    private MonitorFrameIn isStart = new MonitorFrameIn(false, false, 3, null);

    @NotNull
    private final int[] misAction = new int[5];
    private int temp1 = 1;
    private int temp2 = 1;

    private final boolean nextState1(List<PointF> objectInfoArray) {
        if (objectInfoArray.get(4).y <= objectInfoArray.get(2).y || objectInfoArray.get(5).y <= objectInfoArray.get(3).y || objectInfoArray.get(6).y <= objectInfoArray.get(4).y || objectInfoArray.get(7).y <= objectInfoArray.get(5).y) {
            return false;
        }
        if (AiSDKExtKt.isBetween(objectInfoArray.get(13).x - objectInfoArray.get(12).x, 0.0d, this.shoulderRes * 1.08d)) {
            this.tempMisAction3 = 0;
            return true;
        }
        int i = this.tempMisAction3 + 1;
        this.tempMisAction3 = i;
        if (i <= 10) {
            return false;
        }
        this.tempMisAction3 = 0;
        return false;
    }

    private final boolean nextState3(List<PointF> objectInfoArray) {
        boolean z;
        if (objectInfoArray.get(6).y > objectInfoArray.get(0).y || objectInfoArray.get(7).y > objectInfoArray.get(0).y) {
            z = false;
        } else {
            this.tempind++;
            if (AiSDKExtKt.isBetween(objectInfoArray.get(2).y - objectInfoArray.get(6).y, 0.0d, this.width)) {
                this.temp1 = 0;
            }
            if (objectInfoArray.get(11).x - objectInfoArray.get(0).x > 0.0f && objectInfoArray.get(0).x - objectInfoArray.get(10).x > 0.0f && objectInfoArray.get(11).x - objectInfoArray.get(10).x > this.shoulderRes * 1.1d) {
                this.temp2 = 0;
            }
            z = true;
        }
        int i = this.temp1;
        if (i == 0 && this.temp2 == 0 && z) {
            int[] iArr = this.misAction;
            iArr[0] = 0;
            iArr[2] = 0;
            this.temp1 = 1;
            this.temp2 = 1;
            this.tempind = 0;
            return true;
        }
        if (!z && this.tempind >= 1) {
            if (i == 1) {
                this.misAction[0] = 1;
            } else {
                this.misAction[0] = 0;
            }
            if (this.temp2 == 1) {
                this.misAction[2] = 1;
            } else {
                this.misAction[2] = 0;
            }
            this.tempind = 0;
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
        if (objectInfoArray.get(0).y <= 0.0f || objectInfoArray.get(4).y <= 0.0f || objectInfoArray.get(5).y <= 0.0f || objectInfoArray.get(10).y <= 0.0f || objectInfoArray.get(11).y <= 0.0f) {
            this.isStart.setFrameIn(false);
        } else {
            this.isStart.setMonitorIn(true);
            if (!this.isStart.getFrameIn()) {
                this.personHeight1 = objectInfoArray.get(12).y - objectInfoArray.get(0).y;
                this.personHeight2 = objectInfoArray.get(13).y - objectInfoArray.get(0).y;
                this.shoulderRes = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
                float f = drawViewHeight;
                if (AiSDKExtKt.isBetween(this.personHeight1 / f, 0.3d, 0.9d) && AiSDKExtKt.isBetween(this.personHeight2 / f, 0.3d, 0.9d) && AiSDKExtKt.isBetween(this.shoulderRes / drawViewWidth, 0.15d, 0.9d) && objectInfoArray.get(3).x > objectInfoArray.get(2).x) {
                    float f2 = objectInfoArray.get(6).y;
                    float f3 = this.lwristY;
                    if (AiSDKExtKt.isBetween(f2, f3 * 0.8d, f3 * 1.2d)) {
                        float f4 = objectInfoArray.get(11).x - objectInfoArray.get(10).x;
                        float f5 = this.kneeRes;
                        if (AiSDKExtKt.isBetween(f4, f5 * 0.8d, f5 * 1.2d)) {
                            float f6 = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
                            float f7 = this.shoulderRes;
                            if (AiSDKExtKt.isBetween(f6, f7 * 0.8d, f7 * 1.2d)) {
                                if (this.currentTimestamp == 0) {
                                    this.currentTimestamp = System.currentTimeMillis();
                                }
                            }
                        }
                    }
                    this.lwristY = objectInfoArray.get(6).y;
                    this.kneeRes = objectInfoArray.get(11).x - objectInfoArray.get(12).x;
                    this.rwristY = objectInfoArray.get(7).y;
                    this.rwristX = objectInfoArray.get(7).x;
                    this.shoulderRes = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
                    this.currentTimestamp = 0L;
                } else {
                    this.currentTimestamp = 0L;
                }
                if (this.currentTimestamp > 0 && System.currentTimeMillis() - this.currentTimestamp >= 1000) {
                    this.width = drawViewWidth;
                    this.height = f;
                    this.isStart.setFrameIn(true);
                }
            }
        }
        return this.isStart;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @SuppressLint({"SuspiciousIndentation"})
    public int counterNow(@NotNull List<PointF> objectInfoArray, int millsec) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (objectInfoArray.isEmpty()) {
            return 0;
        }
        this.personHeight1 = objectInfoArray.get(12).y - objectInfoArray.get(0).y;
        this.personHeight2 = objectInfoArray.get(13).y - objectInfoArray.get(0).y;
        this.shoulderRes = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
        if (objectInfoArray.get(12).x > 0.0f && objectInfoArray.get(13).x > 0.0f && objectInfoArray.get(6).x > 0.0f && objectInfoArray.get(7).x > 0.0f && objectInfoArray.get(10).x > 0.0f) {
            this.shoulderRes = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
            if (nextState1(objectInfoArray) || this.bool1) {
                this.bool1 = true;
                if (nextState3(objectInfoArray)) {
                    this.bool1 = false;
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
    /* renamed from: getMis, reason: from getter */
    public int[] getMisAction() {
        return this.misAction;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public boolean isInScreen(@NotNull List<PointF> objectInfoArray) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (objectInfoArray.get(0).y <= 0.0f || objectInfoArray.get(2).y <= 0.0f || objectInfoArray.get(3).y <= 0.0f || objectInfoArray.get(4).y <= 0.0f || objectInfoArray.get(5).y <= 0.0f || objectInfoArray.get(8).y <= 0.0f || objectInfoArray.get(9).y <= 0.0f || objectInfoArray.get(10).y <= 0.0f || objectInfoArray.get(11).y <= 0.0f) {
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
