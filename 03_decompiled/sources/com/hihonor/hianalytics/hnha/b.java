package com.hihonor.hianalytics.hnha;

import com.meizu.cloud.pushsdk.constants.SerializeConstants;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b {
    private static b e = new b();

    /* renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<String, c> f5066a = null;
    private volatile boolean b = false;
    private volatile boolean c = false;
    private a d = null;

    public static b b() {
        return e;
    }

    public String a() {
        a aVar = this.d;
        if (aVar != null) {
            return aVar.c();
        }
        j2.c("ABDataCenter", "getABServerURL(): ABDataCenter needs init first");
        return "";
    }

    public void c(String str) {
        JSONArray jSONArray = new JSONObject(str).getJSONArray(SerializeConstants.PARAMS);
        c[] cVarArr = new c[jSONArray.length()];
        ConcurrentHashMap<String, c> concurrentHashMap = new ConcurrentHashMap<>();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String string = jSONObject.getString("groupId");
            String string2 = jSONObject.getString("key");
            c cVar = new c(jSONObject.getString("value"), string);
            cVarArr[i] = cVar;
            concurrentHashMap.put(string2, cVar);
        }
        this.f5066a = concurrentHashMap;
    }

    public String d() {
        a aVar = this.d;
        if (aVar != null) {
            return aVar.b();
        }
        j2.c("ABDataCenter", "getSecretKey(): ABDataCenter needs init first");
        return "";
    }

    public String e() {
        a aVar = this.d;
        if (aVar != null) {
            return aVar.d();
        }
        j2.c("ABDataCenter", "getUserID(): ABDataCenter needs init first");
        return "";
    }

    public synchronized boolean f() {
        return this.b;
    }

    public String a(String str) {
        String str2;
        ConcurrentHashMap<String, c> concurrentHashMap = this.f5066a;
        if (concurrentHashMap == null) {
            j2.g("ABDataCenter", "getGroupID(): Experiment data is empty.");
            return "";
        }
        if (concurrentHashMap.get(str) == null) {
            str2 = "getGroupID: Not found getGroupId from expParamKey";
        } else {
            String a2 = this.f5066a.get(str).a();
            if (a2 != null) {
                return a2;
            }
            str2 = "getGroupID: groupId is null";
        }
        j2.c("ABDataCenter", str2);
        return "";
    }

    public String b(String str) {
        ConcurrentHashMap<String, c> concurrentHashMap = this.f5066a;
        if (concurrentHashMap == null) {
            j2.g("ABDataCenter", "getParamValue(): Experiment data is empty.");
            return "";
        }
        if (concurrentHashMap.get(str) != null) {
            return this.f5066a.get(str).b();
        }
        j2.g("ABDataCenter", "getParamValue() : No corresponding value was found.");
        return "";
    }

    public synchronized boolean c() {
        return this.c;
    }

    public void a(a aVar) {
        this.d = aVar;
        this.c = false;
        this.b = false;
    }

    public synchronized void b(boolean z) {
        this.b = z;
    }

    public synchronized void a(boolean z) {
        this.c = z;
    }
}
