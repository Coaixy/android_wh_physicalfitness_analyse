package com.xiaomi.push;

import java.util.LinkedList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ay {

    /* renamed from: a, reason: collision with root package name */
    private LinkedList<a> f12065a = new LinkedList<>();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final ay f12066a = new ay();

        /* renamed from: a, reason: collision with other field name */
        public int f173a;

        /* renamed from: a, reason: collision with other field name */
        public Object f174a;

        /* renamed from: a, reason: collision with other field name */
        public String f175a;

        public a(int i, Object obj) {
            this.f173a = i;
            this.f174a = obj;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized int m242a() {
        return this.f12065a.size();
    }

    public static ay a() {
        return a.f12066a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized LinkedList<a> m243a() {
        LinkedList<a> linkedList;
        linkedList = this.f12065a;
        this.f12065a = new LinkedList<>();
        return linkedList;
    }

    /* renamed from: a, reason: collision with other method in class */
    private void m241a() {
        if (this.f12065a.size() > 100) {
            this.f12065a.removeFirst();
        }
    }

    public synchronized void a(Object obj) {
        this.f12065a.add(new a(0, obj));
        m241a();
    }
}
