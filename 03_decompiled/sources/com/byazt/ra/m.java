package com.byazt.ra;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.lf.k;

@com.byazt.od.st(st = {0, 1, 101, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m implements k.st {
    public k.st ix = com.byazt.ph.ix.st();
    public k.st st;

    public m(k.st stVar) {
        this.st = stVar;
    }

    private boolean st(Uri uri) {
        if (uri == null) {
            return false;
        }
        String[] split = uri.getPath().split("/");
        if (split.length < 2) {
            return false;
        }
        String str = split[1];
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("gromore");
    }

    @Override // com.byazt.lf.k.st
    public int delete(Uri uri, String str, String[] strArr) {
        return st(uri) ? this.ix.delete(uri, str, strArr) : this.st.delete(uri, str, strArr);
    }

    @Override // com.byazt.lf.k.st
    public String getTableName() {
        return "";
    }

    @Override // com.byazt.lf.k.st
    public String getType(Uri uri) {
        return (st(uri) ? this.ix : this.st).getType(uri);
    }

    @Override // com.byazt.lf.k.st
    public void init() {
    }

    @Override // com.byazt.lf.k.st
    public void injectContext(Context context) {
        k.st stVar = this.st;
        if (stVar != null) {
            stVar.injectContext(context);
        }
        k.st stVar2 = this.ix;
        if (stVar2 != null) {
            stVar2.injectContext(context);
        }
    }

    @Override // com.byazt.lf.k.st
    public Uri insert(Uri uri, ContentValues contentValues) {
        return st(uri) ? this.ix.insert(uri, contentValues) : this.st.insert(uri, contentValues);
    }

    @Override // com.byazt.lf.k.st
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return st(uri) ? this.ix.query(uri, strArr, str, strArr2, str2) : this.st.query(uri, strArr, str, strArr2, str2);
    }

    @Override // com.byazt.lf.k.st
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return st(uri) ? this.ix.update(uri, contentValues, str, strArr) : this.st.update(uri, contentValues, str, strArr);
    }
}
