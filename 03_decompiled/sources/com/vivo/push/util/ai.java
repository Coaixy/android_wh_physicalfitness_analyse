package com.vivo.push.util;

import java.text.SimpleDateFormat;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ai {

    /* renamed from: a, reason: collision with root package name */
    private static final SimpleDateFormat f11717a = new SimpleDateFormat("yyyy-MM-dd");
    private static final SimpleDateFormat b = new SimpleDateFormat("yyyy-MM-dd HH:mm");
    private static volatile ai c;
    private CopyOnWriteArrayList<a> d = new CopyOnWriteArrayList<>();
    private String e;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private long f11718a;
        private long b;

        public a(long j, long j2) {
            this.f11718a = j;
            this.b = j2;
        }

        public final long a() {
            return this.f11718a;
        }

        public final long b() {
            return this.b;
        }
    }

    private ai() {
    }

    public static synchronized ai a() {
        ai aiVar;
        synchronized (ai.class) {
            try {
                if (c == null) {
                    c = new ai();
                }
                aiVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aiVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0113 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.util.ai.a(java.lang.String):boolean");
    }
}
