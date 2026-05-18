package com.opos.process.bridge.a;

import android.content.Context;
import android.os.Bundle;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    Map<String, Object> f9749a;
    private Context b;
    private String c;
    private Bundle d;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private Context f9750a = null;
        private String b = "";
        private String c = "";
        private Bundle d = null;
        private Map<String, Object> e = null;

        public a a(Context context) {
            this.f9750a = context;
            return this;
        }

        public a b(String str) {
            this.c = str;
            return this;
        }

        public a a(Bundle bundle) {
            this.d = bundle;
            return this;
        }

        public a a(String str) {
            this.b = str;
            return this;
        }

        public a a(Map<String, Object> map) {
            this.e = map;
            return this;
        }

        public g a() {
            return new g(this.f9750a, this.b, this.d, this.e);
        }
    }

    public g(Context context, String str, Bundle bundle, Map<String, Object> map) {
        this.b = context;
        this.c = str;
        this.d = bundle;
        this.f9749a = map;
    }
}
