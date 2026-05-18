package com.byazt.ph;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.lf.k;

@com.byazt.od.st(st = {0, 1, 1752, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public k.st ix;
    public final com.byazt.zq.st st = new com.byazt.zq.st(new com.byazt.ej.st("csj_mediation"));

    private k.st st(Uri uri) {
        if (uri == null) {
            return null;
        }
        String[] split = uri.getPath().split("/");
        if (split.length < 2) {
            com.byazt.orw.ix.st("TTMediationSDK", "uri is error2");
            return null;
        }
        String str = split[1];
        if (TextUtils.isEmpty(str)) {
            com.byazt.orw.ix.st("TTMediationSDK", "uri is error3");
            return null;
        }
        if (this.ix == null) {
            l lVar = new l();
            this.ix = lVar;
            lVar.init();
        }
        if (str.equals(this.ix.getTableName())) {
            return this.ix;
        }
        if (str.equals(this.st.getTableName())) {
            return this.st;
        }
        com.byazt.orw.ix.st("TTMediationSDK", "uri is error4");
        return null;
    }

    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        k.st st = st(uri);
        if (st != null) {
            return st.delete(uri, str, strArr);
        }
        return 0;
    }

    @Nullable
    public String getType(@NonNull Uri uri) {
        k.st st = st(uri);
        if (st != null) {
            return st.getType(uri);
        }
        return null;
    }

    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        k.st st = st(uri);
        if (st != null) {
            return st.insert(uri, contentValues);
        }
        return null;
    }

    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        k.st st = st(uri);
        if (st != null) {
            return st.query(uri, strArr, str, strArr2, str2);
        }
        return null;
    }

    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        k.st st = st(uri);
        if (st != null) {
            return st.update(uri, contentValues, str, strArr);
        }
        return 0;
    }
}
