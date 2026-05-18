package com.opos.mobad.model;

import android.content.Context;
import android.text.TextUtils;
import com.hihonor.adsdk.base.c;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.AppPrivacyData;
import com.opos.mobad.model.data.FloatLayerData;
import com.opos.mobad.model.data.MaterialData;
import com.opos.mobad.model.data.MaterialFileData;
import com.opos.mobad.model.utils.AdHelper;
import com.opos.mobad.template.d.f;
import java.text.DecimalFormat;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    private static com.opos.mobad.template.d.a a(AppPrivacyData appPrivacyData) {
        if (appPrivacyData == null) {
            return null;
        }
        return new com.opos.mobad.template.d.a(appPrivacyData.d, appPrivacyData.c);
    }

    private static String b(long j) {
        StringBuilder sb;
        if (j <= 0) {
            return null;
        }
        try {
            DecimalFormat decimalFormat = new DecimalFormat("0");
            if (j >= 1073741824) {
                sb = new StringBuilder();
                sb.append(decimalFormat.format(j / 1.0737418E9f));
                sb.append("GB");
            } else {
                if (j < 1048576) {
                    return null;
                }
                sb = new StringBuilder();
                sb.append(decimalFormat.format(j / 1048576.0f));
                sb.append("MB");
            }
            return sb.toString();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("", "", (Throwable) e);
            return null;
        }
    }

    public static final f a(Context context, com.opos.mobad.b bVar, AdItemData adItemData, MaterialData materialData, boolean z, int i) {
        return a(context, bVar, adItemData, materialData, z, materialData.W(), i);
    }

    public static final f a(Context context, com.opos.mobad.b bVar, AdItemData adItemData, MaterialData materialData, boolean z, boolean z2, int i) {
        return a(context, bVar, adItemData, materialData, z, materialData.W(), i, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x025f A[LOOP:0: B:48:0x0259->B:50:0x025f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.opos.mobad.template.d.f a(android.content.Context r18, com.opos.mobad.b r19, com.opos.mobad.model.data.AdItemData r20, com.opos.mobad.model.data.MaterialData r21, boolean r22, boolean r23, int r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 753
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.model.a.a(android.content.Context, com.opos.mobad.b, com.opos.mobad.model.data.AdItemData, com.opos.mobad.model.data.MaterialData, boolean, boolean, int, boolean):com.opos.mobad.template.d.f");
    }

    public static final f a(Context context, com.opos.mobad.b bVar, AdHelper.a aVar, boolean z, boolean z2, int i) {
        return a(context, bVar, aVar.c, aVar.d, z, z2, i);
    }

    private static String a(long j) {
        StringBuilder sb;
        if (j <= 0) {
            return null;
        }
        try {
            DecimalFormat decimalFormat = new DecimalFormat("0");
            if (j >= 100000000) {
                sb = new StringBuilder();
                sb.append(decimalFormat.format(j / 1.0E8f));
                sb.append("亿次");
            } else {
                if (j < 10000) {
                    return null;
                }
                sb = new StringBuilder();
                sb.append(decimalFormat.format(j / 10000.0f));
                sb.append("万次");
            }
            return sb.toString();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("", "", (Throwable) e);
            return null;
        }
    }

    private static String a(Context context, AdItemData adItemData, int i, boolean z, boolean z2) {
        String str;
        str = "立即下载";
        if (i != 2102) {
            if (i != 2115) {
                return "";
            }
            String str2 = adItemData.C() ? z2 ? "查看详情" : "查看详情领取奖励" : "";
            if (!adItemData.y() && !adItemData.z()) {
                return str2;
            }
            if (z) {
                str = z2 ? "立即打开" : "打开应用领取激励";
            } else if (!z2) {
                str = "立即安装领取奖励";
            }
            return str;
        }
        if (adItemData.C()) {
            return z2 ? "查看详情" : "查看详情立即获得奖励";
        }
        str = z ? "立即打开" : "立即下载";
        String str3 = z ? "打开应用立即获得奖励" : "安装应用立即获得奖励";
        String str4 = z ? "打开应用立即获得奖励" : "下载打开应用立即获得奖励";
        if (!adItemData.y() && !adItemData.z()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getClickBnTextWithTemplateId: ");
        sb.append(z2 ? str : adItemData.z() ? str4 : str3);
        com.opos.cmn.an.f.a.b("AdShowDataWrapper", sb.toString());
        return z2 ? str : adItemData.z() ? str4 : str3;
    }

    public static String a(Context context, AdItemData adItemData, MaterialData materialData, boolean z) {
        return a(context, adItemData, materialData, z, false, false);
    }

    public static String a(Context context, AdItemData adItemData, MaterialData materialData, boolean z, boolean z2, boolean z3) {
        String str = "";
        if (materialData == null) {
            return "";
        }
        if (!z2) {
            str = a(context, adItemData, materialData.b(), z, z3);
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        if (!z) {
            if (!TextUtils.isEmpty(materialData.V())) {
                return materialData.V();
            }
            switch (materialData.d()) {
                case 1:
                    return "点击查看";
                case 2:
                    if (com.opos.cmn.an.d.a.a(materialData.i()) || !com.opos.cmn.an.h.d.a.d(context, materialData.i())) {
                        return "点击安装";
                    }
                    break;
                case 3:
                    if (com.opos.cmn.an.d.a.a(materialData.i()) || !com.opos.cmn.an.h.d.a.d(context, materialData.i())) {
                        return "立即下载";
                    }
                    break;
                case 4:
                    break;
                case 5:
                    return "查看详情";
                case 6:
                    return "秒开";
                case 7:
                    return "打开";
                default:
                    return str;
            }
        }
        return "立刻打开";
    }

    private static void a(Context context, f fVar, AdItemData adItemData, MaterialData materialData, boolean z) {
        FloatLayerData R = materialData.R();
        if (R == null) {
            return;
        }
        fVar.l(R.b());
        fVar.k(R.c());
        fVar.j(a(context, adItemData, materialData, z, true, false));
        List<MaterialFileData> d = R.d();
        if (d != null && d.size() > 0) {
            for (MaterialFileData materialFileData : d) {
                fVar.b(materialFileData.a(), materialFileData.b());
            }
        }
        MaterialFileData a2 = R.a();
        if (a2 != null) {
            fVar.h(a2.a(), a2.b());
        }
    }

    private static void a(f fVar, AdItemData adItemData, MaterialData materialData) {
        if (materialData == null) {
            return;
        }
        String p = materialData.p();
        boolean z = false;
        if (!TextUtils.isEmpty(p)) {
            try {
                String optString = new JSONObject(p).optString("adCat");
                if (!TextUtils.isEmpty(optString)) {
                    z = "2".equals(optString);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (adItemData != null && adItemData.F() == 2) {
            z = true;
        }
        if (z) {
            String a2 = a(materialData.Y());
            if (!TextUtils.isEmpty(a2)) {
                fVar.j(c.g1.hnadsa, a2);
            }
            String b = b(materialData.j());
            if (!TextUtils.isEmpty(b)) {
                fVar.j("大小", b);
            }
            String ae = materialData.ae();
            if (TextUtils.isEmpty(ae)) {
                return;
            }
            try {
                ae = new DecimalFormat("#.#").format(Float.parseFloat(ae));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            fVar.j("评分", ae);
        }
    }
}
