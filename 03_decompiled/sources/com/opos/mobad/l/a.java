package com.opos.mobad.l;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final com.opos.cmn.func.a.a.d f8444a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final String f;
    public final String g;

    /* renamed from: com.opos.mobad.l.a$a, reason: collision with other inner class name */
    public static class C0947a {

        /* renamed from: a, reason: collision with root package name */
        private com.opos.cmn.func.a.a.d f8445a;
        private String b;
        private String d;
        private String f;
        private String g;
        private int c = -1;
        private int e = 0;

        public C0947a b(String str) {
            this.d = str;
            return this;
        }

        public C0947a a(int i) {
            this.c = i;
            return this;
        }

        private boolean b(int i) {
            return i == 0 || 1 == i || 2 == i;
        }

        public C0947a a(com.opos.cmn.func.a.a.d dVar) {
            this.f8445a = dVar;
            return this;
        }

        public C0947a a(String str) {
            this.b = str;
            return this;
        }

        public a a() throws Exception {
            if (this.f8445a == null) {
                throw new NullPointerException("netRequest is null.");
            }
            if (!b(this.c)) {
                throw new Exception("saveType not support!saveType must be SAVE_TYPE_OF_SDCARD or SAVE_TYPE_OF_APP_FILE or SAVE_TYPE_OF_APP_DIR_FILE");
            }
            if (this.c == 0 && com.opos.cmn.an.d.a.a(this.d)) {
                throw new NullPointerException("when saveType is SAVE_TYPE_OF_SDCARD.savePath can't be null.");
            }
            int i = this.c;
            if ((1 == i || 2 == i) && com.opos.cmn.an.d.a.a(this.g)) {
                throw new NullPointerException("when saveType is SAVE_TYPE_OF_APP_FILE or SAVE_TYPE_OF_APP_DIR_FILE.fileName can't be null.");
            }
            return new a(this);
        }
    }

    public a(C0947a c0947a) {
        this.f8444a = c0947a.f8445a;
        this.b = c0947a.b;
        this.c = c0947a.c;
        this.d = c0947a.d;
        this.e = c0947a.e;
        this.f = c0947a.f;
        this.g = c0947a.g;
    }

    public String toString() {
        return "DownloadRequest{netRequest=" + this.f8444a + ", md5='" + this.b + "', saveType=" + this.c + ", savePath='" + this.d + "', mode=" + this.e + ", dir='" + this.f + "', fileName='" + this.g + "'}";
    }
}
