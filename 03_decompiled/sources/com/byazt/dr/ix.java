package com.byazt.dr;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.byazt.ul.re;

@com.byazt.od.st(st = {0, 1, 2342, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements re {
    public static final ix st = new ix();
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
            synchronized (this) {
                try {
                    if (this.ix == null) {
                        this.ix = new st(context, this).getWritableDatabase();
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
