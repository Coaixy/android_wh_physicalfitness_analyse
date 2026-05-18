package com.xiaomi.push;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class ar implements aj {

    /* renamed from: a, reason: collision with root package name */
    private static String f12055a = "content://com.vivo.vms.IdProvider/IdentifierId/";
    private static String b = f12055a + "OAID";
    private static String c = f12055a + "VAID_";
    private static String d = f12055a + "AAID_";
    private static String e = f12055a + "OAIDSTATUS";
    private static String f = "persist.sys.identifierid.supported";

    /* renamed from: a, reason: collision with other field name */
    private Context f166a;

    public ar(Context context) {
        this.f166a = context;
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a */
    public String mo219a() {
        return a(b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r10 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0029, code lost:
    
        if (r10 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002b, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x003d, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String a(java.lang.String r10) {
        /*
            r9 = this;
            r0 = 0
            android.content.Context r1 = r9.f166a     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L39
            android.content.ContentResolver r2 = r1.getContentResolver()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L39
            android.net.Uri r3 = android.net.Uri.parse(r10)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L39
            r6 = 0
            r7 = 0
            r4 = 0
            r5 = 0
            android.database.Cursor r10 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L39
            if (r10 == 0) goto L29
            boolean r1 = r10.moveToNext()     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L3a
            if (r1 == 0) goto L29
            java.lang.String r1 = "value"
            int r1 = r10.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L3a
            java.lang.String r0 = r10.getString(r1)     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L3a
            goto L29
        L27:
            r0 = move-exception
            goto L33
        L29:
            if (r10 == 0) goto L3d
        L2b:
            r10.close()
            goto L3d
        L2f:
            r10 = move-exception
            r8 = r0
            r0 = r10
            r10 = r8
        L33:
            if (r10 == 0) goto L38
            r10.close()
        L38:
            throw r0
        L39:
            r10 = r0
        L3a:
            if (r10 == 0) goto L3d
            goto L2b
        L3d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.ar.a(java.lang.String):java.lang.String");
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a */
    public boolean mo220a() {
        return "1".equals(q.a(f, "0"));
    }

    public static boolean a(Context context) {
        try {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider(Uri.parse(f12055a).getAuthority(), 128);
            if (resolveContentProvider != null) {
                return (resolveContentProvider.applicationInfo.flags & 1) != 0;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
