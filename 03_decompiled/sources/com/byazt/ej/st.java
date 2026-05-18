package com.byazt.ej;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.kk.k;
import com.byazt.kk.l;
import com.byazt.ul.eb;
import com.byazt.ul.lg;
import com.byazt.ul.mi;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1948, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public Context ix;
    public lg k;
    public eb l;
    public String st;

    public st(String str) {
        this.st = str;
        mi ix = com.byazt.go.st.ix(str);
        this.l = ix.ix();
        this.k = ix.l();
    }

    private eb ix() {
        if (this.l == null) {
            this.l = com.byazt.go.st.ix(this.st).ix();
        }
        return this.l;
    }

    private lg l() {
        if (this.k == null) {
            this.k = com.byazt.go.st.ix(this.st).l();
        }
        return this.k;
    }

    private static ContentResolver st(eb ebVar) {
        try {
            if (ebVar.getContext() != null) {
                return ebVar.getContext().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x004e, code lost:
    
        if (r5.equals("adLogStop") == false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getType(android.net.Uri r14) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ej.st.getType(android.net.Uri):java.lang.String");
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

    public static void st(eb ebVar, boolean z) {
        if (ebVar == null) {
            return;
        }
        try {
            ContentResolver st = st(ebVar);
            if (st != null) {
                st.getType(Uri.parse(ix(ebVar) + "adLogStart?is_flush=" + z));
            }
        } catch (Throwable unused) {
        }
    }

    private static String ix(eb ebVar) {
        String st = k.st(ebVar);
        StringBuilder sb = new StringBuilder();
        sb.append(st);
        sb.append("/");
        sb.append("csj_mediation".equals(ebVar.eb()) ? "gromore_ad_log_event" : "ad_log_event");
        sb.append("/");
        return sb.toString();
    }

    public static void st(com.byazt.ul.ix ixVar, eb ebVar) {
        if (ixVar == null) {
            return;
        }
        try {
            ContentResolver st = st(ebVar);
            if (st != null) {
                st.getType(Uri.parse(ix(ebVar) + "adLogDispatch?event=" + l.st(ixVar.re())));
            }
        } catch (Throwable th) {
            com.byazt.bw.l.l("dispatch event Throwable:" + th.toString(), ebVar);
        }
    }

    public static void st(String str, List<String> list, boolean z, eb ebVar, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(l.st(it.next()));
                sb.append(",");
            }
            String st = l.st(sb.toString());
            String str2 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(st) + "&replace=" + String.valueOf(z) + "&extraMate=" + l.st(jSONObject.toString());
            ContentResolver st2 = st(ebVar);
            if (st2 != null) {
                st2.getType(Uri.parse(ix(ebVar) + "trackAdUrl" + str2));
            }
        } catch (Throwable unused) {
        }
    }

    public static void st(String str, eb ebVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver st = st(ebVar);
            if (st != null) {
                st.getType(Uri.parse(ix(ebVar) + "trackAdFailed?did=" + String.valueOf(str)));
            }
        } catch (Throwable unused) {
        }
    }

    public void st(Context context) {
        this.ix = context;
    }

    public String st() {
        return "csj_mediation".equals(this.st) ? "gromore_ad_log_event" : "ad_log_event";
    }
}
