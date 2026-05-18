package com.xiaomi.push;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class dp {

    public static final class a extends e {

        /* renamed from: a, reason: collision with other field name */
        private boolean f306a;

        /* renamed from: b, reason: collision with other field name */
        private boolean f307b;
        private boolean d;
        private boolean e;

        /* renamed from: a, reason: collision with root package name */
        private int f12146a = 0;

        /* renamed from: c, reason: collision with other field name */
        private boolean f308c = false;
        private int b = 0;
        private boolean f = false;

        /* renamed from: a, reason: collision with other field name */
        private List<String> f305a = Collections.emptyList();
        private int c = -1;

        @Override // com.xiaomi.push.e
        public final int a() {
            if (this.c < 0) {
                b();
            }
            return this.c;
        }

        @Override // com.xiaomi.push.e
        public final int b() {
            int i = 0;
            int b = m359a() ? c.b(1, c()) : 0;
            if (m361c()) {
                b += c.a(2, m360b());
            }
            if (m362d()) {
                b += c.a(3, d());
            }
            if (f()) {
                b += c.a(4, m363e());
            }
            Iterator<String> it = m358a().iterator();
            while (it.hasNext()) {
                i += c.a(it.next());
            }
            int size = b + i + m358a().size();
            this.c = size;
            return size;
        }

        public final int c() {
            return this.f12146a;
        }

        public final int d() {
            return this.b;
        }

        public final int e() {
            return this.f305a.size();
        }

        public final boolean f() {
            return this.e;
        }

        public final a a(int i) {
            this.f306a = true;
            this.f12146a = i;
            return this;
        }

        public final a b(int i) {
            this.d = true;
            this.b = i;
            return this;
        }

        /* renamed from: c, reason: collision with other method in class */
        public final boolean m361c() {
            return this.f307b;
        }

        /* renamed from: d, reason: collision with other method in class */
        public final boolean m362d() {
            return this.d;
        }

        /* renamed from: e, reason: collision with other method in class */
        public final boolean m363e() {
            return this.f;
        }

        public static a b(b bVar) {
            return new a().a(bVar);
        }

        @Override // com.xiaomi.push.e
        public final a a(b bVar) {
            while (true) {
                int m245a = bVar.m245a();
                if (m245a == 0) {
                    return this;
                }
                if (m245a == 8) {
                    a(bVar.c());
                } else if (m245a == 16) {
                    a(bVar.m251a());
                } else if (m245a == 24) {
                    b(bVar.m254b());
                } else if (m245a == 32) {
                    b(bVar.m251a());
                } else if (m245a == 42) {
                    a(bVar.m248a());
                } else if (!a(bVar, m245a)) {
                    return this;
                }
            }
        }

        public final a a(String str) {
            str.getClass();
            if (this.f305a.isEmpty()) {
                this.f305a = new ArrayList();
            }
            this.f305a.add(str);
            return this;
        }

        public final a b(boolean z) {
            this.e = true;
            this.f = z;
            return this;
        }

        public final a a(boolean z) {
            this.f307b = true;
            this.f308c = z;
            return this;
        }

        /* renamed from: b, reason: collision with other method in class */
        public final boolean m360b() {
            return this.f308c;
        }

        public static a a(byte[] bArr) {
            return (a) new a().a(bArr);
        }

        /* renamed from: a, reason: collision with other method in class */
        public final List<String> m358a() {
            return this.f305a;
        }

        @Override // com.xiaomi.push.e
        public final void a(c cVar) {
            if (m359a()) {
                cVar.m294b(1, c());
            }
            if (m361c()) {
                cVar.m286a(2, m360b());
            }
            if (m362d()) {
                cVar.m281a(3, d());
            }
            if (f()) {
                cVar.m286a(4, m363e());
            }
            Iterator<String> it = m358a().iterator();
            while (it.hasNext()) {
                cVar.m285a(5, it.next());
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public final boolean m359a() {
            return this.f306a;
        }
    }
}
