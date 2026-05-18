package com.byazt.ze;

import android.content.Context;
import android.view.MotionEvent;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface st {

    public interface ix {
        long getArmorFlags();

        void reportSoftDecData(String str, JSONObject jSONObject);

        void setCryptInitStatus(long j, boolean z);
    }

    /* renamed from: com.byazt.ze.st$st, reason: collision with other inner class name */
    public interface InterfaceC0328st {
        void reportSensorData(JSONObject jSONObject);
    }

    byte[] decrypt(byte[] bArr);

    String decryptWithCBC(String str);

    boolean detectHostLocalIp(String str);

    boolean enableSetHARSensorCallBack(int i);

    byte[] encrypt(byte[] bArr);

    String encryptBody(JSONObject jSONObject);

    String getArchEnv();

    Context getArmorContext();

    boolean getArmorLoadStatus();

    String getSoftChara();

    int getSpecificArmorLoadStatus();

    void initPglArmorCallApi(ix ixVar);

    void initPglCryptUtils();

    void pglArmorCallApi2c(MotionEvent motionEvent);

    String pglArmorCallApi2ccc(String str, long j, int i, boolean z);

    String pglArmorCallApi2getProperty(String str, String str2);

    void pglArmorCallApi2src(long j, int i);

    void pglArmorCallApiCancelListener();

    boolean registerHarSensors();

    void setHARSensorCallBack(InterfaceC0328st interfaceC0328st);

    boolean signVerifyMD5withRSA(String str, String str2) throws Exception;

    void softDecTool2ua(double d, long j);

    void updateHARSettings(JSONObject jSONObject);

    void updateNetworkStatus(int i);

    void updateScreenStatus(String str);
}
