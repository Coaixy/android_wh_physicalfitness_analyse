package com.byazt.vmi;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

@com.byazt.od.st(st = {0, 1, 1186, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v implements com.byazt.ul.re {
    public static final v st = new v();
    public volatile SQLiteDatabase ix;

    @Override // com.byazt.ul.re
    public String eb() {
        return null;
    }

    @Override // com.byazt.ul.re
    public String ix() {
        return "adevent";
    }

    @Override // com.byazt.ul.re
    public String k() {
        return null;
    }

    @Override // com.byazt.ul.re
    public String l() {
        return "adevent_applog";
    }

    @Override // com.byazt.ul.re
    public String re() {
        return null;
    }

    @Override // com.byazt.ul.re
    public String st() {
        return null;
    }

    @Override // com.byazt.ul.re
    public SQLiteDatabase st(Context context) {
        if (this.ix == null) {
            synchronized (this) {
                try {
                    if (this.ix == null) {
                        this.ix = com.byazt.pe.re.st(context).st().st();
                        com.byazt.orw.ix.st("---------------DB CREATE  SUCCESS new------------");
                    }
                } finally {
                }
            }
        }
        return this.ix;
    }
}
