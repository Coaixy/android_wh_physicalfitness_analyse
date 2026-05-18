package com.byazt.ph;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.byazt.lf.k;

@com.byazt.od.st(st = {0, 1, 1752, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements k.st {
    public com.byazt.im.st st;

    @Override // com.byazt.lf.k.st
    public int delete(Uri uri, String str, String[] strArr) {
        com.byazt.im.st stVar = this.st;
        if (stVar == null) {
            return 0;
        }
        stVar.ix(str, strArr);
        return 1;
    }

    @Override // com.byazt.lf.k.st
    public String getTableName() {
        return "gromore_prime_rit_adn_perform";
    }

    @Override // com.byazt.lf.k.st
    public String getType(Uri uri) {
        return null;
    }

    @Override // com.byazt.lf.k.st
    public void init() {
        if (com.byazt.cm.ix.getContext() != null) {
            this.st = new com.byazt.im.st(com.byazt.cm.ix.getContext());
        }
    }

    @Override // com.byazt.lf.k.st
    public void injectContext(Context context) {
    }

    @Override // com.byazt.lf.k.st
    public Uri insert(Uri uri, ContentValues contentValues) {
        com.byazt.im.st stVar = this.st;
        if (stVar == null) {
            return null;
        }
        stVar.st(contentValues);
        return uri;
    }

    @Override // com.byazt.lf.k.st
    public Cursor query(Uri uri, String[] strArr, @Nullable String str, @Nullable String[] strArr2, String str2) {
        com.byazt.im.st stVar = this.st;
        if (stVar != null) {
            return stVar.st(str, strArr2);
        }
        return null;
    }

    @Override // com.byazt.lf.k.st
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
