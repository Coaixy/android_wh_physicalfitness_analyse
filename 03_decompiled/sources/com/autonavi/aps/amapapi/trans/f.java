package com.autonavi.aps.amapapi.trans;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.amap.api.col.p0003nsl.mf;
import com.amap.api.col.p0003nsl.mj;
import com.amap.api.col.p0003nsl.rr;
import com.autonavi.aps.amapapi.restruct.g;
import com.autonavi.aps.amapapi.restruct.k;
import com.autonavi.aps.amapapi.utils.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

@SuppressLint({"NewApi"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class f {
    protected static String I;
    protected static String K;

    /* renamed from: a, reason: collision with root package name */
    public String f3489a = "1";
    protected short b = 0;
    protected String c = null;
    protected String d = null;
    protected String e = null;
    protected String f = null;
    protected String g = null;
    public String h = null;
    public String i = null;
    protected String j = null;
    protected String k = null;
    protected String l = null;
    protected String m = null;
    protected String n = null;
    protected String o = null;
    protected String p = null;
    protected String q = null;
    protected String r = null;
    protected String s = null;
    protected String t = null;
    protected String u = null;
    protected String v = null;
    protected String w = null;
    protected String x = null;
    protected String y = null;
    protected int z = 0;
    protected ArrayList<com.autonavi.aps.amapapi.restruct.d> A = new ArrayList<>();
    protected ArrayList<com.autonavi.aps.amapapi.restruct.d> B = new ArrayList<>();
    protected String C = null;
    protected String D = null;
    protected ArrayList<rr> E = new ArrayList<>();
    protected String F = null;
    protected String G = null;
    protected byte[] H = null;
    private byte[] Q = null;
    private int R = 0;
    protected String J = null;
    protected String L = null;
    protected String M = null;
    protected String N = null;
    protected int O = 0;
    private List<com.autonavi.aps.amapapi.restruct.f> S = null;
    private List<com.autonavi.aps.amapapi.restruct.d> T = Collections.synchronizedList(new ArrayList());
    final int P = 3;

    private void b() {
        String[] strArr = new String[27];
        strArr[0] = this.f3489a;
        strArr[1] = this.c;
        strArr[2] = this.d;
        strArr[3] = this.e;
        strArr[4] = this.f;
        strArr[5] = this.g;
        strArr[6] = this.h;
        strArr[7] = this.i;
        strArr[8] = this.l;
        strArr[9] = this.m;
        strArr[10] = this.n;
        strArr[11] = this.o;
        strArr[12] = this.p;
        strArr[13] = this.q;
        strArr[14] = this.r;
        strArr[15] = this.s;
        strArr[16] = this.t;
        strArr[17] = this.u;
        strArr[18] = this.v;
        strArr[19] = this.w;
        strArr[20] = this.x;
        strArr[21] = this.D;
        strArr[22] = this.F;
        strArr[23] = this.G;
        strArr[24] = I;
        strArr[25] = this.M;
        strArr[26] = this.N;
        for (int i = 0; i < 27; i++) {
            if (TextUtils.isEmpty(strArr[i])) {
                strArr[i] = "";
            }
        }
        if (TextUtils.isEmpty(this.j)) {
            this.j = "0";
        } else if (!"0".equals(this.j) && !"2".equals(this.j)) {
            this.j = "0";
        }
        if (TextUtils.isEmpty(this.k)) {
            this.k = "0";
        } else if (!"0".equals(this.k) && !"1".equals(this.k)) {
            this.k = "0";
        }
        if (TextUtils.isEmpty(this.y)) {
            this.y = "0";
        } else if (!"1".equals(this.y) && !"2".equals(this.y)) {
            this.y = "0";
        }
        if (!com.autonavi.aps.amapapi.restruct.e.a(this.z)) {
            this.z = 0;
        }
        if (this.H == null) {
            this.H = new byte[0];
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(48:12|13|14|(17:299|(1:301)(1:405)|302|(7:304|(1:306)(1:382)|307|(1:309)(1:381)|310|(1:312)(1:380)|313)(12:(11:384|(1:386)(1:404)|387|(1:389)(1:403)|390|(1:392)(1:402)|393|(1:395)(1:401)|396|(1:398)(1:400)|399)|315|(1:317)(1:379)|(1:319)|320|(1:322)(1:377)|323|(1:325)|326|(1:328)(1:376)|329|(2:331|(2:333|334)(3:335|(11:337|(1:339)(1:371)|340|(1:342)(1:370)|343|(1:345)(1:369)|346|(1:348)|349|(9:351|(1:353)(1:365)|354|355|(1:357)|358|(1:360)(1:364)|361|362)(2:366|367)|363)|372))(1:(2:374|334)(1:375)))|314|315|(0)(0)|(0)|319|320|(0)(0)|323|(0)|326|(0)(0)|329|(0)(0))|17|(42:21|22|23|24|(1:295)(4:27|(12:29|(4:80|81|(1:83)|84)(1:(3:35|(1:37)|38)(6:74|(3:76|(1:78)|79)|40|(1:42)|43|(4:62|(5:64|(1:66)|(1:68)|69|(2:71|59))|60|61)(4:49|(5:53|(1:55)|(1:57)|58|59)|60|61)))|39|40|(1:72)|42|43|(1:45)|62|(0)|60|61)|85|86)|87|(1:294)(15:91|92|93|94|95|96|(1:98)|99|100|101|(5:281|(1:283)|104|(2:106|107)|109)|103|104|(0)|109)|110|(1:112)(7:249|(1:251)(1:280)|(1:253)|254|(10:256|257|258|259|260|(1:262)(2:273|(1:275))|263|(1:272)|(2:268|269)(1:271)|270)|278|279)|113|114|115|(1:117)(3:240|(1:242)|(1:244)(31:245|246|247|119|120|121|(1:123)|125|126|127|128|(3:231|232|233)|130|131|132|133|134|135|136|(1:138)(1:226)|139|140|(1:142)|143|(5:145|(1:147)(1:224)|148|(5:179|180|(5:183|(7:212|213|(1:215)|216|217|218|219)(2:189|(3:191|(1:193)|194)(2:200|(6:202|(1:204)|205|206|207|208)(1:211)))|195|196|181)|220|221)(1:150)|151)(1:225)|152|(4:154|(1:156)(1:172)|157|(3:159|(6:162|(1:164)|165|(2:167|168)(1:170)|169|160)|171))|173|(1:175)|176|177))|118|119|120|121|(0)|125|126|127|128|(0)|130|131|132|133|134|135|136|(0)(0)|139|140|(0)|143|(0)(0)|152|(0)|173|(0)|176|177)|298|24|(0)|295|87|(1:89)|294|110|(0)(0)|113|114|115|(0)(0)|118|119|120|121|(0)|125|126|127|128|(0)|130|131|132|133|134|135|136|(0)(0)|139|140|(0)|143|(0)(0)|152|(0)|173|(0)|176|177) */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x0703, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0704, code lost:
    
        r0 = r0 + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x06ed, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x06ce, code lost:
    
        r11[r0] = 0;
        r2 = 1;
        r0 = r0 + 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x05ac A[Catch: all -> 0x05b9, TRY_LEAVE, TryCatch #12 {all -> 0x05b9, blocks: (B:101:0x057c, B:104:0x058d, B:106:0x05ac, B:288:0x0575, B:96:0x0556, B:99:0x0563), top: B:95:0x0556, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x06a3 A[Catch: all -> 0x06ce, TryCatch #8 {all -> 0x06ce, blocks: (B:115:0x069f, B:117:0x06a3, B:240:0x06aa, B:244:0x06b6, B:245:0x06bd), top: B:114:0x069f }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x06e1 A[Catch: all -> 0x06ed, TRY_LEAVE, TryCatch #7 {all -> 0x06ed, blocks: (B:121:0x06d9, B:123:0x06e1), top: B:120:0x06d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x072b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x084e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x071d  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x06f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x06aa A[Catch: all -> 0x06ce, TryCatch #8 {all -> 0x06ce, blocks: (B:115:0x069f, B:117:0x06a3, B:240:0x06aa, B:244:0x06b6, B:245:0x06bd), top: B:114:0x069f }] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x036b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0214 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:379:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0533  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] a() {
        /*
            Method dump skipped, instructions count: 2331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autonavi.aps.amapapi.trans.f.a():byte[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:24:0x000c, B:8:0x001f, B:10:0x0022, B:12:0x002b, B:13:0x0033, B:3:0x0012, B:5:0x0017), top: B:23:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private byte[] a(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = ":"
            java.lang.String[] r0 = r7.split(r0)
            r1 = 6
            byte[] r2 = new byte[r1]
            r3 = 0
            if (r0 == 0) goto L12
            int r4 = r0.length     // Catch: java.lang.Throwable -> L10
            if (r4 == r1) goto L1e
            goto L12
        L10:
            r0 = move-exception
            goto L41
        L12:
            java.lang.String[] r0 = new java.lang.String[r1]     // Catch: java.lang.Throwable -> L10
            r4 = r3
        L15:
            if (r4 >= r1) goto L1e
            java.lang.String r5 = "0"
            r0[r4] = r5     // Catch: java.lang.Throwable -> L10
            int r4 = r4 + 1
            goto L15
        L1e:
            r1 = r3
        L1f:
            int r4 = r0.length     // Catch: java.lang.Throwable -> L10
            if (r1 >= r4) goto L52
            r4 = r0[r1]     // Catch: java.lang.Throwable -> L10
            int r4 = r4.length()     // Catch: java.lang.Throwable -> L10
            r5 = 2
            if (r4 <= r5) goto L33
            r4 = r0[r1]     // Catch: java.lang.Throwable -> L10
            java.lang.String r4 = r4.substring(r3, r5)     // Catch: java.lang.Throwable -> L10
            r0[r1] = r4     // Catch: java.lang.Throwable -> L10
        L33:
            r4 = r0[r1]     // Catch: java.lang.Throwable -> L10
            r5 = 16
            int r4 = java.lang.Integer.parseInt(r4, r5)     // Catch: java.lang.Throwable -> L10
            byte r4 = (byte) r4     // Catch: java.lang.Throwable -> L10
            r2[r1] = r4     // Catch: java.lang.Throwable -> L10
            int r1 = r1 + 1
            goto L1f
        L41:
            java.lang.String r1 = "getMacBa "
            java.lang.String r7 = r1.concat(r7)
            java.lang.String r1 = "Req"
            com.autonavi.aps.amapapi.utils.b.a(r0, r1, r7)
            java.lang.String r7 = "00:00:00:00:00:00"
            byte[] r2 = r6.a(r7)
        L52:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autonavi.aps.amapapi.trans.f.a(java.lang.String):byte[]");
    }

    public final void a(Context context, boolean z, boolean z2, com.autonavi.aps.amapapi.restruct.e eVar, k kVar, ConnectivityManager connectivityManager, String str, g gVar) {
        String str2;
        String str3;
        String str4;
        NetworkInfo networkInfo;
        String str5;
        String str6;
        ArrayList<rr> arrayList;
        int i;
        String f = mf.f(context);
        int d = j.d();
        this.J = str;
        this.S = null;
        if (!z2) {
            str2 = "UC_nlp_20131029";
            str3 = "BKZCHMBBSSUK7U8GLUKHBB56CCFF78U";
        } else {
            str2 = "api_serverSDK_130905";
            str3 = "S128DF1572465B890OE3F7A13167KLEI";
        }
        String str7 = str3;
        String str8 = str2;
        StringBuilder sb = new StringBuilder();
        int g = eVar.g();
        int h = eVar.h();
        TelephonyManager i2 = eVar.i();
        ArrayList<com.autonavi.aps.amapapi.restruct.d> c = eVar.c();
        ArrayList<com.autonavi.aps.amapapi.restruct.d> d2 = eVar.d();
        ArrayList<rr> e = kVar.e();
        String str9 = h == 2 ? "1" : "0";
        if (i2 == null) {
            str4 = "1";
        } else {
            if (TextUtils.isEmpty(com.autonavi.aps.amapapi.utils.b.g)) {
                try {
                    com.autonavi.aps.amapapi.utils.b.g = mj.k();
                } catch (Throwable th) {
                    com.autonavi.aps.amapapi.utils.b.a(th, "Aps", "getApsReq part4");
                }
            }
            str4 = "1";
            if (TextUtils.isEmpty(com.autonavi.aps.amapapi.utils.b.g) && Build.VERSION.SDK_INT < 29) {
                com.autonavi.aps.amapapi.utils.b.g = "888888888888888";
            }
            if (TextUtils.isEmpty(com.autonavi.aps.amapapi.utils.b.h)) {
                try {
                    com.autonavi.aps.amapapi.utils.b.h = mj.n();
                } catch (SecurityException unused) {
                } catch (Throwable th2) {
                    com.autonavi.aps.amapapi.utils.b.a(th2, "Aps", "getApsReq part2");
                }
            }
            if (TextUtils.isEmpty(com.autonavi.aps.amapapi.utils.b.h) && Build.VERSION.SDK_INT < 29) {
                com.autonavi.aps.amapapi.utils.b.h = "888888888888888";
            }
        }
        try {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Throwable th3) {
            com.autonavi.aps.amapapi.utils.b.a(th3, "Aps", "getApsReq part");
            networkInfo = null;
        }
        boolean a2 = kVar.a(connectivityManager);
        if (j.a(networkInfo) == -1) {
            str5 = "";
            str6 = str5;
        } else {
            str5 = j.a(connectivityManager);
            str6 = a2 ? "2" : str4;
        }
        if ((g & 4) == 4 && !d2.isEmpty()) {
            this.B.clear();
            this.B.addAll(d2);
        } else {
            this.B.clear();
        }
        this.A.clear();
        this.A.addAll(c);
        StringBuilder sb2 = new StringBuilder();
        if (kVar.l()) {
            if (a2) {
                com.autonavi.aps.amapapi.restruct.j n = kVar.n();
                if (k.a(n)) {
                    sb2.append(n.a());
                    sb2.append(",");
                    int c2 = n.c();
                    if (c2 < -128 || c2 > 127) {
                        c2 = 0;
                    }
                    sb2.append(c2);
                    sb2.append(",");
                    String b = n.b();
                    try {
                        i = b.getBytes("UTF-8").length;
                    } catch (Exception unused2) {
                        i = 32;
                    }
                    if (i >= 32) {
                        b = "unkwn";
                    }
                    sb2.append(b.replace("*", FileUtil.FILE_EXTENSION_SEPARATOR));
                }
            }
            if (e != null && (arrayList = this.E) != null) {
                arrayList.clear();
                this.E.addAll(e);
            }
        } else {
            kVar.g();
            ArrayList<rr> arrayList2 = this.E;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
        }
        this.b = (short) 0;
        if (!z) {
            this.b = (short) 2;
        }
        this.c = str8;
        this.d = str7;
        this.f = Build.MODEL;
        this.g = "android" + Build.VERSION.RELEASE;
        this.h = j.b(context);
        this.i = str9;
        this.j = "0";
        this.k = "0";
        this.l = "0";
        this.m = "0";
        this.n = "0";
        this.o = f;
        this.p = com.autonavi.aps.amapapi.utils.b.g;
        this.q = com.autonavi.aps.amapapi.utils.b.h;
        this.s = String.valueOf(d);
        this.t = j.i(context);
        this.v = "6.4.5";
        this.w = null;
        this.u = "";
        this.x = str5;
        this.y = str6;
        this.z = g;
        this.C = eVar.l();
        this.F = k.q();
        this.D = sb2.toString();
        this.O = (int) ((j.b() - kVar.r()) / 1000);
        try {
            if (TextUtils.isEmpty(I)) {
                I = mj.f(context);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (TextUtils.isEmpty(K)) {
                K = mj.a(context);
            }
        } catch (Throwable unused4) {
        }
        try {
            if (TextUtils.isEmpty(this.M)) {
                this.M = mj.f();
            }
        } catch (Throwable unused5) {
        }
        try {
            if (TextUtils.isEmpty(this.N)) {
                this.N = mj.e(context);
            }
        } catch (Throwable unused6) {
        }
        try {
            this.S = gVar.a(this.B, this.E);
            a(this.A, this.B);
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
        sb.delete(0, sb.length());
        sb2.delete(0, sb2.length());
    }

    private void a(ArrayList<com.autonavi.aps.amapapi.restruct.d> arrayList, ArrayList<com.autonavi.aps.amapapi.restruct.d> arrayList2) {
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator<com.autonavi.aps.amapapi.restruct.d> it = arrayList2.iterator();
            while (it.hasNext()) {
                com.autonavi.aps.amapapi.restruct.d next = it.next();
                if (next.r && next.n) {
                    a(next, this.T);
                    return;
                }
            }
        }
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        a(arrayList.get(0), this.T);
    }

    private static void a(com.autonavi.aps.amapapi.restruct.d dVar, List<com.autonavi.aps.amapapi.restruct.d> list) {
        if (dVar == null || list == null) {
            return;
        }
        int size = list.size();
        if (size == 0) {
            list.add(dVar);
            return;
        }
        int i = -1;
        long j = Long.MAX_VALUE;
        int i2 = 0;
        int i3 = -1;
        while (true) {
            if (i2 >= size) {
                i = i3;
                break;
            }
            com.autonavi.aps.amapapi.restruct.d dVar2 = list.get(i2);
            if (dVar.c() != null && dVar.c().equals(dVar2.c())) {
                int i4 = dVar.s;
                if (i4 != dVar2.s) {
                    dVar2.t = dVar.t;
                    dVar2.s = i4;
                }
            } else {
                j = Math.min(j, dVar2.t);
                if (j == dVar2.t) {
                    i3 = i2;
                }
                i2++;
            }
        }
        if (i >= 0) {
            if (size < 3) {
                list.add(dVar);
            } else {
                if (dVar.t <= j || i >= size) {
                    return;
                }
                list.remove(i);
                list.add(dVar);
            }
        }
    }

    private static int a(String str, byte[] bArr, int i) {
        try {
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "Req", "copyContentWithByteLen");
            bArr[i] = 0;
        }
        if (TextUtils.isEmpty(str)) {
            bArr[i] = 0;
            return i + 1;
        }
        byte[] bytes = str.getBytes("GBK");
        int length = bytes.length;
        if (length > 127) {
            length = 127;
        }
        bArr[i] = (byte) length;
        int i2 = i + 1;
        System.arraycopy(bytes, 0, bArr, i2, length);
        return i2 + length;
    }
}
