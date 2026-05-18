package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.amap.api.col.p0003nsl.bq;
import com.amap.api.col.p0003nsl.bz;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ay extends OfflineMapCity implements bh, by {
    public static final Parcelable.Creator<ay> CREATOR = new Parcelable.Creator<ay>() { // from class: com.amap.api.col.3nsl.ay.2
        private static ay a(Parcel parcel) {
            return new ay(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ay createFromParcel(Parcel parcel) {
            return a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ay[] newArray(int i) {
            return a(i);
        }

        private static ay[] a(int i) {
            return new ay[i];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final cc f2474a;
    public final cc b;
    public final cc c;
    public final cc d;
    public final cc e;
    public final cc f;
    public final cc g;
    public final cc h;
    public final cc i;
    public final cc j;
    public final cc k;
    cc l;
    Context m;
    boolean n;
    private String o;
    private String p;
    private long q;

    /* renamed from: com.amap.api.col.3nsl.ay$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2476a;

        static {
            int[] iArr = new int[bz.a.values().length];
            f2476a = iArr;
            try {
                iArr[bz.a.amap_exception.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2476a[bz.a.file_io_exception.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2476a[bz.a.network_exception.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ay(Context context, OfflineMapCity offlineMapCity) {
        this(context, offlineMapCity.getState());
        setCity(offlineMapCity.getCity());
        setUrl(offlineMapCity.getUrl());
        setState(offlineMapCity.getState());
        setCompleteCode(offlineMapCity.getcompleteCode());
        setAdcode(offlineMapCity.getAdcode());
        setVersion(offlineMapCity.getVersion());
        setSize(offlineMapCity.getSize());
        setCode(offlineMapCity.getCode());
        setJianpin(offlineMapCity.getJianpin());
        setPinyin(offlineMapCity.getPinyin());
        s();
    }

    private String A() {
        if (TextUtils.isEmpty(this.o)) {
            return null;
        }
        String str = this.o;
        return str.substring(0, str.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR));
    }

    private String B() {
        if (TextUtils.isEmpty(this.o)) {
            return null;
        }
        String A = A();
        return A.substring(0, A.lastIndexOf(46));
    }

    private boolean C() {
        bw.a();
        getSize();
        getcompleteCode();
        getSize();
        return false;
    }

    private void z() {
        az a2 = az.a(this.m);
        if (a2 != null) {
            a2.a(this);
        }
    }

    @Override // com.amap.api.col.p0003nsl.bh
    public final String b() {
        return getUrl();
    }

    public final cc c() {
        return this.l;
    }

    public final void d() {
        az a2 = az.a(this.m);
        if (a2 != null) {
            a2.c(this);
        }
    }

    @Override // com.amap.api.maps.offlinemap.OfflineMapCity, com.amap.api.maps.offlinemap.City, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void e() {
        az a2 = az.a(this.m);
        if (a2 != null) {
            a2.e(this);
            d();
        }
    }

    public final void f() {
        c().b();
        if (this.l.equals(this.d)) {
            this.l.d();
            return;
        }
        if (this.l.equals(this.c)) {
            this.l.e();
            return;
        }
        if (this.l.equals(this.g) || this.l.equals(this.h)) {
            z();
            this.n = true;
        } else if (this.l.equals(this.j) || this.l.equals(this.i) || this.l.a(this.k)) {
            this.l.c();
        } else {
            c().h();
        }
    }

    public final void g() {
        this.l.e();
    }

    public final void h() {
        this.l.a(this.k.b());
    }

    public final void i() {
        this.l.a();
        if (this.n) {
            this.l.h();
        }
        this.n = false;
    }

    public final void j() {
        this.l.equals(this.f);
        this.l.f();
    }

    public final void k() {
        az a2 = az.a(this.m);
        if (a2 != null) {
            a2.b(this);
        }
    }

    public final void l() {
        az a2 = az.a(this.m);
        if (a2 != null) {
            a2.d(this);
        }
    }

    @Override // com.amap.api.col.p0003nsl.bz
    public final void m() {
        this.q = 0L;
        this.l.equals(this.b);
        this.l.c();
    }

    @Override // com.amap.api.col.p0003nsl.bz
    public final void n() {
        this.l.equals(this.c);
        this.l.g();
    }

    @Override // com.amap.api.col.p0003nsl.bz
    public final void o() {
        e();
    }

    @Override // com.amap.api.col.p0003nsl.br
    public final void p() {
        this.q = 0L;
        setCompleteCode(0);
        this.l.equals(this.e);
        this.l.c();
    }

    @Override // com.amap.api.col.p0003nsl.br
    public final void q() {
        this.l.equals(this.e);
        this.l.a(this.h.b());
    }

    @Override // com.amap.api.col.p0003nsl.br
    public final void r() {
        e();
    }

    public final void s() {
        String str = az.f2477a;
        String b = bw.b(getUrl());
        if (b != null) {
            this.o = str + b + ".zip.tmp";
            return;
        }
        this.o = str + getPinyin() + ".zip.tmp";
    }

    public final bj t() {
        setState(this.l.b());
        bj bjVar = new bj(this, this.m);
        bjVar.a(a());
        a();
        return bjVar;
    }

    @Override // com.amap.api.col.p0003nsl.by
    public final boolean u() {
        return C();
    }

    @Override // com.amap.api.col.p0003nsl.by
    public final String v() {
        StringBuffer stringBuffer = new StringBuffer();
        String b = bw.b(getUrl());
        if (b != null) {
            stringBuffer.append(b);
        } else {
            stringBuffer.append(getPinyin());
        }
        stringBuffer.append(".zip");
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.p0003nsl.by
    public final String w() {
        return getAdcode();
    }

    @Override // com.amap.api.maps.offlinemap.OfflineMapCity, com.amap.api.maps.offlinemap.City, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.p);
    }

    @Override // com.amap.api.col.p0003nsl.bs
    public final String x() {
        return A();
    }

    @Override // com.amap.api.col.p0003nsl.bs
    public final String y() {
        return B();
    }

    @Override // com.amap.api.col.p0003nsl.br
    public final void b(String str) {
        this.l.equals(this.e);
        this.p = str;
        String A = A();
        String B = B();
        if (TextUtils.isEmpty(A) || TextUtils.isEmpty(B)) {
            q();
            return;
        }
        File file = new File(B + "/");
        File file2 = new File(dy.a(this.m) + File.separator + "map/");
        File file3 = new File(dy.a(this.m));
        if (file3.exists() || file3.mkdir()) {
            if (file2.exists() || file2.mkdir()) {
                a(file, file2, A);
            }
        }
    }

    public final void a(String str) {
        this.p = str;
    }

    public final String a() {
        return this.p;
    }

    public final void a(int i) {
        if (i == -1) {
            this.l = this.h;
        } else if (i == 0) {
            this.l = this.c;
        } else if (i == 1) {
            this.l = this.e;
        } else if (i == 2) {
            this.l = this.b;
        } else if (i == 3) {
            this.l = this.d;
        } else if (i == 4) {
            this.l = this.f;
        } else if (i == 6) {
            this.l = this.f2474a;
        } else if (i != 7) {
            switch (i) {
                case 101:
                    this.l = this.i;
                    break;
                case 102:
                    this.l = this.j;
                    break;
                case 103:
                    this.l = this.k;
                    break;
                default:
                    if (i < 0) {
                        this.l = this.h;
                        break;
                    }
                    break;
            }
        } else {
            this.l = this.g;
        }
        setState(i);
    }

    private ay(Context context, int i) {
        this.f2474a = new ce(this);
        this.b = new cl(this);
        this.c = new ch(this);
        this.d = new cj(this);
        this.e = new ck(this);
        this.f = new cd(this);
        this.g = new ci(this);
        this.h = new cf(-1, this);
        this.i = new cf(101, this);
        this.j = new cf(102, this);
        this.k = new cf(103, this);
        this.o = null;
        this.p = "";
        this.n = false;
        this.q = 0L;
        this.m = context;
        a(i);
    }

    public final cc b(int i) {
        switch (i) {
            case 101:
                return this.i;
            case 102:
                return this.j;
            case 103:
                return this.k;
            default:
                return this.h;
        }
    }

    public final void a(cc ccVar) {
        this.l = ccVar;
        setState(ccVar.b());
    }

    @Override // com.amap.api.col.p0003nsl.bz
    public final void a(long j, long j2) {
        int i = (int) ((j2 * 100) / j);
        if (i != getcompleteCode()) {
            setCompleteCode(i);
            d();
        }
    }

    @Override // com.amap.api.col.p0003nsl.bz
    public final void a(bz.a aVar) {
        int b;
        int i = AnonymousClass3.f2476a[aVar.ordinal()];
        if (i == 1) {
            b = this.j.b();
        } else if (i != 2) {
            b = i != 3 ? 6 : this.i.b();
        } else {
            b = this.k.b();
        }
        if (this.l.equals(this.c) || this.l.equals(this.b)) {
            this.l.a(b);
        }
    }

    @Override // com.amap.api.col.p0003nsl.br
    public final void a(long j) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.q > 500) {
            int i = (int) j;
            if (i > getcompleteCode()) {
                setCompleteCode(i);
                d();
            }
            this.q = currentTimeMillis;
        }
    }

    public ay(Parcel parcel) {
        super(parcel);
        this.f2474a = new ce(this);
        this.b = new cl(this);
        this.c = new ch(this);
        this.d = new cj(this);
        this.e = new ck(this);
        this.f = new cd(this);
        this.g = new ci(this);
        this.h = new cf(-1, this);
        this.i = new cf(101, this);
        this.j = new cf(102, this);
        this.k = new cf(103, this);
        this.o = null;
        this.p = "";
        this.n = false;
        this.q = 0L;
        this.p = parcel.readString();
    }

    private void a(final File file, File file2, final String str) {
        new bq().a(file, file2, -1L, bw.a(file), new bq.a() { // from class: com.amap.api.col.3nsl.ay.1
            @Override // com.amap.api.col.3nsl.bq.a
            public final void a(float f) {
                int i = (int) ((f * 0.39d) + 60.0d);
                if (i - ay.this.getcompleteCode() <= 0 || System.currentTimeMillis() - ay.this.q <= 1000) {
                    return;
                }
                ay.this.setCompleteCode(i);
                ay.this.q = System.currentTimeMillis();
            }

            @Override // com.amap.api.col.3nsl.bq.a
            public final void b() {
                ay ayVar = ay.this;
                ayVar.l.a(ayVar.k.b());
            }

            @Override // com.amap.api.col.3nsl.bq.a
            public final void a() {
                try {
                    if (new File(str).delete()) {
                        bw.b(file);
                        ay.this.setCompleteCode(100);
                        ay.this.l.g();
                    }
                } catch (Exception unused) {
                    ay ayVar = ay.this;
                    ayVar.l.a(ayVar.k.b());
                }
            }
        });
    }
}
