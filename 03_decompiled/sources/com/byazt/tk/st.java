package com.byazt.tk;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.byazt.hv.jf;
import com.byazt.lf.k;
import com.byazt.zq.eb;

@com.byazt.od.st(st = {0, 1, 1826, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements k.st {
    public Context st;

    private static ContentResolver eb() {
        try {
            if (jf.getContext() != null) {
                return jf.getContext().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private Context getContext() {
        Context context = this.st;
        return context == null ? jf.getContext() : context;
    }

    public static boolean ix(String str) {
        return st(str, "checkAggFrequency");
    }

    public static String k() {
        return k("maxAggRit");
    }

    public static boolean l(String str) {
        if (jf.getContext() == null) {
            return false;
        }
        try {
            ContentResolver eb = eb();
            if (eb != null) {
                return "true".equals(eb.getType(Uri.parse(re() + str)));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static String re() {
        return eb.ix + "/t_frequent/";
    }

    public static boolean st(String str) {
        return st(str, "checkFrequency");
    }

    @Override // com.byazt.lf.k.st
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // com.byazt.lf.k.st
    public String getTableName() {
        return "t_frequent";
    }

    @Override // com.byazt.lf.k.st
    public String getType(Uri uri) {
        String str = uri.getPath().split("/")[2];
        if ("checkFrequency".equals(str)) {
            return com.byazt.lw.eb.st().st(uri.getQueryParameter("rit")) ? "true" : "false";
        }
        if ("isSilent".equals(str)) {
            return com.byazt.lw.eb.st().k() ? "true" : "false";
        }
        if ("maxRit".equals(str)) {
            return com.byazt.lw.eb.st().eb();
        }
        if ("checkAggFrequency".equals(str)) {
            return com.byazt.lw.st.st().st(uri.getQueryParameter("rit")) ? "true" : "false";
        }
        if ("isAggSilent".equals(str)) {
            return com.byazt.lw.st.st().k() ? "true" : "false";
        }
        if ("maxAggRit".equals(str)) {
            return com.byazt.lw.st.st().eb();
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
        return null;
    }

    @Override // com.byazt.lf.k.st
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // com.byazt.lf.k.st
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    public static boolean ix() {
        return l("isAggSilent");
    }

    public static String k(String str) {
        if (jf.getContext() == null) {
            return null;
        }
        try {
            ContentResolver eb = eb();
            if (eb != null) {
                return eb.getType(Uri.parse(re() + str));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static boolean st(String str, String str2) {
        if (jf.getContext() == null) {
            return false;
        }
        try {
            ContentResolver eb = eb();
            if (eb != null) {
                return "true".equals(eb.getType(Uri.parse(re() + str2 + "?rit=" + String.valueOf(str))));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String l() {
        return k("maxRit");
    }

    public static boolean st() {
        return l("isSilent");
    }
}
