package cn.fly.verify;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private int f1616a;
    private Map<String, List<String>> b;
    private String c;

    public m(int i, Map<String, List<String>> map, String str) {
        this.f1616a = i;
        this.b = map;
        this.c = str;
    }

    public Map<String, List<String>> a() {
        Map<String, List<String>> map = this.b;
        return map == null ? new HashMap() : map;
    }

    public String b() {
        String str = this.c;
        return str == null ? "" : str;
    }

    public String toString() {
        return "HttpSuccessResponse{responseCode=" + this.f1616a + ", header=" + this.b + ", f208c='" + this.c + "'}";
    }
}
