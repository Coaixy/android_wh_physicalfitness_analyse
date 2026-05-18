package cn.fly.commons.c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import cn.fly.tools.utils.DH;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class i extends h {
    private a c;
    private BroadcastReceiver d;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private String f1216a;
        private long b;
        private String c;

        public a(String str) {
            this.f1216a = str;
        }

        public void a(long j) {
            this.b = j;
        }

        public void a(String str) {
            this.c = str;
        }

        public boolean a() {
            return this.b > System.currentTimeMillis();
        }
    }

    public i(Context context) {
        super(context);
        this.c = new a(cn.fly.commons.m.a("004[fm0f)fkfe"));
    }

    private void e() {
        try {
            if (this.d == null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(cn.fly.commons.m.a("044e5fmfhfnfh@hLfkiffifnghWiAgefhXh=fnfmJlhg;fkfefnhfgfheggijgifjijinikgifjgghnfjgfhmhfgikfik"));
                this.d = new BroadcastReceiver() { // from class: cn.fly.commons.c.i.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        String stringExtra;
                        ArrayList<String> stringArrayListExtra;
                        if (context == null || intent == null) {
                            return;
                        }
                        try {
                            boolean z = false;
                            if (intent.getIntExtra(cn.fly.commons.m.a("016)fmTlhg6ggfegifm=k]fkghgeie3if?gl"), 0) == 2 && (stringArrayListExtra = intent.getStringArrayListExtra(cn.fly.commons.m.a("017)fmHlhgCggfein+fe^gj]f7glShRhgfkhkPk"))) != null) {
                                z = stringArrayListExtra.contains(context.getPackageName());
                            }
                            if (z && (stringExtra = intent.getStringExtra(cn.fly.commons.m.a("010[fm7lhgCggfehegeFlh"))) != null && stringExtra.equals(cn.fly.commons.m.a("004;fmHf4fkfe"))) {
                                i.this.c.a(0L);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                };
                if (DH.SyncMtd.getOSVersionIntForFly() < 33) {
                    this.f1212a.registerReceiver(this.d, intentFilter, cn.fly.commons.m.a("048e_fmfhfnfh^hPfkiffifnghHiMgefh1h(fnfm8lhg!fkfefn.lhMflfhfkhkhkfkfm*g_fnijinikgifjgghnfjgfhmhfgikfik"), null);
                } else {
                    this.f1212a.registerReceiver(this.d, intentFilter, cn.fly.commons.m.a("048e[fmfhfnfhYh>fkiffifngh!i1gefh^hBfnfmKlhg^fkfefnClhFflfhfkhkhkfkfm@gOfnijinikgifjgghnfjgfhmhfgikfik"), null, 4);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // cn.fly.commons.c.h
    public synchronized String d() {
        Context context = this.f1212a;
        if (context == null) {
            return null;
        }
        return a(context.getApplicationContext(), this.c, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x007a, code lost:
    
        if (r9 != null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007c, code lost:
    
        r9.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0089, code lost:
    
        if (r9 == null) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String a(android.content.Context r9, cn.fly.commons.c.i.a r10, boolean r11) {
        /*
            r8 = this;
            r0 = 0
            if (r10 != 0) goto L4
            return r0
        L4:
            if (r11 != 0) goto L11
            boolean r1 = r10.a()
            if (r1 == 0) goto L11
            java.lang.String r9 = cn.fly.commons.c.i.a.a(r10)
            return r9
        L11:
            java.lang.String r1 = "036e_fmWgkhgkmnneUfmfhfnfh]hVfkiffifngh+i1gefhXh.fnfm[lhg%fkfehkfegjJn"
            java.lang.String r1 = cn.fly.commons.m.a(r1)
            android.net.Uri r3 = android.net.Uri.parse(r1)
            android.content.ContentResolver r2 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L80
            java.lang.String r9 = cn.fly.commons.c.i.a.b(r10)     // Catch: java.lang.Throwable -> L80
            java.lang.String[] r6 = new java.lang.String[]{r9}     // Catch: java.lang.Throwable -> L80
            r7 = 0
            r4 = 0
            r5 = 0
            android.database.Cursor r9 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L80
            if (r9 == 0) goto L7a
            r9.moveToFirst()     // Catch: java.lang.Throwable -> L47
            java.lang.String r1 = "005'ffSfi%fi[h"
            java.lang.String r1 = cn.fly.commons.m.a(r1)     // Catch: java.lang.Throwable -> L47
            int r1 = r9.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L47
            if (r1 < 0) goto L49
            java.lang.String r1 = r9.getString(r1)     // Catch: java.lang.Throwable -> L47
            r10.a(r1)     // Catch: java.lang.Throwable -> L47
            goto L4a
        L47:
            r10 = move-exception
            goto L82
        L49:
            r1 = r0
        L4a:
            if (r11 != 0) goto L76
            java.lang.String r11 = "007hYgk]lBfkflFh'fe"
            java.lang.String r11 = cn.fly.commons.m.a(r11)     // Catch: java.lang.Throwable -> L47
            int r11 = r9.getColumnIndex(r11)     // Catch: java.lang.Throwable -> L47
            if (r11 < 0) goto L5f
            long r2 = r9.getLong(r11)     // Catch: java.lang.Throwable -> L47
            r10.a(r2)     // Catch: java.lang.Throwable -> L47
        L5f:
            java.lang.String r10 = "004e!fmfe h"
            java.lang.String r10 = cn.fly.commons.m.a(r10)     // Catch: java.lang.Throwable -> L47
            int r10 = r9.getColumnIndex(r10)     // Catch: java.lang.Throwable -> L47
            if (r10 < 0) goto L76
            int r10 = r9.getInt(r10)     // Catch: java.lang.Throwable -> L47
            r11 = 1000(0x3e8, float:1.401E-42)
            if (r10 == r11) goto L76
            r8.e()     // Catch: java.lang.Throwable -> L47
        L76:
            r9.close()     // Catch: java.lang.Throwable -> L79
        L79:
            return r1
        L7a:
            if (r9 == 0) goto L8c
        L7c:
            r9.close()     // Catch: java.lang.Throwable -> L8c
            goto L8c
        L80:
            r10 = move-exception
            r9 = r0
        L82:
            cn.fly.tools.log.NLog r11 = cn.fly.tools.FlyLog.getInstance()     // Catch: java.lang.Throwable -> L8d
            r11.d(r10)     // Catch: java.lang.Throwable -> L8d
            if (r9 == 0) goto L8c
            goto L7c
        L8c:
            return r0
        L8d:
            r10 = move-exception
            if (r9 == 0) goto L93
            r9.close()     // Catch: java.lang.Throwable -> L93
        L93:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.c.i.a(android.content.Context, cn.fly.commons.c.i$a, boolean):java.lang.String");
    }
}
