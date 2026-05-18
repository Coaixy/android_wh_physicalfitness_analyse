package com.byazt.kk;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.ul.eb;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 99, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static int delete(Context context, String str, String str2, String[] strArr, eb ebVar) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return st.st(context).st().delete(ebVar, str, str2, strArr);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static void insert(Context context, String str, ContentValues contentValues, eb ebVar) {
        if (contentValues == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            st.st(context).st().insert(ebVar, str, (String) null, contentValues);
        } catch (Throwable unused) {
        }
    }

    public static Cursor query(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, eb ebVar) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return st.st(context).st().query(ebVar, str, strArr, str2, strArr2, null, null, str5);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String st(Context context, String str, eb ebVar) {
        if (TextUtils.isEmpty(str)) {
            return "sql is null";
        }
        try {
            st.st(context).st().st(ebVar, Uri.decode(str));
            return "execSql ok";
        } catch (Throwable th) {
            return "exec sql exception:" + th.getMessage();
        }
    }

    public static int update(Context context, String str, ContentValues contentValues, String str2, String[] strArr, eb ebVar) {
        if (contentValues != null && !TextUtils.isEmpty(str)) {
            try {
                return st.st(context).st().update(ebVar, str, contentValues, str2, strArr);
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    public static void insert(Context context, String str, List<com.byazt.ul.ix> list, eb ebVar) {
        if (list == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            st.st(context).st().insert(ebVar, str, (String) null, list);
        } catch (Throwable unused) {
        }
    }
}
