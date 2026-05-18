package com.byazt.eo;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig;
import java.util.Map;
import java.util.function.Supplier;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1047, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static final SparseArray<Object> st(final IMediationConfig iMediationConfig) {
        com.byazt.n.l st = com.byazt.n.l.st();
        if (iMediationConfig == null) {
            return null;
        }
        st.st(264101, new Supplier<String>() { // from class: com.byazt.eo.st.1
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                return IMediationConfig.this.getPublisherDid();
            }
        });
        st.st(264102, new Supplier<Boolean>() { // from class: com.byazt.eo.st.3
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(IMediationConfig.this.isOpenAdnTest());
            }
        });
        st.st(264103, iMediationConfig.getMediationConfigUserInfoForSegment() != null ? l.st(iMediationConfig.getMediationConfigUserInfoForSegment()) : null);
        st.st(264104, new Supplier<Map<String, Object>>() { // from class: com.byazt.eo.st.4
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> get() {
                return IMediationConfig.this.getLocalExtra();
            }
        });
        st.st(264105, new Supplier<Boolean>() { // from class: com.byazt.eo.st.5
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(IMediationConfig.this.getHttps());
            }
        });
        st.st(264106, new Supplier<JSONObject>() { // from class: com.byazt.eo.st.6
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public JSONObject get() {
                return IMediationConfig.this.getCustomLocalConfig();
            }
        });
        st.st(264107, new Supplier<String>() { // from class: com.byazt.eo.st.7
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                return IMediationConfig.this.getOpensdkVer();
            }
        });
        st.st(264108, new Supplier<Boolean>() { // from class: com.byazt.eo.st.8
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(IMediationConfig.this.isWxInstalled());
            }
        });
        st.st(264109, new Supplier<Boolean>() { // from class: com.byazt.eo.st.9
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(IMediationConfig.this.isSupportH265());
            }
        });
        st.st(264110, new Supplier<Boolean>() { // from class: com.byazt.eo.st.10
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(IMediationConfig.this.isSupportSplashZoomout());
            }
        });
        st.st(264111, new Supplier<String>() { // from class: com.byazt.eo.st.2
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                return IMediationConfig.this.wxAppId();
            }
        });
        return st.ix().sparseArray();
    }
}
