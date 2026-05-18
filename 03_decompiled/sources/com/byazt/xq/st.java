package com.byazt.xq;

import android.text.TextUtils;
import com.byazt.hxk.k;
import com.byazt.np.ix;
import com.byazt.np.m;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Iterator;

@com.byazt.od.st(st = {0, 1, 181, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static ix st(ix ixVar, String str) {
        if (ixVar == null || TextUtils.isEmpty(str) || ixVar.oj() == null || ixVar.oj().size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<m> it = ixVar.oj().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            m next = it.next();
            if (str.equals(next.f())) {
                arrayList.add(next.eb());
                break;
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        m mVar = arrayList.get(0);
        if (mVar != null && mVar.ab() && !MediationConstant.ADN_PANGLE.equals(mVar.ek())) {
            Iterator<m> it2 = ixVar.oj().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                m next2 = it2.next();
                if (next2.ab() && MediationConstant.ADN_PANGLE.equals(next2.ek())) {
                    arrayList.add(next2.eb());
                    break;
                }
            }
        }
        ix iy = ixVar.iy();
        if (iy.t()) {
            iy.ix(arrayList);
        } else {
            iy.st(arrayList);
        }
        m mVar2 = arrayList.get(0);
        mVar2.eb(0);
        if (mVar2.q() == 0) {
            iy.k(mVar2.p());
        }
        if (mVar2.q() == 2) {
            iy.st(true);
        }
        if (mVar2.q() == 1 || mVar2.q() == 3) {
            iy.ix(true);
        }
        iy.t(0);
        k.st().st(iy.ut(), 0);
        com.byazt.jkx.st.st().l(iy.ut(), str, 0);
        return iy;
    }

    public static String st(String str) {
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("gm_test_slot_")) {
                return str.substring(13);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
