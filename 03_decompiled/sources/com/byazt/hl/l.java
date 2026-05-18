package com.byazt.hl;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.LocationProvider;

@com.byazt.od.st(st = {0, 1, 1362, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l implements LocationProvider {
    public ValueSet st;

    public l(ValueSet valueSet) {
        this.st = valueSet == null ? com.byazt.n.l.st : valueSet;
    }

    public static SparseArray<Object> st(LocationProvider locationProvider) {
        if (locationProvider == null) {
            return null;
        }
        com.byazt.n.l st = com.byazt.n.l.st();
        st.st(262001, locationProvider.getLatitude());
        st.st(262002, locationProvider.getLongitude());
        return st.ix().sparseArray();
    }

    @Override // com.bytedance.sdk.openadsdk.LocationProvider
    public double getLatitude() {
        return this.st.doubleValue(262001);
    }

    @Override // com.bytedance.sdk.openadsdk.LocationProvider
    public double getLongitude() {
        return this.st.doubleValue(262002);
    }
}
