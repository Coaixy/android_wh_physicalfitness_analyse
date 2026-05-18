package com.byazt.te;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.byazt.xe.m;

@com.byazt.od.st(st = {0, 1, 1525, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static volatile st st;
    public com.byazt.bl.ix ix;
    public SQLiteDatabase l;

    private st() {
    }

    public static st st() {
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

    public void st(Context context) {
        try {
            this.l = new ix(context).getWritableDatabase();
        } catch (Throwable th) {
            m.ix(th);
        }
        this.ix = new com.byazt.bl.ix();
    }

    public synchronized void st(com.byazt.p.st stVar) {
        com.byazt.bl.ix ixVar = this.ix;
        if (ixVar != null) {
            ixVar.insert(this.l, stVar);
        }
    }

    public synchronized boolean st(String str) {
        com.byazt.bl.ix ixVar = this.ix;
        if (ixVar == null) {
            return false;
        }
        return ixVar.st(this.l, str);
    }
}
