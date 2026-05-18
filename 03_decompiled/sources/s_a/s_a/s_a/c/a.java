package s_a.s_a.s_a.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadPoolExecutor f12793a = new ThreadPoolExecutor(0, 3, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(2048), new ThreadPoolExecutor.DiscardPolicy());
    public static String b = "phone";

    public static int a(int i) {
        return (i > e.f12799a || i <= 0) ? 10001 : 10000;
    }

    public static long b(String str) {
        str.hashCode();
        switch (str) {
            case "APID":
            case "GUID":
                return 259200000L;
            case "AUID":
                return 604800000L;
            case "DUID":
                return 86400000L;
            case "OUID":
            case "OUID_STATUS":
                return com.heytap.mcssdk.constant.a.n;
            default:
                return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r6, java.lang.String r7, java.lang.String r8) {
        /*
            r0 = 0
            android.content.pm.PackageManager r6 = r6.getPackageManager()     // Catch: java.lang.Exception -> Le android.content.pm.PackageManager.NameNotFoundException -> L10
            r1 = 64
            android.content.pm.PackageInfo r6 = r6.getPackageInfo(r7, r1)     // Catch: java.lang.Exception -> Le android.content.pm.PackageManager.NameNotFoundException -> L10
            android.content.pm.Signature[] r6 = r6.signatures     // Catch: java.lang.Exception -> Le android.content.pm.PackageManager.NameNotFoundException -> L10
            goto L1c
        Le:
            r6 = move-exception
            goto L12
        L10:
            r6 = move-exception
            goto L18
        L12:
            java.lang.String r7 = "1082"
        L14:
            s_a.s_a.s_a.c.h.a(r7, r6)
            goto L1b
        L18:
            java.lang.String r7 = "1011"
            goto L14
        L1b:
            r6 = r0
        L1c:
            if (r6 == 0) goto L6e
            int r7 = r6.length
            r1 = 0
            r2 = r1
        L21:
            if (r2 >= r7) goto L6e
            r3 = r6[r2]
            java.lang.String r4 = "SHA1"
            boolean r5 = r4.equals(r8)
            if (r5 == 0) goto L6b
            byte[] r6 = r3.toByteArray()
            java.security.MessageDigest r7 = java.security.MessageDigest.getInstance(r4)     // Catch: java.lang.Exception -> L59 java.security.NoSuchAlgorithmException -> L5b
            if (r7 == 0) goto L6e
            byte[] r6 = r7.digest(r6)     // Catch: java.lang.Exception -> L59 java.security.NoSuchAlgorithmException -> L5b
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L59 java.security.NoSuchAlgorithmException -> L5b
            r7.<init>()     // Catch: java.lang.Exception -> L59 java.security.NoSuchAlgorithmException -> L5b
            int r8 = r6.length     // Catch: java.lang.Exception -> L59 java.security.NoSuchAlgorithmException -> L5b
        L41:
            if (r1 >= r8) goto L5d
            r2 = r6[r1]     // Catch: java.lang.Exception -> L59 java.security.NoSuchAlgorithmException -> L5b
            r2 = r2 & 255(0xff, float:3.57E-43)
            r2 = r2 | 256(0x100, float:3.59E-43)
            java.lang.String r2 = java.lang.Integer.toHexString(r2)     // Catch: java.lang.Exception -> L59 java.security.NoSuchAlgorithmException -> L5b
            r3 = 3
            r4 = 1
            java.lang.String r2 = r2.substring(r4, r3)     // Catch: java.lang.Exception -> L59 java.security.NoSuchAlgorithmException -> L5b
            r7.append(r2)     // Catch: java.lang.Exception -> L59 java.security.NoSuchAlgorithmException -> L5b
            int r1 = r1 + 1
            goto L41
        L59:
            r6 = move-exception
            goto L62
        L5b:
            r6 = move-exception
            goto L68
        L5d:
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Exception -> L59 java.security.NoSuchAlgorithmException -> L5b
            goto L6e
        L62:
            java.lang.String r7 = "1083"
        L64:
            s_a.s_a.s_a.c.h.a(r7, r6)
            goto L6e
        L68:
            java.lang.String r7 = "1012"
            goto L64
        L6b:
            int r2 = r2 + 1
            goto L21
        L6e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s_a.s_a.s_a.c.a.a(android.content.Context, java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3 A[Catch: all -> 0x006c, TRY_LEAVE, TryCatch #2 {all -> 0x006c, blocks: (B:21:0x0044, B:22:0x0055, B:24:0x0058, B:26:0x0068, B:28:0x006e, B:31:0x0078, B:34:0x007e, B:37:0x00ad, B:39:0x00b3, B:43:0x0093, B:47:0x0086), top: B:20:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0093 A[Catch: all -> 0x006c, TryCatch #2 {all -> 0x006c, blocks: (B:21:0x0044, B:22:0x0055, B:24:0x0058, B:26:0x0068, B:28:0x006e, B:31:0x0078, B:34:0x007e, B:37:0x00ad, B:39:0x00b3, B:43:0x0093, B:47:0x0086), top: B:20:0x0044 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b(android.content.Context r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s_a.s_a.s_a.c.a.b(android.content.Context, java.lang.String):java.lang.String");
    }

    public static String a(String str) {
        try {
            String str2 = new String(Base64.decode(str, 0));
            h.a("4025: " + str2);
            return str2;
        } catch (Exception e) {
            h.a("4025: " + e.toString());
            return null;
        }
    }

    public static List<String> b(int i) {
        ArrayList arrayList = new ArrayList();
        if ((i & 8) == 8) {
            arrayList.add("OUID");
            arrayList.add("OUID_STATUS");
        }
        if ((i & 32) == 32 && !arrayList.contains("OUID_STATUS")) {
            arrayList.add("OUID_STATUS");
        }
        if ((i & 2) == 2) {
            arrayList.add("AUID");
        }
        if ((i & 16) == 16) {
            arrayList.add("GUID");
        }
        if ((i & 1) == 1) {
            arrayList.add("APID");
        }
        if ((i & 4) == 4) {
            arrayList.add("DUID");
        }
        return arrayList;
    }

    public static void a(Context context) {
        String str;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager.hasSystemFeature("android.hardware.type.watch")) {
            str = "watch";
        } else if (!packageManager.hasSystemFeature("android.software.leanback")) {
            return;
        } else {
            str = "tv";
        }
        b = str;
    }

    public static void a(Context context, Map<String, f> map) {
        String str;
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("cache", 0);
            a(sharedPreferences, map, "GUID", "GUID_TIME", "GUID_IV");
            a(sharedPreferences, map, "APID", "APID_TIME", "APID_IV");
            a(sharedPreferences, map, "DUID", "DUID_TIME");
            a(sharedPreferences, map, "AUID", "AUID_TIME");
        } catch (IllegalStateException e) {
            e = e;
            str = "1020";
            h.a(str, e);
        } catch (Exception e2) {
            e = e2;
            str = "1064";
            h.a(str, e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.content.SharedPreferences.Editor r4, s_a.s_a.s_a.c.f r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "U3RkSWRBcHBLZXk="
            java.lang.String r0 = a(r0)
            java.lang.String r1 = r5.f12800a
            byte[] r1 = r1.getBytes()
            java.lang.String r2 = "AES/GCM/NoPadding"
            javax.crypto.Cipher r2 = javax.crypto.Cipher.getInstance(r2)     // Catch: java.lang.Exception -> L34 java.lang.InstantiationError -> L36
            javax.crypto.SecretKey r0 = s_a.s_a.s_a.c.g.a(r0)     // Catch: java.lang.Exception -> L34 java.lang.InstantiationError -> L36
            if (r0 != 0) goto L19
            goto L43
        L19:
            r3 = 1
            r2.init(r3, r0)     // Catch: java.lang.Exception -> L34 java.lang.InstantiationError -> L36
            byte[] r0 = r2.doFinal(r1)     // Catch: java.lang.Exception -> L34 java.lang.InstantiationError -> L36
            android.util.Pair r1 = new android.util.Pair     // Catch: java.lang.Exception -> L34 java.lang.InstantiationError -> L36
            r3 = 2
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r3)     // Catch: java.lang.Exception -> L34 java.lang.InstantiationError -> L36
            byte[] r2 = r2.getIV()     // Catch: java.lang.Exception -> L34 java.lang.InstantiationError -> L36
            java.lang.String r2 = android.util.Base64.encodeToString(r2, r3)     // Catch: java.lang.Exception -> L34 java.lang.InstantiationError -> L36
            r1.<init>(r0, r2)     // Catch: java.lang.Exception -> L34 java.lang.InstantiationError -> L36
            goto L44
        L34:
            r0 = move-exception
            goto L3e
        L36:
            java.lang.String r0 = "IDHelper"
            java.lang.String r1 = "1092"
            android.util.Log.e(r0, r1)
            goto L43
        L3e:
            java.lang.String r1 = "1018"
            s_a.s_a.s_a.c.h.a(r1, r0)
        L43:
            r1 = 0
        L44:
            if (r1 == 0) goto L59
            java.lang.Object r0 = r1.first
            java.lang.String r0 = (java.lang.String) r0
            r4.putString(r6, r0)
            long r5 = r5.b
            r4.putLong(r7, r5)
            java.lang.Object r5 = r1.second
            java.lang.String r5 = (java.lang.String) r5
            r4.putString(r8, r5)
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s_a.s_a.s_a.c.a.a(android.content.SharedPreferences$Editor, s_a.s_a.s_a.c.f, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public static void a(SharedPreferences sharedPreferences, Map<String, f> map, String str, String str2) {
        if (map.containsKey(str)) {
            return;
        }
        String string = sharedPreferences.getString(str, null);
        long j = sharedPreferences.getLong(str2, 0L);
        if (string == null || j == 0) {
            return;
        }
        map.put(str, new f(string, j));
    }

    public static void a(SharedPreferences sharedPreferences, Map<String, f> map, String str, String str2, String str3) {
        String str4;
        if (map.containsKey(str)) {
            return;
        }
        String string = sharedPreferences.getString(str, null);
        long j = sharedPreferences.getLong(str2, 0L);
        String string2 = sharedPreferences.getString(str3, null);
        if (string == null || j == 0 || string2 == null) {
            return;
        }
        try {
            byte[] a2 = g.a(a("U3RkSWRBcHBLZXk="), string, string2);
            if (a2 != null) {
                map.put(str, new f(new String(a2, "ISO-8859-1"), j));
            }
        } catch (UnsupportedEncodingException e) {
            e = e;
            str4 = "1065";
            h.a(str4, e);
        } catch (Exception e2) {
            e = e2;
            str4 = "1066";
            h.a(str4, e);
        }
    }

    public static boolean a(Context context, String str) {
        return Build.VERSION.SDK_INT >= 31 || b(context, "android").equals(b(context, str));
    }
}
