package com.byazt.cwz;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.esl.l;
import com.byazt.hxk.mi;
import com.byazt.wf.ix;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1560, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static final List<String> l;
    public final Map<String, Integer> st = new HashMap();
    public final Map<String, Integer> ix = new HashMap();

    static {
        ArrayList arrayList = new ArrayList();
        l = arrayList;
        arrayList.add(MediationConstant.ADN_GDT);
        arrayList.add("baidu");
        arrayList.add(MediationConstant.ADN_KS);
        arrayList.add(MediationConstant.ADN_PANGLE);
        arrayList.add(MediationConstant.ADN_SIGMOB);
        arrayList.add("gromoreExtra");
    }

    public void ix(String str, String str2, int i) {
        this.ix.put(str + BundleUtil.UNDERLINE_TAG + str2, Integer.valueOf(i));
    }

    public void st(String str, String str2, int i) {
        this.st.put(str + BundleUtil.UNDERLINE_TAG + str2, Integer.valueOf(i));
    }

    public int ix(String str, String str2) {
        Integer num = this.ix.get(str + BundleUtil.UNDERLINE_TAG + str2);
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    public int st(String str, String str2) {
        Integer num = this.st.get(str + BundleUtil.UNDERLINE_TAG + str2);
        if (num != null) {
            return num.intValue();
        }
        return 1800000;
    }

    public int st(mi miVar, ix ixVar, ix ixVar2, String str) {
        if (miVar == null || miVar.st == null) {
            return 4;
        }
        String q = ixVar2 != null ? ixVar2.q() : "";
        String px = miVar.st.px();
        String oy = miVar.st.oy();
        Integer re = miVar.st.re();
        if (re.intValue() == 1) {
            if (miVar.st.ja()) {
                com.byazt.orw.ix.st("TTMediationSDK", "--==-- " + str + ":广告已show过 ---: " + px + ", adSlotId: " + oy);
                return 7;
            }
            if (st(q, miVar.st)) {
                com.byazt.orw.ix.st("TTMediationSDK", "--==-- " + str + ":广告过期了(M配置) ---: " + px + ", adSlotId: " + oy);
                return 2;
            }
            if (!st(ixVar, ixVar2, miVar.st)) {
                com.byazt.orw.ix.st("TTMediationSDK", "--==-- " + str + ":AdSlot不符合 ---: " + px + ", adSlotId: " + oy);
                return 6;
            }
            com.byazt.orw.ix.st("TTMediationSDK", "--==-- " + str + ":复用成功：---" + px + ", adSlotId: " + oy);
            return -1;
        }
        if (miVar.st.ja()) {
            com.byazt.orw.ix.st("TTMediationSDK", "--==-- " + str + ":广告已show过 ---: " + px + ", adSlotId: " + oy);
            return 7;
        }
        if (re.intValue() == 3) {
            com.byazt.orw.ix.st("TTMediationSDK", "--==-- " + str + ":广告过期了(adn api) ---: " + px + ", adSlotId: " + oy);
            return 1;
        }
        if (re.intValue() == 4) {
            com.byazt.orw.ix.st("TTMediationSDK", "--==-- " + str + ":isReady是false ---: " + px + ", adSlotId: " + oy);
            return 5;
        }
        if (!st(ixVar, ixVar2, miVar.st)) {
            com.byazt.orw.ix.st("TTMediationSDK", "--==-- " + str + ":AdSlot不符合 ---: " + px + ", adSlotId: " + oy);
            return 6;
        }
        com.byazt.orw.ix.st("TTMediationSDK", "--==-- " + str + ":复用成功：---" + px + ", adSlotId: " + oy);
        return -1;
    }

    public final boolean st(String str, l lVar) {
        if (lVar == null || lVar.eb()) {
            com.byazt.orw.ix.st("TTMediationSDK", "--==-- 广告已经destroy了，视为过期 ------");
            return true;
        }
        boolean z = SystemClock.elapsedRealtime() > lVar.nh() + ((long) st(str, lVar.oy()));
        com.byazt.orw.ix.st("TTMediationSDK", "--==-- 使用了配置的过期时间进行判断 ------");
        return z;
    }

    public static boolean st(ix ixVar, ix ixVar2, l lVar) {
        if (ixVar != null && ixVar2 != null) {
            if (ixVar.z() != ixVar2.z()) {
                com.byazt.orw.ix.st("TMe", "--==-- orientation, a1: " + ixVar.z() + ", a2: " + ixVar2.z());
                return false;
            }
            if (ixVar.ab() != ixVar2.ab()) {
                com.byazt.orw.ix.st("TMe", "--==-- isMuted, a1: " + ixVar.ab() + ", a2: " + ixVar2.ab());
                return false;
            }
            if (ixVar.jf() != ixVar2.jf()) {
                com.byazt.orw.ix.st("TMe", "--==-- ImgWidth, a1: " + ixVar.jf() + ", a2: " + ixVar2.jf());
                return false;
            }
            if (ixVar.i() != ixVar2.i()) {
                com.byazt.orw.ix.st("TMe", "--==-- ImgHeight, a1: " + ixVar.i() + ", a2: " + ixVar2.i());
                return false;
            }
            if (ixVar.c() != null && ixVar2.c() != null) {
                if (!ixVar.c().equals(ixVar2.c())) {
                    com.byazt.orw.ix.st("TMe", "--==-- rewardName, a1: " + ixVar.c() + ", a2: " + ixVar2.c());
                    return false;
                }
            } else if (ixVar.c() != null || ixVar2.c() != null) {
                com.byazt.orw.ix.st("TMe", "--==-- rewardName=null, a1: " + ixVar.c() + ", a2: " + ixVar2.c());
                return false;
            }
            if (ixVar.dw() != ixVar2.dw()) {
                com.byazt.orw.ix.st("TMe", "--==-- rewardAmount, a1: " + ixVar.dw() + ", a2: " + ixVar2.dw());
                return false;
            }
            if (ixVar.qj() != null && ixVar2.qj() != null) {
                if (!ixVar.qj().equals(ixVar2.qj())) {
                    com.byazt.orw.ix.st("TMe", "--==-- reward, userId, a1: " + ixVar.qj() + ", a2: " + ixVar2.qj());
                    return false;
                }
            } else if (ixVar.qj() != null || ixVar2.qj() != null) {
                com.byazt.orw.ix.st("TMe", "--==-- reward, userId=null, a1: " + ixVar.qj() + ", a2: " + ixVar2.qj());
                return false;
            }
            if (ixVar.y() != null && ixVar2.y() != null) {
                if (st(ixVar.y(), ixVar2.y())) {
                    return true;
                }
                com.byazt.orw.ix.st("TMe", "--==-- customData, a1: " + ixVar.y().toString() + ", a2: " + ixVar2.y().toString());
                return false;
            }
            if (ixVar.y() == null && ixVar2.y() == null) {
                return true;
            }
            com.byazt.orw.ix.st("TMe", "--==-- customData=null, a1: " + ixVar.y() + ", a2: " + ixVar2.y());
            return false;
        }
        com.byazt.orw.ix.st("TMe", "--==-- adSlot = null, a1: " + ixVar + ", a2: " + ixVar2);
        return false;
    }

    public static boolean st(Map<String, Object> map, Map<String, Object> map2) {
        if (map == null && map2 == null) {
            return true;
        }
        if (map == null || map2 == null) {
            return false;
        }
        for (String str : l) {
            if (!TextUtils.isEmpty(str)) {
                Object obj = map.get(str);
                String str2 = obj instanceof String ? (String) obj : null;
                Object obj2 = map2.get(str);
                String str3 = obj2 instanceof String ? (String) obj2 : null;
                if (str2 != null || str3 != null) {
                    if (!TextUtils.equals(str2, str3)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
