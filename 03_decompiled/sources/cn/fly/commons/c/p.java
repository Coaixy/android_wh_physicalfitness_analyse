package cn.fly.commons.c;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.text.TextUtils;
import cn.fly.commons.c.h;
import cn.fly.commons.x;
import cn.fly.tools.FlyLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class p extends h {
    private a c;
    private String d;

    public static class a extends ContentObserver {

        /* renamed from: a, reason: collision with root package name */
        private int f1218a;
        private p b;

        public a(p pVar, int i) {
            super(null);
            this.f1218a = i;
            this.b = pVar;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            p pVar = this.b;
            if (pVar != null) {
                pVar.a(z, this.f1218a);
            }
        }
    }

    public p(Context context) {
        super(context);
        this.c = null;
        this.d = "100215079";
        if (!TextUtils.isEmpty(x.l)) {
            this.d = x.l;
        }
        FlyLog.getInstance().d("oamt vivo appid: " + this.d, new Object[0]);
    }

    private void c(int i) {
        if (i == 0 && this.c == null) {
            this.c = new a(this, 0);
            this.f1212a.getContentResolver().registerContentObserver(Uri.parse(b(0)), true, this.c);
        }
    }

    @Override // cn.fly.commons.c.h
    public h.b b() {
        h.b bVar = new h.b();
        bVar.f1214a = a(0);
        return bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004b, code lost:
    
        if (r0 == null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0039, code lost:
    
        if (r0 != null) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(int r9) {
        /*
            r8 = this;
            java.lang.String r0 = r8.b(r9)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            android.net.Uri r3 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L42
            android.content.Context r0 = r8.f1212a     // Catch: java.lang.Throwable -> L42
            android.content.ContentResolver r2 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L42
            r6 = 0
            r7 = 0
            r4 = 0
            r5 = 0
            android.database.Cursor r0 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L39
            boolean r2 = r0.moveToNext()     // Catch: java.lang.Throwable -> L37
            if (r2 == 0) goto L39
            java.lang.String r2 = "005[bbObe7beJd"
            java.lang.String r2 = cn.fly.commons.n.a(r2)     // Catch: java.lang.Throwable -> L37
            int r2 = r0.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L37
            java.lang.String r1 = r0.getString(r2)     // Catch: java.lang.Throwable -> L37
            r0.close()     // Catch: java.lang.Throwable -> L33
        L33:
            r8.c(r9)     // Catch: java.lang.Throwable -> L36
        L36:
            return r1
        L37:
            r2 = move-exception
            goto L44
        L39:
            if (r0 == 0) goto L3e
        L3b:
            r0.close()     // Catch: java.lang.Throwable -> L3e
        L3e:
            r8.c(r9)     // Catch: java.lang.Throwable -> L4e
            goto L4e
        L42:
            r2 = move-exception
            r0 = r1
        L44:
            cn.fly.tools.log.NLog r3 = cn.fly.tools.FlyLog.getInstance()     // Catch: java.lang.Throwable -> L4f
            r3.d(r2)     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L3e
            goto L3b
        L4e:
            return r1
        L4f:
            r1 = move-exception
            if (r0 == 0) goto L55
            r0.close()     // Catch: java.lang.Throwable -> L55
        L55:
            r8.c(r9)     // Catch: java.lang.Throwable -> L58
        L58:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.c.p.a(int):java.lang.String");
    }

    private String b(int i) {
        if (i == 0) {
            return cn.fly.commons.n.a("051a1biZcgdcgijja]bibdbjbbbgbbbibjbbbddgbjccbaejbhbibbbgbaDd1bhTjPccbaZdcgWbgcdbgJd2bhccba7j,efdbccdj");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, int i) {
        try {
            String a2 = a(i);
            if (i == 0) {
                a(a2);
            }
        } catch (Throwable unused) {
        }
    }
}
