package com.byazt.pk;

import com.huawei.hms.framework.common.BundleUtil;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 166, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public static final String st = "TTMediationSDK_" + dm.class.getSimpleName();
    public Map<String, mi> ix;
    public com.byazt.pe.st<mi> l;

    @com.byazt.od.st(st = {0, 1, 166, 109})
    public static class st {
        public static dm st = new dm();
    }

    public static dm st() {
        return st.st;
    }

    public mi ix(String str) {
        if (this.l != null) {
            Map<String, mi> map = this.ix;
            mi miVar = map != null ? map.get(str) : null;
            if (miVar != null) {
                return miVar;
            }
            mi query = this.l.query(str);
            if (query != null) {
                Map<String, mi> map2 = this.ix;
                if (map2 != null) {
                    map2.put(query.k(), query);
                }
                return query;
            }
        }
        return null;
    }

    private dm() {
        this.l = new com.byazt.pe.ix(com.byazt.cm.ix.getContext());
        this.ix = new ConcurrentHashMap();
    }

    public void st(String str) {
        if (this.l != null) {
            Map<String, mi> map = this.ix;
            if (map != null) {
                map.remove(str);
            }
            this.l.delete(str);
        }
    }

    public void st(String str, String str2) {
        if (this.l != null) {
            Map<String, mi> map = this.ix;
            if (map != null) {
                map.remove(str + BundleUtil.UNDERLINE_TAG + str2);
            }
            this.l.delete(str, str2);
        }
    }

    public mi ix(String str, String str2) {
        mi miVar;
        if (this.l != null) {
            Map<String, mi> map = this.ix;
            if (map != null) {
                miVar = map.get(str + BundleUtil.UNDERLINE_TAG + str2);
            } else {
                miVar = null;
            }
            if (miVar != null) {
                return miVar;
            }
            mi query = this.l.query(str, str2);
            if (query != null) {
                Map<String, mi> map2 = this.ix;
                if (map2 != null) {
                    map2.put(query.k(), query);
                }
                return query;
            }
        }
        return null;
    }

    public void st(mi miVar) {
        mi ix;
        eb ebVar;
        if (miVar.st()) {
            ix = ix(miVar.ix(), miVar.l());
        } else {
            ix = ix(miVar.ix());
        }
        if (ix == null) {
            if (this.l != null) {
                Map<String, mi> map = this.ix;
                if (map != null) {
                    map.put(miVar.k(), miVar);
                }
                this.l.ix(miVar);
                return;
            }
            return;
        }
        HashMap hashMap = new HashMap();
        for (eb ebVar2 : ix.v()) {
            hashMap.put(ebVar2.l(), ebVar2);
        }
        for (eb ebVar3 : miVar.v()) {
            if (hashMap.containsKey(ebVar3.l()) && (ebVar = (eb) hashMap.get(ebVar3.l())) != null) {
                ebVar3.st(ebVar);
            }
        }
        Map<String, mi> map2 = this.ix;
        if (map2 != null) {
            map2.put(miVar.k(), miVar);
        }
        ix(miVar);
    }

    public void ix(mi miVar) {
        if (this.l != null) {
            Map<String, mi> map = this.ix;
            if (map != null) {
                map.put(miVar.k(), miVar);
            }
            this.l.st(miVar);
        }
    }

    public void st(mi miVar, String str, int i) {
        if (this.l != null) {
            miVar.st(str, i);
            Map<String, mi> map = this.ix;
            if (map != null) {
                map.put(miVar.k(), miVar);
            }
            this.l.st(miVar);
        }
    }

    public void st(mi miVar, String str, long j) {
        if (this.l != null) {
            miVar.st(str, j);
            Map<String, mi> map = this.ix;
            if (map != null) {
                map.put(miVar.k(), miVar);
            }
            this.l.st(miVar);
        }
    }
}
