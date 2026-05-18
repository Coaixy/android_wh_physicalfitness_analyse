package com.byazt.ej;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.go.l;
import com.byazt.kk.k;
import com.byazt.ul.eb;
import com.byazt.ul.lg;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1948, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static l st;
    public String ix;
    public lg k;
    public eb l;

    private lg ix() {
        if (this.k == null) {
            this.k = com.byazt.go.st.ix(this.ix).l();
        }
        return this.k;
    }

    private eb st() {
        if (this.l == null) {
            this.l = com.byazt.go.st.ix(this.ix).ix();
        }
        return this.l;
    }

    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0045, code lost:
    
        if (r5.equals("adLogStop") == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getType(android.net.Uri r14) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ej.ix.getType(android.net.Uri):java.lang.String");
    }

    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    private static String ix(eb ebVar) {
        return k.st(ebVar) + "/ad_log_event/";
    }

    public static l st(eb ebVar) {
        try {
            if (st == null) {
                st = ebVar.k().v();
            }
        } catch (Exception unused) {
        }
        return st;
    }

    public static void st(eb ebVar, boolean z) {
        if (ebVar == null) {
            return;
        }
        try {
            l st2 = st(ebVar);
            if (st2 != null) {
                st2.getType(Uri.parse(ix(ebVar) + "adLogStart?is_flush=" + z));
            }
        } catch (Throwable unused) {
        }
    }

    public static void st(com.byazt.ul.ix ixVar, eb ebVar) {
        if (ixVar == null || ebVar == null) {
            return;
        }
        try {
            l st2 = st(ebVar);
            if (st2 != null) {
                st2.getType(Uri.parse(ix(ebVar) + "adLogDispatch?event=" + com.byazt.kk.l.st(ixVar.re())));
            }
        } catch (Throwable th) {
            com.byazt.bw.l.l("dispatch event Throwable:" + th.toString(), ebVar);
        }
    }

    public static void st(String str, List<String> list, boolean z, eb ebVar) {
        if (list == null || list.isEmpty() || ebVar == null) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(com.byazt.kk.l.st(it.next()));
                sb.append(",");
            }
            String str2 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(com.byazt.kk.l.st(sb.toString())) + "&replace=" + String.valueOf(z);
            l st2 = st(ebVar);
            if (st2 != null) {
                st2.getType(Uri.parse(ix(ebVar) + "trackAdUrl" + str2));
            }
        } catch (Throwable unused) {
        }
    }

    public static void st(String str, eb ebVar) {
        if (TextUtils.isEmpty(str) || ebVar == null) {
            return;
        }
        try {
            l st2 = st(ebVar);
            if (st2 != null) {
                st2.getType(Uri.parse(ix(ebVar) + "trackAdFailed?did=" + String.valueOf(str)));
            }
        } catch (Throwable unused) {
        }
    }
}
