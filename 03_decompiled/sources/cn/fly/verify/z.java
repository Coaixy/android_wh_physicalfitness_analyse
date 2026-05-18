package cn.fly.verify;

import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import cn.fly.verify.common.exception.VerifyErr;
import cn.fly.verify.common.exception.VerifyException;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.zjwh.android_wh_physicalfitness.statistics.TrackingModelId;
import java.util.HashMap;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class z extends j {
    private String b(String str) {
        if (str == null || str.startsWith("http")) {
            return str;
        }
        return "https://api.ccidcall.cn/" + str;
    }

    private long h() {
        return (ah.a().D() * 60 * 1000) + System.currentTimeMillis();
    }

    @Override // cn.fly.verify.j
    public Object a(boolean z) {
        String a2 = af.a("cm1", "");
        if (TextUtils.isEmpty(a2) && ab.f1583a) {
            int i = (int) 80;
            int i2 = 0;
            while (ab.f1583a) {
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException unused) {
                }
                i2++;
                if (i2 == i) {
                    break;
                }
            }
            a2 = af.a("cm1", "");
        }
        if (!TextUtils.isEmpty(a2)) {
            try {
                String c = cn.fly.verify.util.a.c(UUID.randomUUID().toString());
                JSONObject jSONObject = new JSONObject(a2);
                String optString = jSONObject.optString("appId");
                String optString2 = jSONObject.optString(com.heytap.mcssdk.constant.b.z);
                String optString3 = jSONObject.optString("pname");
                long currentTimeMillis = System.currentTimeMillis() / 1000;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(com.heytap.mcssdk.constant.b.z, optString2);
                jSONObject2.put("reqId", c);
                jSONObject2.put("appId", optString);
                jSONObject2.put(SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT, currentTimeMillis);
                jSONObject2.put("pkg", optString3);
                jSONObject2.put("sign", ae.b("reqId=" + c + "&appId=" + optString + "&ct=" + currentTimeMillis + "&pkg=" + optString3, optString2));
                return jSONObject2;
            } catch (Throwable th) {
                new VerifyException(VerifyErr.INNER_OTHER_EXCEPTION_ERR.getCode(), aj.a(th));
            }
        }
        a(TrackingModelId.ME, "预取号失败");
        return new VerifyException(VerifyErr.INNER_OTHER_EXCEPTION_ERR.getCode(), "cm1 is empty");
    }

    private void a(final int i, final String str) {
        new cn.fly.verify.util.g() { // from class: cn.fly.verify.z.2
            @Override // cn.fly.verify.util.g
            public void safeRun() {
                ac acVar = new ac();
                z zVar = z.this;
                acVar.a(zVar.d, zVar.b, null, null, i, str);
            }
        }.newThreadStart();
    }

    private void a(Context context, String str, String str2, String str3, boolean z, cn.fly.verify.common.callback.b bVar) {
        String str4 = "";
        if (TextUtils.isEmpty(str3)) {
            if (bVar != null) {
                bVar.onFailure(new VerifyException(TrackingModelId.ME, "移动预取号失败，token获取结果为空"));
            }
            a(TrackingModelId.ME, "移动预取号失败，token获取结果为空");
            return;
        }
        try {
            e.a().a("JsCmcc verify response: " + str3);
            JSONObject jSONObject = new JSONObject(str3);
            String optString = jSONObject.optString("rspCode", "-1");
            String optString2 = jSONObject.optString("rspMsg", "");
            if (!"0000".equals(optString)) {
                String str5 = "移动预取号失败，原因：" + optString + "，" + optString2;
                if (bVar != null) {
                    bVar.onFailure(new VerifyException(TrackingModelId.ME, str5));
                }
                a(TrackingModelId.ME, str5);
                return;
            }
            String str6 = jSONObject.optString("token", "") + "2";
            String c = ae.c(str, jSONObject.optString("mobile", ""));
            if (!TextUtils.isEmpty(c)) {
                str4 = Integer.toString(Integer.parseInt(c.replace("****", "")), 36);
                if (str4.length() == 4) {
                    str4 = str4 + "F";
                }
            }
            String str7 = str4 + cn.fly.verify.util.a.c(UUID.randomUUID().toString()).toUpperCase() + "F";
            e.a().a("JsCmcc verify traceId: " + str7);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("did", ae.a(context));
            jSONObject2.put(com.alipay.sdk.sys.a.h, "1.0.4");
            jSONObject2.put("oid", str2);
            jSONObject2.put("t", str7);
            ah.a().h(str7);
            jSONObject2.put("p", "1");
            String str8 = str6 + "&" + ae.a(jSONObject2.toString(), ae.b(context), ae.b().getBytes(), true) + "&2";
            e.a().a("JsCmcc verify result:  mobile:" + c + ", traceId:" + str7 + ", accessCode:" + str8);
            HashMap hashMap = new HashMap();
            hashMap.put("phone", c);
            hashMap.put("optoken", str8);
            hashMap.put("expired", Long.valueOf(h()));
            hashMap.put("agreement", ah.a().F());
            hashMap.put("privacyName", "赛迪数通");
            hashMap.put("slogan", "赛迪数通提供认证服务");
            if (bVar != null) {
                bVar.onSuccess(hashMap);
            }
            if (z) {
                return;
            }
            a(c, str8);
        } catch (Throwable th) {
            e.a().a(th);
            if (bVar != null) {
                bVar.onFailure(new VerifyException(TrackingModelId.ME, aj.a(th)));
            }
            a(TrackingModelId.ME, "移动预取号失败，token获取捕获异常");
        }
    }

    private void a(final String str, final String str2) {
        new cn.fly.verify.util.g() { // from class: cn.fly.verify.z.1
            @Override // cn.fly.verify.util.g
            public void safeRun() {
                ac acVar = new ac();
                z zVar = z.this;
                acVar.a(zVar.d, zVar.b, str, str2, 0, "");
            }
        }.newThreadStart();
    }

    @Override // cn.fly.verify.j
    public void a(boolean z, Network network, Object obj, cn.fly.verify.common.callback.b bVar, d dVar) {
        if (obj == null || !(obj instanceof JSONObject)) {
            if (bVar != null) {
                bVar.onFailure((VerifyException) obj);
                return;
            }
            return;
        }
        JSONObject jSONObject = (JSONObject) obj;
        try {
            String a2 = new ad().a(network, b(ae.c()), null, jSONObject.toString());
            String optString = jSONObject.optString(com.heytap.mcssdk.constant.b.z);
            jSONObject.remove(com.heytap.mcssdk.constant.b.z);
            a(this.d, optString, jSONObject.optString("appId"), a2, z, bVar);
        } catch (Throwable th) {
            e.a().a(th);
            String a3 = th instanceof aa ? th.a() : null;
            if (TextUtils.isEmpty(a3)) {
                a3 = "网络请求失败，原因：请求发生异常，" + th.getMessage();
            }
            if (bVar != null) {
                bVar.onFailure(new VerifyException(TrackingModelId.SCHOOL_MENU, cn.fly.verify.util.h.a(th, 700)));
            }
            a(TrackingModelId.SCHOOL_MENU, a3);
        }
    }
}
