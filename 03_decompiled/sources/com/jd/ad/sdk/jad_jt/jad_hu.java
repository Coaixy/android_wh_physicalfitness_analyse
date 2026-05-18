package com.jd.ad.sdk.jad_jt;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alipay.sdk.packet.e;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.cdo.oaps.ad.OapsKey;
import com.hihonor.adsdk.base.g.j.e.a;
import com.igexin.sdk.PushConsts;
import com.jd.ad.sdk.bl.initsdk.JADYunSdk;
import com.jd.ad.sdk.dl.model.JADSlot;
import com.jd.ad.sdk.fdt.utils.ANEProxy;
import com.jd.ad.sdk.fdt.utils.JsonUtils;
import com.jd.ad.sdk.fdt.utils.UUIDUtils;
import com.jd.ad.sdk.jad_qd.jad_jw;
import com.jd.ad.sdk.logger.Logger;
import com.jd.ad.sdk.multi.BuildConfig;
import java.nio.charset.StandardCharsets;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_hu {
    public static JSONArray jad_an(JADSlot jADSlot) {
        JSONArray jad_bo;
        JSONArray jSONArray = new JSONArray();
        Object[] objArr = new String[0];
        if (!TextUtils.isEmpty(jADSlot.getSlotID())) {
            objArr = jADSlot.getSlotID().split(",");
        }
        for (Object obj : objArr) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", UUIDUtils.uuid());
            jSONObject.put("tagid", obj);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(IAdInterListener.AdReqParam.WIDTH, jADSlot.getAdImageWidth());
            jSONObject2.put("h", jADSlot.getAdImageHeight());
            jSONObject2.put(a.Q0, 1);
            jSONObject2.put("imgnum", 1);
            jSONObject.put("native", jSONObject2);
            jSONObject.put("isdeeplink", true);
            jSONObject.put("secure", 1);
            if (jADSlot.getDynamicRenderTemplateHelper() != null && (jad_bo = jADSlot.getDynamicRenderTemplateHelper().jad_bo()) != null && jad_bo.length() > 0) {
                jSONObject.put("template_list", jADSlot.getDynamicRenderTemplateHelper().jad_bo());
            }
            jSONObject.put("render_form", jADSlot.isFromNativeAd() ? 1 : 0);
            jSONObject.put("display_scene", jADSlot.getDisplayScene());
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    public static byte[] jad_bo(@NonNull JADSlot jADSlot) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", jADSlot.getRequestId());
            jSONObject.put("version", "4.1");
            jSONObject.put("imp", jad_an(jADSlot));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", JADYunSdk.getAppId());
            jSONObject2.put("bundle", jad_jw.jad_an(com.jd.ad.sdk.jad_fq.jad_cp.jad_an()));
            jSONObject2.put("sdkversion", BuildConfig.VERSION_NAME);
            jSONObject.put("app", jSONObject2);
            jSONObject.put(e.n, jad_an(com.jd.ad.sdk.jad_fq.jad_cp.jad_an()));
            jSONObject.put("anti", jad_an());
        } catch (Exception e) {
            String requestId = jADSlot != null ? jADSlot.getRequestId() : "";
            int i = com.jd.ad.sdk.jad_wj.jad_an.GW_REQUEST_JSON_ERROR.jad_an;
            String slotID = jADSlot != null ? jADSlot.getSlotID() : "";
            int adType = jADSlot != null ? jADSlot.getAdType() : 0;
            String jad_an = com.jd.ad.sdk.jad_wj.jad_an.GW_REQUEST_OTHER_ERROR.jad_an(e.getMessage());
            JSONObject jSONObject3 = new JSONObject();
            JsonUtils.put(jSONObject3, PushConsts.KEY_SERVICE_PIT, slotID);
            JsonUtils.put(jSONObject3, OapsKey.KEY_ADAPTER_TYPE, Integer.valueOf(adType));
            JsonUtils.put(jSONObject3, "error", jad_an);
            com.jd.ad.sdk.jad_xk.jad_fs.jad_an(requestId, 3, i, jSONObject3.toString(), jADSlot != null ? jADSlot.getSen() : 0);
        }
        Logger.d("Gateway API Request: " + jSONObject);
        String jSONObject4 = jSONObject.toString();
        com.jd.ad.sdk.jad_pc.jad_an jad_an2 = com.jd.ad.sdk.jad_re.jad_an.jad_an();
        if (jad_an2 == null || !"1".equals(jad_an2.jad_bo)) {
            jSONObject4 = ANEProxy.jd(jSONObject.toString());
            if (TextUtils.isEmpty(jSONObject4)) {
                return null;
            }
        }
        return jSONObject4.getBytes(StandardCharsets.UTF_8);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:2|3|4|(2:5|6)|(9:25|(1:27)(4:29|30|31|32)|9|10|11|(1:13)(2:20|(1:22)(1:23))|14|15|17)|8|9|10|11|(0)(0)|14|15|17) */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0178 A[Catch: Exception -> 0x018e, TryCatch #1 {Exception -> 0x018e, blocks: (B:11:0x0171, B:20:0x0178, B:22:0x0180, B:23:0x0185), top: B:10:0x0171 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String jad_an() {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jd.ad.sdk.jad_jt.jad_hu.jad_an():java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0054, code lost:
    
        if (android.text.TextUtils.isEmpty(r2) != false) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d1 A[Catch: Exception -> 0x00e7, TryCatch #5 {Exception -> 0x00e7, blocks: (B:14:0x00cb, B:16:0x00d1, B:18:0x00d5, B:91:0x00da, B:94:0x00e1), top: B:13:0x00cb }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0230 A[Catch: Exception -> 0x0265, TryCatch #6 {Exception -> 0x0265, blocks: (B:40:0x0227, B:56:0x0230, B:58:0x0238, B:65:0x0260), top: B:39:0x0227 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d4 A[Catch: Exception -> 0x01e9, TryCatch #2 {Exception -> 0x01e9, blocks: (B:32:0x01cd, B:78:0x01d4, B:80:0x01dc, B:81:0x01e4), top: B:31:0x01cd }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ac A[Catch: Exception -> 0x01c2, TryCatch #8 {Exception -> 0x01c2, blocks: (B:27:0x01a1, B:83:0x01ac, B:86:0x01b9), top: B:26:0x01a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00da A[Catch: Exception -> 0x00e7, TryCatch #5 {Exception -> 0x00e7, blocks: (B:14:0x00cb, B:16:0x00d1, B:18:0x00d5, B:91:0x00da, B:94:0x00e1), top: B:13:0x00cb }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject jad_an(android.content.Context r12) {
        /*
            Method dump skipped, instructions count: 696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jd.ad.sdk.jad_jt.jad_hu.jad_an(android.content.Context):org.json.JSONObject");
    }

    public static String jad_an(com.jd.ad.sdk.jad_pc.jad_cp jad_cpVar, String str) {
        if (jad_cpVar == null) {
            return "";
        }
        com.jd.ad.sdk.jad_yl.jad_an jad_an = com.jd.ad.sdk.jad_ob.jad_jt.jad_an(str);
        if (jad_an != null && jad_an.jad_cp == 4) {
            String str2 = jad_cpVar.jad_an.jad_bo;
            Logger.w("The url is currently in a non-online environment ", new Object[0]);
            return str2;
        }
        Logger.i("The url is currently in a online environment ", new Object[0]);
        return jad_cpVar.jad_an.jad_an;
    }
}
