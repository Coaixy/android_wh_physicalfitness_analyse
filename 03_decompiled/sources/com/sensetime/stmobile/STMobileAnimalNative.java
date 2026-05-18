package com.sensetime.stmobile;

import com.sensetime.stmobile.model.STAnimalFace;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class STMobileAnimalNative {
    private static final String TAG = "STMobileAnimalNative";
    private long nativeAnimalHandle;

    static {
        System.loadLibrary("st_mobile");
        System.loadLibrary("stmobile_jni");
    }

    public static native STAnimalFace[] animalMirror(int i, STAnimalFace[] sTAnimalFaceArr, int i2);

    public static native STAnimalFace[] animalResize(float f, STAnimalFace[] sTAnimalFaceArr, int i);

    public static native STAnimalFace[] animalRotate(int i, int i2, int i3, STAnimalFace[] sTAnimalFaceArr, int i4);

    public native STAnimalFace[] animalDetect(byte[] bArr, int i, int i2, int i3, int i4);

    public native int createInstance(String str, int i);

    public native void destroyInstance();

    public native int reset();

    public native int setParam(int i, float f);
}
