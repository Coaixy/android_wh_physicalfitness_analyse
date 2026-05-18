package com.baidu.passbqt.http;

import com.baidu.passbqt.NoProguard;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class HttpHashMap implements NoProguard {

    /* renamed from: a, reason: collision with root package name */
    private Map<String, String> f3723a = new HashMap();

    public void a(String str) {
    }

    public String b(String str) {
        return this.f3723a.get(str);
    }

    public Map a() {
        return this.f3723a;
    }

    public void a(String str, String str2) {
        this.f3723a.put(str, str2);
    }

    public void a(Map<? extends String, ? extends String> map) {
        this.f3723a.putAll(map);
    }
}
