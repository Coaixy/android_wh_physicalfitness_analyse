package com.byazt.ma;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.hv.jf;
import com.byazt.lf.k;
import com.byazt.sk.l;

@com.byazt.od.st(st = {0, 1, 1297, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements k.st {
    public Context st;

    private Context getContext() {
        Context context = this.st;
        return context == null ? jf.getContext() : context;
    }

    private boolean st(Uri uri) {
        return uri == null || TextUtils.isEmpty(uri.getPath());
    }

    @Override // com.byazt.lf.k.st
    public int delete(Uri uri, String str, String[] strArr) {
        String[] split;
        if (!st(uri) && (split = uri.getPath().split("/")) != null && split.length >= 4) {
            String str2 = split[2];
            String str3 = split[3];
            com.byazt.sk.k st = st(str2);
            if (st != null) {
                st.delete(str3, str, strArr);
            }
        }
        return 0;
    }

    @Override // com.byazt.lf.k.st
    public String getTableName() {
        return "t_db";
    }

    @Override // com.byazt.lf.k.st
    public String getType(Uri uri) {
        String[] split;
        if (!st(uri) && (split = uri.getPath().split("/")) != null && split.length >= 5) {
            String str = split[2];
            String str2 = split[4];
            com.byazt.sk.k st = st(str);
            if (st != null) {
                if ("execSQL".equals(str2)) {
                    String queryParameter = uri.getQueryParameter("sql");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        st.st(Uri.decode(queryParameter));
                    }
                } else if ("transactionBegin".equals(str2)) {
                    st.l();
                } else if ("transactionSetSuccess".equals(str2)) {
                    st.k();
                } else if ("transactionEnd".equals(str2)) {
                    st.eb();
                }
            }
        }
        return null;
    }

    @Override // com.byazt.lf.k.st
    public void init() {
    }

    @Override // com.byazt.lf.k.st
    public void injectContext(Context context) {
        this.st = context;
    }

    @Override // com.byazt.lf.k.st
    public Uri insert(Uri uri, ContentValues contentValues) {
        String[] split;
        if (!st(uri) && (split = uri.getPath().split("/")) != null && split.length >= 4) {
            String str = split[2];
            String str2 = split[3];
            com.byazt.sk.k st = st(str);
            if (st != null) {
                st.insert(str2, null, contentValues);
            }
        }
        return null;
    }

    @Override // com.byazt.lf.k.st
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (st(uri)) {
            return null;
        }
        String[] split = uri.getPath().split("/");
        if (split == null || split.length < 4) {
            return null;
        }
        String str3 = split[2];
        String str4 = split[3];
        com.byazt.sk.k st = st(str3);
        if (st != null) {
            return st.query(str4, strArr, str, strArr2, null, null, str2);
        }
        return null;
    }

    @Override // com.byazt.lf.k.st
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        String[] split;
        if (!st(uri) && (split = uri.getPath().split("/")) != null && split.length >= 4) {
            String str2 = split[2];
            String str3 = split[3];
            com.byazt.sk.k st = st(str2);
            if (st != null) {
                st.update(str3, contentValues, str, strArr);
            }
        }
        return 0;
    }

    private com.byazt.sk.k st(String str) {
        if ("ttopensdk.db".equals(str)) {
            return l.st(getContext()).st();
        }
        if ("ttopensdk2.db".equals(str)) {
            return com.byazt.sk.st.st(getContext()).st();
        }
        return null;
    }
}
