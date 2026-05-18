package com.byazt.vl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.byazt.hv.jf;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 445, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm implements com.byazt.ul.re {
    public static final dm st = new dm();
    public volatile SQLiteDatabase ix;

    @Override // com.byazt.ul.re
    public String eb() {
        return "logstatsbatch";
    }

    @Override // com.byazt.ul.re
    public String ix() {
        return "adevent";
    }

    @Override // com.byazt.ul.re
    public String k() {
        return "logstats";
    }

    @Override // com.byazt.ul.re
    public String l() {
        return null;
    }

    @Override // com.byazt.ul.re
    public String re() {
        return null;
    }

    @Override // com.byazt.ul.re
    public SQLiteDatabase st(Context context) {
        if (this.ix == null) {
            synchronized (dm.class) {
                try {
                    if (this.ix == null) {
                        com.byazt.sk.k st2 = com.byazt.sk.l.st(jf.getContext()).st();
                        st2.st();
                        this.ix = st2.ix();
                    }
                } finally {
                }
            }
        }
        return this.ix;
    }

    @Override // com.byazt.ul.re
    public String st() {
        return "loghighpriority";
    }
}
