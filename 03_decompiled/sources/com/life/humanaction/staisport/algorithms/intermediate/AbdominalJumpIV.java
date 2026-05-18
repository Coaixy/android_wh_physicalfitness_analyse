package com.life.humanaction.staisport.algorithms.intermediate;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010#\u001a\u00020\u00112\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\tH\u0016J\u001e\u0010)\u001a\u00020\t2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010*\u001a\u00020\tH\u0016J\b\u0010+\u001a\u00020\tH\u0016J\b\u0010,\u001a\u00020-H\u0016J\u0016\u0010.\u001a\u00020\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016J\u0016\u0010/\u001a\u00020\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002J\u0016\u00100\u001a\u00020\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/intermediate/AbdominalJumpIV;", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "()V", "bodyHeight", "", "bool1", "", "bool2", "counters", "", "currentTimestamp", "", "errornum", "exObjectInfo", "", "height", "isStart", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "lankle", "lreshipankle", "lshoulderY", "now", "personHeight1", "personHeight2", "rankle", "reslkneeankle", "reslshoulderknee", "resrkneeankle", "resrshoulderknee", "rreshipankle", "rshoulderY", "shoulderRes", "then", "var_counter", "width", "checkPoseReady", "objectInfoArray", "", "Landroid/graphics/PointF;", "drawViewWidth", "drawViewHeight", "counterNow", "millsec", "getCounter", "getMis", "", "isInScreen", "nextState1", "nextState2", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class AbdominalJumpIV implements IAlgorithm {
    private float bodyHeight;
    private boolean bool1;
    private boolean bool2;
    private int counters;
    private long currentTimestamp;
    private final int errornum;
    private int height;
    private float lankle;
    private float lreshipankle;
    private float lshoulderY;
    private long now;
    private float personHeight1;
    private float personHeight2;
    private float rankle;
    private float reslkneeankle;
    private float reslshoulderknee;
    private float resrkneeankle;
    private float resrshoulderknee;
    private float rreshipankle;
    private float rshoulderY;
    private float shoulderRes;
    private long then;
    private int var_counter;
    private int width;

    @NotNull
    private MonitorFrameIn isStart = new MonitorFrameIn(false, false, 3, null);

    @NotNull
    private final float[] exObjectInfo = new float[3];

    private final boolean nextState1(List<PointF> objectInfoArray) {
        if (objectInfoArray.get(0).y <= this.exObjectInfo[0] || objectInfoArray.get(2).y <= this.exObjectInfo[1] || objectInfoArray.get(3).y <= this.exObjectInfo[2]) {
            return false;
        }
        this.lreshipankle = objectInfoArray.get(12).y - objectInfoArray.get(8).y;
        this.rreshipankle = objectInfoArray.get(13).y - objectInfoArray.get(9).y;
        this.reslshoulderknee = objectInfoArray.get(10).y - objectInfoArray.get(2).y;
        this.resrshoulderknee = objectInfoArray.get(11).y - objectInfoArray.get(3).y;
        this.exObjectInfo[0] = objectInfoArray.get(0).y;
        this.exObjectInfo[1] = objectInfoArray.get(2).y;
        this.exObjectInfo[2] = objectInfoArray.get(3).y;
        return true;
    }

    private final boolean nextState2(List<PointF> objectInfoArray) {
        if (objectInfoArray.get(0).y >= this.exObjectInfo[0] || objectInfoArray.get(2).y >= this.exObjectInfo[1] || objectInfoArray.get(3).y >= this.exObjectInfo[2]) {
            return false;
        }
        float f = objectInfoArray.get(10).y - objectInfoArray.get(2).y;
        float f2 = this.reslshoulderknee;
        if (!AiSDKExtKt.isBetween(f, f2 * 0.1d, f2 * 0.85d)) {
            return false;
        }
        float f3 = objectInfoArray.get(11).y - objectInfoArray.get(3).y;
        float f4 = this.resrshoulderknee;
        if (!AiSDKExtKt.isBetween(f3, f4 * 0.1d, f4 * 0.85d) || this.lankle - objectInfoArray.get(13).y <= this.lreshipankle * 0.1d || this.rankle - objectInfoArray.get(12).y <= this.rreshipankle * 0.1d) {
            return false;
        }
        this.exObjectInfo[0] = objectInfoArray.get(0).y;
        this.exObjectInfo[1] = objectInfoArray.get(2).y;
        this.exObjectInfo[2] = objectInfoArray.get(3).y;
        return true;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @NotNull
    public MonitorFrameIn checkPoseReady(@NotNull List<PointF> objectInfoArray, int drawViewWidth, int drawViewHeight) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        this.width = drawViewWidth;
        this.height = drawViewHeight;
        if (objectInfoArray.isEmpty()) {
            return this.isStart;
        }
        if (isInScreen(objectInfoArray)) {
            if (this.isStart.getFrameIn()) {
                this.currentTimestamp = 0L;
            } else {
                this.personHeight1 = objectInfoArray.get(11).y - objectInfoArray.get(0).y;
                this.personHeight2 = objectInfoArray.get(10).y - objectInfoArray.get(0).y;
                this.shoulderRes = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
                if (AiSDKExtKt.isBetween(this.personHeight1 / this.height, 0.3d, 0.9d) && AiSDKExtKt.isBetween(this.personHeight2 / this.height, 0.3d, 0.9d) && AiSDKExtKt.isBetween(this.shoulderRes / this.width, 0.15d, 0.9d) && objectInfoArray.get(3).x > objectInfoArray.get(2).x) {
                    float f = objectInfoArray.get(2).y;
                    float f2 = this.lshoulderY;
                    if (AiSDKExtKt.isBetween(f, f2 * 0.8d, f2 * 1.2d)) {
                        float f3 = objectInfoArray.get(3).y;
                        float f4 = this.rshoulderY;
                        if (AiSDKExtKt.isBetween(f3, f4 * 0.8d, f4 * 1.2d)) {
                            if (this.currentTimestamp == 0) {
                                this.currentTimestamp = System.currentTimeMillis();
                            }
                        }
                    }
                    this.lshoulderY = objectInfoArray.get(2).y;
                    this.rshoulderY = objectInfoArray.get(3).y;
                    this.reslshoulderknee = objectInfoArray.get(10).y - objectInfoArray.get(2).y;
                    this.resrshoulderknee = objectInfoArray.get(11).y - objectInfoArray.get(3).y;
                    this.reslkneeankle = objectInfoArray.get(12).y - objectInfoArray.get(10).y;
                    this.resrkneeankle = objectInfoArray.get(13).y - objectInfoArray.get(11).y;
                    this.lankle = objectInfoArray.get(12).y;
                    this.rankle = objectInfoArray.get(13).y;
                    this.lreshipankle = objectInfoArray.get(12).y - objectInfoArray.get(8).y;
                    this.rreshipankle = objectInfoArray.get(13).y - objectInfoArray.get(9).y;
                    this.currentTimestamp = 0L;
                }
            }
            if (this.currentTimestamp > 0 && System.currentTimeMillis() - this.currentTimestamp >= 1000) {
                this.lshoulderY = objectInfoArray.get(2).y;
                this.rshoulderY = objectInfoArray.get(3).y;
                this.reslshoulderknee = objectInfoArray.get(10).y - objectInfoArray.get(2).y;
                this.resrshoulderknee = objectInfoArray.get(11).y - objectInfoArray.get(3).y;
                this.reslkneeankle = objectInfoArray.get(12).y - objectInfoArray.get(10).y;
                this.resrkneeankle = objectInfoArray.get(13).y - objectInfoArray.get(11).y;
                this.lankle = objectInfoArray.get(12).y;
                this.rankle = objectInfoArray.get(13).y;
                this.isStart.setFrameIn(true);
            }
        } else {
            this.isStart.setMonitorIn(false);
        }
        return this.isStart;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public int counterNow(@NotNull List<PointF> objectInfoArray, int millsec) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (this.isStart.getFrameIn() && objectInfoArray.get(2).x > 0.0f && objectInfoArray.get(3).x > 0.0f && objectInfoArray.get(8).x > 0.0f && objectInfoArray.get(9).x > 0.0f && objectInfoArray.get(10).x > 0.0f && objectInfoArray.get(11).x > 0.0f && (nextState1(objectInfoArray) || this.bool1)) {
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
        if (objectInfoArray.get(0).y <= 0.0f || objectInfoArray.get(0).y >= this.height || objectInfoArray.get(2).y <= 0.0f || objectInfoArray.get(2).y >= this.height || objectInfoArray.get(3).y <= 0.0f || objectInfoArray.get(3).y >= this.height || objectInfoArray.get(4).y <= 0.0f || objectInfoArray.get(5).y >= this.height || objectInfoArray.get(5).y <= 0.0f || objectInfoArray.get(5).y >= this.height || objectInfoArray.get(10).y <= 0.0f || objectInfoArray.get(10).y >= this.height || objectInfoArray.get(11).y <= 0.0f || objectInfoArray.get(11).y >= this.height) {
            this.then = System.currentTimeMillis();
            this.isStart.setMonitorIn(false);
        } else {
            this.isStart.setMonitorIn(true);
            this.now = System.currentTimeMillis();
        }
        return this.isStart.getMonitorIn();
    }
}
