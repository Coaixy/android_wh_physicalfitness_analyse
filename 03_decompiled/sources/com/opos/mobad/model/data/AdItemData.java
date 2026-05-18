package com.opos.mobad.model.data;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.opos.cmn.an.b.b;
import com.opos.mobad.b.a.b;
import com.opos.mobad.b.a.f;
import com.opos.mobad.b.a.i;
import com.opos.mobad.b.a.s;
import com.opos.mobad.b.a.x;
import com.opos.mobad.j.b.c;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AdItemData extends a implements Parcelable {
    private boolean A;
    private boolean B;
    private int C;
    private ActivatingData D;
    private int E;
    private boolean F;
    private String G;
    private String H;
    private int I;
    private volatile boolean J;
    private volatile boolean K;
    private long L;
    private AppPrivacyData M;
    private CustomInfoData N;
    private int O;
    private String P;
    private int Q;
    private int R;
    private String S;
    private String T;
    private String U;
    private String V;
    private int W;
    private String X;
    private long Y;
    private InteractionSensorData Z;
    private FeedbackData aa;
    private MaterialFileData ab;
    private MaterialFileData ac;
    private boolean ad;
    private String ae;
    List<MaterialData> d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private boolean l;
    private int m;
    private MaterialFileData n;
    private int o;
    private String p;
    private long q;
    private boolean r;
    private int s;
    private int t;
    private int u;
    private int v;
    private long w;
    private boolean x;
    private int y;
    private String z;

    /* renamed from: a, reason: collision with root package name */
    public static final String f8514a = b.a("b3Bwb19hZHg=");
    public static final String b = b.a("b3Bwb19mZWVk");
    public static final String c = b.a("b3Bwb19jcGQ=");
    public static final Parcelable.Creator<AdItemData> CREATOR = new Parcelable.Creator<AdItemData>() { // from class: com.opos.mobad.model.data.AdItemData.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AdItemData createFromParcel(Parcel parcel) {
            if (parcel == null) {
                return null;
            }
            AdItemData adItemData = new AdItemData();
            adItemData.a(parcel.readString());
            adItemData.b(parcel.readString());
            adItemData.c(parcel.readString());
            adItemData.d(parcel.readString());
            adItemData.e(parcel.readString());
            adItemData.f(parcel.readString());
            adItemData.g(parcel.readString());
            adItemData.a(parcel.createTypedArrayList(MaterialData.CREATOR));
            adItemData.a(parcel.readByte() != 0);
            adItemData.a(parcel.readInt());
            adItemData.a((MaterialFileData) parcel.readParcelable(MaterialFileData.class.getClassLoader()));
            adItemData.b(parcel.readInt());
            adItemData.h(parcel.readString());
            adItemData.a(parcel.readLong());
            adItemData.b(parcel.readByte() != 0);
            adItemData.c(parcel.readInt());
            adItemData.d(parcel.readInt());
            adItemData.e(parcel.readInt());
            adItemData.f(parcel.readInt());
            adItemData.b(parcel.readLong());
            adItemData.c(parcel.readByte() != 0);
            adItemData.g(parcel.readInt());
            adItemData.i(parcel.readString());
            adItemData.f(parcel.readByte() != 0);
            adItemData.i(parcel.readInt());
            adItemData.j(parcel.readInt());
            adItemData.a((ActivatingData) parcel.readParcelable(ActivatingData.class.getClassLoader()));
            adItemData.k(parcel.readString());
            adItemData.H = parcel.readString();
            adItemData.I = parcel.readInt();
            adItemData.g(parcel.readByte() != 0);
            adItemData.h(parcel.readByte() != 0);
            adItemData.L = parcel.readLong();
            adItemData.a((AppPrivacyData) parcel.readParcelable(AppPrivacyData.class.getClassLoader()));
            adItemData.N = (CustomInfoData) parcel.readParcelable(CustomInfoData.class.getClassLoader());
            adItemData.O = parcel.readInt();
            adItemData.P = parcel.readString();
            adItemData.Q = parcel.readInt();
            adItemData.S = parcel.readString();
            adItemData.R = parcel.readInt();
            adItemData.T = parcel.readString();
            adItemData.U = parcel.readString();
            adItemData.V = parcel.readString();
            adItemData.h(parcel.readInt());
            adItemData.X = parcel.readString();
            adItemData.Y = parcel.readLong();
            adItemData.Z = (InteractionSensorData) parcel.readParcelable(InteractionSensorData.class.getClassLoader());
            adItemData.aa = (FeedbackData) parcel.readParcelable(FeedbackData.class.getClassLoader());
            adItemData.b((MaterialFileData) parcel.readParcelable(MaterialFileData.class.getClassLoader()));
            adItemData.c((MaterialFileData) parcel.readParcelable(MaterialFileData.class.getClassLoader()));
            adItemData.e(parcel.readByte() != 0);
            adItemData.j(parcel.readString());
            return adItemData;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AdItemData[] newArray(int i) {
            return new AdItemData[i];
        }
    };

    /* renamed from: com.opos.mobad.model.data.AdItemData$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8515a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;
        static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[b.EnumC0914b.values().length];
            d = iArr;
            try {
                iArr[b.EnumC0914b.LINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[b.EnumC0914b.APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                d[b.EnumC0914b.INSTANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                d[b.EnumC0914b.BRAND_TOPIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                d[b.EnumC0914b.THIRD_PARTY_APP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                d[b.EnumC0914b.LINK_APP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                d[b.EnumC0914b.WECHAT_APPLET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                d[b.EnumC0914b.LIVE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                d[b.EnumC0914b.WECHAT_NATIVE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr2 = new int[b.d.values().length];
            c = iArr2;
            try {
                iArr2[b.d.PLAY_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                c[b.d.PLAY_STREAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            int[] iArr3 = new int[b.g.values().length];
            b = iArr3;
            try {
                iArr3[b.g.TOP_RIGHT_CORNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                b[b.g.MIDDLE_RIGHT_CORNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                b[b.g.BOTTOM_RIGHT_CORNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            int[] iArr4 = new int[b.c.values().length];
            f8515a = iArr4;
            try {
                iArr4[b.c.SENSOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f8515a[b.c.HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f8515a[b.c.VERTICAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private AdItemData() {
        this.z = "广告";
        this.A = false;
        this.B = false;
        this.F = false;
        this.J = false;
        this.K = false;
        this.ad = false;
        this.ae = "";
    }

    private static int a(b.EnumC0914b enumC0914b) {
        if (enumC0914b != null) {
            switch (AnonymousClass2.d[enumC0914b.ordinal()]) {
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
                case 9:
                    return 9;
            }
        }
        return 0;
    }

    public boolean A() {
        return (this.y & 8) == 8;
    }

    public boolean B() {
        return (this.y & 16) == 16;
    }

    public boolean C() {
        return (this.y & 32) == 32;
    }

    public boolean D() {
        return this.y == 0;
    }

    public String E() {
        return this.z;
    }

    public int F() {
        return this.W;
    }

    public boolean G() {
        return this.A;
    }

    public String H() {
        return this.ae;
    }

    public boolean I() {
        return this.B;
    }

    public int J() {
        return this.C;
    }

    public int K() {
        return this.E;
    }

    public ActivatingData L() {
        return this.D;
    }

    public void M() {
        this.F = true;
    }

    public boolean N() {
        return this.F;
    }

    public String O() {
        return this.G;
    }

    public int P() {
        return this.I;
    }

    public boolean Q() {
        return this.J;
    }

    public boolean R() {
        return this.K;
    }

    public long S() {
        return this.L;
    }

    public AppPrivacyData T() {
        return this.M;
    }

    public String U() {
        FeedbackData feedbackData = this.aa;
        if (feedbackData == null || feedbackData.a() == null || this.aa.a().isEmpty()) {
            return null;
        }
        for (String str : this.aa.a()) {
            if (str != null && !str.isEmpty()) {
                return str;
            }
        }
        return null;
    }

    public int V() {
        CustomInfoData customInfoData = this.N;
        return customInfoData != null ? customInfoData.b() : c.b();
    }

    public int W() {
        CustomInfoData customInfoData = this.N;
        if (customInfoData != null) {
            return customInfoData.c();
        }
        return 0;
    }

    public int X() {
        CustomInfoData customInfoData = this.N;
        if (customInfoData != null) {
            return customInfoData.d();
        }
        return 3000;
    }

    public int Y() {
        CustomInfoData customInfoData = this.N;
        if (customInfoData != null) {
            return customInfoData.e();
        }
        return 2000;
    }

    public int Z() {
        return this.O;
    }

    public String aa() {
        return this.P;
    }

    public int ab() {
        return this.Q;
    }

    public int ac() {
        return this.R;
    }

    public String ad() {
        return this.S;
    }

    public String ae() {
        return this.T;
    }

    public String af() {
        return this.U;
    }

    public String ag() {
        return this.V;
    }

    public String ah() {
        return this.X;
    }

    public long ai() {
        return this.Y;
    }

    public InteractionSensorData aj() {
        return this.Z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.h;
    }

    public String f() {
        return this.i;
    }

    public String g() {
        return this.j;
    }

    public String h() {
        return this.k;
    }

    public List<MaterialData> i() {
        return this.d;
    }

    public void j(int i) {
        this.E = i;
    }

    public int k() {
        return this.m;
    }

    public MaterialFileData l() {
        return this.n;
    }

    public MaterialFileData m() {
        return this.ab;
    }

    public MaterialFileData n() {
        return this.ac;
    }

    public int o() {
        return this.o;
    }

    public String p() {
        return this.p;
    }

    public long q() {
        return this.q;
    }

    public int r() {
        return this.s;
    }

    public int s() {
        return this.t;
    }

    public int t() {
        return this.v;
    }

    public String toString() {
        return "AdItemData{adSource='" + this.e + ", respId='" + this.f + ", adId='" + this.i + ", posId='" + this.j + ", planId='" + this.k + ", materialDataList=" + this.d + ", showLogo=" + this.l + ", closeBnStyle=" + this.m + ", logoFile=" + this.n + ", refreshTime=" + this.o + ", ext='" + this.p + ", countdown=" + this.q + ", showSkipBn=" + this.r + ", showInterval=" + this.s + ", clickInterval=" + this.t + ", reqInterval=" + this.u + ", playMode=" + this.v + ", expTime=" + this.w + ", playRemindAtCellular=" + this.x + ", rewardScene=" + this.y + ", logoText='" + this.z + ", hasReward='" + this.A + ", isFallback=" + this.ad + ", errorReqId=" + this.ae + ", playVideoInSilence='" + this.B + ", splashSkipBtPosition='" + this.C + ", videoOrientation='" + this.E + ", activatingData='" + this.D + ", isDownloaderStartReport=" + this.J + ", isDownloaderCompleteReport=" + this.K + ", appPrivacyData=" + this.M + ", customInfo= " + this.N + ", posType= " + this.O + ", ageGrading= " + this.P + ", bidIds= " + this.T + ", clkScore= " + this.U + ", contentType= " + this.W + ", wechatExtInfo= " + this.X + ", dspId= " + this.Y + ", interactionSensorData= " + this.Z + ", feedbackData= " + this.aa + ", darkLogoFile=" + this.ab + ", surfaceLogoFile=" + this.ac + '}';
    }

    public long u() {
        return this.w;
    }

    public boolean v() {
        return this.x;
    }

    public int w() {
        return this.y;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeTypedList(this.d);
        parcel.writeByte(this.l ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.m);
        parcel.writeParcelable(this.n, i);
        parcel.writeInt(this.o);
        parcel.writeString(this.p);
        parcel.writeLong(this.q);
        parcel.writeByte(this.r ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.s);
        parcel.writeInt(this.t);
        parcel.writeInt(this.u);
        parcel.writeInt(this.v);
        parcel.writeLong(this.w);
        parcel.writeByte(this.x ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.y);
        parcel.writeString(this.z);
        parcel.writeByte(this.B ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.C);
        parcel.writeInt(this.E);
        parcel.writeParcelable(this.D, i);
        parcel.writeString(this.G);
        parcel.writeString(this.H);
        parcel.writeInt(this.I);
        parcel.writeByte(this.J ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.K ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.L);
        parcel.writeParcelable(this.M, i);
        parcel.writeParcelable(this.N, i);
        parcel.writeInt(this.O);
        parcel.writeString(this.P);
        parcel.writeInt(this.Q);
        parcel.writeString(this.S);
        parcel.writeInt(this.R);
        parcel.writeString(this.T);
        parcel.writeString(this.U);
        parcel.writeString(this.V);
        parcel.writeInt(this.W);
        parcel.writeString(this.X);
        parcel.writeLong(this.Y);
        parcel.writeParcelable(this.Z, i);
        parcel.writeParcelable(this.aa, i);
        parcel.writeParcelable(this.ab, i);
        parcel.writeParcelable(this.ac, i);
        parcel.writeByte(this.ad ? (byte) 1 : (byte) 0);
        parcel.writeString(this.ae);
    }

    public boolean x() {
        return (this.y & 1) == 1;
    }

    public boolean y() {
        return (this.y & 2) == 2;
    }

    public boolean z() {
        return (this.y & 4) == 4;
    }

    public AdItemData(com.opos.mobad.b.a.b bVar, List<MaterialData> list, MaterialFileData materialFileData, InstantData instantData, long j, String str, String str2, CustomInfoData customInfoData, int i, String str3, String str4, String str5, String str6) {
        this.z = "广告";
        this.A = false;
        this.B = false;
        this.F = false;
        this.J = false;
        this.K = false;
        this.ad = false;
        this.ae = "";
        String str7 = bVar.A;
        this.i = str7 == null ? "" : str7;
        String str8 = bVar.B;
        this.j = str8 == null ? "" : str8;
        String str9 = bVar.C;
        this.k = str9 == null ? "" : str9;
        String str10 = bVar.I;
        this.p = str10 == null ? "" : str10;
        String str11 = bVar.U;
        this.e = str11 == null ? "" : str11;
        this.d = list;
        Integer num = bVar.F;
        this.m = (num == null ? com.opos.mobad.b.a.b.e : num).intValue();
        this.n = materialFileData;
        Boolean bool = bVar.E;
        this.l = (bool == null ? com.opos.mobad.b.a.b.d : bool).booleanValue();
        Integer num2 = bVar.H;
        this.o = (num2 == null ? com.opos.mobad.b.a.b.f : num2).intValue();
        Long l = bVar.J;
        this.q = (l == null ? com.opos.mobad.b.a.b.g : l).longValue();
        Boolean bool2 = bVar.K;
        this.r = (bool2 == null ? com.opos.mobad.b.a.b.h : bool2).booleanValue();
        Integer num3 = bVar.L;
        this.s = (num3 == null ? com.opos.mobad.b.a.b.i : num3).intValue();
        Integer num4 = bVar.M;
        this.t = (num4 == null ? com.opos.mobad.b.a.b.j : num4).intValue();
        Integer num5 = bVar.O;
        this.u = (num5 == null ? com.opos.mobad.b.a.b.l : num5).intValue();
        b.d dVar = bVar.P;
        this.v = a(dVar == null ? com.opos.mobad.b.a.b.m : dVar);
        Boolean bool3 = bVar.Q;
        this.x = (bool3 == null ? com.opos.mobad.b.a.b.n : bool3).booleanValue();
        Integer num6 = bVar.ac;
        this.y = (num6 == null ? com.opos.mobad.b.a.b.u : num6).intValue();
        String str12 = bVar.S;
        if (str12 != null) {
            this.z = str12;
        }
        Boolean bool4 = bVar.V;
        this.B = (bool4 == null ? com.opos.mobad.b.a.b.q : bool4).booleanValue();
        b.g gVar = bVar.W;
        this.C = a(gVar == null ? com.opos.mobad.b.a.b.r : gVar);
        this.E = a(bVar.Y);
        if (instantData != null) {
            this.g = instantData.f8523a;
            this.h = instantData.b;
        }
        this.w = j;
        this.f = str == null ? "" : str;
        String str13 = bVar.Z;
        this.G = str13 == null ? "" : str13;
        this.H = str2;
        Integer num7 = bVar.aa;
        this.I = (num7 == null ? com.opos.mobad.b.a.b.t : num7).intValue();
        a(bVar.X);
        this.L = SystemClock.elapsedRealtime();
        this.M = a(bVar);
        this.N = customInfoData;
        this.O = i;
        this.P = str3;
        Integer num8 = bVar.ad;
        this.Q = (num8 == null ? com.opos.mobad.b.a.b.v : num8).intValue();
        Integer num9 = bVar.ae;
        this.R = (num9 == null ? com.opos.mobad.b.a.b.w : num9).intValue();
        this.S = str4;
        String str14 = bVar.af;
        this.T = str14 == null ? "" : str14;
        this.U = str5;
        b.EnumC0914b enumC0914b = bVar.ag;
        this.W = a(enumC0914b == null ? com.opos.mobad.b.a.b.x : enumC0914b);
        String str15 = bVar.ah;
        this.X = str15 != null ? str15 : "";
        Long l2 = bVar.ak;
        this.Y = (l2 == null ? com.opos.mobad.b.a.b.y : l2).longValue();
        this.Z = a(bVar.al);
        this.aa = b(bVar.am);
    }

    private static int a(b.c cVar) {
        int i;
        if (cVar == null || (i = AnonymousClass2.f8515a[cVar.ordinal()]) == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    public String d() {
        return this.g;
    }

    public void h(int i) {
        this.W = i;
    }

    public void i(int i) {
        this.C = i;
    }

    public void j(String str) {
        this.ae = str;
    }

    public void k(String str) {
        this.G = str;
    }

    private static int a(b.d dVar) {
        if (dVar != null) {
            int i = AnonymousClass2.c[dVar.ordinal()];
            if (i == 1) {
                return 1;
            }
            if (i == 2) {
                return 2;
            }
        }
        return 0;
    }

    public FeedbackData b(List<s> list) {
        FeedbackData feedbackData = new FeedbackData();
        if (list == null || list.isEmpty()) {
            feedbackData.a(s.d.intValue(), "");
        } else {
            for (s sVar : list) {
                Integer num = sVar.e;
                if (num == null) {
                    num = s.d;
                }
                int intValue = num.intValue();
                String str = sVar.f;
                if (str == null) {
                    str = "";
                }
                feedbackData.a(intValue, str);
            }
        }
        return feedbackData;
    }

    public String c() {
        return this.f;
    }

    public void e(int i) {
        this.u = i;
    }

    public void f(int i) {
        this.v = i;
    }

    public void g(int i) {
        this.y = i;
    }

    public void h(String str) {
        this.p = str;
    }

    public void i(String str) {
        if (com.opos.cmn.an.d.a.a(str)) {
            return;
        }
        this.z = str;
    }

    public boolean j() {
        return this.l;
    }

    private static int a(b.g gVar) {
        int i;
        if (gVar == null || (i = AnonymousClass2.b[gVar.ordinal()]) == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    public String b() {
        return this.e;
    }

    public void d(int i) {
        this.t = i;
    }

    public void e(String str) {
        this.i = str;
    }

    public void f(String str) {
        this.j = str;
    }

    public void g(String str) {
        this.k = str;
    }

    public void h(boolean z) {
        this.K = z;
    }

    public void c(int i) {
        this.s = i;
    }

    public void d(String str) {
        this.h = str;
    }

    public void e(boolean z) {
        this.ad = z;
    }

    public void f(boolean z) {
        this.B = z;
    }

    public void g(boolean z) {
        this.J = z;
    }

    private AppPrivacyData a(com.opos.mobad.b.a.b bVar) {
        i iVar = bVar.ab;
        if (iVar == null || TextUtils.isEmpty(iVar.e) || TextUtils.isEmpty(iVar.d) || TextUtils.isEmpty(iVar.g) || TextUtils.isEmpty(iVar.f) || TextUtils.isEmpty(iVar.h)) {
            return null;
        }
        List<MaterialData> list = this.d;
        return new AppPrivacyData(iVar.d, iVar.e, iVar.g, iVar.f, (list == null || list.get(0) == null) ? "" : this.d.get(0).f(), iVar.h);
    }

    public void b(int i) {
        this.o = i;
    }

    public void c(MaterialFileData materialFileData) {
        this.ac = materialFileData;
    }

    public void d(boolean z) {
        this.A = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j) {
        this.w = j;
    }

    public void c(String str) {
        this.g = str;
    }

    public void b(MaterialFileData materialFileData) {
        this.ab = materialFileData;
    }

    public void c(boolean z) {
        this.x = z;
    }

    private InteractionSensorData a(x xVar) {
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Boolean bool;
        Integer num5;
        Integer num6;
        if (xVar == null || (num = xVar.q) == null) {
            num = x.d;
        }
        int intValue = num.intValue();
        if (xVar == null || (num2 = xVar.r) == null) {
            num2 = x.e;
        }
        int intValue2 = num2.intValue();
        if (xVar == null || (num3 = xVar.s) == null) {
            num3 = x.f;
        }
        int intValue3 = num3.intValue();
        if (xVar == null || (num4 = xVar.t) == null) {
            num4 = x.g;
        }
        int intValue4 = num4.intValue();
        if (xVar == null || (bool = xVar.u) == null) {
            bool = x.h;
        }
        boolean booleanValue = bool.booleanValue();
        if (xVar == null || (num5 = xVar.v) == null) {
            num5 = x.i;
        }
        int intValue5 = num5.intValue();
        if (xVar == null || (num6 = xVar.w) == null) {
            num6 = x.j;
        }
        return new InteractionSensorData(intValue, intValue2, intValue3, intValue4, booleanValue, intValue5, num6.intValue());
    }

    public void b(String str) {
        this.f = str;
    }

    public void b(boolean z) {
        this.r = z;
    }

    public String a() {
        return this.H;
    }

    public void a(int i) {
        this.m = i;
    }

    public void a(long j) {
        this.q = j;
    }

    private void a(com.opos.mobad.b.a.a aVar) {
        ArrayList arrayList;
        if (aVar == null) {
            return;
        }
        if (aVar.g == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (f fVar : aVar.g) {
                arrayList.add(new ApkSignerData(fVar.d, fVar.e, fVar.f));
            }
        }
        this.D = new ActivatingData(aVar.e, aVar.f, arrayList, aVar.h.intValue());
    }

    public void a(ActivatingData activatingData) {
        this.D = activatingData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AppPrivacyData appPrivacyData) {
        this.M = appPrivacyData;
    }

    public void a(MaterialFileData materialFileData) {
        this.n = materialFileData;
    }

    public void a(String str) {
        this.e = str;
    }

    public void a(List<MaterialData> list) {
        this.d = list;
    }

    public void a(boolean z) {
        this.l = z;
    }
}
