package com.life.humanaction.staisport.algorithms.primary;

import com.google.android.exoplayer2.ExoPlayer;
import com.life.humanaction.staisport.algorithms.ObjectInfo;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm2;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class JumpJackPV2 implements IAlgorithm2 {
    private float height;
    private float kneeRes;
    private float lwristY;
    private float personHeight1;
    private float personHeight2;
    private float rwristX;
    private float rwristY;
    private float shoulderRes;
    private float width;
    private long now = 0;
    private long then = 0;
    private boolean bool1 = false;
    private int counters = 0;
    private int var_counter = 0;
    private MonitorFrameIn isStart = new MonitorFrameIn();
    private State1 state1 = new State1();
    private State3 state3 = new State3();
    private int errornum = 0;
    private int tempind = 0;
    private int temp1 = 1;
    private int temp2 = 1;
    private int tempMisAction3 = 0;
    private int[] misAction = new int[5];
    private long currentTimestamp = 0;

    public class State1 {
        public State1() {
        }

        public boolean nextState(ObjectInfo[] objectInfoArr) {
            float[][] fArr = objectInfoArr[0].key_points;
            float f = fArr[7][1];
            if (f > fArr[5][1]) {
                float f2 = fArr[8][1];
                if (f2 > fArr[6][1] && fArr[9][1] > f && fArr[10][1] > f2) {
                    if (JumpJackPV2.this.isBetween(fArr[15][0] - fArr[16][0], 0.0d, 1.08d * r4.shoulderRes)) {
                        JumpJackPV2.this.tempMisAction3 = 0;
                        return true;
                    }
                    JumpJackPV2.access$208(JumpJackPV2.this);
                    if (JumpJackPV2.this.tempMisAction3 > 10) {
                        JumpJackPV2.this.misAction[3] = 1;
                        JumpJackPV2.this.tempMisAction3 = 0;
                    }
                }
            }
            return false;
        }
    }

    public class State3 {
        public State3() {
        }

        public boolean nextState(ObjectInfo[] objectInfoArr) {
            boolean z;
            float[][] fArr = objectInfoArr[0].key_points;
            if (fArr[9][1] >= fArr[5][1] || fArr[10][1] >= fArr[6][1]) {
                z = false;
            } else {
                JumpJackPV2.access$408(JumpJackPV2.this);
                JumpJackPV2 jumpJackPV2 = JumpJackPV2.this;
                float[][] fArr2 = objectInfoArr[0].key_points;
                if (jumpJackPV2.isBetween(fArr2[5][1] - fArr2[9][1], 0.01d * jumpJackPV2.width, JumpJackPV2.this.width)) {
                    JumpJackPV2.this.temp1 = 0;
                }
                JumpJackPV2.this.temp2 = 0;
                z = true;
            }
            if (JumpJackPV2.this.temp1 == 0 && JumpJackPV2.this.temp2 == 0 && z) {
                JumpJackPV2.this.misAction[0] = 0;
                JumpJackPV2.this.misAction[2] = 0;
                JumpJackPV2.this.temp1 = 1;
                JumpJackPV2.this.temp2 = 1;
                JumpJackPV2.this.tempind = 0;
                return true;
            }
            if (!z && JumpJackPV2.this.tempind >= 1) {
                if (JumpJackPV2.this.temp1 == 1) {
                    JumpJackPV2.this.misAction[0] = 1;
                } else {
                    JumpJackPV2.this.misAction[0] = 0;
                }
                if (JumpJackPV2.this.temp2 == 1) {
                    JumpJackPV2.this.misAction[2] = 1;
                } else {
                    JumpJackPV2.this.misAction[2] = 0;
                }
                JumpJackPV2.this.tempind = 0;
            }
            return false;
        }
    }

    public class State4 {
        public State4() {
        }

        public boolean nextState(ObjectInfo[] objectInfoArr) {
            JumpJackPV2 jumpJackPV2 = JumpJackPV2.this;
            float[][] fArr = objectInfoArr[0].key_points;
            if (jumpJackPV2.isBetween(fArr[9][0] - fArr[10][0], jumpJackPV2.shoulderRes * 0.3d, JumpJackPV2.this.shoulderRes * 1.3d)) {
                float[][] fArr2 = objectInfoArr[0].key_points;
                float[] fArr3 = fArr2[9];
                float f = fArr3[1];
                if (f > fArr2[5][1]) {
                    float[] fArr4 = fArr2[10];
                    float f2 = fArr4[1];
                    if (f2 > fArr2[6][1]) {
                        if (fArr3[0] > fArr2[13][0]) {
                            if (fArr4[0] < fArr2[14][0] && f > fArr2[7][1] && f2 > fArr2[8][1]) {
                                if (JumpJackPV2.this.isBetween(r7 - r5, 0.0d, r9.shoulderRes * 1.05d)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
    }

    public static /* synthetic */ int access$208(JumpJackPV2 jumpJackPV2) {
        int i = jumpJackPV2.tempMisAction3;
        jumpJackPV2.tempMisAction3 = i + 1;
        return i;
    }

    public static /* synthetic */ int access$408(JumpJackPV2 jumpJackPV2) {
        int i = jumpJackPV2.tempind;
        jumpJackPV2.tempind = i + 1;
        return i;
    }

    private float calDistance(float f, float f2, float f3, float f4) {
        return (float) Math.sqrt(Math.pow(f - f2, 2.0d) + Math.pow(f3 - f4, 2.0d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isBetween(double d, double d2, double d3) {
        return d >= d2 && d <= d3;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm2
    public MonitorFrameIn checkPoseReady(ObjectInfo[] objectInfoArr, int i, int i2) {
        this.width = i;
        this.height = i2;
        if (isInScreen(objectInfoArr)) {
            if (this.isStart.getFrameIn()) {
                this.currentTimestamp = 0L;
            } else {
                float[][] fArr = objectInfoArr[0].key_points;
                float f = fArr[13][1];
                float f2 = fArr[0][1];
                this.personHeight1 = f - f2;
                this.personHeight2 = fArr[14][1] - f2;
                this.shoulderRes = fArr[5][0] - fArr[6][0];
                if (isBetween(r1 / r9, 0.3d, 0.9d) && isBetween(this.personHeight2 / r9, 0.3d, 0.9d) && isBetween(this.shoulderRes / r8, 0.15d, 0.9d)) {
                    float[][] fArr2 = objectInfoArr[0].key_points;
                    if (fArr2[5][0] > fArr2[6][0]) {
                        double d = fArr2[9][1];
                        float f3 = this.lwristY;
                        if (isBetween(d, f3 * 0.8d, f3 * 1.2d)) {
                            float[][] fArr3 = objectInfoArr[0].key_points;
                            double d2 = fArr3[13][0] - fArr3[14][0];
                            float f4 = this.kneeRes;
                            if (isBetween(d2, f4 * 0.8d, f4 * 1.2d)) {
                                float[][] fArr4 = objectInfoArr[0].key_points;
                                double d3 = fArr4[5][0] - fArr4[6][0];
                                float f5 = this.shoulderRes;
                                if (isBetween(d3, f5 * 0.8d, f5 * 1.2d)) {
                                    float[][] fArr5 = objectInfoArr[0].key_points;
                                    if (isBetween(fArr5[13][0] - fArr5[14][0], this.shoulderRes * 0.4d, r0 * 2.0f)) {
                                        double d4 = objectInfoArr[0].key_points[10][1];
                                        float f6 = this.rwristY;
                                        if (isBetween(d4, f6 * 0.8d, f6 * 1.2d)) {
                                            double d5 = objectInfoArr[0].key_points[10][0];
                                            float f7 = this.rwristX;
                                            if (isBetween(d5, f7 * 0.8d, f7 * 1.2d)) {
                                                if (this.currentTimestamp == 0) {
                                                    this.currentTimestamp = System.currentTimeMillis();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        float[][] fArr6 = objectInfoArr[0].key_points;
                        this.lwristY = fArr6[9][1];
                        this.kneeRes = fArr6[13][0] - fArr6[14][0];
                        float[] fArr7 = fArr6[10];
                        this.rwristY = fArr7[1];
                        this.rwristX = fArr7[0];
                        this.shoulderRes = fArr6[5][0] - fArr6[6][0];
                        this.currentTimestamp = 0L;
                    }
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

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm2
    public int counterNow(ObjectInfo[] objectInfoArr, int i) {
        float[][] fArr = objectInfoArr[0].key_points;
        float f = fArr[13][1];
        float f2 = fArr[0][1];
        this.personHeight1 = f - f2;
        this.personHeight2 = fArr[14][1] - f2;
        this.shoulderRes = fArr[5][0] - fArr[6][0];
        if (this.isStart.getFrameIn() && isBetween(this.personHeight1 / this.height, 0.3d, 0.9d) && isBetween(this.personHeight2 / this.height, 0.3d, 0.9d) && isBetween(this.shoulderRes / this.width, 0.15d, 0.9d) && isBetween(objectInfoArr[0].key_points[8][0], 0.0d, this.width) && isBetween(objectInfoArr[0].key_points[7][0], 0.0d, this.width) && isBetween(objectInfoArr[0].key_points[11][0], 0.0d, this.width) && isBetween(objectInfoArr[0].key_points[12][0], 0.0d, this.width) && isBetween(objectInfoArr[0].key_points[5][0], 0.0d, this.width) && isBetween(objectInfoArr[0].key_points[6][0], 0.0d, this.width) && isBetween(objectInfoArr[0].key_points[0][0], 0.0d, this.width)) {
            float[][] fArr2 = objectInfoArr[0].key_points;
            this.shoulderRes = fArr2[5][0] - fArr2[6][0];
            if (this.state1.nextState(objectInfoArr) || this.bool1) {
                this.bool1 = true;
                if (this.state3.nextState(objectInfoArr)) {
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

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm2
    public int getCounter() {
        return this.counters;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm2
    public int[] getMis() {
        return this.misAction;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm2
    public boolean isInScreen(ObjectInfo[] objectInfoArr) {
        float[][] fArr = objectInfoArr[0].key_points;
        float f = fArr[0][1];
        if (f > 0.0f) {
            float f2 = this.height;
            if (f < f2) {
                float f3 = fArr[5][1];
                if (f3 > 0.0f && f3 < f2) {
                    float f4 = fArr[6][1];
                    if (f4 > 0.0f && f4 < f2) {
                        float f5 = fArr[7][1];
                        if (f5 > 0.0f && f5 < f2) {
                            float f6 = fArr[8][1];
                            if (f6 > 0.0f && f6 < f2) {
                                float f7 = fArr[13][1];
                                if (f7 > 0.0f && f7 < f2) {
                                    float f8 = fArr[14][1];
                                    if (f8 > 0.0f && f8 < f2) {
                                        float f9 = fArr[11][1];
                                        if (f9 > 0.0f && f9 < f2) {
                                            float f10 = fArr[12][1];
                                            if (f10 > 0.0f && f10 < f2) {
                                                this.isStart.setMonitorIn(true);
                                                this.now = System.currentTimeMillis();
                                                return this.isStart.getMonitorIn();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.then = currentTimeMillis;
        if (currentTimeMillis - this.now > ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
            this.isStart.setMonitorIn(false);
            this.then = 0L;
        }
        return this.isStart.getMonitorIn();
    }
}
