package com.opos.mobad.cmn.func.b.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private String f8136a;
    private String b;
    private int c;
    private a d;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private int f8137a;
        private int b;
        private int c;
        private int d;
        private int e;

        public int a() {
            return this.f8137a;
        }

        public int b() {
            return this.b;
        }

        public int c() {
            return this.c;
        }

        public int d() {
            return this.d;
        }

        public int e() {
            return this.e;
        }

        public String toString() {
            return "CountData{mockCount=" + this.f8137a + ", mockTouchEventCount=" + this.b + ", mockCallClickCount=" + this.c + ", mockPerformClickCount=" + this.d + ", interceptTimes=" + this.e + '}';
        }

        public void a(int i) {
            this.f8137a = i;
        }

        public void b(int i) {
            this.b = i;
        }

        public void c(int i) {
            this.c = i;
        }

        public void d(int i) {
            this.d = i;
        }

        public void e(int i) {
            this.e = i;
        }
    }

    public int getCount() {
        return this.c;
    }

    public String toString() {
        return "ViewMockEvent{posId='" + this.f8136a + "', templateId='" + this.b + "', count=" + this.c + ", countData=" + this.d + '}';
    }
}
