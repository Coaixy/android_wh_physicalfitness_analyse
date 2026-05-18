package com.byazt.zx;

import android.content.Context;
import android.util.SparseArray;
import android.view.MotionEvent;
import com.byakv.z.SoftDecTool;
import com.byazt.eg.mi;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.lv.k;
import com.byazt.ze.st;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1042, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements com.byazt.ze.st, Function {
    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                return encrypt((byte[]) sparseArray.get(1));
            case 2:
                return Boolean.valueOf(getArmorLoadStatus());
            case 3:
                return decryptWithCBC((String) sparseArray.get(1));
            case 4:
                return decrypt((byte[]) sparseArray.get(1));
            case 5:
                return Boolean.valueOf(signVerifyMD5withRSA((String) sparseArray.get(1), (String) sparseArray.get(2)));
            case 6:
                return Boolean.valueOf(detectHostLocalIp((String) sparseArray.get(1)));
            case 7:
                return getSoftChara();
            case 8:
                pglArmorCallApi2c((MotionEvent) sparseArray.get(1));
                return null;
            case 9:
                return pglArmorCallApi2ccc((String) sparseArray.get(1), ((Long) sparseArray.get(2)).longValue(), ((Integer) sparseArray.get(3)).intValue(), ((Boolean) sparseArray.get(4)).booleanValue());
            case 10:
                pglArmorCallApi2src(((Long) sparseArray.get(1)).longValue(), ((Integer) sparseArray.get(2)).intValue());
                return null;
            case 11:
                return pglArmorCallApi2getProperty((String) sparseArray.get(1), (String) sparseArray.get(2));
            case 12:
                return getArmorContext();
            case 13:
                return getArchEnv();
            case 14:
            case 26:
            default:
                return null;
            case 15:
                softDecTool2ua(((Double) sparseArray.get(1)).doubleValue(), ((Long) sparseArray.get(2)).longValue());
                return null;
            case 16:
                Object obj2 = sparseArray.get(1);
                if (obj2 != null) {
                    obj2 = new com.byazt.ze.ix((Function) obj2);
                }
                setHARSensorCallBack((st.InterfaceC0328st) obj2);
                return null;
            case 17:
                return Boolean.valueOf(registerHarSensors());
            case 18:
                Object obj3 = sparseArray.get(1);
                if (obj3 != null) {
                    obj3 = new com.byazt.ze.l((Function) obj3);
                }
                initPglArmorCallApi((st.ix) obj3);
                return null;
            case 19:
                pglArmorCallApiCancelListener();
                return null;
            case 20:
                updateScreenStatus((String) sparseArray.get(1));
                return null;
            case 21:
                updateNetworkStatus(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 22:
                return Integer.valueOf(getSpecificArmorLoadStatus());
            case 23:
                updateHARSettings((JSONObject) sparseArray.get(1));
                return null;
            case 24:
                initPglCryptUtils();
                return null;
            case 25:
                return Boolean.valueOf(enableSetHARSensorCallBack(((Integer) sparseArray.get(1)).intValue()));
            case 27:
                return encryptBody((JSONObject) sparseArray.get(1));
        }
    }

    @Override // com.byazt.ze.st
    public byte[] decrypt(byte[] bArr) {
        return com.byazt.eg.lg.st().ix(bArr);
    }

    @Override // com.byazt.ze.st
    public String decryptWithCBC(String str) {
        return com.byazt.eg.lg.st().st(str);
    }

    @Override // com.byazt.ze.st
    public boolean detectHostLocalIp(String str) {
        return com.byazt.eg.k.st(str);
    }

    @Override // com.byazt.ze.st
    public boolean enableSetHARSensorCallBack(int i) {
        long currentTimeMillis = System.currentTimeMillis();
        boolean ix = com.byazt.lv.eb.st().ix();
        boolean z = ((long) (i - 1)) % com.byazt.lv.eb.st().eb() == 0;
        boolean z2 = currentTimeMillis - com.byazt.lv.k.st().k() > com.byazt.lv.eb.st().k();
        boolean l = com.byazt.lv.k.st().l();
        com.byazt.lv.eb.st();
        com.byazt.lv.eb.st();
        com.byazt.lv.eb.st();
        com.byazt.lv.eb.st();
        double d = SoftDecTool.acs;
        long j = SoftDecTool.act;
        return z && z2 && ix && !l;
    }

    @Override // com.byazt.ze.st
    public byte[] encrypt(byte[] bArr) {
        return com.byazt.eg.lg.st().st(bArr);
    }

    @Override // com.byazt.ze.st
    public String encryptBody(JSONObject jSONObject) {
        JSONObject st = com.byazt.eg.lg.st().st(jSONObject);
        return st != null ? st.toString() : "";
    }

    @Override // com.byazt.ze.st
    public String getArchEnv() {
        return com.byazt.eg.re.ix();
    }

    @Override // com.byazt.ze.st
    public Context getArmorContext() {
        return com.byazt.eg.re.l();
    }

    @Override // com.byazt.ze.st
    public boolean getArmorLoadStatus() {
        return com.byazt.eg.lg.ix();
    }

    @Override // com.byazt.ze.st
    public String getSoftChara() {
        return com.byazt.eg.re.st(com.byazt.iv.eb.st);
    }

    @Override // com.byazt.ze.st
    public int getSpecificArmorLoadStatus() {
        return com.byazt.eg.lg.l();
    }

    @Override // com.byazt.ze.st
    public void initPglArmorCallApi(final st.ix ixVar) {
        mi.st st = new mi.st(jf.getContext(), z.mi(), "7421").st(true);
        st.st(new com.byazt.eg.dm() { // from class: com.byazt.zx.ix.2
            @Override // com.byazt.eg.dm
            public void st(long j, boolean z) {
                ixVar.setCryptInitStatus(j, z);
            }

            @Override // com.byazt.eg.dm
            public void st(String str, JSONObject jSONObject) {
                ixVar.reportSoftDecData(str, jSONObject);
            }

            @Override // com.byazt.eg.dm
            public long st() {
                return ixVar.getArmorFlags();
            }
        });
        com.byazt.eg.re.st(st.st());
    }

    @Override // com.byazt.ze.st
    public void initPglCryptUtils() {
        com.byazt.eg.lg.st();
    }

    @Override // com.byazt.ze.st
    public void pglArmorCallApi2c(MotionEvent motionEvent) {
        com.byazt.eg.re.st(motionEvent);
    }

    @Override // com.byazt.ze.st
    public String pglArmorCallApi2ccc(String str, long j, int i, boolean z) {
        return com.byazt.eg.re.st(str, j, i, z);
    }

    @Override // com.byazt.ze.st
    public String pglArmorCallApi2getProperty(String str, String str2) {
        return com.byazt.eg.re.st(str, str2);
    }

    @Override // com.byazt.ze.st
    public void pglArmorCallApi2src(long j, int i) {
        com.byazt.eg.re.st(j, i);
    }

    @Override // com.byazt.ze.st
    public void pglArmorCallApiCancelListener() {
        com.byazt.eg.re.st();
    }

    @Override // com.byazt.ze.st
    public boolean registerHarSensors() {
        return com.byazt.lv.k.st().ix();
    }

    @Override // com.byazt.ze.st
    public void setHARSensorCallBack(final st.InterfaceC0328st interfaceC0328st) {
        com.byazt.lv.k.st().st(new k.st() { // from class: com.byazt.zx.ix.1
            @Override // com.byazt.lv.k.st
            public void st(JSONObject jSONObject) {
                interfaceC0328st.reportSensorData(jSONObject);
            }
        });
    }

    @Override // com.byazt.ze.st
    public boolean signVerifyMD5withRSA(String str, String str2) throws Exception {
        return com.byazt.eg.k.st(str, str2);
    }

    @Override // com.byazt.ze.st
    public void softDecTool2ua(double d, long j) {
        SoftDecTool.ua(d, j);
        double d2 = SoftDecTool.acs;
    }

    @Override // com.byazt.ze.st
    public void updateHARSettings(JSONObject jSONObject) {
        com.byazt.lv.eb.st().st(jSONObject);
    }

    @Override // com.byazt.ze.st
    public void updateNetworkStatus(int i) {
        com.byazt.lv.ix.st().st(i);
    }

    @Override // com.byazt.ze.st
    public void updateScreenStatus(String str) {
        com.byazt.lv.ix.st().ix(str);
    }
}
