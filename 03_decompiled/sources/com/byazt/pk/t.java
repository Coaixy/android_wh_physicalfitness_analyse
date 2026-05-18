package com.byazt.pk;

import android.text.TextUtils;
import android.util.Pair;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 166, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t {
    public Map<String, Pair<String, String>> ix;
    public Map<String, Long> st;

    @com.byazt.od.st(st = {0, 1, 166, 1038})
    public static class st {
        public static t st = new t();
    }

    public boolean dm(String str) {
        mi m = m(str);
        if (m == null || !m.dm()) {
            return true;
        }
        for (eb ebVar : m.v()) {
            Date date = new Date();
            com.byazt.orw.ix.st("TTMediationSDK_IntervalShowControl", "checkFreqctl date = " + date.getTime() + " item.getEffectiveTime() = " + ebVar.k());
            if (date.getTime() > ebVar.k()) {
                st(m, ebVar.l(), 0);
                st(m, ebVar.l(), re.st(ebVar.ix()));
                com.byazt.orw.ix.st("TTMediationSDK_IntervalShowControl", "checkFreqctl 有效期外计数需要清0，过期时间需要更新 = " + ebVar.l());
            } else {
                if (ebVar.eb() >= ebVar.st()) {
                    com.byazt.orw.ix.st("TTMediationSDK_IntervalShowControl", "checkFreqctl 到了上线不可以展示 ruleId = " + ebVar.l() + " count = " + ebVar.eb());
                    Map<String, Pair<String, String>> map = this.ix;
                    String l = ebVar.l();
                    StringBuilder sb = new StringBuilder();
                    sb.append(ebVar.eb());
                    map.put(str, new Pair<>(l, sb.toString()));
                    return false;
                }
                com.byazt.orw.ix.st("TTMediationSDK_IntervalShowControl", "checkFreqctl 未到上线可以展示 ruleId = " + ebVar.l() + " count = " + ebVar.eb());
            }
        }
        return true;
    }

    public lg eb(String str) {
        return m.st().ix(str);
    }

    public void ix() {
        this.ix = new ConcurrentHashMap();
        this.st = new ConcurrentHashMap();
    }

    public void k(String str) {
        m.st().st(str);
    }

    public boolean l(String str) {
        lg eb = eb(str);
        if (eb != null && eb.dm() && eb.sl()) {
            long time = new Date().getTime();
            long v = eb.v();
            long v2 = eb.v() + eb.lg();
            com.byazt.orw.ix.st("TTMediationSDK_IntervalShowControl", "checkPacing currentTime = " + re.ix(time) + " showTime = " + re.ix(v) + " pacingBean.getPacing() = " + eb.lg() + " pacingTime = " + re.ix(v2));
            if (time <= v2) {
                this.st.put(str, Long.valueOf(time - v));
                return false;
            }
        }
        return true;
    }

    public void lg(String str) {
        dm.st().st(str);
    }

    public mi m(String str) {
        return dm.st().ix(str);
    }

    public void mi(final String str) {
        com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.pk.t.2
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.orw.ix.st("TTMediationSDK_IntervalShowControl", "addShowFreqctlCount ritId = " + str);
                mi m = t.this.m(str);
                if (m == null || !m.dm()) {
                    return;
                }
                for (eb ebVar : m.v()) {
                    if (ebVar.eb() < ebVar.st()) {
                        t.this.st(m, ebVar.l(), ebVar.eb() + 1);
                    }
                }
            }
        });
    }

    public Pair<String, String> re(String str) {
        return this.ix.get(str);
    }

    private t() {
        ix();
    }

    public static t st() {
        return st.st;
    }

    public void ix(final String str) {
        com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.pk.t.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.orw.ix.st("TTMediationSDK_IntervalShowControl", "updateShowPacingTime ritId = " + str);
                lg eb = t.this.eb(str);
                if (eb == null || !eb.dm()) {
                    return;
                }
                Date date = new Date();
                com.byazt.orw.ix.st("TTMediationSDK_IntervalShowControl", "updateShowPacingTime save time = " + re.ix(date.getTime()));
                t.this.st(str, date.getTime());
            }
        });
    }

    public long st(String str) {
        Long l = this.st.get(str);
        if (l == null) {
            return -2L;
        }
        return l.longValue();
    }

    public void ix(lg lgVar) {
        m.st().st(lgVar);
    }

    public void ix(mi miVar) {
        dm.st().st(miVar);
    }

    public boolean st(lg lgVar) {
        if (lgVar == null) {
            return false;
        }
        lg eb = eb(lgVar.ix());
        if (eb == null) {
            com.byazt.orw.ix.st("TTMediationSDK_IntervalShowControl", "pacing 规则为空直接存储");
            return true;
        }
        if (TextUtils.isEmpty(lgVar.m())) {
            com.byazt.orw.ix.st("TTMediationSDK_IntervalShowControl", "pacing ruleId 为空 清空本地数据 ");
            k(lgVar.k());
            return false;
        }
        if (TextUtils.equals(eb.m(), lgVar.m())) {
            com.byazt.orw.ix.st("TTMediationSDK_IntervalShowControl", "pacing ruleId 一致 ruleId = " + eb.m() + " 无需处理");
            return false;
        }
        com.byazt.orw.ix.st("TTMediationSDK_IntervalShowControl", "pacing ruleId不一致，缓存新规则 old ruleId = " + eb.m() + "  new ruleId = " + lgVar.m());
        StringBuilder sb = new StringBuilder("pacing 删除 ritId = ");
        sb.append(lgVar.k());
        com.byazt.orw.ix.st("TTMediationSDK_IntervalShowControl", sb.toString());
        k(lgVar.k());
        return true;
    }

    public void st(String str, long j) {
        m.st().st(str, j);
    }

    public boolean st(mi miVar) {
        if (miVar == null) {
            return false;
        }
        mi m = m(miVar.ix());
        if (m == null) {
            com.byazt.orw.ix.st("TTMediationSDK_IntervalShowControl", "freqctl 规则为空直接存储");
            return true;
        }
        if (TextUtils.isEmpty(miVar.eb())) {
            com.byazt.orw.ix.st("TTMediationSDK_IntervalShowControl", "freqctl version 为空 清空本地数据 ");
            lg(m.ix());
            return false;
        }
        if (TextUtils.equals(m.eb(), miVar.eb())) {
            com.byazt.orw.ix.st("TTMediationSDK_IntervalShowControl", "freqctl version 一致 version = " + m.eb() + "无需处理");
            return false;
        }
        com.byazt.orw.ix.st("TTMediationSDK_IntervalShowControl", "freqctl version不一致，缓存新规则 old version = " + m.eb() + "  new version " + miVar.eb());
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
