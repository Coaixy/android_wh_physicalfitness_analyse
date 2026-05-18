package com.byazt.pk;

import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 166, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v {
    public static final String st = "TTMediationSDK_" + v.class.getSimpleName();
    public Map<String, Pair<String, String>> ix;

    @com.byazt.od.st(st = {0, 1, 166, 810})
    public static class st {
        public static v st = new v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public mi k(String str, String str2) {
        return dm.st().ix(str, str2);
    }

    public void delete(String str, String str2) {
        dm.st().st(str, str2);
    }

    public boolean l(String str, String str2) {
        com.byazt.orw.ix.st(st, "adn checkFreqctl ritId = " + str + " adnSlotId = " + str2);
        mi k = k(str, str2);
        if (k == null || !k.dm()) {
            return true;
        }
        for (eb ebVar : k.v()) {
            Date date = new Date();
            String str3 = st;
            com.byazt.orw.ix.st(str3, "adn checkFreqctl ritId = " + str + " adnSlotId = " + str2 + "  date = " + date.getTime() + " item.getEffectiveTime() = " + ebVar.k());
            if (date.getTime() > ebVar.k()) {
                st(k, ebVar.l(), 0);
                st(k, ebVar.l(), re.st(ebVar.ix()));
                com.byazt.orw.ix.st(str3, "adn checkFreqctl 有效期外计数需要清0，过期时间需要更新 = " + ebVar.l());
            } else {
                if (ebVar.eb() >= ebVar.st()) {
                    com.byazt.orw.ix.st(str3, "adn checkFreqctl 到了上线不可以展示 ritId = " + str + " adnSlotId = " + str2 + " ruleId = " + ebVar.l() + " count = " + ebVar.eb());
                    Map<String, Pair<String, String>> map = this.ix;
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(BundleUtil.UNDERLINE_TAG);
                    sb.append(str2);
                    String sb2 = sb.toString();
                    String l = ebVar.l();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(ebVar.eb());
                    map.put(sb2, new Pair<>(l, sb3.toString()));
                    return false;
                }
                com.byazt.orw.ix.st(str3, "adn checkFreqctl 未到上线可以展示 ritId = " + str + " adnSlotId = " + str2 + " ruleId = " + ebVar.l() + " count = " + ebVar.eb());
            }
        }
        return true;
    }

    private v() {
        this.ix = new ConcurrentHashMap();
    }

    public void ix(final String str, final String str2) {
        com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.pk.v.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.orw.ix.st(v.st, "adn addShowFreqctlCount ritId = " + str + " adnSlotId = " + str2);
                mi k = v.this.k(str, str2);
                if (k == null || !k.dm()) {
                    return;
                }
                for (eb ebVar : k.v()) {
                    if (ebVar.eb() < ebVar.st()) {
                        v.this.st(k, ebVar.l(), ebVar.eb() + 1);
                    }
                }
            }
        });
    }

    public static v st() {
        return st.st;
    }

    public void ix(mi miVar) {
        t.st().ix(miVar);
    }

    public Pair<String, String> st(String str, String str2) {
        return this.ix.get(str + BundleUtil.UNDERLINE_TAG + str2);
    }

    public boolean st(mi miVar) {
        if (miVar == null) {
            return false;
        }
        mi k = k(miVar.ix(), miVar.l());
        if (k == null) {
            com.byazt.orw.ix.st(st, "adn freqctl 规则为空直接存储");
            return true;
        }
        if (TextUtils.isEmpty(miVar.re())) {
            com.byazt.orw.ix.st(st, "adn freqctl version 为空 清空本地数据 ");
            delete(k.ix(), k.l());
            return false;
        }
        if (TextUtils.equals(k.re(), miVar.re())) {
            com.byazt.orw.ix.st(st, "adn freqctl version 一致 version = " + k.re() + " 无需处理");
            return false;
        }
        com.byazt.orw.ix.st(st, "adn freqctl version不一致，缓存新规则 old version = " + k.re() + "  new version " + miVar.re());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(mi miVar, String str, int i) {
        dm.st().st(miVar, str, i);
    }

    private void st(mi miVar, String str, long j) {
        dm.st().st(miVar, str, j);
    }
}
