package com.heytap.msp.ipc.b;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private Context f4842a;
    private String b;
    private Bundle c;
    private String d;
    private Parcelable e;
    private int f;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private Context f4843a;
        private String b;
        private Bundle c;
        private String d;
        private Parcelable e;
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
            this.f4843a = context;
            return this;
        }

        public a a(Bundle bundle) {
            this.c = bundle;
            return this;
        }

        public a a(Parcelable parcelable) {
            this.e = parcelable;
            return this;
        }

        public a a(String str) {
            this.b = str;
            return this;
        }

        public c a() {
            return new c(this.f4843a, this.b, this.c, this.d, this.e, this.f);
        }
    }

    public c(Context context, String str, Bundle bundle, String str2, Parcelable parcelable, int i) {
        this.f4842a = context;
        this.b = str;
        this.c = bundle;
        this.d = str2;
        this.e = parcelable;
        this.f = i;
    }

    public Context a() {
        return this.f4842a;
    }

    public String b() {
        return this.d;
    }

    public Parcelable c() {
        return this.e;
    }

    public int d() {
        return this.f;
    }
}
