package com.sensetime.stmobile;

import com.sensetime.stmobile.model.STMobileBodyInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class STMobileBodyFitnessNative {
    private static final String TAG = "STMobileBodyFitnessNative";
    private long nativeBodyFitness;

    static {
        System.loadLibrary("st_mobile");
        System.loadLibrary("stmobile_jni");
    }

    public native int createInstance();

    public native void destroyInstance();

    public native void get_Body_Fitness_Judge(int i, STMobileBodyInfo[] sTMobileBodyInfoArr, int i2, int[] iArr);
}
