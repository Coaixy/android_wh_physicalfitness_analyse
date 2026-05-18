package com.xiaomi.push.service;

import com.xiaomi.push.hf;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static a f12390a;

    /* renamed from: a, reason: collision with other field name */
    private static b f1015a;

    public interface a {
        boolean a(hf hfVar);
    }

    public interface b {
    }

    public static void a(b bVar) {
        f1015a = bVar;
    }

    public static boolean a(hf hfVar) {
        String str;
        if (f12390a == null || hfVar == null) {
            str = "rc params is null, not cpra";
        } else {
            if (com.xiaomi.push.j.m708a(com.xiaomi.push.s.m720a())) {
                return f12390a.a(hfVar);
            }
            str = "rc app not permission to cpra";
        }
        com.xiaomi.channel.commonutils.logger.b.m131a(str);
        return false;
    }
}
