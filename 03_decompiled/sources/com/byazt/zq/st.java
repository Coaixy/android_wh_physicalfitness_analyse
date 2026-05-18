package com.byazt.zq;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.byazt.lf.k;

@com.byazt.od.st(st = {0, 1, 859, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements k.st {
    public com.byazt.ej.st st;

    public st(com.byazt.ej.st stVar) {
        this.st = stVar;
    }

    @Override // com.byazt.lf.k.st
    public int delete(Uri uri, String str, String[] strArr) {
        com.byazt.ej.st stVar = this.st;
        if (stVar != null) {
            return stVar.delete(uri, str, strArr);
        }
        return 0;
    }

    @Override // com.byazt.lf.k.st
    public String getTableName() {
        com.byazt.ej.st stVar = this.st;
        if (stVar != null) {
            return stVar.st();
        }
        return null;
    }

    @Override // com.byazt.lf.k.st
    public String getType(Uri uri) {
        com.byazt.ej.st stVar = this.st;
        if (stVar != null) {
            return stVar.getType(uri);
        }
        return null;
    }

    @Override // com.byazt.lf.k.st
    public void init() {
    }

    @Override // com.byazt.lf.k.st
    public void injectContext(Context context) {
        com.byazt.ej.st stVar = this.st;
        if (stVar != null) {
            stVar.st(context);
        }
    }

    @Override // com.byazt.lf.k.st
    public Uri insert(Uri uri, ContentValues contentValues) {
        com.byazt.ej.st stVar = this.st;
        if (stVar != null) {
            return stVar.insert(uri, contentValues);
        }
        return null;
    }

    @Override // com.byazt.lf.k.st
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        com.byazt.ej.st stVar = this.st;
        if (stVar != null) {
            return stVar.query(uri, strArr, str, strArr2, str2);
        }
        return null;
    }

    @Override // com.byazt.lf.k.st
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        com.byazt.ej.st stVar = this.st;
        if (stVar != null) {
            return stVar.update(uri, contentValues, str, strArr);
        }
        return 0;
    }
}
