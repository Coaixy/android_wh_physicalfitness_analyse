package com.opos.mobad.g.a.a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class v<T> {

    /* renamed from: a, reason: collision with root package name */
    private final int f8275a;
    private int b;
    private final List<b<T>> c;
    private Set<Integer> d;

    public static class a<T> {

        /* renamed from: a, reason: collision with root package name */
        private List<b<T>> f8276a = new ArrayList();
        private int b = 0;

        public v<T> a() {
            return new v<>(this.f8276a, this.b);
        }

        public void a(T t, int i) {
            if (i <= 0) {
                return;
            }
            this.f8276a.add(new b<>(t, i));
            this.b += i;
        }
    }

    public static class b<T> {

        /* renamed from: a, reason: collision with root package name */
        private final int f8277a;
        private final T b;

        public b(T t, int i) {
            this.b = t;
            this.f8277a = i;
        }
    }

    private v(List<b<T>> list, int i) {
        this.c = list;
        this.f8275a = i;
        this.b = i;
        this.d = new HashSet(list.size());
    }

    public T a() {
        if (this.b <= 0 || this.c.size() <= 0 || this.d.size() >= this.c.size()) {
            return null;
        }
        int random = (int) (Math.random() * this.b);
        int i = 0;
        for (int i2 = 0; i2 < this.c.size(); i2++) {
            if (!this.d.contains(Integer.valueOf(i2))) {
                b<T> bVar = this.c.get(i2);
                i += Math.max(0, ((b) bVar).f8277a);
                if (random <= i) {
                    T t = (T) ((b) bVar).b;
                    this.d.add(Integer.valueOf(i2));
                    this.b -= ((b) bVar).f8277a;
                    return t;
                }
            }
        }
        return null;
    }

    public void b() {
        this.b = this.f8275a;
        this.d.clear();
    }
}
