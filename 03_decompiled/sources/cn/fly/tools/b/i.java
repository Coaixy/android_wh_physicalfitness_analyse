package cn.fly.tools.b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.location.Location;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import cn.fly.commons.CSCenter;
import cn.fly.commons.aa;
import cn.fly.commons.ab;
import cn.fly.commons.n;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FileUtils;
import cn.fly.tools.utils.FlyPersistence;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.yfanads.android.model.YFAdError;
import com.yfanads.android.utils.YFAdsConst;
import java.io.File;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class i implements cn.fly.tools.b.a {
    private Context d;
    private b e;
    private volatile Set<String> f = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<String, Object> f1393a = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Integer> b = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Long> c = new ConcurrentHashMap<>();

    public static abstract class a<T> {
        public T g;

        public a(T t) {
            this.g = t;
        }

        public long a(T t) {
            return 0L;
        }

        public abstract T b() throws Throwable;
    }

    public i(Context context) {
        this.d = context;
        this.e = b.a(context);
        cn.fly.tools.utils.g.a();
        FlyLog.getInstance().d("[DH] nml imp loaded", new Object[0]);
    }

    private void h(String str) {
    }

    @Override // cn.fly.tools.b.a
    public String A() {
        return (String) b("ole", new a<String>(null) { // from class: cn.fly.tools.b.i.15
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.h();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String B() {
        return (String) b("ocy", new a<String>(null) { // from class: cn.fly.tools.b.i.16
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.j();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, Object> C() {
        return (HashMap) b("cio0", new a<HashMap<String, Object>>(null) { // from class: cn.fly.tools.b.i.17
            @Override // cn.fly.tools.b.i.a
            public long a(HashMap<String, Object> hashMap) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, Object> b() throws Throwable {
                return i.this.e.A();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String D() {
        return (String) b("gabis", new a<String>(null) { // from class: cn.fly.tools.b.i.18
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.ax();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<ArrayList<String>> E() {
        return (ArrayList) b("tdio", new a<ArrayList<ArrayList<String>>>(null) { // from class: cn.fly.tools.b.i.19
            @Override // cn.fly.tools.b.i.a
            public long a(ArrayList<ArrayList<String>> arrayList) {
                return 86400000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ArrayList<ArrayList<String>> b() throws Throwable {
                return i.this.e.B();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String F() {
        return (String) b("qkl", new a<String>(null) { // from class: cn.fly.tools.b.i.20
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return "0".equals(str) ? 86400000L : 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.C();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, HashMap<String, Long>> G() {
        return (HashMap) b("siio", new a<HashMap<String, HashMap<String, Long>>>(null) { // from class: cn.fly.tools.b.i.21
            @Override // cn.fly.tools.b.i.a
            public long a(HashMap<String, HashMap<String, Long>> hashMap) {
                return 86400000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, HashMap<String, Long>> b() throws Throwable {
                return i.this.e.D();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, Long> H() {
        return (HashMap) b("meio", new a<HashMap<String, Long>>(null) { // from class: cn.fly.tools.b.i.22
            @Override // cn.fly.tools.b.i.a
            public long a(HashMap<String, Long> hashMap) {
                return com.igexin.push.config.c.g;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, Long> b() throws Throwable {
                return i.this.e.E();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String I() {
        return (String) b("ale", new a<String>(null) { // from class: cn.fly.tools.b.i.24
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 600000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.i();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String J() {
        return (String) b("sse", new a<String>(null) { // from class: cn.fly.tools.b.i.25
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.k();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String K() {
        return n(false);
    }

    @Override // cn.fly.tools.b.a
    public String L() {
        String lowerCase = i(false).toLowerCase();
        return (TextUtils.isEmpty(lowerCase) || n.a("004cGbi2cd").equals(lowerCase)) ? n.a("004c2biKcd") : lowerCase.startsWith(n.a("004Mdebgcdbg")) ? n.a("004Qdebgcdbg") : lowerCase.startsWith(n.a("0025fgch")) ? n.a("002Sfgch") : lowerCase.startsWith(n.a("002Dfjch")) ? n.a("002Rfjch") : lowerCase.startsWith(n.a("002,hdch")) ? n.a("0022hdch") : lowerCase.startsWith(n.a("0027fcch")) ? n.a("002Rfcch") : lowerCase.startsWith(n.a("009:dd,e:beKdgEbibi'gf")) ? n.a("009_dd6e@be5dg<bibiBgf") : lowerCase;
    }

    @Override // cn.fly.tools.b.a
    public int M() {
        return o(true);
    }

    @Override // cn.fly.tools.b.a
    public int N() {
        return o(cn.fly.commons.e.i());
    }

    @Override // cn.fly.tools.b.a
    public String O() {
        return (String) b("tize", new a<String>(null) { // from class: cn.fly.tools.b.i.28
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.P();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String P() {
        return (String) b("flvr", new a<String>(null) { // from class: cn.fly.tools.b.i.29
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.Q();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String Q() {
        return (String) b("babd", new a<String>(null) { // from class: cn.fly.tools.b.i.30
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.R();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String R() {
        return (String) b("bfsp", new a<String>(null) { // from class: cn.fly.tools.b.i.31
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.S();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String S() {
        return (String) b("bopm", new a<String>(null) { // from class: cn.fly.tools.b.i.32
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.T();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String T() {
        return p(true);
    }

    @Override // cn.fly.tools.b.a
    public String U() {
        return p(cn.fly.commons.e.i());
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<HashMap<String, String>> V() {
        return q(false);
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<HashMap<String, String>> W() {
        ArrayList<HashMap<String, String>> a2;
        synchronized ("gsl") {
            a2 = this.e.a(q(false), 2);
        }
        return a2;
    }

    @Override // cn.fly.tools.b.a
    public String X() {
        return (String) b("deky", new a<String>(null) { // from class: cn.fly.tools.b.i.35
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.b(false);
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String Y() {
        return (String) b("scph", new a<String>(null) { // from class: cn.fly.tools.b.i.36
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.s();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String Z() {
        return this.e.b(aa());
    }

    @Override // cn.fly.tools.b.a
    public int aA() {
        return ((Integer) b("hmpmst", new a<Integer>(-1) { // from class: cn.fly.tools.b.i.59
            @Override // cn.fly.tools.b.i.a
            public long a(Integer num) {
                return com.igexin.push.config.c.g;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer b() throws Throwable {
                return Integer.valueOf(i.this.e.am());
            }
        })).intValue();
    }

    @Override // cn.fly.tools.b.a
    public int aB() {
        return ((Integer) b("hmepmst", new a<Integer>(-1) { // from class: cn.fly.tools.b.i.60
            @Override // cn.fly.tools.b.i.a
            public long a(Integer num) {
                return com.igexin.push.config.c.g;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer b() throws Throwable {
                return Integer.valueOf(i.this.e.ap());
            }
        })).intValue();
    }

    @Override // cn.fly.tools.b.a
    public String aC() {
        return (String) b("gtinnerlangmt", new a<String>(null) { // from class: cn.fly.tools.b.i.61
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 86400000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.ar();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public int aD() {
        return ((Integer) b("gtgramgendt", new a<Integer>(0) { // from class: cn.fly.tools.b.i.62
            @Override // cn.fly.tools.b.i.a
            public long a(Integer num) {
                return 86400000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer b() throws Throwable {
                return Integer.valueOf(i.this.e.as());
            }
        })).intValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean aE() {
        return ((Boolean) a("debbing", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.63
            @Override // cn.fly.tools.b.i.a
            public long a(Boolean bool) {
                return 60000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean b() throws Throwable {
                return Boolean.valueOf(i.this.e.av());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<HashMap<String, Object>> aF() {
        return (ArrayList) b("gteacifo", new a<ArrayList<HashMap<String, Object>>>(null) { // from class: cn.fly.tools.b.i.65
            @Override // cn.fly.tools.b.i.a
            public long a(ArrayList<HashMap<String, Object>> arrayList) {
                return com.igexin.push.config.c.g;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ArrayList<HashMap<String, Object>> b() throws Throwable {
                return i.this.e.au();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public boolean aG() {
        return ((Boolean) a("gpsavlbmt", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.69
            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean b() throws Throwable {
                return Boolean.valueOf(i.this.e.aw());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean aH() {
        return ((Boolean) a("isaut", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.70
            @Override // cn.fly.tools.b.i.a
            public long a(Boolean bool) {
                return 600000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean b() throws Throwable {
                return Boolean.valueOf(i.this.e.ad());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String aI() {
        return (String) b("gtscrpch", new a<String>(null) { // from class: cn.fly.tools.b.i.71
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.an();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String aa() {
        return (String) b("pne", new a<String>(null) { // from class: cn.fly.tools.b.i.37
            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.n();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String ab() {
        return this.e.o();
    }

    @Override // cn.fly.tools.b.a
    public int ac() {
        return this.e.p();
    }

    @Override // cn.fly.tools.b.a
    public String ad() {
        return this.e.q();
    }

    @Override // cn.fly.tools.b.a
    public boolean ae() {
        return ((Boolean) a("imp", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.38
            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean b() throws Throwable {
                return Boolean.valueOf(i.this.e.W());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String af() {
        return (String) a("cpne", new a<String>(null) { // from class: cn.fly.tools.b.i.39
            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.X();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public boolean ag() {
        return aa.a();
    }

    @Override // cn.fly.tools.b.a
    public Context ah() {
        return (Context) a("galct", new a<Context>(null) { // from class: cn.fly.tools.b.i.40
            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Context b() throws Throwable {
                if (i.this.d != null) {
                    return i.this.d;
                }
                Context w = b.w();
                if (w != null) {
                    i.this.d = w;
                }
                return w;
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String ai() {
        return this.e.d();
    }

    @Override // cn.fly.tools.b.a
    public String aj() {
        return this.e.e();
    }

    @Override // cn.fly.tools.b.a
    public long ak() {
        return this.e.Y();
    }

    @Override // cn.fly.tools.b.a
    public String al() {
        return (String) b("dvcnm", new a<String>(null) { // from class: cn.fly.tools.b.i.42
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.Z();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String am() {
        return (String) b("cgrp", new a<String>(null) { // from class: cn.fly.tools.b.i.43
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.aa();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String an() {
        return (String) b("cinfo", new a<String>(null) { // from class: cn.fly.tools.b.i.44
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.ab();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String ao() {
        if (!CSCenter.getInstance().isOaidEnable()) {
            return CSCenter.getInstance().getOaid();
        }
        String str = null;
        if (cn.fly.commons.e.a()) {
            return (String) b("odmt", new a<String>(str) { // from class: cn.fly.tools.b.i.46
                @Override // cn.fly.tools.b.i.a
                public long a(String str2) {
                    return TextUtils.isEmpty(str2) ? -1L : 604800000L;
                }

                @Override // cn.fly.tools.b.i.a
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public String b() throws Throwable {
                    return i.this.e.ac();
                }
            });
        }
        return null;
    }

    @Override // cn.fly.tools.b.a
    public String ap() {
        String ao = c.a(this.d).d().ao();
        if (!TextUtils.isEmpty(ao)) {
            try {
                return Base64.encodeToString(Data.AES128Encode(Data.MD5(DH.SyncMtd.getManufacturerForFly()), ao), 2);
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return ao;
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, Object> aq() {
        return (HashMap) b("alldmt", new a<HashMap<String, Object>>(null) { // from class: cn.fly.tools.b.i.47
            @Override // cn.fly.tools.b.i.a
            public long a(HashMap<String, Object> hashMap) {
                return 86400000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, Object> b() throws Throwable {
                return i.this.e.ae();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public ApplicationInfo ar() {
        final boolean a2 = cn.fly.tools.c.a(YFAdError.ERROR_OVER_NUM, this.d.getPackageName());
        return (ApplicationInfo) b("gtaif", new a<ApplicationInfo>(null) { // from class: cn.fly.tools.b.i.48
            @Override // cn.fly.tools.b.i.a
            public long a(ApplicationInfo applicationInfo) {
                return a2 ? 0L : 86400000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ApplicationInfo b() throws Throwable {
                return e.a(i.this.d).d();
            }
        }, a(a2, "gtaif", aa()));
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<HashMap<String, Object>> as() {
        return (ArrayList) b("gtwflok", new a<ArrayList<HashMap<String, Object>>>(null) { // from class: cn.fly.tools.b.i.49
            @Override // cn.fly.tools.b.i.a
            public long a(ArrayList<HashMap<String, Object>> arrayList) {
                return com.igexin.push.config.c.g;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ArrayList<HashMap<String, Object>> b() throws Throwable {
                Boolean bool;
                if (!cn.fly.commons.e.d() || !i.this.e(n.a("036bc]babhbibgbabj]hd_bhbdbgdgdgbgbiPcTbjcbdidbcegbegbfedcceaccbfcjdadbdaeg")) || !i.this.e(n.a("036bcObabhbibgbabj+hd@bhbdbgdgdgbgbiBcLbjdbcbcbegcjcjbfedcceaccbfcjdadbdaeg"))) {
                    return null;
                }
                LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                i.this.e.a((BlockingQueue<Boolean>) linkedBlockingQueue);
                i.this.e.z();
                try {
                    bool = (Boolean) linkedBlockingQueue.poll(SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                    bool = null;
                }
                if (bool == null || !bool.booleanValue()) {
                    return null;
                }
                return i.this.e.y();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String at() {
        return (String) b("gtdrd", new a<String>(null) { // from class: cn.fly.tools.b.i.51
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.af();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public long au() {
        return ((Long) b("gtbdt", new a<Long>(0L) { // from class: cn.fly.tools.b.i.52
            @Override // cn.fly.tools.b.i.a
            public long a(Long l) {
                return 3600000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Long b() throws Throwable {
                return Long.valueOf(i.this.e.ag());
            }
        })).longValue();
    }

    @Override // cn.fly.tools.b.a
    public double av() {
        return ((Double) b("gtscnin", new a<Double>(Double.valueOf(0.0d)) { // from class: cn.fly.tools.b.i.53
            @Override // cn.fly.tools.b.i.a
            public long a(Double d) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Double b() throws Throwable {
                return Double.valueOf(i.this.e.ah());
            }
        })).doubleValue();
    }

    @Override // cn.fly.tools.b.a
    public int aw() {
        return ((Integer) b("gtscnppi", new a<Integer>(0) { // from class: cn.fly.tools.b.i.54
            @Override // cn.fly.tools.b.i.a
            public long a(Integer num) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer b() throws Throwable {
                return Integer.valueOf(i.this.e.ai());
            }
        })).intValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean ax() {
        return ((Boolean) b("ishmos", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.55
            @Override // cn.fly.tools.b.i.a
            public long a(Boolean bool) {
                return 3600000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean b() throws Throwable {
                return Boolean.valueOf(i.this.e.aj());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String ay() {
        return (String) b("gthmosv", new a<String>(null) { // from class: cn.fly.tools.b.i.57
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.ak();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String az() {
        return (String) b("gthmosdtlv", new a<String>(null) { // from class: cn.fly.tools.b.i.58
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 3600000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.al();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public boolean c() {
        return ((Boolean) b("pd0", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.23
            @Override // cn.fly.tools.b.i.a
            public long a(Boolean bool) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean b() {
                return Boolean.valueOf(i.this.e.H());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean d() {
        return ((Boolean) a("dee", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.34
            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean b() {
                return Boolean.valueOf(i.this.e.M());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean e() {
        return this.e.L();
    }

    @Override // cn.fly.tools.b.a
    public boolean f() {
        return ((Boolean) a("ua0", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.45
            @Override // cn.fly.tools.b.i.a
            public long a(Boolean bool) {
                return com.igexin.push.config.c.g;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean b() {
                return Boolean.valueOf(i.this.e.K());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean g() {
        return ((Boolean) a("dee1", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.56
            @Override // cn.fly.tools.b.i.a
            public long a(Boolean bool) {
                return com.igexin.push.config.c.g;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean b() {
                return Boolean.valueOf(i.this.e.J());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean i() {
        return ((Boolean) a("wpy", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.73
            @Override // cn.fly.tools.b.i.a
            public long a(Boolean bool) {
                return com.igexin.push.config.c.g;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean b() {
                return Boolean.valueOf(i.this.e.N());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String j() {
        return (String) b("agi", new a<String>(null) { // from class: cn.fly.tools.b.i.74
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 86400000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.t();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String k() {
        return (String) b("mvn", new a<String>(null) { // from class: cn.fly.tools.b.i.4
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.F();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String l() {
        if (CSCenter.getInstance().isSystemInfoAvailable()) {
            return k();
        }
        String b = cn.fly.tools.utils.g.a().b("mvn", "");
        if (TextUtils.isEmpty(b)) {
            b = CSCenter.getInstance().getROMVersion();
        }
        return TextUtils.isEmpty(b) ? "" : b;
    }

    @Override // cn.fly.tools.b.a
    public String m() {
        return (String) b("mol", new a<String>(null) { // from class: cn.fly.tools.b.i.5
            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.b();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String n() {
        if (CSCenter.getInstance().isModelAvailable()) {
            return m();
        }
        String b = cn.fly.tools.utils.g.a().b("mol", "");
        if (TextUtils.isEmpty(b)) {
            b = CSCenter.getInstance().getModel();
        }
        return TextUtils.isEmpty(b) ? "" : b;
    }

    @Override // cn.fly.tools.b.a
    public String o() {
        return (String) b("mar", new a<String>(null) { // from class: cn.fly.tools.b.i.6
            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.c();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String p() {
        if (CSCenter.getInstance().isManufacturerAvailable()) {
            return o();
        }
        String b = cn.fly.tools.utils.g.a().b("mar", "");
        if (TextUtils.isEmpty(b)) {
            b = CSCenter.getInstance().getManufacturer();
        }
        return TextUtils.isEmpty(b) ? "" : b;
    }

    @Override // cn.fly.tools.b.a
    public String q() {
        return (String) b("brd", new a<String>(null) { // from class: cn.fly.tools.b.i.7
            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.V();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String r() {
        if (CSCenter.getInstance().isManufacturerAvailable()) {
            return q();
        }
        String a2 = cn.fly.tools.utils.g.a().a("brd");
        if (TextUtils.isEmpty(a2)) {
            a2 = CSCenter.getInstance().getBrand();
        }
        return TextUtils.isEmpty(a2) ? "" : a2;
    }

    @Override // cn.fly.tools.b.a
    public String s() {
        return (String) b("dte", new a<String>(null) { // from class: cn.fly.tools.b.i.8
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.v();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public Object t() {
        return b("gtecloc", new a<Object>(null) { // from class: cn.fly.tools.b.i.9
            @Override // cn.fly.tools.b.i.a
            public long a(Object obj) {
                return com.igexin.push.config.c.g;
            }

            @Override // cn.fly.tools.b.i.a
            public Object b() throws Throwable {
                return i.this.e.aq();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<HashMap<String, Object>> u() {
        return (ArrayList) b("bsnbcl", new a<ArrayList<HashMap<String, Object>>>(null) { // from class: cn.fly.tools.b.i.10
            @Override // cn.fly.tools.b.i.a
            public long a(ArrayList<HashMap<String, Object>> arrayList) {
                return com.igexin.push.config.c.g;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ArrayList<HashMap<String, Object>> b() throws Throwable {
                return i.this.e.u();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, Object> v() {
        return g(false);
    }

    @Override // cn.fly.tools.b.a
    public int w() {
        return ((Integer) b("ovit", new a<Integer>(-1) { // from class: cn.fly.tools.b.i.13
            @Override // cn.fly.tools.b.i.a
            public long a(Integer num) {
                return 86400000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer b() throws Throwable {
                return Integer.valueOf(i.this.e.f());
            }
        })).intValue();
    }

    @Override // cn.fly.tools.b.a
    public int x() {
        if (CSCenter.getInstance().isSystemInfoAvailable()) {
            return w();
        }
        int a2 = cn.fly.tools.utils.g.a().a("ovit", 0);
        if (a2 >= 1 || (a2 = CSCenter.getInstance().getSystemVersionCode()) >= 1) {
            return a2;
        }
        return 0;
    }

    @Override // cn.fly.tools.b.a
    public String y() {
        return (String) b("ovne", new a<String>(null) { // from class: cn.fly.tools.b.i.14
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 86400000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.g();
            }
        });
    }

    @Override // cn.fly.tools.b.a
    public String z() {
        if (CSCenter.getInstance().isSystemInfoAvailable()) {
            return y();
        }
        String b = cn.fly.tools.utils.g.a().b("ovne", "");
        if (TextUtils.isEmpty(b)) {
            b = CSCenter.getInstance().getSystemVersionName();
        }
        return TextUtils.isEmpty(b) ? "" : b;
    }

    private int o(boolean z) {
        return ((Integer) a("dtnttp", (a) new a<Integer>(-1) { // from class: cn.fly.tools.b.i.27
            @Override // cn.fly.tools.b.i.a
            public long a(Integer num) {
                return com.igexin.push.config.c.g;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer b() throws Throwable {
                return Integer.valueOf(i.this.e.U());
            }
        }, false, z)).intValue();
    }

    private ArrayList<HashMap<String, String>> q(boolean z) {
        ArrayList<HashMap<String, String>> arrayList;
        synchronized ("gal") {
            arrayList = (ArrayList) b("gal", new a<ArrayList<HashMap<String, String>>>(null) { // from class: cn.fly.tools.b.i.33
                @Override // cn.fly.tools.b.i.a
                public long a(ArrayList<HashMap<String, String>> arrayList2) {
                    Calendar calendar = Calendar.getInstance();
                    long a2 = i.this.a(calendar) - calendar.getTimeInMillis();
                    if (a2 > 0) {
                        return a2;
                    }
                    return 86400000L;
                }

                @Override // cn.fly.tools.b.i.a
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public ArrayList<HashMap<String, String>> b() throws Throwable {
                    return i.this.e.r();
                }
            }, z);
        }
        return arrayList;
    }

    @Override // cn.fly.tools.b.a
    public boolean b() {
        return ((Boolean) b("cx0", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.12
            @Override // cn.fly.tools.b.i.a
            public long a(Boolean bool) {
                if (bool == null || !bool.booleanValue()) {
                    return com.igexin.push.config.c.g;
                }
                return 86400000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean b() {
                return Boolean.valueOf(i.this.e.G());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String c(boolean z) {
        return b(z, true);
    }

    @Override // cn.fly.tools.b.a
    public String d(boolean z) {
        return b(z, cn.fly.commons.e.i());
    }

    @Override // cn.fly.tools.b.a
    public String e(boolean z) {
        return c(z, true);
    }

    @Override // cn.fly.tools.b.a
    public String f(boolean z) {
        return c(z, cn.fly.commons.e.i());
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, Object> g(boolean z) {
        return (HashMap) b("crtwfo", new a<HashMap<String, Object>>(null) { // from class: cn.fly.tools.b.i.11
            @Override // cn.fly.tools.b.i.a
            public long a(HashMap<String, Object> hashMap) {
                return com.igexin.push.config.c.g;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, Object> b() throws Throwable {
                return i.this.e.x();
            }
        }, z);
    }

    @Override // cn.fly.tools.b.a
    public boolean h() {
        return ((Boolean) a("uee", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.67
            @Override // cn.fly.tools.b.i.a
            public long a(Boolean bool) {
                return com.igexin.push.config.c.g;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean b() {
                return Boolean.valueOf(i.this.e.I());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String i(boolean z) {
        return d(z, cn.fly.commons.e.i());
    }

    @Override // cn.fly.tools.b.a
    public boolean j(boolean z) {
        String n = n(z);
        return n.a("0049debgcdbg").equals(n) || n.a("004adee").equals(n);
    }

    @Override // cn.fly.tools.b.a
    public String k(boolean z) {
        return this.e.b(z);
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, Long> m(boolean z) {
        return (HashMap) b("gtrtmey", new a<HashMap<String, Long>>(null) { // from class: cn.fly.tools.b.i.72
            @Override // cn.fly.tools.b.i.a
            public long a(HashMap<String, Long> hashMap) {
                return com.igexin.push.config.c.g;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, Long> b() throws Throwable {
                return i.this.e.ao();
            }
        }, z);
    }

    private String c(boolean z, boolean z2) {
        return (String) a("cne", new a<String>(null) { // from class: cn.fly.tools.b.i.3
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 600000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.m();
            }
        }, z, z2);
    }

    private String d(final boolean z, boolean z2) {
        if (!z2) {
            FlyLog.getInstance().d("net type W: forb as na=0 probably", new Object[0]);
        }
        String str = (String) a("nte", new a<String>(null) { // from class: cn.fly.tools.b.i.26
            @Override // cn.fly.tools.b.i.a
            public long a(String str2) {
                return com.igexin.push.config.c.g;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.a(z);
            }
        }, z, z2);
        return (str != null || z2) ? str : "forbid";
    }

    private long g(String str) {
        if (!TextUtils.isEmpty(str)) {
            ApplicationInfo a2 = a(true, str, 0);
            String str2 = a2 != null ? a2.sourceDir : null;
            if (!TextUtils.isEmpty(str2)) {
                return new File(str2).lastModified();
            }
        }
        return 0L;
    }

    @Override // cn.fly.tools.b.a
    public String b(boolean z) {
        HashMap<String, Object> g = g(z);
        if (g != null) {
            return (String) g.get("bsmt");
        }
        return null;
    }

    @Override // cn.fly.tools.b.a
    public boolean e(String str) {
        try {
            return this.e.d(str);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return false;
        }
    }

    @Override // cn.fly.tools.b.a
    public long f(final String str) {
        return ((Long) b("gtlstact-" + str, new a<Long>(-1L) { // from class: cn.fly.tools.b.i.68
            @Override // cn.fly.tools.b.i.a
            public long a(Long l) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Long b() throws Throwable {
                return Long.valueOf(FileUtils.getLATime(str));
            }
        })).longValue();
    }

    @Override // cn.fly.tools.b.a
    public String h(boolean z) {
        return d(z, true);
    }

    @Override // cn.fly.tools.b.a
    public boolean a() {
        return ((Boolean) b("ird", new a<Boolean>(Boolean.FALSE) { // from class: cn.fly.tools.b.i.1
            @Override // cn.fly.tools.b.i.a
            public long a(Boolean bool) {
                if (bool == null || !bool.booleanValue()) {
                    return com.igexin.push.config.c.g;
                }
                return 86400000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean b() {
                return Boolean.valueOf(i.this.e.a());
            }
        })).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String c(String str) {
        return this.e.b(str);
    }

    private String b(boolean z, boolean z2) {
        return (String) a(YFAdsConst.CAR, new a<String>(null) { // from class: cn.fly.tools.b.i.2
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 600000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return i.this.e.l();
            }
        }, z, z2);
    }

    private <T> T c(String str, a<T> aVar) throws FlyPersistence.NoValidDataException {
        Object b;
        Type a2 = a((a) aVar);
        int a3 = a(a2);
        try {
            if (a3 == 1) {
                b = cn.fly.tools.utils.g.a().a(str, (Class) ((GenericArrayType) a2).getGenericComponentType(), (Parcelable[]) aVar.g);
            } else if (a3 == 2 || a3 == 4) {
                b = cn.fly.tools.utils.g.a().b(str, aVar.g);
            } else {
                if (a3 == 3) {
                    ParameterizedType parameterizedType = (ParameterizedType) a2;
                    Class cls = (Class) parameterizedType.getRawType();
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    Type type = actualTypeArguments[0];
                    if (actualTypeArguments.length == 2) {
                        type = actualTypeArguments[1];
                    }
                    if (!(type instanceof Class)) {
                        return null;
                    }
                    Class cls2 = (Class) type;
                    if (!Parcelable.class.isAssignableFrom(cls2)) {
                        return null;
                    }
                    if (cls != List.class && cls != LinkedList.class && cls != ArrayList.class) {
                        if (cls == Map.class || cls == HashMap.class || cls == TreeMap.class || cls == Hashtable.class) {
                            return (T) cn.fly.tools.utils.g.a().b(str, cls2);
                        }
                        return null;
                    }
                    return (T) cn.fly.tools.utils.g.a().c(str, cls2);
                }
                if (a3 == 9) {
                    Class<T> cls3 = (Class) a2;
                    if (cls3 == null) {
                        return null;
                    }
                    if (cls3 == Integer.class) {
                        return (T) Integer.valueOf(cn.fly.tools.utils.g.a().b(str, ((Integer) aVar.g).intValue()));
                    }
                    if (cls3 == Long.class) {
                        return (T) Long.valueOf(cn.fly.tools.utils.g.a().a(str, ((Long) aVar.g).longValue()));
                    }
                    if (cls3 == Double.class) {
                        return (T) Double.valueOf(cn.fly.tools.utils.g.a().a(str, ((Double) aVar.g).doubleValue()));
                    }
                    if (cls3 == Boolean.class) {
                        return (T) Boolean.valueOf(cn.fly.tools.utils.g.a().a(str, ((Boolean) aVar.g).booleanValue()));
                    }
                    if (cls3 == String.class) {
                        return (T) cn.fly.tools.utils.g.a().c(str, (String) aVar.g);
                    }
                    if (Parcelable.class.isAssignableFrom(cls3)) {
                        return (T) cn.fly.tools.utils.g.a().a(str, (Class<Class<T>>) cls3, (Class<T>) aVar.g);
                    }
                    return (T) cn.fly.tools.utils.g.a().b(str, aVar.g);
                }
                b = cn.fly.tools.utils.g.a().b(str, aVar.g);
            }
            return (T) b;
        } catch (FlyPersistence.NoValidDataException e) {
            throw e;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }

    @Override // cn.fly.tools.b.a
    public String a(boolean z) {
        HashMap<String, Object> g = g(z);
        if (g != null) {
            return (String) g.get("ssmt");
        }
        return null;
    }

    @Override // cn.fly.tools.b.a
    public boolean b(String str) {
        return this.e.e(str);
    }

    @Override // cn.fly.tools.b.a
    public String d(String str) {
        return this.e.c(str);
    }

    private String n(boolean z) {
        String lowerCase = i(z).toLowerCase();
        if (!TextUtils.isEmpty(lowerCase) && !n.a("004cHbiGcd").equals(lowerCase)) {
            if (!lowerCase.startsWith(n.a("002Ofgch")) && !lowerCase.startsWith(n.a("002Afjch")) && !lowerCase.startsWith(n.a("002^hdch")) && !lowerCase.startsWith(n.a("002 fcch"))) {
                if (!lowerCase.startsWith(n.a("004 debgcdbg")) && !"forbid".equals(lowerCase)) {
                    return n.a("0053bi6gfd.bh");
                }
                return n.a("004Vdebgcdbg");
            }
            return n.a("004adee");
        }
        return n.a("004c(biEcd");
    }

    private String p(boolean z) {
        if (!CSCenter.getInstance().isIpAddressEnable()) {
            return CSCenter.getInstance().getIpAddress();
        }
        if (z) {
            try {
                Enumeration<NetworkInterface> a2 = e.a(this.d).a();
                while (a2.hasMoreElements()) {
                    Enumeration<InetAddress> a3 = e.a(this.d).a(a2.nextElement());
                    while (a3.hasMoreElements()) {
                        InetAddress nextElement = a3.nextElement();
                        if (!nextElement.isLoopbackAddress() && (nextElement instanceof Inet4Address)) {
                            return nextElement.getHostAddress();
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                FlyLog.getInstance().w(th);
                return null;
            }
        }
        return "0.0.0.0";
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<HashMap<String, String>> a(boolean z, boolean z2) {
        synchronized ("giafce") {
            try {
                ArrayList<HashMap<String, String>> q = q(z2);
                if (z) {
                    return this.e.a(q, 0);
                }
                return this.e.a(q, 1);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // cn.fly.tools.b.a
    public ResolveInfo b(Intent intent, int i) {
        return e.a(this.d).b(intent, i);
    }

    @Override // cn.fly.tools.b.a
    public String l(boolean z) {
        return (String) b("gtdm", new a<String>(null) { // from class: cn.fly.tools.b.i.66
            @Override // cn.fly.tools.b.i.a
            public long a(String str) {
                return 604800000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b() throws Throwable {
                return ab.a().g();
            }
        }, z);
    }

    @Override // cn.fly.tools.b.a
    public Object b(boolean z, int i, String str, int i2) {
        return b(z, i, str, i2, false);
    }

    private PackageInfo b(boolean z, int i, String str, int i2, boolean z2) {
        if (str.equals(DH.SyncMtd.getPackageName())) {
            int i3 = (i2 == 0 || i2 == 1 || i2 == 128 || i2 == 64) ? 193 : i2;
            PackageInfo a2 = a(z, i, str, i3, z2);
            return (a2 == null && i3 == 193) ? a(z, i, str, i2, z2) : a2;
        }
        return a(z, i, str, i2, z2);
    }

    @Override // cn.fly.tools.b.a
    public Location a(int i, int i2, boolean z) {
        List a2 = a(i, i2, z, false);
        if (a2 == null || a2.isEmpty()) {
            return null;
        }
        return (Location) a2.get(a2.size() - 1);
    }

    private <T> T b(String str, a<T> aVar) {
        return (T) b(str, aVar, false);
    }

    private <T> T b(String str, a<T> aVar, boolean z) {
        return (T) a(str, (a) aVar, z, true);
    }

    @Override // cn.fly.tools.b.a
    public String a(String str) {
        return this.e.a(str);
    }

    @Override // cn.fly.tools.b.a
    public List<ResolveInfo> a(Intent intent, int i) {
        return e.a(this.d).a(intent, i);
    }

    @Override // cn.fly.tools.b.a
    public PackageInfo a(boolean z, int i, String str, int i2) {
        return b(z, i, str, i2, true);
    }

    private PackageInfo a(boolean z, final int i, final String str, final int i2, final boolean z2) {
        boolean z3;
        final boolean a2 = cn.fly.tools.c.a(YFAdError.ERROR_OVER_NUM, str);
        String str2 = "gpi-" + i + "-" + str + "-" + i2 + "-" + z2;
        a<PackageInfo> aVar = new a<PackageInfo>(null) { // from class: cn.fly.tools.b.i.41
            @Override // cn.fly.tools.b.i.a
            public long a(PackageInfo packageInfo) {
                if (a2) {
                    return i;
                }
                return 86400000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public PackageInfo b() throws Throwable {
                return (PackageInfo) e.a(i.this.d).a(str, i2, z2);
            }
        };
        if (!z) {
            if (!a(a2, "gpi-" + i + "-" + str + "-" + i2 + "-" + z2, str)) {
                z3 = false;
                return (PackageInfo) b(str2, aVar, z3);
            }
        }
        z3 = true;
        return (PackageInfo) b(str2, aVar, z3);
    }

    @Override // cn.fly.tools.b.a
    public ApplicationInfo a(String str, int i) {
        return a(false, str, i);
    }

    @Override // cn.fly.tools.b.a
    public ApplicationInfo a(boolean z, final String str, final int i) {
        boolean z2;
        final boolean a2 = cn.fly.tools.c.a(YFAdError.ERROR_OVER_NUM, str);
        String str2 = "gtaiffce-" + str + "-" + i;
        a<ApplicationInfo> aVar = new a<ApplicationInfo>(null) { // from class: cn.fly.tools.b.i.50
            @Override // cn.fly.tools.b.i.a
            public long a(ApplicationInfo applicationInfo) {
                return a2 ? 0L : 86400000L;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ApplicationInfo b() throws Throwable {
                return e.a(i.this.d).a(str, i);
            }
        };
        if (!z) {
            if (!a(a2, "gtaiffce-" + str + "-" + i, str)) {
                z2 = false;
                return (ApplicationInfo) b(str2, aVar, z2);
            }
        }
        z2 = true;
        return (ApplicationInfo) b(str2, aVar, z2);
    }

    @Override // cn.fly.tools.b.a
    public List a(final int i, final int i2, final boolean z, final boolean z2) {
        return (List) b("gtelcmefce-" + i + "-" + i2 + "-" + z, new a<List<Location>>(null) { // from class: cn.fly.tools.b.i.64
            @Override // cn.fly.tools.b.i.a
            public long a(List<Location> list) {
                return com.igexin.push.config.c.g;
            }

            @Override // cn.fly.tools.b.i.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public List<Location> b() throws Throwable {
                return i.this.e.a(i, i2, z, z2);
            }
        }, z2);
    }

    private boolean a(Object obj) {
        if (obj == null) {
            return true;
        }
        if (obj instanceof Integer) {
            if (((Integer) obj).intValue() == -1) {
                return true;
            }
        } else if (obj instanceof Long) {
            if (((Long) obj).longValue() == -1) {
                return true;
            }
        } else {
            if (obj instanceof Map) {
                return ((Map) obj).isEmpty();
            }
            if (obj instanceof Collection) {
                return ((Collection) obj).isEmpty();
            }
        }
        return false;
    }

    private <T> T a(String str, a<T> aVar) {
        return (T) a(str, (a) aVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0038: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:57:0x0038 */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:9:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <T> T a(java.lang.String r12, cn.fly.tools.b.i.a<T> r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.b.i.a(java.lang.String, cn.fly.tools.b.i$a, boolean):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0038, code lost:
    
        if (r9.f.contains(r10) == false) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <T> T a(java.lang.String r10, cn.fly.tools.b.i.a<T> r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.b.i.a(java.lang.String, cn.fly.tools.b.i$a, boolean, boolean):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> void a(String str, T t, long j, a<T> aVar) {
        try {
            Type a2 = a((a) aVar);
            int a3 = a(a2);
            if (a3 == 1) {
                cn.fly.tools.utils.g.a().a(str, (Parcelable[]) t, j);
            } else {
                if (a3 != 2 && a3 != 4) {
                    if (a3 == 3) {
                        Class cls = (Class) ((ParameterizedType) a2).getRawType();
                        if (cls != List.class && cls != LinkedList.class && cls != ArrayList.class) {
                            if (cls == Map.class || cls == HashMap.class || cls == TreeMap.class || cls == Hashtable.class) {
                                cn.fly.tools.utils.g.a().a(str, (Map) t, j);
                            }
                        }
                        cn.fly.tools.utils.g.a().a(str, (List) t, j);
                    } else if (a3 == 9) {
                        Class cls2 = (Class) a2;
                        if (cls2 != null) {
                            if (cls2 == Integer.class) {
                                cn.fly.tools.utils.g.a().a(str, (Integer) t, j);
                            } else if (cls2 == Long.class) {
                                cn.fly.tools.utils.g.a().a(str, (Long) t, j);
                            } else if (cls2 == Double.class) {
                                cn.fly.tools.utils.g.a().a(str, (Double) t, j);
                            } else if (cls2 == Boolean.class) {
                                cn.fly.tools.utils.g.a().a(str, (Boolean) t, j);
                            } else if (cls2 == String.class) {
                                cn.fly.tools.utils.g.a().a(str, (String) t, j);
                            } else if (Parcelable.class.isAssignableFrom(cls2)) {
                                cn.fly.tools.utils.g.a().a(str, (Parcelable) t, j);
                            } else {
                                cn.fly.tools.utils.g.a().a(str, t, j);
                            }
                        }
                    } else {
                        cn.fly.tools.utils.g.a().a(str, t, j);
                    }
                }
                cn.fly.tools.utils.g.a().a(str, t, j);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    private <T> Type a(a<T> aVar) {
        try {
            return ((ParameterizedType) aVar.getClass().getGenericSuperclass()).getActualTypeArguments()[0];
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }

    private int a(Type type) {
        if (type instanceof GenericArrayType) {
            return Parcelable.class.isAssignableFrom((Class) ((GenericArrayType) type).getGenericComponentType()) ? 1 : 2;
        }
        if (!(type instanceof ParameterizedType)) {
            return 9;
        }
        try {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Type type2 = actualTypeArguments[0];
            if (actualTypeArguments.length == 2) {
                type2 = actualTypeArguments[1];
            }
            if (type2 instanceof ParameterizedType) {
                ParameterizedType parameterizedType2 = (ParameterizedType) type2;
                Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
                Type type3 = actualTypeArguments2[0];
                if (actualTypeArguments2.length == 2) {
                    type3 = actualTypeArguments2[1];
                }
                boolean z = type3 instanceof Class;
                return 4;
            }
            if (type2 instanceof Class) {
                return Parcelable.class.isAssignableFrom((Class) type2) ? 3 : 4;
            }
            return -1;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long a(Calendar calendar) {
        calendar.add(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    private boolean a(boolean z, String str, String str2) {
        String str3 = "sdir_able_" + (TextUtils.equals(str2, DH.SyncMtd.getPackageName()) ? 1 : 0);
        if (cn.fly.tools.utils.g.a().a(str3, -1) != z) {
            cn.fly.tools.utils.g.a().a(str3, Integer.valueOf(z ? 1 : 0));
            if (!z) {
                return true;
            }
        }
        if (!z || TextUtils.isEmpty(str2)) {
            return false;
        }
        String str4 = "key_almdf-" + str + "-" + str2;
        long d = cn.fly.tools.utils.g.a().d(str4);
        long g = g(str2);
        if (g == d) {
            return false;
        }
        cn.fly.tools.utils.g.a().a(str4, Long.valueOf(g));
        return true;
    }
}
