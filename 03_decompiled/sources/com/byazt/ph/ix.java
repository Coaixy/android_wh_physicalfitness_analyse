package com.byazt.ph;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.byazt.lf.k;

@com.byazt.od.st(st = {0, 1, 1752, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements k.st {
    public static volatile ix st;
    public st ix = new st();

    private ix() {
    }

    public static ix st() {
        if (st == null) {
            synchronized (ix.class) {
                try {
                    if (st == null) {
                        st = new ix();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    @Override // com.byazt.lf.k.st
    public int delete(Uri uri, String str, String[] strArr) {
        return this.ix.delete(uri, str, strArr);
    }

    @Override // com.byazt.lf.k.st
    public String getTableName() {
        return "";
    }

    @Override // com.byazt.lf.k.st
    public String getType(Uri uri) {
        return this.ix.getType(uri);
    }

    @Override // com.byazt.lf.k.st
    public void init() {
    }

    @Override // com.byazt.lf.k.st
    public void injectContext(Context context) {
    }

    @Override // com.byazt.lf.k.st
    public Uri insert(Uri uri, ContentValues contentValues) {
        return this.ix.insert(uri, contentValues);
    }

    @Override // com.byazt.lf.k.st
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return this.ix.query(uri, strArr, str, strArr2, str2);
    }

    @Override // com.byazt.lf.k.st
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return this.ix.update(uri, contentValues, str, strArr);
    }
}
