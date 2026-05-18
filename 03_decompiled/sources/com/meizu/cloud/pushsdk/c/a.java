package com.meizu.cloud.pushsdk.c;

import android.text.TextUtils;
import com.meizu.cloud.pushsdk.constants.SerializeConstants;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private String f6492a;
    private String b;
    private String c;

    /* renamed from: com.meizu.cloud.pushsdk.c.a$a, reason: collision with other inner class name */
    public static class C0823a {

        /* renamed from: a, reason: collision with root package name */
        private String f6493a;
        private String b;
        private String c;

        public a a() {
            return new a(this);
        }

        public C0823a b(String str) {
            this.b = str;
            return this;
        }

        public C0823a c(String str) {
            this.f6493a = str;
            return this;
        }

        public C0823a a(String str) {
            this.c = str;
            return this;
        }
    }

    public a() {
    }

    public static C0823a a() {
        return new C0823a();
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.f6492a;
    }

    public String e() {
        HashMap hashMap = new HashMap();
        hashMap.put(SerializeConstants.TASK_ID, this.f6492a);
        hashMap.put(SerializeConstants.SEQ_ID, this.b);
        hashMap.put(SerializeConstants.PUSH_TIMESTAMP, this.c);
        return new JSONObject(hashMap).toString();
    }

    public a(C0823a c0823a) {
        this.f6492a = !TextUtils.isEmpty(c0823a.f6493a) ? c0823a.f6493a : "";
        this.b = !TextUtils.isEmpty(c0823a.b) ? c0823a.b : "";
        this.c = TextUtils.isEmpty(c0823a.c) ? "" : c0823a.c;
    }
}
