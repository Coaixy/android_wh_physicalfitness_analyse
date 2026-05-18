package cn.fly.commons;

import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.SharePrefrenceHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class ae {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1184a = m.a("009MgjJh^gefjfefkgl>fl");
    public static final String b = m.a("010HgjYh)gefj0gYfiJl,flAe2fe");
    public static final String c = m.a("009Bgj=h gefj%g=fi+ifi");
    public static final String d = m.a("010YgjXh=gefjhkSg?fiIifi");
    public static final String e = m.a("0110gjHh1gefj*ll-fjglfl.k)fe");
    public static final String f = m.a("031^gj'h;gefjOgh9gk3kKfjfi%li0fmGfAfefj@fllRfjUfekSfkffOh^fjQkDfkfh$h");
    public static final String g = m.a("025DgjDh7gefjhhfighgh@h.fl[h_fefjPi@fm-efk!fkfmWgUfjfhfejk");
    public static final String h = m.a("0387gj>h$gefjRgh1gkSk_fjfi4li2fm1fGfefjhhfighgh^hSfl7h^fefj7i@fmEefk:fkfm3g:fjHk6fkfhQh");
    public static final String i = m.a("014;hifkghfkfj9ifOhkPk9fjfkFg*ghfm");
    public static final String j = m.a("0181gj]hRgefjhifkghfkfjViZfkhk9k9fjIjfZhkNj");
    public static final String k = m.a("030Mgj0h$gefjFgh,gk-k=fjfi'liGfmPf9fefjhifkghfkfj%iGfkhkIk+fjWkWfkfh]h");
    public static final String l = m.a("012;gj9hWgefjhkhifkJkejhXhk");
    public static final String m = m.a("022Fgj)hJgefjhkhifkMkejh<hkfjCk$fkfhVhRhk6kf fh:l");
    public static final String n = m.a("019Ugj hKgefj0fllMfj,fekRfkff8hLfj5kCfkfh=h");
    private static final String o = m.a("012TgjPh*gefj9ejfgghiBhk");
    private static AtomicBoolean p = new AtomicBoolean(false);
    private static AtomicBoolean q = new AtomicBoolean(false);
    private static AtomicBoolean r = new AtomicBoolean(false);
    private static ae s;
    private SharePrefrenceHelper t;

    private ae() {
        if (this.t == null) {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
            this.t = sharePrefrenceHelper;
            sharePrefrenceHelper.open("fvv_cms", 1);
        }
    }

    public static String a() {
        return "fvv_cms_1";
    }

    public static synchronized ae b() {
        ae aeVar;
        synchronized (ae.class) {
            try {
                if (s == null) {
                    s = new ae();
                }
                aeVar = s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aeVar;
    }

    public static boolean c() {
        if (FlySDK.getContext() == null) {
            return false;
        }
        if (SharePrefrenceHelper.isMpfFileExist(FlySDK.getContext(), "fvv_cms", 1)) {
            return true;
        }
        boolean isMbSpFileExist = SharePrefrenceHelper.isMbSpFileExist(FlySDK.getContext(), "fvv_cms", 1);
        return !isMbSpFileExist ? cn.fly.tools.utils.b.a() || cn.fly.tools.utils.b.b() : isMbSpFileExist;
    }

    public static void u() {
        if (p.compareAndSet(false, true)) {
            new cn.fly.tools.utils.j(m.a("004Hhnknjmih")) { // from class: cn.fly.commons.ae.1
                @Override // cn.fly.tools.utils.j
                public void a() {
                    Object obj = v.j;
                    synchronized (obj) {
                        try {
                            obj.wait(600000L);
                            i.a().a(11);
                            ConcurrentHashMap<String, Object> f2 = c.f();
                            if (f2 != null && f2.size() > 0) {
                                i.a().a(12);
                                Object obj2 = f2.get("h");
                                Object obj3 = f2.get("k");
                                Object obj4 = f2.get("b");
                                Object obj5 = f2.get("s");
                                Object obj6 = f2.get("cn");
                                Object obj7 = f2.get("fn");
                                f2.clear();
                                d.a(obj2, obj3, obj4, obj5, obj6, obj7);
                            }
                        } finally {
                        }
                    }
                }
            }.start();
        }
        w();
    }

    private static String v() {
        return Data.MD5(DH.SyncMtd.getModelForFly());
    }

    private static void w() {
        if (q.compareAndSet(false, true)) {
            new cn.fly.tools.utils.j("DS-W") { // from class: cn.fly.commons.ae.2
                @Override // cn.fly.tools.utils.j
                public void a() {
                    Object obj = v.k;
                    synchronized (obj) {
                        try {
                            obj.wait();
                            ConcurrentHashMap<String, Object> g2 = c.g();
                            ArrayList arrayList = (ArrayList) g2.get(m.a("002ik"));
                            g2.clear();
                            d.a((ArrayList<HashMap<String, Object>>) arrayList, new cn.fly.tools.utils.d<Void>() { // from class: cn.fly.commons.ae.2.1
                                @Override // cn.fly.tools.utils.d
                                public void a(Void r1) {
                                }
                            });
                        } finally {
                        }
                    }
                }
            }.start();
        }
        x();
    }

    private static void x() {
        if (r.compareAndSet(false, true)) {
            new cn.fly.tools.utils.j("DS-F") { // from class: cn.fly.commons.ae.3
                @Override // cn.fly.tools.utils.j
                public void a() {
                    Object obj = v.l;
                    synchronized (obj) {
                        try {
                            obj.wait();
                            d.b();
                        } finally {
                        }
                    }
                }
            }.start();
        }
    }

    public String d() {
        String b2 = b(l, (String) null);
        if (TextUtils.isEmpty(b2)) {
            return b2;
        }
        try {
            String v = v();
            return Data.AES128PaddingDecode(v.getBytes("UTF-8"), Base64.decode(b2, 0));
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return b2;
        }
    }

    public String e() {
        String b2 = b("key_gfrt", (String) null);
        if (TextUtils.isEmpty(b2)) {
            return b2;
        }
        try {
            String v = v();
            return Data.AES128PaddingDecode(v.getBytes("UTF-8"), Base64.decode(b2, 0));
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return b2;
        }
    }

    public void f() {
        c((String) null);
        d((String) null);
    }

    public HashMap<String, Object> g() {
        String b2 = b(o, (String) null);
        if (TextUtils.isEmpty(b2)) {
            return null;
        }
        return HashonHelper.fromJson(b2);
    }

    public int h() {
        return b("key_mstrgy", 0);
    }

    @Deprecated
    public long i() {
        return b("key_a_rmt_tm", 0L);
    }

    @Deprecated
    public int j() {
        return b("key_lch_tms", 0);
    }

    @Deprecated
    public boolean k() {
        return b("keyR_drt_lch", false);
    }

    public String l() {
        return b("key_chd_ak", (String) null);
    }

    public String m() {
        return b("key_chd_as", (String) null);
    }

    public HashMap<String, HashMap<String, ArrayList<String>>> n() {
        return HashonHelper.fromJson(b("key_chd_busi_dm", (String) null));
    }

    public HashMap<String, HashMap<String, ArrayList<String>>> o() {
        return HashonHelper.fromJson(b("key_chd_ckd_busi_dm", (String) null));
    }

    public HashMap<String, String> p() {
        return HashonHelper.fromJson(b("key_ckd_busi_dm", (String) null));
    }

    public ArrayList<String> q() {
        HashMap fromJson = HashonHelper.fromJson(b("key_chd_prx_dm", (String) null));
        return (fromJson == null || fromJson.isEmpty()) ? new ArrayList<>() : (ArrayList) fromJson.get(m.a("008Rgh[f8gj?hiMfkhk9k"));
    }

    public Long r() {
        return Long.valueOf(b("key_dm_lit", 0L));
    }

    @Deprecated
    public long s() {
        return b("key_fst_lnch_tm", 0L);
    }

    public String t() {
        return b("key_rid", (String) null);
    }

    public void a(String str, long j2) {
        this.t.putLong(str, Long.valueOf(j2));
    }

    public void a(String str, int i2) {
        this.t.putInt(str, Integer.valueOf(i2));
    }

    public void f(String str) {
        a("key_chd_as", str);
    }

    public void a(String str, boolean z) {
        this.t.putBoolean(str, Boolean.valueOf(z));
    }

    public long b(String str, long j2) {
        return this.t.getLong(str, j2);
    }

    public void g(String str) {
        a("key_rid", str);
    }

    public void a(String str, String str2) {
        if (str2 == null) {
            this.t.remove(str);
        } else {
            this.t.putString(str, str2);
        }
    }

    public int b(String str, int i2) {
        return this.t.getInt(str, i2);
    }

    public Object c(String str, Object obj) {
        return this.t.get(str, obj);
    }

    public boolean b(String str, boolean z) {
        return this.t.getBoolean(str, z);
    }

    public void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = Base64.encodeToString(Data.AES128Encode(v(), str), 0);
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        a(l, str);
    }

    public void a(String str, Object obj) {
        this.t.put(str, obj);
    }

    public String b(String str, String str2) {
        return this.t.getString(str, str2);
    }

    public void d(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = Base64.encodeToString(Data.AES128Encode(v(), str), 0);
                a(m, System.currentTimeMillis());
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        a("key_gfrt", str);
    }

    public void e(String str) {
        a("key_chd_ak", str);
    }

    public Object a(String str) {
        return this.t.get(str);
    }

    public void b(String str, Object obj) {
        this.t.put(str, obj);
    }

    public void a(HashMap<String, Object> hashMap) {
        a(o, HashonHelper.fromHashMap(hashMap));
    }

    public void b(String str) {
        this.t.remove(str);
    }

    public void a(int i2) {
        if (i2 >= 0) {
            a("key_mstrgy", i2);
        }
    }

    @Deprecated
    public int b(int i2) {
        return b("key_wt_dys", i2);
    }

    public void a(ArrayList<String> arrayList) {
        a("key_chd_prx_dm", (arrayList == null || arrayList.isEmpty()) ? null : HashonHelper.fromObject(arrayList));
    }

    public void b(HashMap<String, HashMap<String, ArrayList<String>>> hashMap) {
        a("key_chd_busi_dm", HashonHelper.fromHashMap(hashMap));
    }

    public int c(int i2) {
        return b("key_wt_tms", i2);
    }

    public void c(HashMap<String, HashMap<String, ArrayList<String>>> hashMap) {
        a("key_chd_ckd_busi_dm", HashonHelper.fromHashMap(hashMap));
    }

    public void a(Long l2) {
        a("key_dm_lit", l2.longValue());
    }

    public void d(HashMap<String, String> hashMap) {
        a("key_ckd_busi_dm", HashonHelper.fromHashMap(hashMap));
    }
}
