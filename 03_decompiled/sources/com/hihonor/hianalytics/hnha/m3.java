package com.hihonor.hianalytics.hnha;

import android.text.TextUtils;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class m3 {

    /* renamed from: a, reason: collision with root package name */
    private int f5103a;
    private String b;
    private Map<String, List<String>> c;

    public m3(int i, String str) {
        this(i, str, null);
    }

    public String a() {
        return this.b;
    }

    public int b() {
        return this.f5103a;
    }

    public m3(int i, String str, Map<String, List<String>> map) {
        this.f5103a = i;
        this.b = str;
        this.c = map;
    }

    public String a(String str) {
        return a(str, 0);
    }

    public String a(String str, int i) {
        Map<String, List<String>> map = this.c;
        if (map == null || map.isEmpty() || TextUtils.isEmpty(str)) {
            return null;
        }
        List<String> list = this.c.get(str);
        int size = list == null ? 0 : list.size();
        if (i < 0 || i >= size) {
            return null;
        }
        return list.get(i);
    }
}
