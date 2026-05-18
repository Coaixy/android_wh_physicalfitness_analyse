package com.tianmu.e.r.r;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class k implements i {
    private final Map<String, List<j>> b;
    private volatile Map<String, String> c;

    public static final class a {
        private static final String b;
        private static final Map<String, List<j>> c;

        /* renamed from: a, reason: collision with root package name */
        private Map<String, List<j>> f10992a = c;

        static {
            String b2 = b();
            b = b2;
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(b2)) {
                hashMap.put("User-Agent", Collections.singletonList(new b(b2)));
            }
            c = Collections.unmodifiableMap(hashMap);
        }

        @VisibleForTesting
        public static String b() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i = 0; i < length; i++) {
                char charAt = property.charAt(i);
                if ((charAt <= 31 && charAt != '\t') || charAt >= 127) {
                    charAt = '?';
                }
                sb.append(charAt);
            }
            return sb.toString();
        }

        public k a() {
            return new k(this.f10992a);
        }
    }

    public static final class b implements j {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        private final String f10993a;

        public b(@NonNull String str) {
            this.f10993a = str;
        }

        @Override // com.tianmu.e.r.r.j
        public String a() {
            return this.f10993a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f10993a.equals(((b) obj).f10993a);
            }
            return false;
        }

        public int hashCode() {
            return this.f10993a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f10993a + "'}";
        }
    }

    public k(Map<String, List<j>> map) {
        this.b = Collections.unmodifiableMap(map);
    }

    @NonNull
    private String a(@NonNull List<j> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String a2 = list.get(i).a();
            if (!TextUtils.isEmpty(a2)) {
                sb.append(a2);
                if (i != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }

    private Map<String, String> b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<j>> entry : this.b.entrySet()) {
            String a2 = a(entry.getValue());
            if (!TextUtils.isEmpty(a2)) {
                hashMap.put(entry.getKey(), a2);
            }
        }
        return hashMap;
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.b.equals(((k) obj).b);
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.b + '}';
    }

    @Override // com.tianmu.e.r.r.i
    public Map<String, String> a() {
        if (this.c == null) {
            synchronized (this) {
                try {
                    if (this.c == null) {
                        this.c = Collections.unmodifiableMap(b());
                    }
                } finally {
                }
            }
        }
        return this.c;
    }
}
