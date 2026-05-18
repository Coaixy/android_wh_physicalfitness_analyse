package com.byazt.ma;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.hv.jf;
import com.byazt.zq.eb;

@com.byazt.od.st(st = {0, 1, 1297, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static int delete(Context context, String str, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            ContentResolver st = st(context);
            if (st != null) {
                return st.delete(Uri.parse(st(str) + str), str2, strArr);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static void insert(Context context, String str, ContentValues contentValues) {
        if (contentValues == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver st = st(context);
            if (st != null) {
                st.insert(Uri.parse(st(str) + str), contentValues);
            }
        } catch (Throwable unused) {
        }
    }

    public static Cursor query(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            ContentResolver st = st(context);
            if (st != null) {
                return st.query(Uri.parse(st(str) + str), strArr, str2, strArr2, str5);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static ContentResolver st(Context context) {
        if (context == null) {
            try {
                context = jf.getContext();
            } catch (Throwable unused) {
                return null;
            }
        }
        return context.getContentResolver();
    }

    public static int update(Context context, String str, ContentValues contentValues, String str2, String[] strArr) {
        if (contentValues != null && !TextUtils.isEmpty(str)) {
            try {
                ContentResolver st = st(context);
                if (st != null) {
                    return st.update(Uri.parse(st(str) + str), contentValues, str2, strArr);
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    private static String st(String str) {
        String str2;
        if (com.byazt.sk.ix.st(str)) {
            str2 = "ttopensdk2.db";
        } else {
            str2 = "ttopensdk.db";
        }
        return eb.ix + "/t_db/" + str2 + "/";
    }

    public static void st(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver st = st(context);
            if (st != null) {
                st.getType(Uri.parse(st(str2) + "unknown/execSQL?sql=" + Uri.encode(str)));
            }
        } catch (Throwable unused) {
        }
    }
}
