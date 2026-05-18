package com.getui.gtc.a.a;

import android.net.Network;
import com.tianmu.http.constant.HttpConstant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public String f4627a;
    public byte[] b;
    public Network c;
    public boolean d;
    public e e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public HashMap<String, String> n;

    public f() {
        this.c = null;
        this.h = 30000;
        this.i = 60000;
        this.j = true;
        this.k = true;
        this.l = false;
        this.m = true;
        this.n = new HashMap<>();
    }

    public void a() {
    }

    public f(String str) {
        this.c = null;
        this.h = 30000;
        this.i = 60000;
        this.j = true;
        this.k = true;
        this.l = false;
        this.m = true;
        HashMap<String, String> hashMap = new HashMap<>();
        this.n = hashMap;
        this.f4627a = str;
        hashMap.put("Content-Type", HttpConstant.DEFAULT_CONTENT_TYPE);
    }

    public void a(int i) {
    }

    public void a(Map<String, List<String>> map, byte[] bArr) {
    }
}
