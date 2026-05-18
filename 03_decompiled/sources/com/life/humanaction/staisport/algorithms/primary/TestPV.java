package com.life.humanaction.staisport.algorithms.primary;

import android.graphics.PointF;
import com.google.android.exoplayer2.ExoPlayer;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 (2\u00020\u0001:\u0003()*B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u001d\u001a\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H\u0016J\u001e\u0010#\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010$\u001a\u00020\u0006H\u0016J\b\u0010%\u001a\u00020\u0006H\u0016J\b\u0010&\u001a\u00020\u0010H\u0016J\u0016\u0010'\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u00060\u0017R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00060\u0019R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/primary/TestPV;", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "()V", "bool1", "", "counters", "", "currentTimestamp", "", "height", "", "isStart", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "kneeRes", "lwristY", "misAction", "", "now", "personHeight1", "personHeight2", "rwristX", "rwristY", "state1", "Lcom/life/humanaction/staisport/algorithms/primary/TestPV$State1;", "state3", "Lcom/life/humanaction/staisport/algorithms/primary/TestPV$State3;", "then", "var_counter", "width", "checkPoseReady", "objectInfoArray", "", "Landroid/graphics/PointF;", "drawViewWidth", "drawViewHeight", "counterNow", "millsec", "getCounter", "getMis", "isInScreen", "Companion", "State1", "State3", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class TestPV implements IAlgorithm {
    private static float shoulderRes;
    private static int tempMisAction3;
    private static int tempind;
    private boolean bool1;
    private int counters;
    private long currentTimestamp;
    private float height;
    private float kneeRes;
    private float lwristY;
    private long now;
    private float personHeight1;
    private float personHeight2;
    private float rwristX;
    private float rwristY;
    private long then;
    private int var_counter;
    private float width;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static int temp1 = 1;
    private static int temp2 = 1;

    @NotNull
    private MonitorFrameIn isStart = new MonitorFrameIn(false, false, 3, null);

    @NotNull
    private final int[] misAction = new int[5];

    @NotNull
    private final State1 state1 = new State1();

    @NotNull
    private final State3 state3 = new State3();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/primary/TestPV$Companion;", "", "()V", "shoulderRes", "", "getShoulderRes", "()F", "setShoulderRes", "(F)V", "temp1", "", "getTemp1", "()I", "setTemp1", "(I)V", "temp2", "getTemp2", "setTemp2", "tempMisAction3", "getTempMisAction3", "setTempMisAction3", "tempind", "getTempind", "setTempind", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float getShoulderRes() {
            return TestPV.shoulderRes;
        }

        public final int getTemp1() {
            return TestPV.temp1;
        }

        public final int getTemp2() {
            return TestPV.temp2;
        }

        public final int getTempMisAction3() {
            return TestPV.tempMisAction3;
        }

        public final int getTempind() {
            return TestPV.tempind;
        }

        public final void setShoulderRes(float f) {
            TestPV.shoulderRes = f;
        }

        public final void setTemp1(int i) {
            TestPV.temp1 = i;
        }

        public final void setTemp2(int i) {
            TestPV.temp2 = i;
        }

        public final void setTempMisAction3(int i) {
            TestPV.tempMisAction3 = i;
        }

        public final void setTempind(int i) {
            TestPV.tempind = i;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¨\u0006\b"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/primary/TestPV$State1;", "", "(Lcom/life/humanaction/staisport/algorithms/primary/TestPV;)V", "nextState", "", "objectInfoArray", "", "Landroid/graphics/PointF;", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class State1 {
        public State1() {
        }

        public final boolean nextState(@NotNull List<PointF> objectInfoArray) {
            Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
            if (objectInfoArray.get(4).y <= objectInfoArray.get(2).y || objectInfoArray.get(5).y <= objectInfoArray.get(3).y || objectInfoArray.get(6).y <= objectInfoArray.get(4).y || objectInfoArray.get(7).y <= objectInfoArray.get(5).y) {
                return false;
            }
            float f = objectInfoArray.get(13).x - objectInfoArray.get(12).x;
            Companion companion = TestPV.INSTANCE;
            if (AiSDKExtKt.isBetween(f, 0.0d, companion.getShoulderRes() * 1.08d)) {
                companion.setTempMisAction3(0);
                return true;
            }
            companion.setTempMisAction3(companion.getTempMisAction3() + 1);
            if (companion.getTempMisAction3() <= 10) {
                return false;
            }
            companion.setTempMisAction3(0);
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¨\u0006\b"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/primary/TestPV$State3;", "", "(Lcom/life/humanaction/staisport/algorithms/primary/TestPV;)V", "nextState", "", "objectInfoArray", "", "Landroid/graphics/PointF;", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class State3 {
        public State3() {
        }

        public final boolean nextState(@NotNull List<PointF> objectInfoArray) {
            boolean z;
            Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
            if (objectInfoArray.get(6).y >= objectInfoArray.get(2).y || objectInfoArray.get(7).y >= objectInfoArray.get(3).y) {
                z = false;
            } else {
                Companion companion = TestPV.INSTANCE;
                companion.setTempind(companion.getTempind() + 1);
                if (AiSDKExtKt.isBetween(objectInfoArray.get(2).y - objectInfoArray.get(6).y, TestPV.this.width * 0.01d, TestPV.this.width)) {
                    companion.setTemp1(0);
                }
                companion.setTemp2(0);
                z = true;
            }
            Companion companion2 = TestPV.INSTANCE;
            if (companion2.getTemp1() == 0 && companion2.getTemp2() == 0 && z) {
                TestPV.this.misAction[0] = 0;
                TestPV.this.misAction[2] = 0;
                companion2.setTemp1(1);
                companion2.setTemp2(1);
                companion2.setTempind(0);
                return true;
            }
            if (!z && companion2.getTempind() >= 1) {
                if (companion2.getTemp1() == 1) {
                    TestPV.this.misAction[0] = 1;
                } else {
                    TestPV.this.misAction[0] = 0;
                }
                if (companion2.getTemp2() == 1) {
                    TestPV.this.misAction[2] = 1;
                } else {
                    TestPV.this.misAction[2] = 0;
                }
                companion2.setTempind(0);
            }
            return false;
        }
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @NotNull
    public MonitorFrameIn checkPoseReady(@NotNull List<PointF> objectInfoArray, int drawViewWidth, int drawViewHeight) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        float f = drawViewWidth;
        this.width = f;
        float f2 = drawViewHeight;
        this.height = f2;
        if (objectInfoArray.isEmpty()) {
            return this.isStart;
        }
        if (isInScreen(objectInfoArray)) {
            this.personHeight1 = objectInfoArray.get(12).y - objectInfoArray.get(0).y;
            this.personHeight2 = objectInfoArray.get(13).y - objectInfoArray.get(0).y;
            shoulderRes = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
            if (AiSDKExtKt.isBetween(this.personHeight1 / f2, 0.3d, 0.9d) && AiSDKExtKt.isBetween(this.personHeight2 / f2, 0.3d, 0.9d) && AiSDKExtKt.isBetween(shoulderRes / f, 0.15d, 0.9d)) {
                float f3 = objectInfoArray.get(6).y;
                float f4 = this.lwristY;
                if (AiSDKExtKt.isBetween(f3, f4 * 0.8d, f4 * 1.2d)) {
                    float f5 = objectInfoArray.get(11).x - objectInfoArray.get(10).x;
                    float f6 = this.kneeRes;
                    if (AiSDKExtKt.isBetween(f5, f6 * 0.8d, f6 * 1.2d)) {
                        float f7 = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
                        float f8 = shoulderRes;
                        if (AiSDKExtKt.isBetween(f7, f8 * 0.8d, f8 * 1.2d)) {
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
                shoulderRes = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
                this.currentTimestamp = 0L;
            } else {
                this.currentTimestamp = 0L;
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
        if (objectInfoArray.isEmpty()) {
            return 0;
        }
        this.personHeight1 = objectInfoArray.get(12).y - objectInfoArray.get(0).y;
        this.personHeight2 = objectInfoArray.get(13).y - objectInfoArray.get(0).y;
        shoulderRes = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
        if (this.isStart.getFrameIn() && AiSDKExtKt.isBetween(this.personHeight1 / this.height, 0.3d, 0.9d) && AiSDKExtKt.isBetween(this.personHeight2 / this.height, 0.3d, 0.9d) && AiSDKExtKt.isBetween(shoulderRes / this.width, 0.15d, 0.9d)) {
            AiSDKExtKt.isBetween(objectInfoArray.get(6).x, 0.0d, this.width);
            if (AiSDKExtKt.isBetween(objectInfoArray.get(6).x, 0.0d, this.width) && AiSDKExtKt.isBetween(objectInfoArray.get(7).x, 0.0d, this.width) && AiSDKExtKt.isBetween(objectInfoArray.get(8).x, 0.0d, this.width) && AiSDKExtKt.isBetween(objectInfoArray.get(8).x, 0.0d, this.width) && AiSDKExtKt.isBetween(objectInfoArray.get(2).x, 0.0d, this.width) && AiSDKExtKt.isBetween(objectInfoArray.get(3).x, 0.0d, this.width) && AiSDKExtKt.isBetween(objectInfoArray.get(0).x, 0.0d, this.width)) {
                shoulderRes = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
                if (this.state1.nextState(objectInfoArray) || this.bool1) {
                    this.bool1 = true;
                    if (this.state3.nextState(objectInfoArray)) {
                        this.bool1 = false;
                        this.counters++;
                        this.var_counter = 1;
                        return 1;
                    }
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
        if (objectInfoArray.get(0).y <= 0.0f || objectInfoArray.get(0).y >= this.height || objectInfoArray.get(2).y <= 0.0f || objectInfoArray.get(2).y >= this.height || objectInfoArray.get(3).y <= 0.0f || objectInfoArray.get(3).y >= this.height || objectInfoArray.get(4).y <= 0.0f || objectInfoArray.get(4).y >= this.height || objectInfoArray.get(5).y <= 0.0f || objectInfoArray.get(5).y >= this.height || objectInfoArray.get(8).y <= 0.0f || objectInfoArray.get(8).y >= this.height || objectInfoArray.get(9).y <= 0.0f || objectInfoArray.get(9).y >= this.height || objectInfoArray.get(10).y <= 0.0f || objectInfoArray.get(10).y >= this.height || objectInfoArray.get(11).y <= 0.0f || objectInfoArray.get(11).y >= this.height) {
            long currentTimeMillis = System.currentTimeMillis();
            this.then = currentTimeMillis;
            if (currentTimeMillis - this.now > ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                this.isStart.setMonitorIn(false);
                this.then = 0L;
            }
        } else {
            this.isStart.setMonitorIn(true);
            this.now = System.currentTimeMillis();
        }
        return this.isStart.getMonitorIn();
    }
}
