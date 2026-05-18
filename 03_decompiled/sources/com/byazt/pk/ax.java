package com.byazt.pk;

import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 166, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ax {
    public static volatile ax st;
    public Map<String, List<ix>> ix;
    public Map<String, ConcurrentHashMap<String, st>> l = new ConcurrentHashMap();

    private ax() {
    }

    public static ax st() {
        if (st == null) {
            synchronized (ax.class) {
                try {
                    if (st == null) {
                        st = new ax();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void st(ConcurrentHashMap<String, List<ix>> concurrentHashMap) {
        this.ix = concurrentHashMap;
        if (concurrentHashMap == null) {
            com.byazt.orw.ix.st("TTMediationSDK_RitAdnShowControl", "mRitAdnControlConfigMap is null ");
            return;
        }
        com.byazt.orw.ix.st("TTMediationSDK_RitAdnShowControl", "mRitAdnControlConfigMap = " + this.ix);
    }

    public void st(String str, String str2, String str3, String str4) {
        List<ix> list;
        ix ixVar;
        com.byazt.orw.ix.st("TTMediationSDK_RitAdnShowControl", "setRitAdnError rit_level adnName = " + str2 + " slotId = " + str3 + " error = " + str4);
        Map<String, List<ix>> map = this.ix;
        if (map == null || (list = map.get(str2)) == null || list.size() == 0) {
            return;
        }
        Iterator<ix> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                ixVar = it.next();
                if (ixVar.l().contains(str)) {
                    break;
                }
            } else {
                ixVar = null;
                break;
            }
        }
        if (ixVar != null) {
            for (String str5 : ixVar.ix()) {
                if (TextUtils.equals(str5, str4)) {
                    com.byazt.orw.ix.st("TTMediationSDK_RitAdnShowControl", "setAdnError rit_level 命中errorCode = ".concat(String.valueOf(str5)));
                    long time = new Date().getTime() + ixVar.st();
                    com.byazt.orw.ix.st("TTMediationSDK_RitAdnShowControl", "setRitAdnError rit_level 更新时间 = " + re.ix(time));
                    st stVar = new st(str2, str3, time, str4);
                    Map<String, ConcurrentHashMap<String, st>> map2 = this.l;
                    if (map2 != null) {
                        ConcurrentHashMap<String, st> concurrentHashMap = map2.get(str2);
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap<>();
                        }
                        concurrentHashMap.put(str + BundleUtil.UNDERLINE_TAG + str3, stVar);
                        this.l.put(str2, concurrentHashMap);
                        StringBuilder sb = new StringBuilder("setRitAdnError rit_level mAdnControlMap = ");
                        sb.append(this.l);
                        com.byazt.orw.ix.st("TTMediationSDK_RitAdnShowControl", sb.toString());
                        return;
                    }
                    return;
                }
            }
        }
    }

    public com.byazt.rc.st st(String str, String str2, String str3) {
        st stVar;
        ConcurrentHashMap<String, st> concurrentHashMap;
        com.byazt.orw.ix.st("TTMediationSDK_RitAdnShowControl", "checkLoad rit_level adnName = " + str2 + " slotId = " + str3 + " primeRit = " + str);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            Map<String, ConcurrentHashMap<String, st>> map = this.l;
            if (map == null || (concurrentHashMap = map.get(str2)) == null) {
                stVar = null;
            } else {
                stVar = concurrentHashMap.get(str + BundleUtil.UNDERLINE_TAG + str3);
                com.byazt.orw.ix.st("TTMediationSDK_RitAdnShowControl", "checkLoad rit_level 取出的showBean = ".concat(String.valueOf(stVar)));
            }
            if (stVar != null && stVar.st() != 0) {
                long time = new Date().getTime();
                if (time <= stVar.st()) {
                    com.byazt.orw.ix.st("TTMediationSDK_RitAdnShowControl", "checkLoad rit_level 当前时间 = " + re.ix(time));
                    com.byazt.orw.ix.st("TTMediationSDK_RitAdnShowControl", "checkLoad rit_level 规则有效时间 = " + re.ix(stVar.st()));
                    return new com.byazt.irm.st(40064, com.byazt.rc.st.st(40064) + ", " + stVar.ix());
                }
            }
        }
        return null;
    }

    public boolean st(String str, String str2) {
        Map<String, List<ix>> map;
        List<ix> list;
        com.byazt.orw.ix.st("TTMediationSDK_RitAdnShowControl", "hasRitAdnConfig rit_level adnName = " + str2 + " primeRit = " + str);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && (map = this.ix) != null && map.size() != 0 && (list = this.ix.get(str2)) != null && list.size() != 0) {
            Iterator<ix> it = list.iterator();
            while (it.hasNext()) {
                List<String> l = it.next().l();
                if (l != null && l.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
