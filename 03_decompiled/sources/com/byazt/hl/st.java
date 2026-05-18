package com.byazt.hl;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.AdConfig;
import java.util.Map;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 1362, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static SparseArray<Object> st(final AdConfig adConfig) {
        if (adConfig == null) {
            return new SparseArray<>();
        }
        com.byazt.n.l st = com.byazt.n.l.st();
        st.st(261001, adConfig.getAppId());
        st.st(261002, adConfig.getAppName());
        st.st(261003, adConfig.isPaid());
        st.st(261004, adConfig.getKeywords());
        st.st(261005, adConfig.getData());
        st.st(261006, adConfig.getTitleBarTheme());
        st.st(261007, adConfig.isAllowShowNotify());
        st.st(261008, adConfig.isDebug());
        st.st(261009, adConfig.getDirectDownloadNetworkType());
        st.st(261011, adConfig.isSupportMultiProcess());
        st.st(261012, k.st(adConfig.getCustomController()));
        st.st(261013, new Supplier<Integer>() { // from class: com.byazt.hl.st.1
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AdConfig.this.getPluginUpdateConfig());
            }
        });
        st.st(261014, new Supplier<Integer>() { // from class: com.byazt.hl.st.2
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AdConfig.this.getAgeGroup());
            }
        });
        st.st(261015, new Supplier<Integer>() { // from class: com.byazt.hl.st.3
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AdConfig.this.getThemeStatus());
            }
        });
        st.st(261016, adConfig.getMediationConfig() != null ? com.byazt.eo.st.st(adConfig.getMediationConfig()) : null);
        st.st(261017, adConfig.isUseMediation());
        st.st(261018, new Supplier<Map<String, Object>>() { // from class: com.byazt.hl.st.4
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> get() {
                return AdConfig.this.getInitExtra();
            }
        });
        return st.ix().sparseArray();
    }
}
