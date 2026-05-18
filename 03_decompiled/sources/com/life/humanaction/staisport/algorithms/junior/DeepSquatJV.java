package com.life.humanaction.staisport.algorithms.junior;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010!\u001a\u00020\u000e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\bH\u0016J\u001e\u0010'\u001a\u00020\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010(\u001a\u00020\bH\u0016J\b\u0010)\u001a\u00020\bH\u0016J\b\u0010*\u001a\u00020+H\u0016J\u0016\u0010,\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0016J\u0016\u0010-\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002J\u0016\u0010.\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002J\u0016\u0010/\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002J\u0016\u00100\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002J\u0016\u00101\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002J\u0016\u00102\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/junior/DeepSquatJV;", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "()V", "ankleY", "", "bool1", "", "counters", "", "currentTimestamp", "", "height", "hipY", "isStart", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "lshoulderY", "noseY", "now", "personHeight1", "personHeight2", "rshoulderY", "shoulderRes", "then", "thighl", "thighr", "upperbody", "v1", "", "v2", "v3", "v4", "var_counter", "width", "checkPoseReady", "objectInfoArray", "", "Landroid/graphics/PointF;", "drawViewWidth", "drawViewHeight", "counterNow", "millsec", "getCounter", "getMis", "", "isInScreen", "nextState1", "nextState2", "nextState3", "nextState4", "nextState5", "nextState6", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class DeepSquatJV implements IAlgorithm {
    private float ankleY;
    private boolean bool1;
    private int counters;
    private long currentTimestamp;
    private int height;
    private float hipY;
    private float lshoulderY;
    private float noseY;
    private long now;
    private float personHeight1;
    private float personHeight2;
    private float rshoulderY;
    private float shoulderRes;
    private long then;
    private float thighl;
    private float thighr;
    private float upperbody;
    private int var_counter;
    private int width;

    @NotNull
    private MonitorFrameIn isStart = new MonitorFrameIn(false, false, 3, null);

    @NotNull
    private float[] v1 = new float[2];

    @NotNull
    private float[] v2 = new float[2];

    @NotNull
    private float[] v3 = new float[2];

    @NotNull
    private float[] v4 = new float[2];

    private final boolean nextState1(List<PointF> objectInfoArray) {
        float f = objectInfoArray.get(2).y;
        float f2 = this.lshoulderY;
        if (!AiSDKExtKt.isBetween(f, f2 * 0.8d, f2 * 1.2d)) {
            return false;
        }
        float f3 = objectInfoArray.get(3).y;
        float f4 = this.rshoulderY;
        if (!AiSDKExtKt.isBetween(f3, f4 * 0.8d, f4 * 1.2d)) {
            return false;
        }
        float f5 = objectInfoArray.get(0).y;
        float f6 = this.noseY;
        if (!AiSDKExtKt.isBetween(f5, f6 * 0.8d, f6 * 1.2d) || objectInfoArray.get(8).y >= this.height * 0.9d || objectInfoArray.get(9).y >= this.height * 0.9d) {
            return false;
        }
        this.hipY = objectInfoArray.get(8).y;
        return true;
    }

    private final boolean nextState2(List<PointF> objectInfoArray) {
        return ((double) (objectInfoArray.get(3).y - this.rshoulderY)) > ((double) this.upperbody) * 0.25d && ((double) (objectInfoArray.get(2).y - this.lshoulderY)) > ((double) this.upperbody) * 0.25d && ((double) (objectInfoArray.get(8).y - this.hipY)) > ((double) this.upperbody) * 0.25d;
    }

    private final boolean nextState3(List<PointF> objectInfoArray) {
        this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
        this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
        this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
        this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
        this.v3[0] = objectInfoArray.get(8).x - objectInfoArray.get(10).x;
        this.v3[1] = objectInfoArray.get(8).y - objectInfoArray.get(10).y;
        this.v4[0] = objectInfoArray.get(12).x - objectInfoArray.get(10).x;
        this.v4[1] = objectInfoArray.get(12).y - objectInfoArray.get(10).y;
        return AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v1, this.v2), -0.87d, -0.5d) && AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v3, this.v4), -0.92d, -0.6d);
    }

    private final boolean nextState4(List<PointF> objectInfoArray) {
        this.v1[0] = objectInfoArray.get(10).x - objectInfoArray.get(8).x;
        this.v1[1] = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
        this.v2[0] = objectInfoArray.get(2).x - objectInfoArray.get(8).x;
        this.v2[1] = objectInfoArray.get(2).y - objectInfoArray.get(8).y;
        this.v3[0] = objectInfoArray.get(11).x - objectInfoArray.get(9).x;
        this.v3[1] = objectInfoArray.get(11).y - objectInfoArray.get(9).y;
        this.v4[0] = objectInfoArray.get(3).x - objectInfoArray.get(9).x;
        this.v4[1] = objectInfoArray.get(3).y - objectInfoArray.get(9).y;
        AiSDKExtKt.log("calAngle(v1, v2)  " + AiSDKExtKt.calAngle(this.v1, this.v2));
        AiSDKExtKt.log("calAngle(v3, v4) " + AiSDKExtKt.calAngle(this.v3, this.v4));
        return AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v1, this.v2), -0.99d, -0.93d) && AiSDKExtKt.isBetween(AiSDKExtKt.calAngle(this.v3, this.v4), -0.99d, -0.93d);
    }

    private final boolean nextState5(List<PointF> objectInfoArray) {
        float f = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
        float f2 = objectInfoArray.get(11).y - objectInfoArray.get(9).y;
        float f3 = objectInfoArray.get(12).y - objectInfoArray.get(10).y;
        float f4 = objectInfoArray.get(13).y - objectInfoArray.get(11).y;
        double d = f3;
        if (f < d * 0.5d) {
            double d2 = f4;
            if (f2 < 0.5d * d2 && objectInfoArray.get(12).y > objectInfoArray.get(10).y && objectInfoArray.get(13).y > objectInfoArray.get(11).y && this.rshoulderY + (d2 * 0.3d) < objectInfoArray.get(3).y && this.lshoulderY + (d * 0.3d) < objectInfoArray.get(2).y) {
                return true;
            }
        }
        return false;
    }

    private final boolean nextState6(List<PointF> objectInfoArray) {
        float f = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
        float f2 = objectInfoArray.get(11).y - objectInfoArray.get(9).y;
        float f3 = objectInfoArray.get(12).y - objectInfoArray.get(10).y;
        float f4 = objectInfoArray.get(13).y - objectInfoArray.get(11).y;
        if (f <= f3 || f2 <= f4) {
            return false;
        }
        this.ankleY = objectInfoArray.get(12).y;
        this.rshoulderY = objectInfoArray.get(3).y;
        this.lshoulderY = objectInfoArray.get(2).y;
        this.thighl = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
        this.thighr = objectInfoArray.get(11).y - objectInfoArray.get(9).y;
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
                    this.currentTimestamp = 0L;
                }
            }
            if (this.currentTimestamp > 0 && System.currentTimeMillis() - this.currentTimestamp >= 1000) {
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
        if (this.isStart.getFrameIn() && (nextState6(objectInfoArray) || this.bool1)) {
            this.bool1 = true;
            if (nextState5(objectInfoArray)) {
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
        if (objectInfoArray.get(0).y <= 0.0f || objectInfoArray.get(0).y >= this.height || objectInfoArray.get(2).y <= 0.0f || objectInfoArray.get(2).y >= this.height || objectInfoArray.get(3).y <= 0.0f || objectInfoArray.get(3).y >= this.height || objectInfoArray.get(4).y <= 0.0f || objectInfoArray.get(5).y >= this.height || objectInfoArray.get(5).y <= 0.0f || objectInfoArray.get(5).y >= this.height || objectInfoArray.get(10).y <= 0.0f || objectInfoArray.get(10).y >= this.height || objectInfoArray.get(11).y <= 0.0f || objectInfoArray.get(11).y >= this.height || objectInfoArray.get(8).y <= 0.0f || objectInfoArray.get(8).y >= this.height || objectInfoArray.get(9).y <= 0.0f || objectInfoArray.get(9).y >= this.height) {
            this.then = System.currentTimeMillis();
            this.isStart.setMonitorIn(false);
        } else {
            this.isStart.setMonitorIn(true);
            this.now = System.currentTimeMillis();
        }
        return this.isStart.getMonitorIn();
    }
}
