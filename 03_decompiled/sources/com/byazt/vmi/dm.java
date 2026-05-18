package com.byazt.vmi;

import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.sys.a;
import com.amap.api.col.p0003nsl.nt;
import com.byazt.hd.ax;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kuaishou.weapon.p0.t;
import com.tencent.smtt.sdk.TbsListener;
import java.io.ByteArrayOutputStream;
import java.security.Key;
import java.security.KeyFactory;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1186, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public static volatile dm st;
    public Key ix;
    public Cipher l;

    private dm() {
        try {
            this.ix = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(com.byazt.cm.ix.ix().ja(), 0)));
            this.l = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        } catch (Exception e) {
            ax.st(e);
        }
    }

    public static dm st() {
        if (st == null) {
            synchronized (dm.class) {
                try {
                    if (st == null) {
                        st = new dm();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public String st(byte[] bArr) throws Exception {
        byte[] doFinal;
        if (bArr == null) {
            return null;
        }
        if (this.l == null) {
            this.ix = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(com.byazt.cm.ix.ix().ja(), 0)));
            this.l = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        }
        this.l.init(1, this.ix);
        int length = bArr.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = length - i;
            if (i3 > 0) {
                if (i3 > 117) {
                    doFinal = this.l.doFinal(bArr, i, 117);
                } else {
                    doFinal = this.l.doFinal(bArr, i, i3);
                }
                byteArrayOutputStream.write(doFinal, 0, doFinal.length);
                i2++;
                i = i2 * 117;
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return Base64.encodeToString(byteArray, 2);
            }
        }
    }

    public String st(com.byazt.esl.l lVar) {
        if (lVar == null || MediationConstant.ADN_PANGLE.equals(lVar.px())) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(lVar.fi())) {
                jSONObject.putOpt("t", lVar.fi());
            }
            if (!TextUtils.isEmpty(lVar.pr())) {
                jSONObject.putOpt(t.t, lVar.pr());
            }
            jSONObject.putOpt(nt.h, String.valueOf(lVar.w()));
            if (!TextUtils.isEmpty(lVar.vz())) {
                jSONObject.putOpt(a.i, lVar.vz());
            }
            if (!TextUtils.isEmpty(lVar.wg())) {
                jSONObject.putOpt("aun", lVar.wg());
            }
        } catch (JSONException e) {
            ax.st(e);
        }
        if (jSONObject.length() <= 0) {
            return null;
        }
        try {
            return st(jSONObject.toString().getBytes());
        } catch (Exception e2) {
            ax.st(e2);
            return null;
        }
    }
}
