package com.getui.gs.e;

import android.text.TextUtils;
import android.util.Base64;
import com.getui.gs.b.e;
import com.getui.gtc.base.http.MediaType;
import com.getui.gtc.base.http.Request;
import com.getui.gtc.base.http.RequestBody;
import com.getui.gtc.base.http.Response;
import com.getui.gtc.server.ServerManager;
import com.huawei.openalliance.ad.constant.ba;
import com.umeng.analytics.pro.bm;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.io.IOException;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class g {
    public static void a(int i, String str, String str2, List<com.getui.gs.g.e> list, int i2, int i3) throws Throwable {
        String server;
        com.getui.gs.b.e eVar;
        do {
            JSONObject a2 = d.a();
            a2.put("action", "upload");
            a2.put("manufacturer", com.getui.gs.h.g.b());
            a2.put("pkgName", com.getui.gs.a.d.h());
            a2.put("phoneModel", com.getui.gs.h.g.c());
            a2.put("appType", "app");
            JSONArray jSONArray = new JSONArray();
            int min = Math.min(i3, list.size() - 1);
            for (int max = Math.max(i2, 0); max <= min; max++) {
                com.getui.gs.g.e eVar2 = list.get(max);
                int i4 = eVar2.c;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", i4);
                if (i4 == 11) {
                    jSONObject.put("isForeground", TextUtils.isEmpty(eVar2.g) ? com.getui.gs.h.d.b() : eVar2.g);
                }
                jSONObject.put("systemVersion", TextUtils.isEmpty(eVar2.i) ? com.getui.gs.h.a.a.a() : eVar2.i);
                jSONObject.put("sdkVersion", TextUtils.isEmpty(eVar2.j) ? com.getui.gs.a.d.j() : eVar2.j);
                jSONObject.put("sessionId", eVar2.e);
                jSONObject.put("channelId", TextUtils.isEmpty(eVar2.h) ? com.getui.gs.a.d.i() : eVar2.h);
                jSONObject.put(CacheDataUtils.DEVICE_KEY_VERSION_NAME, TextUtils.isEmpty(eVar2.f) ? com.getui.gs.a.d.g() : eVar2.f);
                jSONObject.put("sessionData", Base64.encodeToString(eVar2.d.getBytes("UTF-8"), 0));
                jSONObject.put("oneId", eVar2.k);
                jSONObject.put("uid", eVar2.l);
                jSONObject.put("userType", eVar2.m);
                eVar = e.a.f4572a;
                jSONObject.put(ba.D, eVar.f4571a.a(1, ""));
                JSONObject jSONObject2 = eVar2.n;
                jSONObject2.put(FileDownloadModel.TOTAL, com.getui.gs.g.c.a(i4, jSONObject2.getString(FileDownloadModel.TOTAL)));
                jSONObject.put(bm.ay, jSONObject2);
                jSONArray.put(jSONObject);
            }
            a2.put("data", jSONArray);
            String jSONObject3 = a2.toString();
            server = ServerManager.getServer("ido.as");
            int i5 = (i3 - i2) + 1;
            try {
            } catch (Throwable th) {
                th = th;
            }
            try {
                Response execute = d.f4583a.newCall(new Request.Builder().cryptInterceptor(d.a(com.getui.gs.c.a.a(i == 11 ? "sdk.ido.type11.encrypt.enable" : "sdk.ido.type8.encrypt.enable", true))).url(String.format(str, server)).method("POST").body(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), jSONObject3)).tag("upload type ".concat(String.valueOf(str2))).build()).execute();
                int code = execute.code();
                String message = execute.message();
                if (code != 200) {
                    throw new IOException("response code: " + code + ", message: " + message);
                }
                String string = execute.body().string();
                if (!d.a(string).a()) {
                    throw new RuntimeException("response body: ".concat(String.valueOf(string)));
                }
                ServerManager.confirmServer("ido.as", server);
                com.getui.gs.g.c.a(i, true, i5);
                return;
            } catch (Throwable th2) {
                th = th2;
                com.getui.gs.g.c.a(i, false, i5);
                if (!(th instanceof IOException)) {
                    break;
                }
                throw th;
            }
        } while (ServerManager.switchServer("ido.as", server));
        throw th;
    }
}
