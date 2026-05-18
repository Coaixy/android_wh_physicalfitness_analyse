package com.byazt.pk;

import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 166, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public Map<String, ConcurrentHashMap<String, com.byazt.pk.st>> ix;
    public Map<String, ix> st;

    @com.byazt.od.st(st = {0, 1, 166, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st {
        public static l st = new l();
    }

    public static l st() {
        return st.st;
    }

    private l() {
        this.ix = new ConcurrentHashMap();
    }

    public void st(ConcurrentHashMap<String, ix> concurrentHashMap) {
        this.st = concurrentHashMap;
        if (concurrentHashMap != null) {
            com.byazt.orw.ix.st("TTMediationSDK_AdnShowControl", "mAdnControlMap = ".concat(String.valueOf(concurrentHashMap)));
        } else {
            com.byazt.orw.ix.st("TTMediationSDK_AdnShowControl", "mAdnControlMap is null ");
        }
    }

    public void st(String str, String str2, String str3) {
        com.byazt.orw.ix.st("TTMediationSDK_AdnShowControl", "setAdnError adnName = " + str + " slotId = " + str2 + " error = " + str3);
        Map<String, ix> map = this.st;
        ix ixVar = map != null ? map.get(str) : null;
        if (ixVar != null) {
            for (String str4 : ixVar.ix()) {
                if (TextUtils.equals(str4, str3)) {
                    com.byazt.orw.ix.st("TTMediationSDK_AdnShowControl", "setAdnError 命中errorCode = ".concat(String.valueOf(str4)));
                    long time = new Date().getTime() + ixVar.st();
                    com.byazt.orw.ix.st("TTMediationSDK_AdnShowControl", "setAdnError 更新时间 = " + re.ix(time));
                    com.byazt.pk.st stVar = new com.byazt.pk.st(str, str2, time);
                    if (this.ix != null) {
                        ConcurrentHashMap<String, com.byazt.pk.st> concurrentHashMap = new ConcurrentHashMap<>();
                        concurrentHashMap.put(str2, stVar);
                        this.ix.put(str, concurrentHashMap);
                        com.byazt.orw.ix.st("TTMediationSDK_AdnShowControl", "setAdnError mAdnControlMap = " + this.ix);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public com.byazt.rc.st st(String str, String str2) {
        com.byazt.pk.st stVar;
        ConcurrentHashMap<String, com.byazt.pk.st> concurrentHashMap;
        com.byazt.orw.ix.st("TTMediationSDK_AdnShowControl", "checkLoad adnName = " + str + " slotId = " + str2);
        Map<String, ConcurrentHashMap<String, com.byazt.pk.st>> map = this.ix;
        if (map == null || (concurrentHashMap = map.get(str)) == null) {
            stVar = null;
        } else {
            stVar = concurrentHashMap.get(str2);
            com.byazt.orw.ix.st("TTMediationSDK_AdnShowControl", "checkLoad 取出的showBean = ".concat(String.valueOf(stVar)));
        }
        if (stVar != null && stVar.st() != 0) {
            long time = new Date().getTime();
            if (time <= stVar.st()) {
                com.byazt.orw.ix.st("TTMediationSDK_AdnShowControl", "checkLoad 当前时间 = " + re.ix(time));
                com.byazt.orw.ix.st("TTMediationSDK_AdnShowControl", "checkLoad 规则有效时间 = " + re.ix(stVar.st()));
                return new com.byazt.irm.st(40044, com.byazt.rc.st.st(40044));
            }
        }
        return null;
    }
}
