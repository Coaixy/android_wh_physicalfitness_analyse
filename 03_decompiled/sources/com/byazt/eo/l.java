package com.byazt.eo;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.mediation.init.MediationConfigUserInfoForSegment;

@com.byazt.od.st(st = {0, 1, 1047, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static final SparseArray<Object> st(MediationConfigUserInfoForSegment mediationConfigUserInfoForSegment) {
        com.byazt.n.l st = com.byazt.n.l.st();
        if (mediationConfigUserInfoForSegment == null) {
            return null;
        }
        st.st(265007, mediationConfigUserInfoForSegment.getCustomInfos());
        st.st(265001, mediationConfigUserInfoForSegment.getUserId());
        st.st(265002, mediationConfigUserInfoForSegment.getChannel());
        st.st(265003, mediationConfigUserInfoForSegment.getSubChannel());
        st.st(265004, mediationConfigUserInfoForSegment.getAge());
        st.st(265005, mediationConfigUserInfoForSegment.getGender());
        st.st(265006, mediationConfigUserInfoForSegment.getUserValueGroup());
        return st.ix().sparseArray();
    }
}
