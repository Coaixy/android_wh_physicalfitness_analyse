package cn.fly.tools.utils;

import android.text.TextUtils;
import cn.fly.commons.x;
import cn.fly.tools.utils.DH;
import com.igexin.assist.control.xiaomi.XmSystemUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static f f1557a;

    /* renamed from: cn.fly.tools.utils.f$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1558a;

        static {
            int[] iArr = new int[a.values().length];
            f1558a = iArr;
            try {
                iArr[a.MIUI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1558a[a.EMUI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1558a[a.AMIGO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1558a[a.FLYME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1558a[a.LENOVO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1558a[a.ONEUI.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1558a[a.COLOR_OS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1558a[a.FUNTOUCH_OS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1558a[a.EUI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f1558a[a.SENSE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f1558a[a.GOOGLE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f1558a[a.SMARTISAN.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f1558a[a.ONEPLUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f1558a[a.YUNOS.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f1558a[a.QIHOO.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f1558a[a.NUBIA.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f1558a[a.LGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public enum a {
        MIUI(x.b("0067dhch.c*cjcech")),
        EMUI(x.b("006g<cf[c<efWe4ch")),
        FLYME(x.b("005Fce e:chfccf")),
        ONEUI(x.b("0074ehCcXceehcf+d]di")),
        COLOR_OS(x.b("0049cjDii'cj")),
        FUNTOUCH_OS(x.b("0042ccchcccj")),
        EUI(x.b("004feh7cc")),
        SENSE(x.b("003ghb")),
        GOOGLE(x.b("006%dicjcjdiRfe")),
        LENOVO(x.b("006fedKcjcccj")),
        SMARTISAN(x.b("006bg_cfchfcch")),
        ONEPLUS(x.b("007-cj deif8cfeh")),
        YUNOS(x.b("005$dbcfVd[cjeh")),
        QIHOO(x.b("005%cdchCg]cjcj")),
        NUBIA(x.b("005d-cfeech@c")),
        LGE(x.b("002fGdi")),
        AMIGO(x.b("005Hgfch df(ch")),
        OTHER("");

        private String s;

        a(String str) {
            this.s = str;
        }

        public String a() {
            return this.s;
        }
    }

    private f() {
    }

    public static f a() {
        if (f1557a == null) {
            synchronized (f.class) {
                try {
                    if (f1557a == null) {
                        f1557a = new f();
                    }
                } finally {
                }
            }
        }
        return f1557a;
    }

    private a c() {
        if (!TextUtils.isEmpty(a(XmSystemUtils.KEY_VERSION_CODE)) || !TextUtils.isEmpty(a(x.b("023.cicjckcechcfchckcfchckcc9eKciehchcj*d'ckZdcVce2e"))) || !TextUtils.isEmpty(a("ro.miui.internal.storage"))) {
            return a.MIUI;
        }
        if (!TextUtils.isEmpty(a(x.b("021^cicjckeecfchWf!cbckcc[eUciehchcj1dYckHe^cecfch"))) || !TextUtils.isEmpty(a("ro.build.hw_emui_api_level")) || !TextUtils.isEmpty(a("ro.confg.hw_systemversion"))) {
            return a.EMUI;
        }
        if (!TextUtils.isEmpty(a(x.b("026ie>ciehchehVh<ckehdbehckcfehNe*ckde.fOdbceReXckchZb]cjQd"))) || !TextUtils.isEmpty(a(x.b("0260cicjckceCe5chfccfckehPeh cfPi:efchfc,c4cicbckde$f,dbce<e"))) || !TextUtils.isEmpty(a(x.b("018IcicjckdeCfYdbceCeIck0iDcfee2f-cheh;geQcb")))) {
            return a.FLYME;
        }
        if (!TextUtils.isEmpty(a(x.b("024b<cjceckeh)c5ceehcf>d@dickehTie dickcbcheh c.eeOfe"))) || !TextUtils.isEmpty(a("init.svc.health-hal-2-1-samsung"))) {
            return a.ONEUI;
        }
        if (!TextUtils.isEmpty(a(x.b("024TcicjckeecfchRf7cbckccFeMciehchcjPdPckcj3iiPcjcicjce")))) {
            return a.COLOR_OS;
        }
        if (!TextUtils.isEmpty(a(x.b("0278cicjckccchcccjckcjehckeecfch3fNcbckcbchehUifcJdbckchcb"))) || !TextUtils.isEmpty(a(x.b("018(cicjckccchcccjckcjehckcc^e8ciehchcj6d")))) {
            return a.FUNTOUCH_OS;
        }
        if (!TextUtils.isEmpty(a(x.b("023Wcicjck:fehWccckciNefec-ehGeOckcc e8ciehchcjTd")))) {
            return a.EUI;
        }
        if (!TextUtils.isEmpty(a(x.b("022Icicjckeecfch4fIcbckehEed8ehAeGckccTe2ciehchcj3d")))) {
            return a.SENSE;
        }
        if (x.b("014cd9cbcicjchcbgjdicjcjdi+fe").equals(a(x.b("026!cicjck4b_cjceckdicjcjdi.fe6ck)bfXch(edhUchcbee^cSeh:e")))) {
            return a.GOOGLE;
        }
        if (!TextUtils.isEmpty(a(x.b("0202cicjckehce(c.ci(h@cheh]cdZckcc$eFciehchcj9d")))) {
            return a.SMARTISAN;
        }
        if (!TextUtils.isEmpty(a(x.b("014>cicjckcicjceckccWe:ciehchcj+d")))) {
            return a.ONEPLUS;
        }
        if (!TextUtils.isEmpty(a(x.b("020)cicjckJbhcJckdbcf.dBcjehckcc?e2ciehchcjOd")))) {
            return a.YUNOS;
        }
        if (!TextUtils.isEmpty(a(x.b("018)cicjckeecfch(fTcbckcfchccNeFciehchcjVd")))) {
            return a.QIHOO;
        }
        if (!TextUtils.isEmpty(a(x.b("023!cicjckeecfchGfFcbck,d:cfeechKc.ckcicjceck;bPcjcb*e"))) || !TextUtils.isEmpty(a(x.b("0155cicjckeecfchZfAcbckcicjceckchcb")))) {
            return a.NUBIA;
        }
        if (!TextUtils.isEmpty(a(x.b("021+ehdbehck@f2diPe%ckSf$dicecbcecgcc1eAciehchcjTd")))) {
            return a.LGE;
        }
        if (!TextUtils.isEmpty(a(x.b("019AcicjckeecfchZfEcbckcbcheh_ifc-dbckchcb"))) && a(x.b("019+cicjckeecfchHf%cbckcbcheh3ifc^dbckchcb")).matches("amigo([\\d.]+)[a-zA-Z]*")) {
            return a.AMIGO;
        }
        for (a aVar : a.values()) {
            if (aVar.a().equalsIgnoreCase(DH.SyncMtd.getManufacturerForFly())) {
                return aVar;
            }
        }
        return a.OTHER;
    }

    public String b() {
        String a2;
        switch (AnonymousClass1.f1558a[c().ordinal()]) {
            case 1:
                a2 = a(x.b("023?cicjckcechcfchckcfchckcc8e,ciehchcjWd1ckDdcMce0e"));
                break;
            case 2:
                a2 = a(x.b("021Wcicjckeecfch[f)cbckcc4e+ciehchcjHd;ckDeZcecfch"));
                break;
            case 3:
            case 4:
                a2 = a(x.b("019Dcicjckeecfch!fTcbckcbcheh^ifc8dbckchcb"));
                break;
            case 5:
            case 6:
                a2 = a(x.b("028<cicjckeecfch)fIcbckccAe]ciehchcjZd^ckch dbXci'e=ce8edhcf"));
                break;
            case 7:
                a2 = a(x.b("024;cicjckeecfch=f.cbckcc2e=ciehchcjYd^ckcj4ii*cjcicjce"));
                break;
            case 8:
                a2 = a(x.b("027!cicjckccchcccjckcjehckeecfch*f4cbckcbchehXifc8dbckchcb"));
                if (TextUtils.isEmpty(a2)) {
                    a2 = a(x.b("018LcicjckccchcccjckcjehckccQe-ciehchcjPd"));
                    break;
                }
                break;
            case 9:
                a2 = a(x.b("0230cicjckSfeh0ccckci]efec+eh.e1ckcc[eWciehchcjOd"));
                break;
            case 10:
                a2 = a(x.b("022,cicjckeecfch>fOcbckeh.edDeh]e'ckcc5eSciehchcjSd"));
                break;
            case 11:
                a2 = a(x.b("024@cicjckeecfchIfOcbckcc4eGciehchcj4d(ckci]efec,eh'e"));
                break;
            case 12:
                a2 = a(x.b("020Ocicjckehce^c:ci0h$chehDcd8ckccSe9ciehchcj=d"));
                break;
            case 13:
                a2 = a(x.b("014,cicjckcicjceckccQe1ciehchcj(d"));
                break;
            case 14:
                a2 = a(x.b("020Kcicjck7bhc;ckdbcf8d)cjehckccUe[ciehchcj;d"));
                break;
            case 15:
                a2 = a(x.b("018[cicjckeecfch8fVcbckcfchcc(e)ciehchcj;d"));
                break;
            case 16:
                a2 = a(x.b("023RcicjckeecfchNf.cbck-dZcfeechRc+ckcicjceckRbMcjcbSe"));
                if (TextUtils.isEmpty(a2)) {
                    a2 = a(x.b("015_cicjckeecfch$f!cbckcicjceckchcb"));
                    break;
                }
                break;
            case 17:
                a2 = a(x.b("021Sehdbehck5f%di.e1ckRfNdicecbcecgccRe'ciehchcj?d"));
                break;
            default:
                a2 = a(x.b("019;cicjckeecfchNf7cbckcbcheh9ifc%dbckchcb"));
                break;
        }
        return TextUtils.isEmpty(a2) ? a(x.b("0196cicjckeecfch_fNcbckcbchehLifcQdbckchcb")) : a2;
    }

    private String a(String str) {
        return DH.SyncMtd.getSystemProperties(str);
    }
}
