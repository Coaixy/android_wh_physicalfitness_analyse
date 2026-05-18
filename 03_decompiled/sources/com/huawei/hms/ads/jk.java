package com.huawei.hms.ads;

import android.content.Context;
import com.huawei.hms.ads.ji;
import com.huawei.openalliance.ad.beans.inner.AdEventReport;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import com.huawei.openalliance.ad.inter.data.FeedbackInfo;
import com.huawei.openalliance.ad.inter.data.MaterialClickInfo;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jk {
    public static final String Code = "EvtProcessor";

    public static AdEventReport Code(AdContentData adContentData) {
        AdEventReport adEventReport = new AdEventReport();
        if (adContentData != null) {
            adEventReport.Code(adContentData.aa());
            fh.V(Code, "createAdEventReport, uniqueId: %s", adEventReport.Code());
            adEventReport.Code(adContentData.Z());
            adEventReport.I(adContentData.a());
            adEventReport.C(adContentData.D());
            adEventReport.S(adContentData.M());
            adEventReport.a(adContentData.am());
            adEventReport.Z(adContentData.ap());
            adEventReport.Code(adContentData.aB());
            adEventReport.Z(adContentData.aF());
            adEventReport.c(adContentData.aE());
            adEventReport.d(adContentData.L());
            adEventReport.B(adContentData.aN());
            adEventReport.Code(adContentData.I());
            adEventReport.g(h.Code());
        }
        return adEventReport;
    }

    public static void I(Context context, AdContentData adContentData, String str) {
        AdEventReport Code2 = Code(adContentData);
        Code2.F(str);
        Code(context, com.huawei.openalliance.ad.constant.s.f, Code2);
    }

    public static void V(Context context, AdContentData adContentData) {
        Code(context, com.huawei.openalliance.ad.constant.s.e, Code(adContentData));
    }

    public static void Code(Context context, AdContentData adContentData) {
        Code(context, com.huawei.openalliance.ad.constant.s.I, Code(adContentData));
    }

    public static void V(Context context, AdContentData adContentData, ji jiVar) {
        Code(context, adContentData, false, jiVar);
    }

    public static void Code(Context context, AdContentData adContentData, int i, int i2, String str) {
        Code(context, adContentData, i, i2, (List<String>) null, str);
    }

    public static void V(Context context, AdContentData adContentData, String str) {
        AdEventReport Code2 = Code(adContentData);
        Code2.Z(str);
        Code2.V(adContentData.aS());
        Code(context, com.huawei.openalliance.ad.constant.s.G, Code2);
    }

    public static void Code(Context context, AdContentData adContentData, int i, int i2, String str, int i3, MaterialClickInfo materialClickInfo, String str2, int[] iArr) {
        Code(context, adContentData, i, i2, str, Integer.valueOf(i3), materialClickInfo, str2, iArr, null);
    }

    public static void Code(Context context, AdContentData adContentData, int i, int i2, String str, int i3, String str2) {
        AdEventReport Code2 = Code(adContentData);
        Code2.V(i);
        Code2.I(i2);
        Code2.B(str);
        Code2.I(Integer.valueOf(i3));
        Code2.L(str2);
        Code2.Z(Long.valueOf(com.huawei.openalliance.ad.utils.z.Code()));
        Code2.f((Integer) 1);
        Code(context, com.huawei.openalliance.ad.constant.s.B, Code2);
    }

    public static void Code(Context context, AdContentData adContentData, int i, int i2, String str, int i3, String str2, int[] iArr) {
        AdEventReport Code2 = Code(adContentData);
        Code2.V(i);
        Code2.I(i2);
        Code2.B(str);
        Code2.I(Integer.valueOf(i3));
        Code2.L(str2);
        if (!com.huawei.openalliance.ad.utils.ag.Code(iArr) && iArr.length > 1) {
            Code2.L(Integer.valueOf(iArr[0]));
            Code2.a(Integer.valueOf(iArr[1]));
            Code2.b(Integer.valueOf(com.huawei.openalliance.ad.utils.bg.L(context)));
        }
        Code2.Z(Long.valueOf(com.huawei.openalliance.ad.utils.z.Code()));
        Code2.f((Integer) 1);
        Code(context, com.huawei.openalliance.ad.constant.s.B, Code2);
    }

    public static void Code(Context context, AdContentData adContentData, int i, int i2, String str, MaterialClickInfo materialClickInfo, String str2, int[] iArr) {
        AdEventReport Code2 = Code(adContentData);
        Code2.V(i);
        Code2.I(i2);
        if (!com.huawei.openalliance.ad.utils.ag.Code(iArr) && iArr.length > 1) {
            Code2.L(Integer.valueOf(iArr[0]));
            Code2.a(Integer.valueOf(iArr[1]));
            Code2.b(Integer.valueOf(com.huawei.openalliance.ad.utils.bg.L(context)));
        }
        Code2.B(str);
        Code2.L(str2);
        Code(Code2, materialClickInfo);
        Code2.Z(Long.valueOf(com.huawei.openalliance.ad.utils.z.Code()));
        Code(context, com.huawei.openalliance.ad.constant.s.B, Code2);
    }

    public static void Code(Context context, AdContentData adContentData, int i, int i2, String str, Integer num, MaterialClickInfo materialClickInfo, String str2, int[] iArr, ji jiVar) {
        String str3;
        AdEventReport Code2 = Code(adContentData);
        Code2.V(i);
        Code2.I(i2);
        if (!com.huawei.openalliance.ad.utils.ag.Code(iArr) && iArr.length > 1) {
            Code2.L(Integer.valueOf(iArr[0]));
            Code2.a(Integer.valueOf(iArr[1]));
            Code2.b(Integer.valueOf(com.huawei.openalliance.ad.utils.bg.L(context)));
        }
        Code2.B(str);
        Code2.I(num);
        Code2.L(str2);
        Code(Code2, materialClickInfo);
        if (materialClickInfo != null) {
            Code2.Z(materialClickInfo.F());
            str3 = materialClickInfo.F();
        } else {
            str3 = com.huawei.openalliance.ad.constant.s.B;
        }
        Code2.Z(Long.valueOf(com.huawei.openalliance.ad.utils.z.Code()));
        if (jiVar != null) {
            Code2.i(jiVar.L());
        }
        Code(context, str3, Code2);
    }

    public static void Code(Context context, AdContentData adContentData, int i, int i2, String str, String str2) {
        MaterialClickInfo materialClickInfo = new MaterialClickInfo();
        materialClickInfo.B((Integer) 1);
        Code(context, adContentData, i, i2, str, materialClickInfo, str2, new int[0]);
    }

    public static void Code(Context context, AdContentData adContentData, int i, int i2, String str, String str2, int[] iArr) {
        MaterialClickInfo materialClickInfo = new MaterialClickInfo();
        materialClickInfo.B((Integer) 1);
        Code(context, adContentData, i, i2, str, materialClickInfo, str2, iArr);
    }

    public static void Code(Context context, AdContentData adContentData, int i, int i2, List<String> list) {
        Code(context, adContentData, i, i2, list, (String) null);
    }

    private static void Code(Context context, AdContentData adContentData, int i, int i2, List<String> list, String str) {
        AdEventReport Code2 = Code(adContentData);
        Code2.V(i);
        Code2.I(i2);
        Code2.Code(list);
        if (!com.huawei.openalliance.ad.utils.bc.Code(str)) {
            Code2.Z(str);
        }
        Code(context, com.huawei.openalliance.ad.constant.s.C, Code2);
    }

    public static void Code(Context context, AdContentData adContentData, long j, int i) {
        ji.a aVar = new ji.a();
        aVar.Code(Long.valueOf(j)).Code(Integer.valueOf(i));
        Code(context, adContentData, true, aVar.Code());
    }

    public static void Code(Context context, AdContentData adContentData, ji jiVar) {
        Code(context, adContentData, false, jiVar);
    }

    public static void Code(Context context, AdContentData adContentData, ji jiVar, String str) {
        Code(context, adContentData, false, jiVar, str);
    }

    public static void Code(Context context, AdContentData adContentData, MaterialClickInfo materialClickInfo, int i, int i2, String str, int i3, String str2) {
        AdEventReport Code2 = Code(adContentData);
        Code2.V(i);
        Code2.I(i2);
        Code2.B(str);
        Code2.I(Integer.valueOf(i3));
        Code2.L(str2);
        Code2.Z(Long.valueOf(com.huawei.openalliance.ad.utils.z.Code()));
        Code(Code2, materialClickInfo);
        Code(context, com.huawei.openalliance.ad.constant.s.B, Code2);
    }

    public static void Code(Context context, AdContentData adContentData, Integer num) {
        AdEventReport Code2 = Code(adContentData);
        Code2.I(num);
        Code(context, com.huawei.openalliance.ad.constant.s.D, Code2);
    }

    public static void Code(Context context, AdContentData adContentData, Integer num, String str) {
        AdEventReport Code2 = Code(adContentData);
        Code2.I(num);
        Code2.F(str);
        Code(context, com.huawei.openalliance.ad.constant.s.F, Code2);
    }

    public static void Code(Context context, AdContentData adContentData, Long l, Integer num, Integer num2, Long l2, Boolean bool) {
        ji.a aVar = new ji.a();
        aVar.Code(l).Code(num).V(num2).V(l2).Code(bool);
        Code(context, adContentData, false, aVar.Code());
    }

    public static void Code(Context context, AdContentData adContentData, String str) {
        Code(context, adContentData, str, (Long) null, (Boolean) null);
    }

    public static void Code(Context context, AdContentData adContentData, String str, int i, int i2, String str2, int i3, String str3, MaterialClickInfo materialClickInfo) {
        Code(context, adContentData, str, i, i2, str2, i3, str3, null, null, materialClickInfo);
    }

    public static void Code(Context context, AdContentData adContentData, String str, int i, int i2, String str2, int i3, String str3, Long l, Boolean bool, MaterialClickInfo materialClickInfo) {
        AdEventReport Code2 = Code(adContentData);
        Code2.V(i);
        Code2.I(i2);
        Code2.B(str2);
        Code2.I(Integer.valueOf(i3));
        Code2.F(str);
        Code2.L(str3);
        Code2.Z(l);
        Code2.Code(bool);
        Code(Code2, materialClickInfo);
        Code(context, com.huawei.openalliance.ad.constant.s.B, Code2);
    }

    public static void Code(Context context, AdContentData adContentData, String str, Integer num, Integer num2) {
        Code(context, adContentData, str, num, num2, (Long) null, (Boolean) null);
    }

    public static void Code(Context context, AdContentData adContentData, String str, Integer num, Integer num2, Long l, Boolean bool) {
        AdEventReport Code2 = Code(adContentData);
        Code2.Z(str);
        Code2.C(num);
        Code2.S(num2);
        Code2.Z(l);
        Code2.Code(bool);
        Code(context, com.huawei.openalliance.ad.constant.s.S, Code2);
    }

    public static void Code(Context context, AdContentData adContentData, String str, Long l, Boolean bool) {
        AdEventReport Code2 = Code(adContentData);
        Code2.F(str);
        Code(context, com.huawei.openalliance.ad.constant.s.I, Code2);
    }

    public static void Code(Context context, AdContentData adContentData, String str, Long l, Long l2, Integer num, Integer num2) {
        AdEventReport Code2 = Code(adContentData);
        Code2.Z(str);
        Code2.V(l);
        Code2.I(l2);
        Code2.Z(num);
        Code2.B(num2);
        Code(context, com.huawei.openalliance.ad.constant.s.Z, Code2);
    }

    public static void Code(Context context, AdContentData adContentData, String str, Long l, Long l2, Integer num, Integer num2, String str2) {
        AdEventReport Code2 = Code(adContentData);
        Code2.Z(str);
        Code2.V(l);
        Code2.I(l2);
        Code2.Z(num);
        Code2.B(num2);
        Code2.F(str2);
        Code(context, com.huawei.openalliance.ad.constant.s.Z, Code2);
    }

    public static void Code(Context context, AdContentData adContentData, String str, String str2, String str3) {
        AdEventReport Code2 = Code(adContentData);
        if (str != null) {
            Code2.F(str);
        } else {
            fh.I("event", "on ad rewarded, customData is null");
        }
        if (str2 != null) {
            Code2.D(str2);
        } else {
            fh.I("event", "on ad rewarded, userId is null");
        }
        Code2.L(str3);
        Code(context, com.huawei.openalliance.ad.constant.s.b, Code2);
    }

    public static void Code(Context context, AdContentData adContentData, List<FeedbackInfo> list, int i) {
        AdEventReport Code2 = Code(adContentData);
        Code2.F(String.valueOf(i));
        Code2.V(list);
        Code(context, com.huawei.openalliance.ad.constant.s.w, Code2);
    }

    public static void Code(Context context, AdContentData adContentData, boolean z) {
        AdEventReport Code2 = Code(adContentData);
        Code2.I(z);
        Code(context, com.huawei.openalliance.ad.constant.s.j, Code2);
    }

    private static void Code(Context context, AdContentData adContentData, boolean z, ji jiVar) {
        Code(context, adContentData, z, jiVar, (String) null);
    }

    private static void Code(Context context, AdContentData adContentData, boolean z, ji jiVar, String str) {
        if (adContentData == null) {
            fh.I(Code, "on ad show, ad data is null");
            return;
        }
        AdEventReport Code2 = Code(adContentData);
        Code2.V(z);
        if (jiVar != null) {
            if (jiVar.F() != null) {
                Code2.F(jiVar.F());
            }
            if (jiVar.V() != null) {
                Code2.Code(jiVar.V());
            }
            if (jiVar.I() != null) {
                Code2.V(jiVar.I());
            }
            if (jiVar.Z() != null) {
                Code2.I(jiVar.Z());
            }
            if (jiVar.B() != null) {
                Code2.L(jiVar.B());
            }
            if (jiVar.C() != null) {
                Code2.Z(jiVar.C());
            }
            if (jiVar.S() != null) {
                Code2.Code(jiVar.S());
            }
            if (jiVar.D() != null) {
                Code2.e(jiVar.D());
            }
            if (jiVar.Code() != null) {
                Code2.b(jiVar.Code());
            }
            if (adContentData.F() != null) {
                Code2.Code(adContentData.F());
            }
            if (jiVar.L() != null) {
                Code2.i(jiVar.L());
            }
        }
        if (!com.huawei.openalliance.ad.utils.bc.Code(str)) {
            Code2.Z(str);
        }
        Code(context, com.huawei.openalliance.ad.constant.s.V, Code2);
    }

    public static void Code(Context context, String str) {
        com.huawei.openalliance.ad.ipc.h.Code(context, false).Code(com.huawei.openalliance.ad.constant.s.N, str, null, null);
    }

    private static void Code(Context context, String str, AdEventReport adEventReport) {
        if (context == null) {
            return;
        }
        com.huawei.openalliance.ad.ipc.h.Code(context, adEventReport.w()).Code(str, com.huawei.openalliance.ad.utils.ad.V(adEventReport), null, null);
    }

    private static void Code(AdEventReport adEventReport, MaterialClickInfo materialClickInfo) {
        if (materialClickInfo != null) {
            adEventReport.F(materialClickInfo.Code());
            adEventReport.D(materialClickInfo.V());
            adEventReport.q(materialClickInfo.o());
            adEventReport.r(materialClickInfo.p());
            adEventReport.b(materialClickInfo.I());
            adEventReport.c(materialClickInfo.Z());
            adEventReport.Code(materialClickInfo.S());
            adEventReport.d(materialClickInfo.B());
            adEventReport.e(materialClickInfo.C());
            adEventReport.f(materialClickInfo.a());
            adEventReport.C(materialClickInfo.L());
            adEventReport.B(materialClickInfo.D());
            adEventReport.f(materialClickInfo.b());
            adEventReport.j(materialClickInfo.d());
            adEventReport.g(materialClickInfo.e());
            adEventReport.h(materialClickInfo.f());
            adEventReport.i(materialClickInfo.g());
            adEventReport.j(materialClickInfo.h());
            adEventReport.k(materialClickInfo.i());
            adEventReport.l(materialClickInfo.j());
            adEventReport.m(materialClickInfo.k());
            adEventReport.n(materialClickInfo.l());
            adEventReport.o(materialClickInfo.m());
            adEventReport.p(materialClickInfo.n());
            adEventReport.h(materialClickInfo.c());
        }
    }
}
