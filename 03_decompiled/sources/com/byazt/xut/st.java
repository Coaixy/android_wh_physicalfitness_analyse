package com.byazt.xut;

import android.content.Context;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.ad.ix;
import com.byazt.ad.lg;
import com.byazt.ad.m;
import com.byazt.hd.e;
import com.byazt.hv.jf;
import com.byazt.zx.k;
import java.util.Calendar;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 2215, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends m implements ix {
    public static volatile st st;
    public AtomicBoolean ix = new AtomicBoolean(false);

    private st() {
    }

    public static String k() {
        return "q_" + Calendar.getInstance().get(11) + (e.k(jf.getContext()) ? IAdInterListener.AdReqParam.WIDTH : "c");
    }

    public static st l() {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    @Override // com.byazt.ad.m
    public JSONObject ix(Context context) {
        return null;
    }

    @Override // com.byazt.ad.m
    public void st(int i, lg lgVar) {
    }

    @Override // com.byazt.ad.ix
    public String ix() {
        return "network";
    }

    @Override // com.byazt.ad.m
    public boolean st() {
        return true;
    }

    @Override // com.byazt.ad.ix
    public String st(String str) {
        return k.st(ix()).get(k(), "");
    }

    @Override // com.byazt.ad.ix
    public void st(String str, String str2) {
        k.st(ix()).put(str, str2);
    }
}
