package com.geetest.core;

import android.content.Context;
import android.util.Pair;
import com.amap.api.services.district.DistrictSearchQuery;
import com.geetest.core.GeeGuard;
import com.geetest.core.i6;
import com.igexin.assist.sdk.AssistPushConsts;
import com.kwad.components.offline.api.IOfflineCompo;
import com.umeng.analytics.pro.bm;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class b implements d6 {

    /* renamed from: a, reason: collision with root package name */
    public String f4274a;
    public boolean b = true;
    public final /* synthetic */ GeeGuardReceipt c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ int f;
    public final /* synthetic */ GeeGuard.CallbackHandler g;
    public final /* synthetic */ Context h;
    public final /* synthetic */ String i;

    public b(GeeGuardReceipt geeGuardReceipt, String str, String str2, int i, GeeGuard.CallbackHandler callbackHandler, Context context, String str3) {
        this.c = geeGuardReceipt;
        this.d = str;
        this.e = str2;
        this.f = i;
        this.g = callbackHandler;
        this.h = context;
        this.i = str3;
    }

    public void a(c6 c6Var) {
        if (c6Var.f4281a != e6.SUCCESS) {
            GeeGuard.CallbackHandler callbackHandler = this.g;
            if (callbackHandler == null) {
                return;
            }
            if (this.b) {
                callbackHandler.onCompletion(-300, this.c);
                return;
            } else {
                callbackHandler.onCompletion(200, this.c);
                return;
            }
        }
        try {
            GeeGuardReceipt a2 = c.a(this.h, this.d, this.i);
            if (a2 == null) {
                GeeGuard.CallbackHandler callbackHandler2 = this.g;
                if (callbackHandler2 != null) {
                    callbackHandler2.onCompletion(Integer.valueOf(IOfflineCompo.Priority.HIGHEST), this.c);
                    return;
                }
                return;
            }
            i6 i6Var = c6Var.b;
            i6.a aVar = i6Var.f4322a;
            i6.c cVar = i6Var.c;
            i6.b bVar = i6Var.b;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("out_id", this.f4274a);
            if (aVar != null) {
                jSONObject.put(bm.P, "CM");
                jSONObject.put("token", aVar.f);
            } else if (bVar != null) {
                jSONObject.put(bm.P, AssistPushConsts.MSG_KEY_CONTENT);
                jSONObject.put("token", bVar.b);
            } else if (cVar != null) {
                jSONObject.put(bm.P, "CU");
                jSONObject.put("token", cVar.b);
                jSONObject.put(DistrictSearchQuery.KEYWORDS_PROVINCE, cVar.f4325a);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("u_query", jSONObject);
            jSONObject2.put("gee_token", a2.geeToken);
            f fVar = new f();
            fVar.f4297a.put("API-Version", "1.1");
            fVar.f4297a.put("AppID", this.d);
            fVar.f4297a.put("GeeID", a2.geeID);
            fVar.f4297a.put("Client-Type", "4");
            fVar.c = jSONObject2.toString();
            fVar.b = this.e;
            Pair<Integer, String> a3 = c.a(fVar, this.f);
            if (((Integer) a3.first).intValue() != 200) {
                GeeGuard.CallbackHandler callbackHandler3 = this.g;
                if (callbackHandler3 != null) {
                    callbackHandler3.onCompletion(-300, a2);
                    return;
                }
                return;
            }
            a2.originalResponse = (String) a3.second;
            JSONObject jSONObject3 = new JSONObject((String) a3.second);
            if (jSONObject3.optInt("code", -10000) != 0) {
                GeeGuard.CallbackHandler callbackHandler4 = this.g;
                if (callbackHandler4 != null) {
                    callbackHandler4.onCompletion(-501, a2);
                    return;
                }
                return;
            }
            JSONObject optJSONObject = jSONObject3.optJSONObject("data");
            if (optJSONObject == null) {
                GeeGuard.CallbackHandler callbackHandler5 = this.g;
                if (callbackHandler5 != null) {
                    callbackHandler5.onCompletion(-500, a2);
                    return;
                }
                return;
            }
            a2.respondedGeeToken = optJSONObject.getString("gee_token");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("u_info");
            if (optJSONObject2 != null && optJSONObject2.length() != 0) {
                c.a(optJSONObject2.optString("info"), this.h.getSharedPreferences("gt_core", 0));
                GeeGuard.CallbackHandler callbackHandler6 = this.g;
                if (callbackHandler6 != null) {
                    callbackHandler6.onCompletion(200, a2);
                    return;
                }
                return;
            }
            GeeGuard.CallbackHandler callbackHandler7 = this.g;
            if (callbackHandler7 != null) {
                callbackHandler7.onCompletion(-500, a2);
            }
        } catch (Exception e) {
            a.a(String.valueOf(-15), e);
            GeeGuard.CallbackHandler callbackHandler8 = this.g;
            if (callbackHandler8 != null) {
                callbackHandler8.onCompletion(-500, this.c);
            }
        }
    }
}
