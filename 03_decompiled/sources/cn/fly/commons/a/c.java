package cn.fly.commons.a;

import android.os.Handler;
import android.os.Message;
import cn.fly.FlySDK;
import cn.fly.commons.C1257r;
import cn.fly.commons.FlyProduct;
import cn.fly.commons.ac;
import cn.fly.commons.ad;
import cn.fly.commons.q;
import cn.fly.tools.FlyLog;
import cn.fly.tools.MDP;
import cn.fly.tools.b.h;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.ResHelper;
import cn.fly.tools.utils.UIHandler;
import com.cdo.oaps.ad.OapsKey;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public abstract class c implements Runnable {
    private static final WeakHashMap<String, Object> k = new WeakHashMap<>();

    /* renamed from: a, reason: collision with root package name */
    protected Object f1142a;
    private final AtomicInteger b;
    private final String c;
    private final String d;
    private final long e;
    private final long f;
    private volatile long g;
    private final int h;
    private int i;
    private volatile boolean j;
    private long l;

    public c(String str, String str2, long j) {
        this(str, 0L, str2, 0L, j);
    }

    private void m() {
        long b = b();
        if (b > 0) {
            this.g = System.currentTimeMillis() + (b * 1000);
        } else {
            this.g = Long.MAX_VALUE;
            this.j = true;
        }
    }

    public c a(Object obj) {
        this.f1142a = obj;
        return this;
    }

    public abstract void a() throws Throwable;

    public long b() {
        try {
            String str = this.d;
            if (str != null) {
                return Long.parseLong(String.valueOf(cn.fly.commons.c.a(str, Long.valueOf(this.f))));
            }
            return 0L;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return 0L;
        }
    }

    public void c() {
        this.j = true;
        this.l = 0L;
        this.g = Long.MAX_VALUE;
    }

    public void d() {
    }

    public String e() {
        return this.c;
    }

    public boolean f() {
        return !this.j && System.currentTimeMillis() > this.g;
    }

    public boolean g() {
        return ((Long) cn.fly.commons.c.a(this.c, Long.valueOf(this.e))).longValue() != 0 && h();
    }

    public final boolean h() {
        if ("bs,l,ol,wi,wl,ext,aa,".contains(this.c + ",")) {
            return cn.fly.commons.k.a().b();
        }
        return true;
    }

    public boolean i() {
        return this.b.get() == 0;
    }

    public boolean j() {
        if (!g()) {
            return false;
        }
        ac.f1180a.execute(this);
        return true;
    }

    public boolean k() {
        boolean b = cn.fly.commons.c.b();
        boolean c = cn.fly.commons.c.c();
        if (!b || !c) {
            FlyLog.getInstance().d("slt: " + e() + ", to: " + b + ", conn: " + c, new Object[0]);
            return false;
        }
        boolean g = g();
        FlyLog.getInstance().d("slt : " + getClass().getSimpleName() + ", to: " + b + ", conn: " + c + ", " + this.c + ": " + g + ", key: " + a(this.c, (String) 0) + ", gp: " + b() + " , oce " + this.j + " , tt " + this.b.get(), new Object[0]);
        return g;
    }

    public int l() {
        return this.h;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.l > 0) {
            l.a().a(this.l, (long) this, this.i);
            this.l = 0L;
            return;
        }
        try {
            if (i()) {
                d();
            }
            if (k()) {
                a();
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public c(String str, long j, String str2, long j2, long j3) {
        this.b = new AtomicInteger(0);
        this.i = 0;
        this.j = false;
        this.c = str;
        this.d = str2;
        this.e = j;
        this.f = j2;
        this.h = getClass().hashCode();
        this.l = j3;
        this.g = System.currentTimeMillis();
    }

    public void a(int i) {
        this.i = i;
    }

    public <T> T a(String str, T t) {
        return (T) cn.fly.commons.c.a(str, t);
    }

    public void a(final cn.fly.tools.utils.d<HashMap<String, Object>> dVar) {
        if (((Integer) a(cn.fly.commons.n.a("0025bi$e"), (String) 0)).intValue() == 1) {
            DH.requester(FlySDK.getContext()).getPosCommForce(0, 0, true, false).request(new DH.DHResponder() { // from class: cn.fly.commons.a.c.1
                @Override // cn.fly.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    List<HashMap<String, Object>> a2 = c.this.a(dHResponse.getPosCommForce(new int[0]));
                    if (a2 == null || a2.isEmpty()) {
                        dVar.a(null);
                    } else {
                        dVar.a(a2.get(a2.size() - 1));
                    }
                }
            });
        } else {
            dVar.a(null);
        }
    }

    public TreeMap<String, Object> b(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            TreeMap<String, Object> treeMap = new TreeMap<>();
            h.a aVar = new h.a(obj);
            treeMap.put("ltdmt", Double.valueOf(aVar.b()));
            treeMap.put("lndmt", Double.valueOf(aVar.c()));
            return treeMap;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void a(long j, String str, Object obj) {
        a(j, str, obj, false);
    }

    public void a(long j, String str, Object obj, boolean z) {
        a(j, str, obj, null, z);
    }

    public void a(long j, String str, Object obj, HashMap<String, Object> hashMap, boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        final long j2 = j > 0 ? (j * 1000) + currentTimeMillis : currentTimeMillis;
        final HashMap<String, Object> hashMap2 = new HashMap<>();
        hashMap2.put(cn.fly.commons.n.a("004g8caJhd"), str);
        hashMap2.put(cn.fly.commons.n.a("004eAbgdgBg"), obj);
        hashMap2.put(cn.fly.commons.n.a("008BbaDbgdg<bgbd(d"), Long.valueOf(currentTimeMillis));
        if (hashMap != null && !hashMap.isEmpty()) {
            hashMap2.putAll(hashMap);
        }
        if (z) {
            a(new cn.fly.tools.utils.d<HashMap<String, Object>>() { // from class: cn.fly.commons.a.c.2
                @Override // cn.fly.tools.utils.d
                public void a(HashMap<String, Object> hashMap3) {
                    hashMap2.put(cn.fly.commons.n.a("002ae"), hashMap3);
                    c.this.a(hashMap3, hashMap2);
                    cn.fly.commons.d.a().a(j2, hashMap2);
                }
            });
        } else {
            cn.fly.commons.d.a().a(j2, hashMap2);
        }
    }

    public void a(HashMap<String, Object> hashMap, final HashMap<String, Object> hashMap2) {
        if (hashMap == null || C1257r.a(((Long) ResHelper.forceCast(hashMap.get(cn.fly.commons.g.f1258a), Long.valueOf(System.currentTimeMillis()))).longValue(), System.currentTimeMillis())) {
            return;
        }
        DH.requester(FlySDK.getContext()).getPosCommForce(0, 15, false, true).request(new DH.DHResponder() { // from class: cn.fly.commons.a.c.3
            @Override // cn.fly.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                if (dHResponse.getPosCommForce(new int[0]) == null || dHResponse.getPosCommForce(new int[0]).isEmpty()) {
                    return;
                }
                HashMap<String, Object> hashMap3 = c.this.a(dHResponse.getPosCommForce(new int[0])).get(r3.size() - 1);
                hashMap3.put(OapsKey.KEY_PAGE_TYPE, 2);
                hashMap2.put("nl", hashMap3);
            }
        });
    }

    public void a(String str, HashMap<String, Object> hashMap) {
        a(str, hashMap, false);
    }

    public void a(String str, HashMap<String, Object> hashMap, boolean z) {
        final long currentTimeMillis = System.currentTimeMillis();
        final HashMap<String, Object> hashMap2 = new HashMap<>();
        hashMap2.put(cn.fly.commons.n.a("004g>ca5hd"), str);
        if (hashMap != null) {
            hashMap2.put(cn.fly.commons.n.a("004Bba bgb"), hashMap);
        }
        hashMap2.put(cn.fly.commons.n.a("008Dba]bgdgBbgbd0d"), Long.valueOf(currentTimeMillis));
        if (z) {
            a(new cn.fly.tools.utils.d<HashMap<String, Object>>() { // from class: cn.fly.commons.a.c.4
                @Override // cn.fly.tools.utils.d
                public void a(HashMap<String, Object> hashMap3) {
                    hashMap2.put(cn.fly.commons.n.a("002ae"), hashMap3);
                    c.this.a(hashMap3, hashMap2);
                    cn.fly.commons.d.a().a(currentTimeMillis, hashMap2);
                }
            });
        } else {
            cn.fly.commons.d.a().a(currentTimeMillis, hashMap2);
        }
    }

    public List<HashMap<String, Object>> a(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h.a aVar = new h.a(it.next());
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("accmt", Float.valueOf(aVar.a()));
                if (aVar.i()) {
                    hashMap.put("vacmt", Float.valueOf(aVar.j()));
                }
                hashMap.put("ltdmt", Double.valueOf(aVar.b()));
                hashMap.put("lndmt", Double.valueOf(aVar.c()));
                hashMap.put(cn.fly.commons.g.f1258a, Long.valueOf(aVar.k()));
                hashMap.put("prvmt", aVar.e());
                hashMap.put("atdmt", Double.valueOf(aVar.f()));
                hashMap.put("brmt", Float.valueOf(aVar.g()));
                hashMap.put("spmt", Float.valueOf(aVar.h()));
                arrayList.add(hashMap);
            } catch (Throwable th) {
                FlyLog.getInstance().d("[cl] glfe " + th, new Object[0]);
            }
        }
        return arrayList;
    }

    public static void a(String str, File file, String str2, String str3) throws Throwable {
        Object obj;
        Object invokeInstanceMethod = ReflectHelper.invokeInstanceMethod(FlySDK.getContext(), cn.fly.commons.n.a("014Hch0dgHcb*eb^dgdgdcbiQb4ba4dHbh"), new Object[0]);
        ReflectHelper.importClass(cn.fly.commons.n.a("028RbaEbeBbbbgcfbjdgcadg.gdCbdbjdj@dFcgcb@ebJdgdgdcbi1bMbaAdIbh"), cn.fly.commons.n.a("028RbaEbeBbbbgcfbjdgcadg.gdCbdbjdj@dFcgcb@ebJdgdgdcbi1bMbaAdIbh"));
        file.setReadOnly();
        File parentFile = file.getParentFile();
        WeakHashMap<String, Object> weakHashMap = k;
        synchronized (weakHashMap) {
            try {
                obj = weakHashMap.get(str);
                if (obj == null) {
                    obj = ReflectHelper.newInstance(cn.fly.commons.n.a("028Kba(be5bbbgcfbjdgcadg_gd)bdbjdj[d-cgcb[ebIdgdgdcbi,b;ba$d1bh"), file.getAbsolutePath(), parentFile.getAbsolutePath(), parentFile.getAbsolutePath(), invokeInstanceMethod);
                    weakHashMap.put(str, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ResHelper.deleteFileAndFolder(parentFile);
        String a2 = cn.fly.commons.f.a((FlyProduct) null);
        final Object invokeInstanceMethod2 = ReflectHelper.invokeInstanceMethod(ReflectHelper.invokeInstanceMethod(obj, cn.fly.commons.n.a("009eUbi'b:bacbMeb%dgdg"), str2), cn.fly.commons.n.a("0097ch>dgCfaAdgfXbiba"), str3, String.class);
        HashMap hashMap = new HashMap();
        hashMap.put(cn.fly.commons.n.a("004@babebgba"), a2);
        hashMap.put(cn.fly.commons.n.a("004Nbdbibgba"), cn.fly.tools.b.c.a(FlySDK.getContext()).d().ao());
        hashMap.put(cn.fly.commons.n.a("010Rdgbacfei2d7bhdgbgbi-c"), Integer.valueOf(FlySDK.SDK_VERSION_CODE));
        hashMap.put(cn.fly.commons.n.a("006bhh>ga;d]ca"), q.a());
        hashMap.put(cn.fly.commons.n.a("009bhh%cjSdaEbh3dg"), FlySDK.getAppSecret());
        hashMap.put(cn.fly.commons.n.a("006Ibabibd-bXbg=c"), FlySDK.getDmn().getDomain());
        hashMap.put(cn.fly.commons.n.a("010Zcdbibh'ad?diAgghDdg"), Boolean.valueOf(FlySDK.checkForceHttps()));
        hashMap.put(cn.fly.commons.n.a("009DcdbibhMadYccVhNbbff"), Boolean.valueOf(FlySDK.checkV6()));
        Long l = (Long) cn.fly.commons.c.a(cn.fly.commons.n.a("004dad8cg"), 5L);
        l.longValue();
        hashMap.put(cn.fly.commons.n.a("004dad cg"), l);
        hashMap.put(cn.fly.commons.n.a("002a.ba"), (String) cn.fly.commons.c.a(cn.fly.commons.n.a("002aHba"), cn.fly.commons.n.a("006Tfcfcfdfdfdfd")));
        hashMap.put("usridt", ad.f());
        hashMap.put("mdp", MDP.class.getName());
        final String fromHashMap = HashonHelper.fromHashMap(hashMap);
        ReflectHelper.invokeInstanceMethod(invokeInstanceMethod2, cn.fly.commons.n.a("0130dgEdg%dbSaadGdgdgbgdd@ed"), Boolean.TRUE);
        cn.fly.commons.i.a().a(15);
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.commons.a.c.5
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    cn.fly.commons.i.a().a(16);
                    ReflectHelper.invokeInstanceMethod(invokeInstanceMethod2, cn.fly.commons.n.a("006]bg+cVbbbicfId"), null, new Object[]{fromHashMap});
                    cn.fly.commons.i.a().a(17);
                    return false;
                } catch (Throwable th2) {
                    cn.fly.commons.i.a().a(7, th2);
                    return false;
                }
            }
        });
    }

    public static long a(String str, Long l) {
        Map map = (Map) cn.fly.commons.c.a(cn.fly.commons.n.a("0054dgBe]bgQgPdg"), (Object) null);
        if (map == null) {
            return 0L;
        }
        return ((Long) ResHelper.forceCast(map.get(str), l)).longValue();
    }
}
