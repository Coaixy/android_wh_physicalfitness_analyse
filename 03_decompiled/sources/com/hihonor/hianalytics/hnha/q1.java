package com.hihonor.hianalytics.hnha;

import android.content.Context;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class q1 {

    /* renamed from: a, reason: collision with root package name */
    private Context f5116a;

    public q1(Context context) {
        this.f5116a = context;
    }

    public void a() {
        String str;
        JSONArray jSONArray;
        if (g.n()) {
            List<String> a2 = v1.a(this.f5116a);
            o3.a().a("pre_report_url_tag", y1.a(a2, "{url}/getServerInfoWithBackup"));
            String a3 = com.hihonor.hianalytics.util.j.a("ro.product.CustCVersion", "");
            j2.c("ServerAddrGetTask", "cust version: %s", a3);
            if (TextUtils.isEmpty(a3)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("isoCode", a3);
                byte[] bytes = jSONObject.toString().getBytes("UTF-8");
                m3 a4 = o3.a().a(bytes, null, "pre_report_url_tag");
                if (a4.b() == 404) {
                    j2.c("ServerAddrGetTask", "second time to get the pro address");
                    o3.a().a("pre_report_backup_url_tag", y1.a(a2, "{url}/getServerInfo"));
                    a4 = o3.a().a(bytes, null, "pre_report_backup_url_tag");
                }
                JSONObject jSONObject2 = new JSONObject(a4.a());
                j2.c("ServerAddrGetTask", "get server add response err code: %s", jSONObject2.optString("resultcode", "-100"));
                ArrayList arrayList = new ArrayList();
                if (jSONObject2.has("serverUrls")) {
                    jSONArray = jSONObject2.optJSONArray("serverUrls");
                    if (jSONArray != null) {
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            String optString = jSONArray.optString(i, "");
                            if (com.hihonor.hianalytics.util.s.b(optString)) {
                                arrayList.add("{url}/common/hioperbatch".replace("{url}", optString));
                            }
                        }
                    }
                } else {
                    String optString2 = jSONObject2.optString("serverUrl", "");
                    if (com.hihonor.hianalytics.util.s.b(optString2)) {
                        arrayList.add("{url}/common/hioperbatch".replace("{url}", optString2));
                    }
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put(optString2);
                    jSONArray = jSONArray2;
                }
                String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                if (strArr.length <= 0 || jSONArray == null) {
                    j2.g("ServerAddrGetTask", "ServerAddrGetTask() No access to preloaded URL");
                    return;
                }
                g.a(strArr);
                g.c(false);
                o3.a().a("preload_url_tag", strArr);
                com.hihonor.hianalytics.util.p.b("global_v2", "upload_url", jSONArray.toString());
                com.hihonor.hianalytics.util.p.b("global_v2", "upload_url_time", System.currentTimeMillis());
                return;
            } catch (UnsupportedEncodingException unused) {
                str = "get server address Unsupported Encoding: UTF-8!";
            } catch (JSONException unused2) {
                str = "getUploadServerAddr(): JSON structure Exception!";
            }
        } else {
            str = "ServerAddrGetTask() Not need RetrieveUploadUrl,URL is empty, But the switch is closed !";
        }
        j2.g("ServerAddrGetTask", str);
    }
}
