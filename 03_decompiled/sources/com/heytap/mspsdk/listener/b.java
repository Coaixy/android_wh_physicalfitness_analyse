package com.heytap.mspsdk.listener;

import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private int f4906a;
    private String b;
    private HashMap<String, String> c;

    public void a(int i) {
        this.f4906a = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Result{code='");
        sb.append(this.f4906a);
        sb.append('\'');
        sb.append(", message='");
        sb.append(this.b);
        sb.append('\'');
        sb.append(", item='");
        HashMap<String, String> hashMap = this.c;
        sb.append(hashMap != null ? hashMap.toString() : null);
        sb.append('\'');
        sb.append('}');
        return sb.toString();
    }

    public void a(String str) {
        this.b = str;
    }

    public void a(HashMap<String, String> hashMap) {
        this.c = hashMap;
    }
}
