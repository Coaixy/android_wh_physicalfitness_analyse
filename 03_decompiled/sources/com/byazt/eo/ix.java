package com.byazt.eo;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.mediation.init.IMediationPrivacyConfig;
import java.util.List;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 1047, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static final SparseArray<Object> st(final IMediationPrivacyConfig iMediationPrivacyConfig) {
        com.byazt.n.l st = com.byazt.n.l.st();
        if (iMediationPrivacyConfig == null) {
            return null;
        }
        st.st(262114, new Supplier<List<String>>() { // from class: com.byazt.eo.ix.1
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public List<String> get() {
                return IMediationPrivacyConfig.this.getCustomAppList();
            }
        });
        st.st(262115, new Supplier<List<String>>() { // from class: com.byazt.eo.ix.2
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public List<String> get() {
                return IMediationPrivacyConfig.this.getCustomDevImeis();
            }
        });
        st.st(262116, new Supplier<Boolean>() { // from class: com.byazt.eo.ix.3
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(IMediationPrivacyConfig.this.isCanUseOaid());
            }
        });
        st.st(262117, new Supplier<Boolean>() { // from class: com.byazt.eo.ix.4
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(IMediationPrivacyConfig.this.isLimitPersonalAds());
            }
        });
        st.st(262118, new Supplier<Boolean>() { // from class: com.byazt.eo.ix.5
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(IMediationPrivacyConfig.this.isProgrammaticRecommend());
            }
        });
        return st.ix().sparseArray();
    }
}
