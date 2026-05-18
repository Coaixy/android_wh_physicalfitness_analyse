package com.opos.cmn.biz.web.a.b;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f7366a;
    public final String b;

    /* renamed from: com.opos.cmn.biz.web.a.b.a$a, reason: collision with other inner class name */
    public static class C0856a {

        /* renamed from: a, reason: collision with root package name */
        private String f7367a;
        private String b;

        public C0856a a(String str) {
            this.f7367a = str;
            return this;
        }

        public C0856a b(String str) {
            this.b = str;
            return this;
        }

        public a a() {
            if (TextUtils.isEmpty(this.f7367a)) {
                throw new Exception("url is null.");
            }
            return new a(this);
        }
    }

    private a(C0856a c0856a) {
        this.f7366a = c0856a.f7367a;
        this.b = c0856a.b;
    }

    public String toString() {
        return "CacheResourceRequest{url=" + this.f7366a + ", md5=" + this.b + '}';
    }
}
