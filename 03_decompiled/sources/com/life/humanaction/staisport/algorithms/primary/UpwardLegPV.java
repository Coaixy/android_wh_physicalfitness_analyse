package com.life.humanaction.staisport.algorithms.primary;

import android.graphics.PointF;
import com.hihonor.adsdk.base.g.j.e.a;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010&\u001a\u00020\u00132\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u0006H\u0016J\u001e\u0010,\u001a\u00020\u00062\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010-\u001a\u00020\u0006H\u0016J\b\u0010.\u001a\u00020\u0006H\u0016J\b\u0010/\u001a\u00020\u0017H\u0016J\u0016\u00100\u001a\u00020\u00042\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016J\u0016\u00101\u001a\u00020\u00042\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/primary/UpwardLegPV;", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "()V", "bool1", "", a.Q0, "", "counters", "currentTimestamp", "", "errornum", "exidx", "frequency", "height", "hipY", "", "idx", "interval1", "isStart", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "lankleY", "lshoulderY", "misAction", "", "noseY", "now", "personHeight1", "personHeight2", "rankleY", "refD", "reskneehip", "rshoulderY", "shoulderRes", "sign", "then", "upperbody", "var_counter", "width", "checkPoseReady", "objectInfoArray", "", "Landroid/graphics/PointF;", "drawViewWidth", "drawViewHeight", "counterNow", "millsec", "getCounter", "getMis", "isInScreen", "nextState1", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class UpwardLegPV implements IAlgorithm {
    private boolean bool1;
    private int count;
    private int counters;
    private long currentTimestamp;
    private int errornum;
    private int exidx;
    private int frequency;
    private int height;
    private float hipY;
    private int idx;
    private int interval1;
    private float lankleY;
    private float lshoulderY;
    private float noseY;
    private long now;
    private float personHeight1;
    private float personHeight2;
    private float rankleY;
    private float refD;
    private float reskneehip;
    private float rshoulderY;
    private float shoulderRes;
    private boolean sign;
    private long then;
    private float upperbody;
    private int var_counter;
    private int width;

    @NotNull
    private MonitorFrameIn isStart = new MonitorFrameIn(false, false, 3, null);

    @NotNull
    private final int[] misAction = new int[5];

    private final boolean nextState1(List<PointF> objectInfoArray) {
        if (objectInfoArray.get(0).y > 0.0f && objectInfoArray.get(2).y > 0.0f && objectInfoArray.get(3).y > 0.0f) {
            if (objectInfoArray.get(12).y - objectInfoArray.get(13).y > this.reskneehip * 0.3d) {
                this.idx = 0;
                this.count++;
                return true;
            }
            if (objectInfoArray.get(13).y - objectInfoArray.get(12).y > this.reskneehip * 0.3d) {
                this.idx = 1;
                this.count++;
                return true;
            }
        }
        return false;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @NotNull
    public MonitorFrameIn checkPoseReady(@NotNull List<PointF> objectInfoArray, int drawViewWidth, int drawViewHeight) {
        long j;
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        this.width = drawViewWidth;
        this.height = drawViewHeight;
        if (objectInfoArray.isEmpty()) {
            return this.isStart;
        }
        if (isInScreen(objectInfoArray)) {
            if (this.isStart.getFrameIn()) {
                j = 0;
                this.currentTimestamp = 0L;
            } else {
                this.personHeight1 = objectInfoArray.get(10).y - objectInfoArray.get(0).y;
                this.personHeight2 = objectInfoArray.get(11).y - objectInfoArray.get(0).y;
                this.shoulderRes = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
                if (AiSDKExtKt.isBetween(this.personHeight1 / this.height, 0.3d, 0.9d) && AiSDKExtKt.isBetween(this.personHeight2 / this.height, 0.3d, 0.9d) && AiSDKExtKt.isBetween(this.shoulderRes / this.width, 0.15d, 0.9d) && objectInfoArray.get(3).x > objectInfoArray.get(2).x) {
                    float f = objectInfoArray.get(2).y;
                    float f2 = this.lshoulderY;
                    if (AiSDKExtKt.isBetween(f, f2 * 0.8d, f2 * 1.2d)) {
                        float f3 = objectInfoArray.get(8).y - objectInfoArray.get(2).y;
                        float f4 = this.upperbody;
                        if (AiSDKExtKt.isBetween(f3, f4 * 0.8d, f4 * 1.2d)) {
                            float f5 = objectInfoArray.get(0).y;
                            float f6 = this.noseY;
                            if (AiSDKExtKt.isBetween(f5, f6 * 0.8d, f6 * 1.2d)) {
                                float f7 = objectInfoArray.get(3).y;
                                float f8 = this.rshoulderY;
                                if (AiSDKExtKt.isBetween(f7, f8 * 0.8d, f8 * 1.2d)) {
                                    if (this.currentTimestamp == 0) {
                                        this.currentTimestamp = System.currentTimeMillis();
                                    }
                                }
                            }
                        }
                    }
                    this.lshoulderY = objectInfoArray.get(2).y;
                    this.rshoulderY = objectInfoArray.get(3).y;
                    this.upperbody = objectInfoArray.get(8).y - objectInfoArray.get(2).y;
                    this.noseY = objectInfoArray.get(0).y;
                    this.lankleY = objectInfoArray.get(12).y;
                    this.rankleY = objectInfoArray.get(13).y;
                    this.reskneehip = ((objectInfoArray.get(10).y + objectInfoArray.get(11).y) - (objectInfoArray.get(8).y + objectInfoArray.get(9).y)) / 2;
                    j = 0;
                    this.currentTimestamp = 0L;
                }
                j = 0;
            }
            if (this.currentTimestamp > j && System.currentTimeMillis() - this.currentTimestamp >= 1000) {
                this.isStart.setFrameIn(true);
            }
        } else {
            this.isStart.setMonitorIn(false);
        }
        return this.isStart;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public int counterNow(@NotNull List<PointF> objectInfoArray, int millsec) {
        int i;
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        int i2 = 0;
        if (this.isStart.getFrameIn() && objectInfoArray.get(12).y > 0.0f && objectInfoArray.get(2).y > 0.0f && objectInfoArray.get(3).y > 0.0f && objectInfoArray.get(8).y > 0.0f && objectInfoArray.get(9).y > 0.0f && objectInfoArray.get(13).y > 0.0f) {
            this.frequency++;
            this.refD = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
            if (this.sign) {
                int i3 = this.frequency;
                this.interval1 = i3;
                this.misAction[0] = i3;
                this.frequency = 0;
            }
            this.sign = false;
            if (nextState1(objectInfoArray)) {
                int i4 = this.count;
                if (i4 == 0) {
                    this.counters++;
                    this.sign = true;
                    this.var_counter = 1;
                    this.frequency = 0;
                    this.exidx = this.idx;
                    return 1;
                }
                if (i4 >= 1 && (i = this.idx) != this.exidx) {
                    this.counters++;
                    this.sign = true;
                    this.exidx = i;
                    this.var_counter = 1;
                    if (this.frequency < 30) {
                        this.frequency = 0;
                        i2 = 1;
                    }
                    this.var_counter = i2;
                    return i2;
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
