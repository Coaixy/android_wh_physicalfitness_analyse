package com.xiaomi.push;

import android.os.Looper;
import android.text.TextUtils;
import java.util.Collection;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class t {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f12427a;

        /* renamed from: a, reason: collision with other field name */
        private final StringBuilder f1073a;
        private final String b;

        public a() {
            this(":", ",");
        }

        public a a(String str, Object obj) {
            if (!TextUtils.isEmpty(str)) {
                if (this.f1073a.length() > 0) {
                    this.f1073a.append(this.b);
                }
                StringBuilder sb = this.f1073a;
                sb.append(str);
                sb.append(this.f12427a);
                sb.append(obj);
            }
            return this;
        }

        public String toString() {
            return this.f1073a.toString();
        }

        public a(String str, String str2) {
            this.f1073a = new StringBuilder();
            this.f12427a = str;
            this.b = str2;
        }
    }

    public static int a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return i;
        }
    }

    public static int b(String str, int i) {
        return !TextUtils.isEmpty(str) ? ((str.hashCode() / 10) * 10) + i : i;
    }

    public static long a(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return j;
        }
        try {
            return Long.parseLong(str);
        } catch (Exception unused) {
            return j;
        }
    }

    public static boolean a() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public static boolean a(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }
}
