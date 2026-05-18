package com.byazt.ze;

import android.content.Context;
import android.util.SparseArray;
import android.view.MotionEvent;
import com.byazt.ze.st;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1709, 44})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements st {
    public Function st;

    public k(Function function) {
        this.st = function;
    }

    @Override // com.byazt.ze.st
    public byte[] decrypt(byte[] bArr) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, bArr);
        return (byte[]) this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st
    public String decryptWithCBC(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, str);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st
    public boolean detectHostLocalIp(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        sparseArray.put(1, str);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.ze.st
    public boolean enableSetHARSensorCallBack(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 25);
        sparseArray.put(1, Integer.valueOf(i));
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.ze.st
    public byte[] encrypt(byte[] bArr) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, bArr);
        return (byte[]) this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st
    public String encryptBody(JSONObject jSONObject) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 27);
        sparseArray.put(1, jSONObject);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st
    public String getArchEnv() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st
    public Context getArmorContext() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        return (Context) this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st
    public boolean getArmorLoadStatus() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.ze.st
    public String getSoftChara() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st
    public int getSpecificArmorLoadStatus() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 22);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.ze.st
    public void initPglArmorCallApi(st.ix ixVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 18);
        if (ixVar != null) {
            ixVar = new l(ixVar);
        }
        sparseArray.put(1, ixVar);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st
    public void initPglCryptUtils() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 24);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st
    public void pglArmorCallApi2c(MotionEvent motionEvent) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        sparseArray.put(1, motionEvent);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st
    public String pglArmorCallApi2ccc(String str, long j, int i, boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        sparseArray.put(1, str);
        sparseArray.put(2, Long.valueOf(j));
        sparseArray.put(4, Integer.valueOf(i));
        sparseArray.put(5, Boolean.valueOf(z));
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st
    public String pglArmorCallApi2getProperty(String str, String str2) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st
    public void pglArmorCallApi2src(long j, int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        sparseArray.put(1, Long.valueOf(j));
        sparseArray.put(3, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st
    public void pglArmorCallApiCancelListener() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 19);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st
    public boolean registerHarSensors() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 17);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.ze.st
    public void setHARSensorCallBack(st.InterfaceC0328st interfaceC0328st) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 16);
        if (interfaceC0328st != null) {
            interfaceC0328st = new ix(interfaceC0328st);
        }
        sparseArray.put(1, interfaceC0328st);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st
    public boolean signVerifyMD5withRSA(String str, String str2) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.ze.st
    public void softDecTool2ua(double d, long j) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        sparseArray.put(1, Double.valueOf(d));
        sparseArray.put(3, Long.valueOf(j));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st
    public void updateHARSettings(JSONObject jSONObject) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 23);
        sparseArray.put(1, jSONObject);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st
    public void updateNetworkStatus(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 21);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st
    public void updateScreenStatus(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 20);
        sparseArray.put(1, str);
        this.st.apply(sparseArray);
    }
}
