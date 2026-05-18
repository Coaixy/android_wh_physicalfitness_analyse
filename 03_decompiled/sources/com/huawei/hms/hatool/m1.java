package com.huawei.hms.hatool;

import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class m1 {
    private static m1 b = new m1();

    /* renamed from: a, reason: collision with root package name */
    private a f5588a = new a();

    public class a {

        /* renamed from: a, reason: collision with root package name */
        String f5589a;
        String b;
        long c = 0;

        public a() {
        }

        public void a(long j) {
            m1.this.f5588a.c = j;
        }

        public void b(String str) {
            m1.this.f5588a.f5589a = str;
        }

        public void a(String str) {
            m1.this.f5588a.b = str;
        }
    }

    public static m1 d() {
        return b;
    }

    public long b() {
        return this.f5588a.c;
    }

    public String c() {
        return this.f5588a.f5589a;
    }

    public String a() {
        return this.f5588a.b;
    }

    public void a(String str, String str2) {
        long b2 = b();
        String c = w0.c(str, str2);
        if (c == null || c.isEmpty()) {
            v.e("WorkKeyHandler", "get rsa pubkey config error");
            return;
        }
        if (b2 == 0) {
            b2 = System.currentTimeMillis();
        } else if (System.currentTimeMillis() - b2 <= com.heytap.mcssdk.constant.a.g) {
            return;
        }
        String generateSecureRandomStr = EncryptUtil.generateSecureRandomStr(16);
        String a2 = h0.a(c, generateSecureRandomStr);
        this.f5588a.a(b2);
        this.f5588a.b(generateSecureRandomStr);
        this.f5588a.a(a2);
    }
}
