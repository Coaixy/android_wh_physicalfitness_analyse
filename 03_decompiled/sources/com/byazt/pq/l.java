package com.byazt.pq;

import android.content.Context;
import com.byazt.hv.ut;
import com.byazt.iv.uh;
import com.byazt.tmb.zw;
import com.byazt.wy.st;
import com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity;
import java.lang.ref.WeakReference;

@com.byazt.od.st(st = {0, 1, 975, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class l implements com.byazt.sv.l {
    public boolean c = true;
    public WeakReference<st.InterfaceC0307st> dw;

    private String dm() {
        st.InterfaceC0307st interfaceC0307st;
        com.byazt.wy.st mp;
        WeakReference<st.InterfaceC0307st> weakReference = this.dw;
        if (weakReference == null || (interfaceC0307st = weakReference.get()) == null || (mp = interfaceC0307st.mp()) == null) {
            return null;
        }
        return mp.st().toString();
    }

    public int q() {
        return hashCode();
    }

    @Override // com.byazt.sv.l
    public void st(boolean z) {
        this.c = z;
    }

    @Override // com.byazt.sv.l
    public void st(st.InterfaceC0307st interfaceC0307st) {
        this.dw = new WeakReference<>(interfaceC0307st);
    }

    public boolean st(Context context, zw zwVar, String str) {
        if (!this.c || !com.byazt.iv.mi.st(zwVar) || !ut.st(context, zwVar, uh.l(str), str, dm())) {
            return false;
        }
        TTNativePageActivity.st(this);
        return true;
    }
}
