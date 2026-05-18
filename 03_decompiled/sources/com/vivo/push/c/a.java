package com.vivo.push.c;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.vivo.push.util.t;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private Context f11629a;
    private HashMap<String, String> b = new HashMap<>();

    public a(Context context) {
        this.f11629a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be A[Catch: Exception -> 0x00ba, TRY_LEAVE, TryCatch #0 {Exception -> 0x00ba, blocks: (B:75:0x00b6, B:68:0x00be), top: B:74:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int g() {
        /*
            r12 = this;
            java.lang.String r0 = "close err "
            java.lang.String r1 = "CoreConfigManager"
            android.content.Context r2 = r12.f11629a
            if (r2 != 0) goto Lb
            r0 = 8002(0x1f42, float:1.1213E-41)
            return r0
        Lb:
            java.util.HashMap<java.lang.String, java.lang.String> r2 = r12.b
            int r2 = r2.size()
            r3 = 0
            if (r2 <= 0) goto L15
            return r3
        L15:
            r2 = 0
            android.content.Context r4 = r12.f11629a     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L99
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L99
            android.net.Uri r11 = com.vivo.push.x.f11732a     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L99
            android.content.ContentProviderClient r4 = r4.acquireUnstableContentProviderClient(r11)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L99
            if (r4 == 0) goto L35
            r9 = 0
            r10 = 0
            r7 = 0
            r8 = 0
            r5 = r4
            r6 = r11
            android.database.Cursor r2 = r5.query(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            goto L35
        L2f:
            r3 = move-exception
            goto Lb4
        L32:
            r3 = move-exception
            goto L9b
        L35:
            if (r2 != 0) goto L46
            android.content.Context r5 = r12.f11629a     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            android.content.ContentResolver r5 = r5.getContentResolver()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r9 = 0
            r10 = 0
            r7 = 0
            r8 = 0
            r6 = r11
            android.database.Cursor r2 = r5.query(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
        L46:
            if (r2 != 0) goto L61
            java.lang.String r3 = "cursor is null"
            com.vivo.push.util.t.a(r1, r3)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            if (r2 == 0) goto L55
            r2.close()     // Catch: java.lang.Exception -> L53
            goto L55
        L53:
            r2 = move-exception
            goto L5b
        L55:
            if (r4 == 0) goto L5e
            r4.close()     // Catch: java.lang.Exception -> L53
            goto L5e
        L5b:
            com.vivo.push.util.t.a(r1, r0, r2)
        L5e:
            r0 = 8008(0x1f48, float:1.1222E-41)
            return r0
        L61:
            boolean r5 = r2.moveToNext()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            if (r5 == 0) goto L88
            java.lang.String r5 = "name"
            int r5 = r2.getColumnIndex(r5)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            java.lang.String r5 = r2.getString(r5)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            java.lang.String r6 = "value"
            int r6 = r2.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            java.lang.String r6 = r2.getString(r6)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            boolean r7 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            if (r7 != 0) goto L61
            java.util.HashMap<java.lang.String, java.lang.String> r7 = r12.b     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r7.put(r5, r6)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            goto L61
        L88:
            r2.close()     // Catch: java.lang.Exception -> L91
            if (r4 == 0) goto L95
            r4.close()     // Catch: java.lang.Exception -> L91
            goto L95
        L91:
            r2 = move-exception
            com.vivo.push.util.t.a(r1, r0, r2)
        L95:
            return r3
        L96:
            r3 = move-exception
            r4 = r2
            goto Lb4
        L99:
            r3 = move-exception
            r4 = r2
        L9b:
            java.lang.String r5 = "provider exception"
            com.vivo.push.util.t.a(r1, r5, r3)     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto La8
            r2.close()     // Catch: java.lang.Exception -> La6
            goto La8
        La6:
            r2 = move-exception
            goto Lae
        La8:
            if (r4 == 0) goto Lb1
            r4.close()     // Catch: java.lang.Exception -> La6
            goto Lb1
        Lae:
            com.vivo.push.util.t.a(r1, r0, r2)
        Lb1:
            r0 = 8005(0x1f45, float:1.1217E-41)
            return r0
        Lb4:
            if (r2 == 0) goto Lbc
            r2.close()     // Catch: java.lang.Exception -> Lba
            goto Lbc
        Lba:
            r2 = move-exception
            goto Lc2
        Lbc:
            if (r4 == 0) goto Lc5
            r4.close()     // Catch: java.lang.Exception -> Lba
            goto Lc5
        Lc2:
            com.vivo.push.util.t.a(r1, r0, r2)
        Lc5:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.c.a.g():int");
    }

    public final int a() {
        int b = b(1);
        t.d("CoreConfigManager", "isSupportNewControlStrategies : ".concat(String.valueOf(b)));
        return b;
    }

    public final int b() {
        int b = b(4);
        t.d("CoreConfigManager", "isSupportSyncProfileInfo : ".concat(String.valueOf(b)));
        return b;
    }

    public final boolean c() {
        int b = b(8);
        t.d("CoreConfigManager", "isSupportdeleteRegid : ".concat(String.valueOf(b)));
        return b == 0;
    }

    public final boolean d() {
        int b = b(16);
        t.d("CoreConfigManager", "isSupportQueryCurrentAppState : ".concat(String.valueOf(b)));
        return b == 0;
    }

    public final boolean e() {
        int b = b(32);
        t.d("CoreConfigManager", "isSupportCreateNotifyChannel : ".concat(String.valueOf(b)));
        return b == 0;
    }

    public final boolean f() {
        int b = b(128);
        t.d("CoreConfigManager", "isSupportAliasSubscribeCheck : ".concat(String.valueOf(b)));
        return b == 0;
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0053: MOVE (r2 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:57:0x0053 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095 A[Catch: Exception -> 0x0089, TRY_ENTER, TryCatch #2 {Exception -> 0x0089, blocks: (B:26:0x0080, B:28:0x0085, B:36:0x0095, B:38:0x009a), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a A[Catch: Exception -> 0x0089, TRY_LEAVE, TryCatch #2 {Exception -> 0x0089, blocks: (B:26:0x0080, B:28:0x0085, B:36:0x0095, B:38:0x009a), top: B:2:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r12, java.lang.String r13) {
        /*
            java.lang.String r0 = "queryFromCoreSdk close error"
            java.lang.String r1 = "CoreConfigManager"
            r2 = 0
            if (r12 != 0) goto L16
            java.lang.String r12 = "queryFromCoreSdk context is null"
            com.vivo.push.util.t.a(r1, r12)     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L11
            return r2
        Ld:
            r12 = move-exception
            r3 = r2
            goto L9e
        L11:
            r12 = move-exception
            r3 = r2
            r11 = r3
            goto L8e
        L16:
            android.content.ContentResolver r3 = r12.getContentResolver()     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L11
            android.net.Uri r10 = com.vivo.push.x.f     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L11
            android.content.ContentProviderClient r3 = r3.acquireUnstableContentProviderClient(r10)     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L11
            if (r3 == 0) goto L3d
            java.lang.String r4 = "queryFromCoreSdk client is null"
            com.vivo.push.util.t.a(r1, r4)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            java.lang.String r7 = "queryParameter = ?  "
            java.lang.String[] r8 = new java.lang.String[]{r13}     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            r9 = 0
            r6 = 0
            r4 = r3
            r5 = r10
            android.database.Cursor r4 = r4.query(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            r11 = r4
            goto L3e
        L37:
            r12 = move-exception
            goto L9e
        L3a:
            r12 = move-exception
            r11 = r2
            goto L8e
        L3d:
            r11 = r2
        L3e:
            if (r11 != 0) goto L57
            android.content.ContentResolver r4 = r12.getContentResolver()     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L55
            java.lang.String r7 = "queryParameter = ?  "
            java.lang.String[] r8 = new java.lang.String[]{r13}     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L55
            r9 = 0
            r6 = 0
            r5 = r10
            android.database.Cursor r11 = r4.query(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L55
            goto L57
        L52:
            r12 = move-exception
            r2 = r11
            goto L9e
        L55:
            r12 = move-exception
            goto L8e
        L57:
            if (r11 != 0) goto L70
            java.lang.String r12 = "queryFromCoreSdk cursor is null"
            com.vivo.push.util.t.a(r1, r12)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L55
            if (r11 == 0) goto L66
            r11.close()     // Catch: java.lang.Exception -> L64
            goto L66
        L64:
            r12 = move-exception
            goto L6c
        L66:
            if (r3 == 0) goto L6f
            r3.close()     // Catch: java.lang.Exception -> L64
            goto L6f
        L6c:
            com.vivo.push.util.t.a(r1, r0, r12)
        L6f:
            return r2
        L70:
            boolean r12 = r11.moveToFirst()     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L55
            if (r12 == 0) goto L80
            java.lang.String r12 = "queryAppState"
            int r12 = r11.getColumnIndex(r12)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L55
            java.lang.String r2 = r11.getString(r12)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L55
        L80:
            r11.close()     // Catch: java.lang.Exception -> L89
            if (r3 == 0) goto L9d
            r3.close()     // Catch: java.lang.Exception -> L89
            goto L9d
        L89:
            r12 = move-exception
            com.vivo.push.util.t.a(r1, r0, r12)
            goto L9d
        L8e:
            java.lang.String r13 = "queryFromCoreSdk error "
            com.vivo.push.util.t.a(r1, r13, r12)     // Catch: java.lang.Throwable -> L52
            if (r11 == 0) goto L98
            r11.close()     // Catch: java.lang.Exception -> L89
        L98:
            if (r3 == 0) goto L9d
            r3.close()     // Catch: java.lang.Exception -> L89
        L9d:
            return r2
        L9e:
            if (r2 == 0) goto La6
            r2.close()     // Catch: java.lang.Exception -> La4
            goto La6
        La4:
            r13 = move-exception
            goto Lac
        La6:
            if (r3 == 0) goto Laf
            r3.close()     // Catch: java.lang.Exception -> La4
            goto Laf
        Lac:
            com.vivo.push.util.t.a(r1, r0, r13)
        Laf:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.c.a.a(android.content.Context, java.lang.String):java.lang.String");
    }

    private int b(int i) {
        int g = g();
        if (g != 0) {
            return g;
        }
        HashMap<String, String> hashMap = this.b;
        if (hashMap == null || hashMap.size() == 0) {
            return AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p;
        }
        String str = this.b.get("pushSupport");
        if (TextUtils.isEmpty(str)) {
            return 2;
        }
        try {
            return (i & Integer.parseInt(str)) > 0 ? 0 : 1;
        } catch (Exception unused) {
            return AVMDLDataLoader.KeyIsLiveCacheThresholdP2pToHttp;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
    
        if (r10 != 4096) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(int r10) {
        /*
            r9 = this;
            int r0 = r9.b(r10)
            r1 = 1
            if (r0 != 0) goto L8
            return r1
        L8:
            r0 = 2048(0x800, float:2.87E-42)
            r2 = 1024(0x400, float:1.435E-42)
            r3 = 4096(0x1000, float:5.74E-42)
            r4 = 512(0x200, float:7.17E-43)
            r5 = 256(0x100, float:3.59E-43)
            r6 = 0
            if (r10 == r5) goto L1d
            if (r10 == r4) goto L1d
            if (r10 == r3) goto L1d
            if (r10 == r2) goto L1d
            if (r10 != r0) goto L5b
        L1d:
            android.content.Context r7 = r9.f11629a
            java.lang.String r7 = com.vivo.push.util.aa.a(r7)
            java.lang.String r8 = "com.vivo.pushservice"
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto L5b
            android.content.Context r7 = r9.f11629a
            long r7 = com.vivo.push.util.ah.a(r7)
            if (r10 == r5) goto L54
            if (r10 == r4) goto L4c
            if (r10 == r2) goto L44
            if (r10 == r0) goto L3c
            if (r10 == r3) goto L4c
            goto L5b
        L3c:
            r2 = 4400(0x1130, double:2.174E-320)
            int r10 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r10 < 0) goto L43
            return r1
        L43:
            return r6
        L44:
            r2 = 4200(0x1068, double:2.075E-320)
            int r10 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r10 < 0) goto L4b
            return r1
        L4b:
            return r6
        L4c:
            r2 = 4100(0x1004, double:2.0257E-320)
            int r10 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r10 < 0) goto L53
            return r1
        L53:
            return r6
        L54:
            r2 = 3700(0xe74, double:1.828E-320)
            int r10 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r10 < 0) goto L5b
            return r1
        L5b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.c.a.a(int):boolean");
    }
}
