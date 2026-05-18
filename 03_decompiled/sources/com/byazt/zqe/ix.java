package com.byazt.zqe;

import android.content.Context;
import com.baidu.mobads.sdk.internal.cn;
import com.byazt.hv.wy;
import com.byazt.ra.DispatchAdSdkInitializerHolder;

@com.byazt.od.st(st = {0, 1, 260, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix extends com.byazt.wew.ix {
    public ix(com.byazt.ag.ix ixVar) {
        super(ixVar);
    }

    public wy st(Context context) {
        wy csjLoader = DispatchAdSdkInitializerHolder.getCsjLoader(context);
        if (csjLoader == null) {
            st(new com.byazt.rc.st("ClassCastException：load ad fail loader is null"));
        }
        return csjLoader;
    }

    @Override // com.byazt.ag.st
    public String st(String str) {
        try {
            return com.byazt.ra.ix.l();
        } catch (Exception unused) {
            return cn.d;
        }
    }
}
