package com.xiaomi.push;

import org.json.JSONArray;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class bg extends JSONArray implements bf {

    /* renamed from: a, reason: collision with root package name */
    private int f12071a = 2;

    @Override // com.xiaomi.push.bf
    public int a() {
        return this.f12071a + (length() - 1);
    }

    @Override // org.json.JSONArray
    public JSONArray put(Object obj) {
        if (obj instanceof bf) {
            this.f12071a += ((bf) obj).a();
        }
        return super.put(obj);
    }
}
