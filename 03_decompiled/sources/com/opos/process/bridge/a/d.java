package com.opos.process.bridge.a;

import android.content.Context;
import android.os.Bundle;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private Context f9747a;
    private String b;
    private Bundle c;
    private String d;
    private IBridgeTargetIdentify e;
    private int f;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private Context f9748a;
        private String b;
        private Bundle c;
        private String d;
        private IBridgeTargetIdentify e;
        private int f;

        public a a(int i) {
            this.f = i;
            return this;
        }

        public a b(String str) {
            this.d = str;
            return this;
        }

        public a a(Context context) {
            this.f9748a = context;
            return this;
        }

        public a a(Bundle bundle) {
            this.c = bundle;
            return this;
        }

        public a a(IBridgeTargetIdentify iBridgeTargetIdentify) {
            this.e = iBridgeTargetIdentify;
            return this;
        }

        public a a(String str) {
            this.b = str;
            return this;
        }

        public d a() {
            return new d(this.f9748a, this.b, this.c, this.d, this.e, this.f);
        }
    }

    public d(Context context, String str, Bundle bundle, String str2, IBridgeTargetIdentify iBridgeTargetIdentify, int i) {
        this.f9747a = context;
        this.b = str;
        this.c = bundle;
        this.d = str2;
        this.e = iBridgeTargetIdentify;
        this.f = i;
    }

    public Context a() {
        return this.f9747a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.d;
    }

    public IBridgeTargetIdentify d() {
        return this.e;
    }

    public int e() {
        return this.f;
    }
}
