package com.byazt.cy;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 388, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public PluginValueSet st;

    @com.byazt.od.st(st = {0, 1, 388, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st {
        public final com.byazt.kz.k st = com.byazt.kz.k.st();

        public st ix(double d) {
            this.st.st(262002, Double.valueOf(d));
            return this;
        }

        public st st(double d) {
            this.st.st(262001, Double.valueOf(d));
            return this;
        }

        public l st() {
            return new l(this.st.ix());
        }
    }

    public l(SparseArray<Object> sparseArray) {
        this.st = com.byazt.n.st.st(sparseArray).ix();
    }

    public double ix() {
        return this.st.doubleValue(262002);
    }

    public double st() {
        return this.st.doubleValue(262001);
    }
}
