package com.sensetime.stmobile;

import android.content.res.AssetManager;
import com.sensetime.stmobile.model.STImage;
import com.sensetime.stmobile.model.STMobile106;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class STMobileFaceVerifyNative {
    private long STMobileFaceVerifyNativeHandle;

    static {
        System.loadLibrary("st_mobile");
        System.loadLibrary("stmobile_jni");
    }

    public native int createInstance(String str);

    public native int createInstanceFromAssetFile(String str, AssetManager assetManager);

    public native void destroyInstance();

    public native byte[] getFeature(STImage sTImage, STMobile106 sTMobile106);

    public native float getFeaturesCompareScore(byte[] bArr, byte[] bArr2);
}
