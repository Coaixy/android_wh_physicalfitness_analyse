package com.zx.a.I8b7;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class y1 {

    /* renamed from: a, reason: collision with root package name */
    public URL f12735a;
    public String b;
    public Map<String, String> c;
    public a2 d;
    public String e;

    public y1(a aVar) {
        this.f12735a = aVar.f12736a;
        this.b = aVar.b;
        HashMap hashMap = new HashMap();
        this.c = hashMap;
        hashMap.putAll(aVar.c);
        this.d = aVar.d;
        this.e = aVar.e;
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public URL f12736a;
        public String b;
        public Map<String, String> c;
        public a2 d;
        public String e;

        public a() {
            this.b = "GET";
            this.c = new HashMap();
            this.e = "";
        }

        public a a(String str) {
            if (str == null) {
                throw new NullPointerException("url == null");
            }
            try {
                this.f12736a = new URL(str);
                return this;
            } catch (MalformedURLException e) {
                throw new IllegalArgumentException(e);
            }
        }

        public a(y1 y1Var) {
            this.f12736a = y1Var.f12735a;
            this.b = y1Var.b;
            this.d = y1Var.d;
            this.c = y1Var.c;
            this.e = y1Var.e;
        }
    }
}
