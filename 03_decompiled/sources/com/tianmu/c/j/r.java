package com.tianmu.c.j;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    private String f10682a;
    private String b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private r f10683a = new r();

        public a a(String str) {
            if (TextUtils.isEmpty(str)) {
                this.f10683a.f10682a = "";
            } else {
                this.f10683a.f10682a = str;
            }
            return this;
        }

        public a b(String str) {
            if (TextUtils.isEmpty(str)) {
                this.f10683a.b = "";
            } else {
                this.f10683a.b = str;
            }
            return this;
        }

        public r a() {
            return this.f10683a;
        }
    }

    public String a() {
        return this.f10682a;
    }

    public String b() {
        return this.b;
    }
}
