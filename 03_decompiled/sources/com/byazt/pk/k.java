package com.byazt.pk;

import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;

@com.byazt.od.st(st = {0, 1, 166, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class k {
    public int eb;
    public String ix;
    public String k;
    public String l;
    public boolean re;
    public String st;

    public k(String str, String str2, String str3, String str4, int i) {
        this.st = str;
        this.l = str3;
        this.eb = i;
        this.ix = str2;
        this.re = !TextUtils.isEmpty(str2);
        this.k = str4;
    }

    public boolean dm() {
        return this.eb == 1;
    }

    public String eb() {
        return this.l;
    }

    public String ix() {
        return this.st;
    }

    public String k() {
        if (TextUtils.isEmpty(this.ix)) {
            return this.st;
        }
        return this.st + BundleUtil.UNDERLINE_TAG + this.ix;
    }

    public String l() {
        return this.ix;
    }

    public int mi() {
        return this.eb;
    }

    public String re() {
        return this.k;
    }

    public boolean st() {
        return this.re;
    }

    public String toString() {
        return "BaseIntervalBean{waterfallId='" + this.st + "', showRulesVersion='" + this.l + "', timingMode=" + this.eb + '}';
    }
}
