package com.byazt.hl;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTCustomController;
import java.util.Map;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 1362, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public static final SparseArray<Object> st(final TTCustomController tTCustomController) {
        com.byazt.n.l st = com.byazt.n.l.st();
        st.st(262101, new Supplier<Boolean>() { // from class: com.byazt.hl.k.1
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = TTCustomController.this;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUseLocation());
            }
        });
        st.st(262102, new Supplier<SparseArray<Object>>() { // from class: com.byazt.hl.k.8
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public SparseArray<Object> get() {
                TTCustomController tTCustomController2 = TTCustomController.this;
                return l.st(tTCustomController2 == null ? null : tTCustomController2.getTTLocation());
            }
        });
        st.st(262103, new Supplier<Boolean>() { // from class: com.byazt.hl.k.9
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = TTCustomController.this;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.alist());
            }
        });
        st.st(262104, new Supplier<Boolean>() { // from class: com.byazt.hl.k.10
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = TTCustomController.this;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUsePhoneState());
            }
        });
        st.st(262105, new Supplier<String>() { // from class: com.byazt.hl.k.11
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                TTCustomController tTCustomController2 = TTCustomController.this;
                if (tTCustomController2 == null) {
                    return null;
                }
                return tTCustomController2.getDevImei();
            }
        });
        st.st(262106, new Supplier<Boolean>() { // from class: com.byazt.hl.k.12
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = TTCustomController.this;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUseWifiState());
            }
        });
        st.st(262107, new Supplier<String>() { // from class: com.byazt.hl.k.13
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                TTCustomController tTCustomController2 = TTCustomController.this;
                if (tTCustomController2 == null) {
                    return null;
                }
                return tTCustomController2.getMacAddress();
            }
        });
        st.st(262108, new Supplier<Boolean>() { // from class: com.byazt.hl.k.14
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = TTCustomController.this;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUseWriteExternal());
            }
        });
        st.st(262109, new Supplier<String>() { // from class: com.byazt.hl.k.15
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                TTCustomController tTCustomController2 = TTCustomController.this;
                if (tTCustomController2 == null) {
                    return null;
                }
                return tTCustomController2.getDevOaid();
            }
        });
        st.st(262110, new Supplier<Boolean>() { // from class: com.byazt.hl.k.2
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = TTCustomController.this;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUseAndroidId());
            }
        });
        st.st(262113, (tTCustomController == null || tTCustomController.getMediationPrivacyConfig() == null) ? null : com.byazt.eo.ix.st(tTCustomController.getMediationPrivacyConfig()));
        st.st(262112, new Supplier<String>() { // from class: com.byazt.hl.k.3
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                TTCustomController tTCustomController2 = TTCustomController.this;
                if (tTCustomController2 == null) {
                    return null;
                }
                return tTCustomController2.getAndroidId();
            }
        });
        st.st(262111, new Supplier<Boolean>() { // from class: com.byazt.hl.k.4
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = TTCustomController.this;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUsePermissionRecordAudio());
            }
        });
        st.st(262119, new Supplier<Map>() { // from class: com.byazt.hl.k.5
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Map get() {
                TTCustomController tTCustomController2 = TTCustomController.this;
                if (tTCustomController2 == null) {
                    return null;
                }
                return tTCustomController2.userPrivacyConfig();
            }
        });
        st.st(262120, new Supplier<Boolean>() { // from class: com.byazt.hl.k.6
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = TTCustomController.this;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUseMessage());
            }
        });
        st.st(262121, new Supplier<Boolean>() { // from class: com.byazt.hl.k.7
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(TTCustomController.this == null);
            }
        });
        return st.ix().sparseArray();
    }
}
