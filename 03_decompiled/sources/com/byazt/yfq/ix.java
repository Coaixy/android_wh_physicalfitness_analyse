package com.byazt.yfq;

import com.byazt.ip.re;
import com.byazt.jcf.ix;
import com.byazt.xl.l;
import com.bytedance.pangle.log.ZeusLogger;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 2124, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static boolean st(String str, boolean z, boolean z2, String str2, int i, int i2) {
        int i3;
        int i4;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            new st(new com.byazt.php.st().st(str)).st(z, z2);
            if (i2 == 0) {
                return true;
            }
            if (i2 == 1) {
                i4 = ix.st.st;
            } else {
                if (i2 != 2) {
                    i3 = 0;
                    String str3 = "rmSo:" + z2 + " rmDex:" + z;
                    ZeusLogger.d(ZeusLogger.TAG, "[shootsTag]".concat(String.valueOf(str3)));
                    st(i3, str2, i, System.currentTimeMillis() - currentTimeMillis, (Throwable) null, str3);
                    return true;
                }
                i4 = ix.st.ix;
            }
            i3 = i4;
            String str32 = "rmSo:" + z2 + " rmDex:" + z;
            ZeusLogger.d(ZeusLogger.TAG, "[shootsTag]".concat(String.valueOf(str32)));
            st(i3, str2, i, System.currentTimeMillis() - currentTimeMillis, (Throwable) null, str32);
            return true;
        } catch (Throwable th) {
            try {
                ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "rmEntries failed. zipFile:" + str + " rmDex:" + z + " rmSO:" + z2, th);
                if (i2 != 0) {
                    int i5 = i2 == 1 ? ix.st.l : i2 == 2 ? ix.st.k : 0;
                    String str4 = "rmSo:" + z2 + " rmDex:" + z;
                    ZeusLogger.d(ZeusLogger.TAG, "[shootsTag]".concat(String.valueOf(str4)));
                    st(i5, str2, i, System.currentTimeMillis() - currentTimeMillis, th, str4);
                }
                return false;
            } finally {
            }
        }
    }

    private static void st(int i, String str, int i2, long j, Throwable th, String str2) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.putOpt("status_code", l.st(Integer.valueOf(i)));
            jSONObject.putOpt("plugin_package_name", l.st(str));
            jSONObject.putOpt("version_code", l.st(Integer.valueOf(i2)));
            jSONObject3.putOpt("duration", Integer.valueOf(l.ix(Long.valueOf(j))));
            jSONObject2.putOpt("message", str2 + l.st(th));
        } catch (JSONException e) {
            re.st(e);
        }
        com.byazt.jcf.ix.st().st(com.byazt.jcf.ix.m, jSONObject, jSONObject3, jSONObject2);
    }
}
