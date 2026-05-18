package com.byazt.ys;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.hihonor.adsdk.base.g.j.e.a;
import com.tencent.smtt.sdk.TbsListener;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import java.util.Map;
import javax.crypto.Cipher;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 999, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class iy {
    private static String ix(String str, String str2) {
        try {
            return st.st(str.getBytes(StandardCharsets.UTF_8), str2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean st() {
        Map<String, Object> x = com.byazt.cm.st.v().x();
        Map<String, Object> p = com.byazt.cm.st.v().p();
        if (x != null) {
            try {
                if (x.get("eefo") instanceof Boolean) {
                    return ((Boolean) x.get("eefo")).booleanValue();
                }
            } catch (Throwable unused) {
                return false;
            }
        }
        if (p == null || !(p.get("eefo") instanceof Boolean)) {
            return false;
        }
        return ((Boolean) p.get("eefo")).booleanValue();
    }

    public static String st(com.byazt.rc.l lVar) {
        if (lVar == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MediationConstant.EXTRA_ADN_NAME, lVar.lg());
            jSONObject.put("custom_adn_name", lVar.m());
            jSONObject.put("slot_id", lVar.v());
            jSONObject.put("level_tag", lVar.ax());
            jSONObject.put("ecpm", lVar.t());
            jSONObject.put("bidding_type", lVar.ek());
            jSONObject.put(a.hnadst, lVar.e());
            jSONObject.put("request_id", lVar.iy());
            jSONObject.put("ad_rit_type", lVar.ix());
            jSONObject.put("ad_sub_rit_type", lVar.l());
            jSONObject.put("segment_id", lVar.k());
            jSONObject.put("abtest_id", lVar.mi());
            jSONObject.put("channel", lVar.eb());
            jSONObject.put("sub_channel", lVar.re());
            jSONObject.put("scenario_id", lVar.dm());
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        String jSONObject2 = jSONObject.toString();
        if (TextUtils.isEmpty(jSONObject2)) {
            return null;
        }
        try {
            String st = st(16);
            String ix = ix(jSONObject2, st);
            String st2 = st(st, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA7aAsZzOAmVVuIl0EZtpY\nPkJGdr82VIOzPBDYNEOBK0tfk/oSWyY8yZDpeYuhNuSPySmhaN8Apn3HGfL1Eq6t\nSE3OdAovRJjnilU/5ugSM/nr5yMy6WRvJUskvQ9F3PF9MLez8ZJxVDb4tgUXjq2S\n1QKSP+NwAKdY+P/H8SD5evamqCpvzO1IwpqznNI2HGAo/Kdm5OQ+Yq47A31dDUSH\nVF/TTzTfae8j6lanqgz9DmFs+kqoy253aXlz8H0z8J3VpmOGvnOUiS00Hg5SILV0\nsoXtS9JKK/V3gXmbXWyFvZhuIvLqk3C8AdyZuDdy1GAI3GjI4wjtiMd11zSTECrV\ntQIDAQAB");
            return String.format("%04d", Integer.valueOf(st2.length())) + st2 + ix;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String st(String str, String str2) {
        try {
            PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str2, 0)));
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
            cipher.init(1, generatePublic);
            return Base64.encodeToString(cipher.doFinal(str.getBytes(StandardCharsets.UTF_8)), 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String st(int i) {
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        for (int i2 = 0; i2 < i; i2++) {
            int nextInt = secureRandom.nextInt(3);
            if (nextInt == 0) {
                sb.append(secureRandom.nextInt(10));
            } else if (nextInt == 1) {
                sb.append((char) (secureRandom.nextInt(25) + 65));
            } else if (nextInt == 2) {
                sb.append((char) (secureRandom.nextInt(25) + 97));
            }
        }
        return sb.toString();
    }
}
