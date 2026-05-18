package com.opos.mobad.model.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.opos.mobad.b.a.ab;
import com.opos.mobad.b.a.aj;
import com.opos.mobad.b.a.g;
import com.opos.mobad.b.a.r;
import com.opos.mobad.b.a.u;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MaterialData extends a implements Parcelable, Comparable {
    public static final Parcelable.Creator<MaterialData> CREATOR = new Parcelable.Creator<MaterialData>() { // from class: com.opos.mobad.model.data.MaterialData.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MaterialData createFromParcel(Parcel parcel) {
            if (parcel == null) {
                return null;
            }
            MaterialData materialData = new MaterialData();
            materialData.a(parcel.readString());
            materialData.a(parcel.readInt());
            Parcelable.Creator<MaterialFileData> creator = MaterialFileData.CREATOR;
            materialData.a(parcel.createTypedArrayList(creator));
            materialData.b(parcel.readString());
            materialData.c(parcel.readString());
            materialData.b(parcel.createTypedArrayList(creator));
            materialData.a(parcel.readByte() != 0);
            materialData.d(parcel.readString());
            materialData.a(parcel.readLong());
            materialData.e(parcel.readString());
            materialData.c(parcel.createStringArrayList());
            materialData.d(parcel.createStringArrayList());
            materialData.e(parcel.createStringArrayList());
            materialData.f(parcel.readString());
            materialData.g(parcel.readString());
            materialData.b(parcel.readInt());
            materialData.b(parcel.readByte() != 0);
            materialData.h(parcel.readString());
            materialData.i(parcel.readString());
            materialData.b(parcel.readLong());
            materialData.c(parcel.readInt());
            materialData.j(parcel.readString());
            materialData.f(parcel.createStringArrayList());
            materialData.g(parcel.createStringArrayList());
            materialData.h(parcel.createStringArrayList());
            materialData.i(parcel.createStringArrayList());
            materialData.j(parcel.createStringArrayList());
            materialData.k(parcel.createStringArrayList());
            materialData.l(parcel.createStringArrayList());
            materialData.d(parcel.readInt());
            materialData.e(parcel.readInt());
            materialData.c(parcel.readByte() != 0);
            materialData.m(parcel.createTypedArrayList(creator));
            materialData.f(parcel.readInt());
            materialData.g(parcel.readInt());
            materialData.h(parcel.readInt());
            materialData.i(parcel.readInt());
            materialData.j(parcel.readInt());
            materialData.d(parcel.readByte() != 0);
            materialData.k(parcel.readInt());
            materialData.k(parcel.readString());
            materialData.e(parcel.readByte() != 0);
            materialData.f(parcel.readByte() != 0);
            materialData.l(parcel.readInt());
            materialData.a((AppDownloadData) parcel.readParcelable(AppDownloadData.class.getClassLoader()));
            materialData.n(parcel.createStringArrayList());
            materialData.o(parcel.createStringArrayList());
            materialData.p(parcel.createStringArrayList());
            materialData.l(parcel.readString());
            materialData.m(parcel.readString());
            materialData.m(parcel.readInt());
            materialData.a((FloatLayerData) parcel.readParcelable(FloatLayerData.class.getClassLoader()));
            materialData.n(parcel.readInt());
            materialData.o(parcel.readInt());
            materialData.g(parcel.readByte() != 0);
            materialData.n(parcel.readString());
            materialData.h(parcel.readByte() != 0);
            materialData.q(parcel.readInt());
            materialData.p(parcel.readInt());
            materialData.i(parcel.readByte() != 0);
            materialData.j(parcel.readByte() != 0);
            materialData.r(parcel.readInt());
            materialData.k(parcel.readByte() != 0);
            materialData.o(parcel.readString());
            materialData.ap = parcel.readByte() == 1;
            materialData.aq = parcel.readInt();
            materialData.p = parcel.createTypedArrayList(creator);
            materialData.ar = parcel.readLong();
            materialData.as = parcel.readInt();
            materialData.at = parcel.readInt();
            materialData.au = parcel.readString();
            materialData.av = parcel.readString();
            materialData.aw = (InteractiveData) parcel.readParcelable(InteractiveData.class.getClassLoader());
            materialData.ax = parcel.readInt();
            materialData.ay = parcel.readString();
            materialData.az = parcel.readInt();
            materialData.aA = parcel.readString();
            materialData.aB = parcel.createTypedArrayList(AdxAdExtInfoData.CREATOR);
            return materialData;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MaterialData[] newArray(int i) {
            return new MaterialData[i];
        }
    };
    private boolean A;
    private String B;
    private String C;
    private long D;
    private int E;
    private String F;
    private List<String> G;
    private List<String> H;
    private List<String> I;
    private List<String> J;
    private List<String> K;
    private List<String> L;
    private List<String> M;
    private int N;
    private int O;
    private boolean P;
    private List<MaterialFileData> Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private int V;
    private boolean W;
    private int X;
    private String Y;
    private boolean Z;

    /* renamed from: a, reason: collision with root package name */
    public String f8526a;
    private String aA;
    private List<AdxAdExtInfoData> aB;
    private int aa;
    private boolean ab;
    private AppDownloadData ac;
    private List<String> ad;
    private List<String> ae;
    private List<String> af;
    private String ag;
    private String ah;
    private int ai;
    private FloatLayerData aj;
    private int ak;
    private int al;
    private boolean am;
    private boolean an;
    private String ao;
    private boolean ap;
    private int aq;
    private long ar;
    private int as;
    private int at;
    private String au;
    private String av;
    private InteractiveData aw;
    private int ax;
    private String ay;
    private int az;
    public boolean b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public int g;
    public List<String> h;
    public String i;
    private String j;
    private int k;
    private List<MaterialFileData> l;
    private String m;
    private String n;
    private List<MaterialFileData> o;
    private List<MaterialFileData> p;
    private boolean q;
    private String r;
    private long s;
    private String t;
    private List<String> u;
    private List<String> v;
    private List<String> w;
    private String x;
    private String y;
    private int z;

    /* renamed from: com.opos.mobad.model.data.MaterialData$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8527a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;
        static final /* synthetic */ int[] d;
        static final /* synthetic */ int[] e;
        static final /* synthetic */ int[] f;
        static final /* synthetic */ int[] g;
        static final /* synthetic */ int[] h;
        static final /* synthetic */ int[] i;
        static final /* synthetic */ int[] j;
        static final /* synthetic */ int[] k;

        static {
            int[] iArr = new int[u.values().length];
            k = iArr;
            try {
                iArr[u.TYPE_16_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                k[u.TYPE_16_9.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[ab.h.values().length];
            j = iArr2;
            try {
                iArr2[ab.h.OPEN_HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                j[ab.h.OPEN_DETAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr3 = new int[ab.i.values().length];
            i = iArr3;
            try {
                iArr3[ab.i.SURFING.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                i[ab.i.DOWNLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                i[ab.i.MIDDLE_PAGE_DOWNLOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                i[ab.i.OPEN_HOME_PAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                i[ab.i.OPEN_DETAIL_PAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                i[ab.i.OPEN_INSTANT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                i[ab.i.OPEN_MINI_PROGRAM.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                i[ab.i.OPEN_WECHAT_NATIVE_PAGE.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr4 = new int[ab.g.values().length];
            h = iArr4;
            try {
                iArr4[ab.g.SHOW_REMINDER_TOAST.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                h[ab.g.AUTO_OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            int[] iArr5 = new int[ab.n.values().length];
            g = iArr5;
            try {
                iArr5[ab.n.WEBVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                g[ab.n.SYSTEM_BROWSER.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            int[] iArr6 = new int[ab.o.values().length];
            f = iArr6;
            try {
                iArr6[ab.o.IMAGE_TIP_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f[ab.o.GRAPHIC_MIX_TIP_BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr7 = new int[ab.d.values().length];
            e = iArr7;
            try {
                iArr7[ab.d.SDK_APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                e[ab.d.DEEPLINK_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                e[ab.d.DOWNLOADER.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                e[ab.d.SAFE_DEEPLINK_APP.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            int[] iArr8 = new int[ab.p.values().length];
            d = iArr8;
            try {
                iArr8[ab.p.JUMP_LANDING_PAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                d[ab.p.JUMP_FLOATING_LAYER.ordinal()] = 2;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                d[ab.p.NO_JUMP_ACTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused25) {
            }
            int[] iArr9 = new int[ab.e.values().length];
            c = iArr9;
            try {
                iArr9[ab.e.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                c[ab.e.MODEL_A.ordinal()] = 2;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                c[ab.e.MODEL_INTERACTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused28) {
            }
            int[] iArr10 = new int[aj.c.values().length];
            b = iArr10;
            try {
                iArr10[aj.c.VIDEO_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                b[aj.c.VIDEO_PROCESS_25_PERCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                b[aj.c.VIDEO_PROCESS_50_PERCENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                b[aj.c.VIDEO_PROCESS_75_PERCENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                b[aj.c.VIDEO_COMPLETE.ordinal()] = 5;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                b[aj.c.VIDEO_CLICK.ordinal()] = 6;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                b[aj.c.VIDEO_CLOSE.ordinal()] = 7;
            } catch (NoSuchFieldError unused35) {
            }
            int[] iArr11 = new int[r.b.values().length];
            f8527a = iArr11;
            try {
                iArr11[r.b.DOWNLOAD_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f8527a[r.b.DOWNLOAD_COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f8527a[r.b.INSTALL_COMPLETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused38) {
            }
        }
    }

    public MaterialData() {
        this.A = true;
        this.O = 0;
    }

    private static int a(ab.d dVar) {
        if (dVar == null) {
            return 0;
        }
        int i = AnonymousClass2.e[dVar.ordinal()];
        int i2 = 1;
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            i2 = 3;
            if (i == 3) {
                return 2;
            }
            if (i != 4) {
                return 0;
            }
        }
        return i2;
    }

    public int A() {
        return this.N;
    }

    public int B() {
        return this.O;
    }

    public boolean C() {
        return this.P;
    }

    public List<MaterialFileData> D() {
        return this.Q;
    }

    public int E() {
        return this.S;
    }

    public int F() {
        return this.T;
    }

    public int G() {
        return this.U;
    }

    public int H() {
        return this.V;
    }

    public int I() {
        return this.X;
    }

    public String J() {
        return this.Y;
    }

    public AppDownloadData K() {
        return this.ac;
    }

    public List<String> L() {
        return this.ad;
    }

    public List<String> M() {
        return this.ae;
    }

    public List<String> N() {
        return this.af;
    }

    public String O() {
        return this.ag;
    }

    public String P() {
        return this.ah;
    }

    public int Q() {
        return this.ai;
    }

    public FloatLayerData R() {
        return this.aj;
    }

    public int S() {
        return this.ak;
    }

    public int T() {
        return this.al;
    }

    public boolean U() {
        return this.am;
    }

    public String V() {
        return this.f8526a;
    }

    public boolean W() {
        return this.an;
    }

    public String X() {
        return this.ao;
    }

    public long Y() {
        return this.ar;
    }

    public int Z() {
        return this.as;
    }

    public int aa() {
        return this.at;
    }

    public String ab() {
        return this.au;
    }

    public String ac() {
        return this.av;
    }

    public InteractiveData ad() {
        return this.aw;
    }

    public String ae() {
        return this.ay;
    }

    public int af() {
        return this.az;
    }

    public String ag() {
        return this.aA;
    }

    public List<AdxAdExtInfoData> ah() {
        return this.aB;
    }

    public int b() {
        return this.aq;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj instanceof AdItemData) {
            return this.z <= ((MaterialData) obj).z ? -1 : 1;
        }
        return 0;
    }

    public int d() {
        return this.k;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String f() {
        return this.m;
    }

    public String g() {
        return this.n;
    }

    public List<MaterialFileData> h() {
        return this.o;
    }

    public String i() {
        return this.r;
    }

    public long j() {
        return this.s;
    }

    public String k() {
        return this.t;
    }

    public List<String> l() {
        return this.u;
    }

    public List<String> m() {
        return this.v;
    }

    public List<String> n() {
        return this.w;
    }

    public String o() {
        return this.x;
    }

    public String p() {
        return this.y;
    }

    public String q() {
        return this.B;
    }

    public String r() {
        return this.C;
    }

    public long s() {
        return this.D;
    }

    public int t() {
        return this.E;
    }

    public String toString() {
        return "MaterialData{materialId='" + this.j + "', interactionType=" + this.k + ", imgFileList=" + this.l + ", interactiveFileList=" + this.p + ", title='" + this.m + "', desc='" + this.n + "', iconFileList=" + this.o + ", gbClick=" + this.q + ", downloadPkgName='" + this.r + "', apkSize=" + this.s + ", targetUrl='" + this.t + "', expStartUrls=" + this.u + ", expEndUrls=" + this.v + ", clickUrls=" + this.w + ", traceId='" + this.x + "', transparent='" + this.y + "', currentIndex=" + this.z + ", forceJsInit=" + this.A + ", extraUrl='" + this.B + "', dlChannel='" + this.C + "', videoDuration=" + this.D + ", showOffBnTime=" + this.E + ", landingPageUrl='" + this.F + "', videoStartUrls=" + this.G + ", video25PercentUrls=" + this.H + ", video50PercentUrls=" + this.I + ", video75PercentUrls=" + this.J + ", videoCompleteUrls=" + this.K + ", videoClickUrls=" + this.L + ", videoCloseUrls=" + this.M + ", installCompleteAction=" + this.N + ", surfingType=" + this.O + ", isGbClickToast=" + this.P + ", videoFileList=" + this.Q + ", tipBarType=" + this.R + ", rewardLimitTime=" + this.S + ", installedAction=" + this.T + ", extraActionType=" + this.U + ", videoActionType=" + this.V + ", isRemoveRepeatAd=" + this.W + ", downloadStyle=" + this.X + ", downloadUrl=" + this.Y + ", maxDownloaderNums='" + this.aa + "', showDownloadNotification='" + this.ab + "', wifiRemindAtCellular='" + this.Z + "', trackContent=" + this.ag + ", trackReference=" + this.ah + ", appDownloadData=" + this.ac + "', downloadStartUrls=" + this.ad + "', downloadCompleteUrls=" + this.ae + "', downloadInstalledUrls=" + this.af + "', videoCompleteAction=" + this.ai + "', floatLayerData=" + this.aj + "', floatLayerBtAction=" + this.ak + "', floatLayerExtraAction=" + this.al + "', isMobileAutoPlay=" + this.am + "', buttonTitle=" + this.f8526a + "', isShowMediaInfo=" + this.b + "', isShowConvertBar=" + this.e + "', isDynamicPopUpConvert=" + this.f + "', portEndPageModelType=" + this.d + "', landEndPageModelType=" + this.c + "', imgType=" + this.g + "', isShowFeedBack=" + this.an + "', isVertical=" + this.ap + "', templateId=" + this.aq + "', apkDownloadTimes=" + this.ar + "', specificationId=" + this.as + "', creativeType=" + this.ax + "', grade=" + this.ay + "', interactiveMode=" + this.az + "', dpToken=" + this.aA + "', adxAdExtInfo=" + this.aB + "'}";
    }

    public String u() {
        return this.F;
    }

    public List<String> v() {
        return this.G;
    }

    public List<String> w() {
        return this.H;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.j);
        parcel.writeInt(this.k);
        parcel.writeTypedList(this.l);
        parcel.writeString(this.m);
        parcel.writeString(this.n);
        parcel.writeTypedList(this.o);
        parcel.writeByte(this.q ? (byte) 1 : (byte) 0);
        parcel.writeString(this.r);
        parcel.writeLong(this.s);
        parcel.writeString(this.t);
        parcel.writeStringList(this.u);
        parcel.writeStringList(this.v);
        parcel.writeStringList(this.w);
        parcel.writeString(this.x);
        parcel.writeString(this.y);
        parcel.writeInt(this.z);
        parcel.writeByte(this.A ? (byte) 1 : (byte) 0);
        parcel.writeString(this.B);
        parcel.writeString(this.C);
        parcel.writeLong(this.D);
        parcel.writeInt(this.E);
        parcel.writeString(this.F);
        parcel.writeStringList(this.G);
        parcel.writeStringList(this.H);
        parcel.writeStringList(this.I);
        parcel.writeStringList(this.J);
        parcel.writeStringList(this.K);
        parcel.writeStringList(this.L);
        parcel.writeStringList(this.M);
        parcel.writeInt(this.N);
        parcel.writeInt(this.O);
        parcel.writeByte(this.P ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.Q);
        parcel.writeInt(this.R);
        parcel.writeInt(this.S);
        parcel.writeInt(this.T);
        parcel.writeInt(this.U);
        parcel.writeInt(this.V);
        parcel.writeByte(this.W ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.X);
        parcel.writeString(this.Y);
        parcel.writeByte(this.Z ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.ab ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.aa);
        parcel.writeParcelable(this.ac, i);
        parcel.writeStringList(this.ad);
        parcel.writeStringList(this.ae);
        parcel.writeStringList(this.af);
        parcel.writeString(this.ag);
        parcel.writeString(this.ah);
        parcel.writeInt(this.ai);
        parcel.writeParcelable(this.aj, i);
        parcel.writeInt(this.ak);
        parcel.writeInt(this.al);
        parcel.writeByte(this.am ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f8526a);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.d);
        parcel.writeInt(this.c);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.g);
        parcel.writeByte(this.an ? (byte) 1 : (byte) 0);
        parcel.writeString(this.ao);
        parcel.writeByte(this.ap ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.aq);
        parcel.writeTypedList(this.p);
        parcel.writeLong(this.ar);
        parcel.writeInt(this.as);
        parcel.writeInt(this.at);
        parcel.writeString(this.au);
        parcel.writeString(this.av);
        parcel.writeParcelable(this.aw, i);
        parcel.writeInt(this.ax);
        parcel.writeString(this.ay);
        parcel.writeInt(this.az);
        parcel.writeString(this.aA);
        parcel.writeTypedList(this.aB);
    }

    public List<String> x() {
        return this.I;
    }

    public List<String> y() {
        return this.J;
    }

    public List<String> z() {
        return this.K;
    }

    public MaterialData(ab abVar, List<MaterialFileData> list, List<MaterialFileData> list2, List<MaterialFileData> list3, List<MaterialFileData> list4, FloatLayerData floatLayerData) {
        List<String> list5;
        List<String> list6;
        this.A = true;
        this.O = 0;
        String str = abVar.Q;
        this.j = str == null ? "" : str;
        this.k = a(abVar.S);
        this.U = a(abVar.av);
        this.V = a(abVar.aw);
        this.T = a(abVar.au);
        String str2 = abVar.U;
        this.m = str2 == null ? "" : str2;
        String str3 = abVar.V;
        this.n = str3 == null ? "" : str3;
        this.l = list;
        this.o = list2;
        this.Q = list3;
        this.p = list4;
        Boolean bool = abVar.X;
        this.q = (bool == null ? ab.f : bool).booleanValue();
        String str4 = abVar.Y;
        this.r = str4 == null ? "" : str4;
        Long l = abVar.Z;
        this.s = (l == null ? ab.g : l).longValue();
        String str5 = abVar.aa;
        this.t = str5 == null ? "" : str5;
        List<String> list7 = abVar.ab;
        if (list7 != null && list7.size() > 0) {
            this.u = list7;
        }
        List<String> list8 = abVar.ac;
        if (list8 != null && list8.size() > 0) {
            this.v = list8;
        }
        List<String> list9 = abVar.ad;
        if (list9 != null && list9.size() > 0) {
            this.w = list9;
        }
        String str6 = abVar.ae;
        this.x = str6 == null ? "" : str6;
        String str7 = abVar.af;
        this.y = str7 == null ? "" : str7;
        Integer num = abVar.ag;
        this.z = (num == null ? ab.h : num).intValue();
        Boolean bool2 = abVar.ah;
        this.A = (bool2 == null ? ab.i : bool2).booleanValue();
        String str8 = abVar.ai;
        this.B = str8 == null ? "" : str8;
        String str9 = abVar.aj;
        this.C = str9 == null ? "" : str9;
        Long l2 = abVar.ak;
        this.D = (l2 == null ? ab.j : l2).longValue();
        Integer num2 = abVar.al;
        this.E = (num2 == null ? ab.k : num2).intValue();
        String str10 = abVar.am;
        this.F = str10 == null ? "" : str10;
        r(abVar.an);
        this.N = a(abVar.ao);
        this.O = a(abVar.ap);
        Boolean bool3 = abVar.aq;
        this.P = (bool3 == null ? ab.n : bool3).booleanValue();
        this.R = a(abVar.as);
        Integer num3 = abVar.at;
        this.S = (num3 == null ? ab.p : num3).intValue();
        Boolean bool4 = abVar.ax;
        this.W = (bool4 == null ? ab.t : bool4).booleanValue();
        this.X = a(abVar.ay);
        String str11 = abVar.az;
        this.Y = str11 == null ? "" : str11;
        String str12 = abVar.aG;
        this.ag = str12 == null ? "" : str12;
        String str13 = abVar.aF;
        this.ah = str13 == null ? "" : str13;
        this.ai = a(abVar.aH);
        Boolean bool5 = abVar.aL;
        this.am = (bool5 == null ? ab.B : bool5).booleanValue();
        String str14 = abVar.aN;
        this.f8526a = str14 == null ? "" : str14;
        Boolean bool6 = abVar.aO;
        this.b = (bool6 == null ? ab.D : bool6).booleanValue();
        this.d = a(abVar.aP);
        this.c = a(abVar.aQ);
        Boolean bool7 = abVar.aR;
        this.e = (bool7 == null ? ab.G : bool7).booleanValue();
        Boolean bool8 = abVar.aS;
        this.f = (bool8 == null ? ab.H : bool8).booleanValue();
        Boolean bool9 = abVar.aC;
        this.Z = (bool9 == null ? ab.x : bool9).booleanValue();
        Boolean bool10 = abVar.aB;
        this.ab = (bool10 == null ? ab.w : bool10).booleanValue();
        Integer num4 = abVar.aA;
        this.aa = (num4 == null ? ab.v : num4).intValue();
        this.ac = a(abVar.aD);
        q(abVar.aE);
        this.aj = floatLayerData;
        this.ak = a(abVar.aJ);
        this.al = a(abVar.aK);
        this.i = abVar.aT;
        this.h = abVar.aU;
        this.g = a(abVar.aW);
        Boolean bool11 = abVar.aX;
        this.an = (bool11 == null ? ab.J : bool11).booleanValue();
        String str15 = abVar.aV;
        this.ao = str15 == null ? "" : str15;
        Boolean bool12 = abVar.aY;
        this.ap = (bool12 == null ? ab.K : bool12).booleanValue();
        Integer num5 = abVar.ba;
        this.aq = (num5 == null ? ab.L : num5).intValue();
        List<String> list10 = this.w;
        if ((list10 == null || list10.size() <= 0) && (list5 = this.L) != null && list5.size() > 0) {
            this.w = this.L;
        }
        List<String> list11 = this.v;
        if ((list11 == null || list11.size() <= 0) && (list6 = this.M) != null && list6.size() > 0) {
            this.v = this.M;
        }
        Long l3 = abVar.bc;
        this.ar = (l3 == null ? ab.M : l3).longValue();
        Integer num6 = abVar.be;
        this.as = (num6 == null ? ab.O : num6).intValue();
        Integer num7 = abVar.bd;
        this.at = (num7 == null ? ab.N : num7).intValue();
        String str16 = abVar.bf;
        this.au = str16 == null ? "" : str16;
        String str17 = abVar.bg;
        this.av = str17 == null ? "" : str17;
        this.aw = InteractiveData.a(abVar.bh);
        this.ay = abVar.bj;
        ab.k kVar = abVar.bk;
        if (kVar != null) {
            this.az = kVar.getValue();
        }
        String str18 = abVar.bl;
        if (str18 != null) {
            this.aA = str18 != null ? str18 : "";
        }
        List<ab.a> list12 = abVar.bm;
        if (list12 != null) {
            this.aB = AdxAdExtInfoData.a(list12);
        }
    }

    private static int a(ab.e eVar) {
        int i;
        if (eVar == null || (i = AnonymousClass2.c[eVar.ordinal()]) == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    public String c() {
        return this.j;
    }

    public List<MaterialFileData> e() {
        return this.l;
    }

    public void f(int i) {
        this.R = i;
    }

    public void g(int i) {
        this.S = i;
    }

    public void h(int i) {
        this.T = i;
    }

    public void i(int i) {
        this.U = i;
    }

    public void j(int i) {
        this.V = i;
    }

    public void k(int i) {
        this.X = i;
    }

    public void l(int i) {
        this.aa = i;
    }

    public void m(int i) {
        this.ai = i;
    }

    public void n(int i) {
        this.ak = i;
    }

    public void o(int i) {
        this.al = i;
    }

    public void p(int i) {
        this.c = i;
    }

    public void q(int i) {
        this.d = i;
    }

    public void r(int i) {
        this.g = i;
    }

    private static int a(ab.g gVar) {
        if (gVar != null) {
            int i = AnonymousClass2.h[gVar.ordinal()];
            if (i == 1) {
                return 1;
            }
            if (i == 2) {
                return 2;
            }
        }
        return 0;
    }

    private void q(List<r> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (r rVar : list) {
            int i = AnonymousClass2.f8527a[rVar.e.ordinal()];
            if (i == 1) {
                this.ad = rVar.f;
            } else if (i == 2) {
                this.ae = rVar.f;
            } else if (i == 3) {
                this.af = rVar.f;
            }
        }
    }

    private void r(List<aj> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (aj ajVar : list) {
            switch (AnonymousClass2.b[ajVar.e.ordinal()]) {
                case 1:
                    this.G = ajVar.f;
                    break;
                case 2:
                    this.H = ajVar.f;
                    break;
                case 3:
                    this.I = ajVar.f;
                    break;
                case 4:
                    this.J = ajVar.f;
                    break;
                case 5:
                    this.K = ajVar.f;
                    break;
                case 6:
                    this.L = ajVar.f;
                    break;
                case 7:
                    this.M = ajVar.f;
                    break;
            }
        }
    }

    public void e(int i) {
        this.O = i;
    }

    public void f(String str) {
        this.x = str;
    }

    public void g(String str) {
        this.y = str;
    }

    public void h(String str) {
        this.B = str;
    }

    public void i(String str) {
        this.C = str;
    }

    public void j(String str) {
        this.F = str;
    }

    public void k(String str) {
        this.Y = str;
    }

    public void l(String str) {
        this.ag = str;
    }

    public void m(String str) {
        this.ah = str;
    }

    public void n(String str) {
        this.f8526a = str;
    }

    public void o(String str) {
        this.ao = str;
    }

    public void p(List<String> list) {
        this.af = list;
    }

    private static int a(ab.h hVar) {
        if (hVar != null) {
            int i = AnonymousClass2.j[hVar.ordinal()];
            if (i == 1) {
                return 1;
            }
            if (i == 2) {
                return 2;
            }
        }
        return 0;
    }

    public void c(int i) {
        this.E = i;
    }

    public void d(int i) {
        this.N = i;
    }

    public void e(String str) {
        this.t = str;
    }

    public void f(List<String> list) {
        this.G = list;
    }

    public void g(List<String> list) {
        this.H = list;
    }

    public void h(List<String> list) {
        this.I = list;
    }

    public void i(List<String> list) {
        this.J = list;
    }

    public void j(List<String> list) {
        this.K = list;
    }

    public void k(List<String> list) {
        this.L = list;
    }

    public void l(List<String> list) {
        this.M = list;
    }

    public void m(List<MaterialFileData> list) {
        this.Q = list;
    }

    public void n(List<String> list) {
        this.ad = list;
    }

    public void o(List<String> list) {
        this.ae = list;
    }

    public static int a(ab.i iVar) {
        if (iVar != null) {
            switch (AnonymousClass2.i[iVar.ordinal()]) {
                case 1:
                    return 1;
                case 2:
                    return 2;
                case 3:
                    return 3;
                case 4:
                    return 4;
                case 5:
                    return 5;
                case 6:
                    return 6;
                case 7:
                    return 7;
                case 8:
                    return 8;
            }
        }
        return 0;
    }

    public void b(int i) {
        this.z = i;
    }

    public void c(String str) {
        this.n = str;
    }

    public void d(String str) {
        this.r = str;
    }

    public void e(List<String> list) {
        this.w = list;
    }

    public void f(boolean z) {
        this.ab = z;
    }

    public void g(boolean z) {
        this.am = z;
    }

    public void h(boolean z) {
        this.b = z;
    }

    public void i(boolean z) {
        this.e = z;
    }

    public void j(boolean z) {
        this.f = z;
    }

    public void k(boolean z) {
        this.an = z;
    }

    private static int a(ab.n nVar) {
        int i;
        return (nVar == null || (i = AnonymousClass2.g[nVar.ordinal()]) == 1 || i != 2) ? 0 : 1;
    }

    public void b(long j) {
        this.D = j;
    }

    public void c(List<String> list) {
        this.u = list;
    }

    public void d(List<String> list) {
        this.v = list;
    }

    public void e(boolean z) {
        this.Z = z;
    }

    private static int a(ab.o oVar) {
        int i;
        return (oVar == null || (i = AnonymousClass2.f[oVar.ordinal()]) == 1 || i != 2) ? 0 : 1;
    }

    public void b(String str) {
        this.m = str;
    }

    public void c(boolean z) {
        this.P = z;
    }

    public void d(boolean z) {
        this.W = z;
    }

    private static int a(ab.p pVar) {
        int i;
        if (pVar == null || (i = AnonymousClass2.d[pVar.ordinal()]) == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    public void b(List<MaterialFileData> list) {
        this.o = list;
    }

    private int a(u uVar) {
        return (uVar == null || AnonymousClass2.k[uVar.ordinal()] != 1) ? 1 : 0;
    }

    public void b(boolean z) {
        this.A = z;
    }

    private AppDownloadData a(g gVar) {
        if (gVar == null) {
            return null;
        }
        AppDownloadData appDownloadData = new AppDownloadData();
        String str = gVar.d;
        if (str == null) {
            str = "";
        }
        appDownloadData.a(str);
        String str2 = gVar.f;
        if (str2 == null) {
            str2 = "";
        }
        appDownloadData.c(str2);
        String str3 = gVar.g;
        if (str3 == null) {
            str3 = "";
        }
        appDownloadData.d(str3);
        String str4 = gVar.e;
        appDownloadData.b(str4 != null ? str4 : "");
        return appDownloadData;
    }

    public void a(int i) {
        this.k = i;
    }

    public void a(long j) {
        this.s = j;
    }

    public void a(AppDownloadData appDownloadData) {
        this.ac = appDownloadData;
    }

    public void a(FloatLayerData floatLayerData) {
        this.aj = floatLayerData;
    }

    public void a(String str) {
        this.j = str;
    }

    public void a(List<MaterialFileData> list) {
        this.l = list;
    }

    public void a(boolean z) {
        this.q = z;
    }

    public boolean a() {
        return this.ap;
    }
}
