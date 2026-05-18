package cn.fly.commons.c;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import cn.fly.commons.x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static h f1208a;

    /* renamed from: cn.fly.commons.c.e$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1210a;

        static {
            int[] iArr = new int[a.values().length];
            f1210a = iArr;
            try {
                iArr[a.XIAOMI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1210a[a.REDMI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1210a[a.MEITU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1210a[a.BLACKSHARK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1210a[a.IQOO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1210a[a.VIVO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1210a[a.PTAC.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1210a[a.WIKO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1210a[a.TIANYI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f1210a[a.CMDC.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f1210a[a.TDTECH.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f1210a[a.LIANTONG.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f1210a[a.HUA_WEI.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f1210a[a.HORNOR.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f1210a[a.OPPO.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f1210a[a.REALME.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f1210a[a.ONEPLUS.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f1210a[a.MOTO.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f1210a[a.ZUK.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f1210a[a.LENOVO.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f1210a[a.ASUS.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f1210a[a.SAMSUNG.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f1210a[a.MEIZU.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f1210a[a.MBLU.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f1210a[a.ALPS.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f1210a[a.NUBIA.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f1210a[a.ZTE.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f1210a[a.FERRMEOS.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f1210a[a.SSUI.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f1210a[a.COOLPAD.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f1210a[a.QIKU.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f1210a[a.COOSEA.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
        }
    }

    public static synchronized void a(Context context) {
        synchronized (e.class) {
            try {
                if (f1208a != null) {
                    return;
                }
                a a2 = a(context, Build.MANUFACTURER, Build.BRAND);
                if (a2 == a.UNSUPPORT) {
                    return;
                }
                switch (AnonymousClass2.f1210a[a2.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        f1208a = new q(context);
                        break;
                    case 5:
                    case 6:
                        f1208a = new p(context);
                        break;
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        f1208a = new g(context);
                        break;
                    case 14:
                        f1208a = new f(context);
                        break;
                    case 15:
                    case 16:
                        f1208a = new m(context);
                        break;
                    case 17:
                        f1208a = new l(context);
                        break;
                    case 18:
                    case 19:
                    case 20:
                        f1208a = new j(context);
                        break;
                    case 21:
                        f1208a = new cn.fly.commons.c.a(context);
                        break;
                    case 22:
                        f1208a = new o(context);
                        break;
                    case 23:
                    case 24:
                    case 25:
                        f1208a = new i(context);
                        break;
                    case 26:
                        f1208a = new k(context);
                        break;
                    case 27:
                    case 28:
                    case 29:
                        f1208a = new r(context);
                        break;
                    case 30:
                        f1208a = new b(context);
                        break;
                    case 31:
                        f1208a = new n(context);
                        break;
                    case 32:
                        f1208a = new c(context);
                        break;
                }
            } finally {
            }
        }
    }

    public static String b(Context context) {
        a(context);
        h hVar = f1208a;
        if (hVar == null) {
            return null;
        }
        if (hVar instanceof f) {
            String d = hVar.d();
            if (!TextUtils.isEmpty(d) && !Pattern.compile("^[0fF\\-]+").matcher(d).matches()) {
                return d;
            }
            f1208a = new g(context);
        } else if (hVar instanceof l) {
            String d2 = hVar.d();
            if (!TextUtils.isEmpty(d2) && !Pattern.compile("^[0fF\\-]+").matcher(d2).matches()) {
                return d2;
            }
            f1208a = new m(context);
        }
        return f1208a.d();
    }

    private static boolean c(Context context) {
        try {
            final Object[] objArr = new Object[1];
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            DH.requester(context).getMpfo(x.b("027b4cjceckEbRcjcj%ficFcbckcb^e,ccch_beIchcbehcfRiiQcjci6h"), 0).request(new DH.DHResponder() { // from class: cn.fly.commons.c.e.1
                @Override // cn.fly.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                    objArr[0] = dHResponse.getMpfo(new int[0]);
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await(3L, TimeUnit.SECONDS);
            return objArr[0] != null;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return false;
        }
    }

    public enum a {
        UNSUPPORT(-1, x.b("009;cfOd4ehcf]iiJcjci9h")),
        HUA_WEI(0, x.b("006)ejdjecfefhdd"), x.b("021OcicjckeecfchOf5cbckccNe4ciehchcjKd5ck[e9cecfch")),
        XIAOMI(1, x.b("006<ffch8c0cjcech"), x.b("0234cicjckcechcfchckcfchckcc@eKciehchcjVd1ckRdc)ce6e")),
        VIVO(2, x.b("004Uccchcccj"), x.b("018:cicjckccchcccjckcjehckcc>e;ciehchcjCd")),
        OPPO(3, x.b("004Ccj4iiPcj"), x.b("0247cicjckeecfchUf$cbckcc)e2ciehchcj%d:ckcj;iiKcjcicjce")),
        MOTO(4, x.b("008Hcecj-hKcjcicj2fc")),
        LENOVO(5, x.b("006fedTcjcccj")),
        ASUS(6, x.b("004cRehcfeh")),
        SAMSUNG(7, x.b("007.eh1c.ceehcfCd.di")),
        MEIZU(8, x.b("005EceNe$chfccf")),
        ALPS(9, x.b("004cfi$eh")),
        NUBIA(10, x.b("005d cfeech$c")),
        ONEPLUS(11, x.b("007?cj2deif)cfeh")),
        BLACKSHARK(12, x.b("010]eeLfcbSdgeh$gc3cidg")),
        ZTE(13, x.b("003Hfc!he")),
        FERRMEOS(14, x.b("008Adeci@ee)ce:e!cjeh")),
        SSUI(15, x.b("004-ehehcfch")),
        HORNOR(16, "HONOR"),
        REALME(17, "REALME"),
        REDMI(18, "REDMI"),
        MEITU(19, "MEITU"),
        ZUK(20, "ZUK"),
        MBLU(21, "MBLU"),
        COOLPAD(22, "COOLPAD"),
        COOSEA(23, "COOSEA"),
        QIKU(24, "360OS", x.b("018]cicjckeecfch?f$cbckcfchcc e(ciehchcjJd")),
        IQOO(25, "iqoo"),
        PTAC(26, "PTAC"),
        WIKO(27, "WIKO"),
        TIANYI(28, "TIANYI"),
        CMDC(29, "CMDC"),
        TDTECH(30, "TDTECH"),
        LIANTONG(31, "LIANTONG");

        private final int H;
        private String I;
        private String J;

        a(int i, String str) {
            this.H = i;
            this.I = str;
        }

        a(int i, String str, String str2) {
            this.H = i;
            this.I = str;
            this.J = str2;
        }
    }

    private static boolean c() {
        return "PRIZE".equalsIgnoreCase(DH.SyncMtd.getSystemProperties("ro.odm.manufacturer"));
    }

    private static boolean b() {
        String systemProperties = DH.SyncMtd.getSystemProperties(x.b("0155cicjckehehcfchckTiPcicjcbcf,bh"));
        return (TextUtils.isEmpty(systemProperties) || systemProperties.equalsIgnoreCase(x.b("007%cf$dUdg3dHcjef.d"))) ? false : true;
    }

    public static a a(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            for (a aVar : a.values()) {
                if (aVar.I.equalsIgnoreCase(str) || aVar.I.equalsIgnoreCase(str2) || !(TextUtils.isEmpty(aVar.J) || TextUtils.isEmpty(DH.SyncMtd.getSystemProperties(aVar.J)))) {
                    return aVar;
                }
            }
        }
        if (!a() && !b()) {
            if (cn.fly.commons.c.a() && c(context)) {
                return a.COOLPAD;
            }
            if (c()) {
                return a.COOSEA;
            }
            return a.UNSUPPORT;
        }
        return a.ZTE;
    }

    private static boolean a() {
        String systemProperties = DH.SyncMtd.getSystemProperties(x.b("021<cicjckeecfch%f>cbckdeciYee.ceAeTck=fc$ee=ef"));
        return !TextUtils.isEmpty(systemProperties) && systemProperties.equalsIgnoreCase(x.b("0083fbfifhfhgbfhfgdk"));
    }
}
