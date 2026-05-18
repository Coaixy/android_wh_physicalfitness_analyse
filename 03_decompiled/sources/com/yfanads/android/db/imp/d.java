package com.yfanads.android.db.imp;

import com.yfanads.android.utils.YFLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class d extends com.yfanads.android.db.inf.b {
    public d(String str, long j) {
        super(str, j, "timeT");
    }

    public final boolean a() {
        String[] strArr;
        try {
            if (this.f12535a != 0 && (strArr = this.b) != null && strArr.length >= 2) {
                boolean z = System.currentTimeMillis() - Long.parseLong(this.b[0]) < this.f12535a;
                YFLog.debug("IntervalFrequency lastAdsTime = " + this.b[0] + ", frequency = " + this.f12535a + " , isHit " + z);
                return z;
            }
            YFLog.debug("IntervalFrequency has no limit " + this.f12535a);
            return false;
        } catch (Exception e) {
            com.yfanads.android.core.f.a(e, new StringBuilder("IntervalFrequency isHit exception "));
            return false;
        }
    }
}
