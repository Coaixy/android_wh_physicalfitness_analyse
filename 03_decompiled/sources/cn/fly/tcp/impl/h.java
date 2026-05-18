package cn.fly.tcp.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.commons.FlyProduct;
import cn.fly.commons.ac;
import cn.fly.commons.ad;
import cn.fly.commons.ae;
import cn.fly.commons.j;
import cn.fly.commons.o;
import cn.fly.commons.x;
import cn.fly.mcl.BusinessCallBack;
import cn.fly.mcl.BusinessMessageCallback;
import cn.fly.mcl.BusinessMessageListener;
import cn.fly.mcl.TcpStatus;
import cn.fly.mcl.TcpStatusListener;
import cn.fly.mgs.OnIdChangeListener;
import cn.fly.tcp.c;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.ActivityTracker;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.UIHandler;
import cn.fly.tools.utils.i;
import com.huawei.openalliance.ad.constant.bf;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class h implements d {
    private static volatile h l;

    /* renamed from: a, reason: collision with root package name */
    public long f1334a;
    public String b;
    public ArrayList<String> d;
    public boolean g;
    public boolean h;
    public boolean i;
    public String j;
    public long k;
    private NetworkHelper m;
    private HashonHelper n;
    private f o;
    private String p;
    private String q;
    private Context r;
    private HashMap<Integer, HashSet<BusinessMessageListener>> s;
    private boolean t;
    private cn.fly.tcp.a.b u;
    private TcpStatusListener v;
    private TcpStatus w;
    private OnIdChangeListener x;
    public AtomicLong c = new AtomicLong(0);
    public int e = 270;
    public int f = 500;

    private h() {
        cn.fly.tcp.a.c.a().b("TP tpHelper init");
        this.o = new f(this);
        this.m = new NetworkHelper();
        this.n = new HashonHelper();
        this.s = new HashMap<>();
        this.u = new cn.fly.tcp.a.b(FlySDK.getContext());
        this.r = FlySDK.getContext();
    }

    public static h b() {
        if (l == null) {
            synchronized (h.class) {
                try {
                    if (l == null) {
                        l = new h();
                    }
                } finally {
                }
            }
        }
        return l;
    }

    private String h() {
        ArrayList<FlyProduct> b = ad.b();
        HashMap<String, Object> b2 = o.a().b();
        StringBuilder sb = new StringBuilder("COMMON;" + FlySDK.SDK_VERSION_CODE);
        int size = b.size();
        for (int i = 0; i < size; i++) {
            try {
                FlyProduct flyProduct = b.get(i);
                if (!TextUtils.equals(x.b("006%dcfggbgbfgdf"), flyProduct.getProductTag())) {
                    sb.append(",");
                    sb.append(flyProduct.getProductTag());
                    sb.append(";");
                    sb.append(flyProduct.getSdkver());
                    sb.append(";");
                    sb.append(b2.get(flyProduct.getProductTag()));
                }
            } catch (Throwable unused) {
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (c()) {
            return;
        }
        j();
    }

    private void j() {
        cn.fly.tcp.a.f1306a.execute(new Runnable() { // from class: cn.fly.tcp.impl.h.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (h.this.c()) {
                        return;
                    }
                    if (!h.this.d()) {
                        h.this.e();
                    }
                    h.this.a(new cn.fly.tools.utils.d<Boolean>() { // from class: cn.fly.tcp.impl.h.2.1
                        @Override // cn.fly.tools.utils.d
                        public void a(Boolean bool) {
                        }
                    });
                } catch (Throwable unused) {
                }
            }
        });
    }

    public boolean c() {
        f fVar = this.o;
        return (fVar == null || !fVar.b() || this.c.get() == 0) ? false : true;
    }

    public boolean d() {
        ArrayList<String> arrayList;
        return this.g && this.h && !this.t && (arrayList = this.d) != null && arrayList.size() > 0 && !TextUtils.isEmpty(this.b);
    }

    public void e() {
        boolean z;
        if (TextUtils.isEmpty(this.q) || this.r == null) {
            cn.fly.tcp.a.c.a().b("TPH has not been initialized");
            return;
        }
        try {
            String b = ae.b().b("tcp_config", (String) null);
            if (!TextUtils.isEmpty(b)) {
                HashMap<String, Object> fromJson = HashonHelper.fromJson(b);
                if (fromJson.containsKey("requestTimes")) {
                    Object obj = fromJson.get("requestTimes");
                    if (((obj == null || !(obj instanceof Long)) ? (obj == null || !(obj instanceof Integer)) ? 0L : ((Integer) obj).intValue() : ((Long) obj).longValue()) + 86400000 > System.currentTimeMillis() && b().a(fromJson) && ae.b().b("use_config", true)) {
                        cn.fly.tcp.a.c.a().b("TP cfg src: cc" + b);
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            cn.fly.tcp.a.c.a().b(th.getMessage());
        }
        try {
            cn.fly.tcp.a.c.a().b("TP cfg no cc");
            HashMap hashMap = (HashMap) cn.fly.commons.c.a("sti", (Object) null);
            HashMap<String, Object> hashMap2 = new HashMap<>();
            if (hashMap == null || hashMap.isEmpty() || PSIDManager.a().e()) {
                final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                DH.requester(FlySDK.getContext()).checkNetworkAvailableForce(true).request(new DH.DHResponder() { // from class: cn.fly.tcp.impl.h.6
                    @Override // cn.fly.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                        linkedBlockingQueue.offer(Boolean.valueOf(dHResponse.checkNetworkAvailableForce(new int[0])));
                    }
                });
                try {
                    z = ((Boolean) linkedBlockingQueue.poll(1000L, TimeUnit.MILLISECONDS)).booleanValue();
                } catch (Throwable th2) {
                    cn.fly.tcp.a.c.a().a(th2);
                    z = false;
                }
                cn.fly.tcp.a.c.a().b("TP cfg net: " + z);
                if (z) {
                    cn.fly.tcp.a.c.a().b("TP cfg src: init");
                    NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                    networkTimeOut.readTimout = 10000;
                    networkTimeOut.connectionTimeout = 5000;
                    String str = "/tcp/config/init";
                    HashMap<String, Object> hashMap3 = new HashMap<>();
                    hashMap3.put(x.b("006ciiEdgJe_db"), this.p);
                    hashMap3.put("pushId", PSIDManager.a().d());
                    hashMap3.put("products", h());
                    if (ad.d() == 2) {
                        hashMap3.put(x.b("004<cbcfchcb"), this.q);
                        hashMap3.put(x.b("006ciii%dgdi"), DH.SyncMtd.getPackageName());
                        str = "/tcp/config/v2/init";
                    }
                    String str2 = j.a().a("tcig") + str;
                    cn.fly.tcp.a.c.a().b("TP cf url : " + str2 + " -> bd : " + hashMap3);
                    String httpPostNew = this.m.httpPostNew(str2, hashMap3, null, networkTimeOut);
                    cn.fly.tcp.a.c.a().b("TP cf url : " + str2 + " -> rp : " + httpPostNew);
                    hashMap2 = HashonHelper.fromJson(httpPostNew);
                }
            } else {
                cn.fly.tcp.a.c.a().b("TP cfg src: g*f");
                hashMap2.put(x.b("004b;cjcbCe"), 200);
                hashMap2.put(x.b("004WcbLchc"), hashMap);
            }
            if (hashMap2.isEmpty()) {
                return;
            }
            hashMap2.put("requestTimes", Long.valueOf(System.currentTimeMillis()));
            if (b().a(hashMap2)) {
                ae.b().a("use_config", true);
                ae.b().a("tcp_config", HashonHelper.fromHashMap(hashMap2));
            }
        } catch (Throwable th3) {
            cn.fly.tcp.a.c.a().b(th3.getMessage());
        }
    }

    public void f() {
        this.w = null;
    }

    public void g() {
        if (TextUtils.isEmpty(this.j) || this.k <= 0) {
            String b = ae.b().b("suid", "");
            long b2 = ae.b().b("create_suid_time", 0L);
            if (TextUtils.isEmpty(b)) {
                b = UUID.randomUUID().toString();
            }
            if (b2 <= 0) {
                b2 = System.currentTimeMillis();
            }
            a(b, b2);
        }
    }

    public boolean a() {
        return this.t;
    }

    public void a(String str) {
        this.u.b(str);
    }

    public void a(int i, BusinessMessageListener businessMessageListener) {
        HashSet<BusinessMessageListener> hashSet;
        int i2 = i;
        try {
            cn.fly.tcp.a.c.a().b("TP tpHelper addBMListener: bisType = " + i2 + ", listener = " + businessMessageListener);
            Integer valueOf = Integer.valueOf(i);
            if (businessMessageListener == null) {
                cn.fly.tcp.a.c.a().b("TP tpHelper addBMListener: remove key = " + valueOf);
                this.s.remove(valueOf);
                return;
            }
            if (this.s.containsKey(valueOf)) {
                hashSet = this.s.get(valueOf);
            } else {
                hashSet = new HashSet<>();
                this.s.put(valueOf, hashSet);
            }
            HashSet<BusinessMessageListener> hashSet2 = hashSet;
            hashSet2.add(businessMessageListener);
            if (g.a().b()) {
                cn.fly.tcp.a.c.a().b("TP tpHelper addBMListener: has cached msg");
                List<Map<String, Object>> c = g.a().c();
                ArrayList<Map<String, Object>> arrayList = new ArrayList();
                for (Map<String, Object> map : c) {
                    Object obj = map.get("bisType");
                    int intValue = obj != null ? ((Integer) obj).intValue() : 0;
                    final String str = (String) map.get("workId");
                    final String str2 = (String) map.get(g.f1333a);
                    cn.fly.tcp.a.c.a().b("TP tpHelper addBMListener: cachedBisType = " + intValue + ", target bisType = " + valueOf);
                    if (intValue == i2) {
                        Iterator<BusinessMessageListener> it = hashSet2.iterator();
                        while (it.hasNext()) {
                            final BusinessMessageListener next = it.next();
                            final int i3 = intValue;
                            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.tcp.impl.h.1
                                @Override // android.os.Handler.Callback
                                public boolean handleMessage(Message message) {
                                    if (next == null) {
                                        return false;
                                    }
                                    try {
                                        cn.fly.tcp.a.c.a().b("TP tpHelper addBMListener: callback to messageReceived. bisType: " + i3 + ", workId: " + str + ", msg: " + str2);
                                        next.messageReceived(i3, str, str2);
                                        return false;
                                    } catch (Throwable th) {
                                        cn.fly.tcp.a.c.a().a(th);
                                        return false;
                                    }
                                }
                            });
                        }
                        cn.fly.tcp.a.c.a().b("TP tpHelper addBMListener: mark msg to rm. msg = " + map);
                        arrayList.add(map);
                    }
                    i2 = i;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                for (Map<String, Object> map2 : arrayList) {
                    cn.fly.tcp.a.c.a().b("TP tpHelper addBMListener: rm msg = " + map2);
                    g.a().b(map2);
                }
                return;
            }
            cn.fly.tcp.a.c.a().b("TP tpHelper addBMListener: no cached msg");
        } catch (Throwable th) {
            cn.fly.tcp.a.c.a().b("TP tpHelper addBMListener: error");
            cn.fly.tcp.a.c.a().a(th);
        }
    }

    public void b(final BusinessCallBack<Boolean> businessCallBack) {
        final boolean c = c();
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.tcp.impl.h.5
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                try {
                    BusinessCallBack businessCallBack2 = businessCallBack;
                    if (businessCallBack2 == null) {
                        return false;
                    }
                    businessCallBack2.callback(Boolean.valueOf(c));
                    return false;
                } catch (Throwable th) {
                    cn.fly.tcp.a.c.a().a(th);
                    return false;
                }
            }
        });
    }

    private void b(cn.fly.tools.utils.d<String> dVar) {
        HashMap hashMap = new HashMap();
        try {
            hashMap.put(x.b("006ciiMdg$e=db"), this.p);
            hashMap.put(x.b("006ciii;dgdi"), this.r.getPackageName());
            hashMap.put(x.b("004ifch"), 1);
            hashMap.put("pushId", PSIDManager.a().d());
            if (ad.d() == 2) {
                hashMap.put(x.b("004'cbcfchcb"), this.q);
            }
        } catch (Throwable th) {
            cn.fly.tcp.a.c.a().a(th);
        }
        String fromHashMap = HashonHelper.fromHashMap(hashMap);
        if (dVar != null) {
            dVar.a(fromHashMap);
        }
    }

    private String b(String str, String str2) throws Throwable {
        return Base64.encodeToString(Data.AES128Encode(str, str2), 2);
    }

    private String b(long j) {
        return String.format("%16s", Integer.valueOf(Math.abs(Arrays.hashCode(new long[]{j})))).replaceAll(PPSLabelView.Code, "0").substring(0, 16);
    }

    private HashMap<String, Object> b(HashMap<String, Object> hashMap) {
        return (a(hashMap, x.b("004b.cjcb5e"), 0) == 200 && hashMap.containsKey(x.b("004?cb[chc"))) ? (HashMap) hashMap.get(x.b("004%cb@chc")) : new HashMap<>();
    }

    private HashMap<String, Object> b(String str) {
        HashMap<String, Object> hashMap = new HashMap<>();
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("{")) {
                cn.fly.tcp.a.c.a().b(str);
                return b(HashonHelper.fromJson(str));
            }
        } catch (Throwable th) {
            cn.fly.tcp.a.c.a().a(th);
        }
        return hashMap;
    }

    public void b(TcpStatusListener tcpStatusListener) {
        if (this.v == tcpStatusListener) {
            this.v = null;
        }
    }

    public void b(TcpStatus tcpStatus) {
        TcpStatusListener tcpStatusListener = this.v;
        if (tcpStatusListener != null) {
            TcpStatus tcpStatus2 = this.w;
            if (tcpStatus2 != null) {
                tcpStatus = tcpStatus2;
            }
            tcpStatusListener.onStatus(tcpStatus);
            f();
        }
    }

    public void a(Context context, String str, String str2) {
        this.r = context;
        this.p = str;
        if (!TextUtils.isEmpty(str2)) {
            this.q = str2;
        }
        ActivityTracker.getInstance(context).addTracker(cn.fly.tcp.c.a(new c.a() { // from class: cn.fly.tcp.impl.h.3
            @Override // cn.fly.tcp.c.a
            public void a() {
                h.this.i();
            }

            @Override // cn.fly.tcp.c.a
            public void b() {
                h.this.i();
            }
        }));
        this.u.a();
    }

    public HashMap<String, Object> a(String str, String str2, int i) throws Throwable {
        if (this.o == null) {
            return null;
        }
        cn.fly.tcp.a.c.a().b("TP rg main = " + str + " , bo = " + str2 + " , out = " + i);
        String[] split = str.split(":");
        this.o.a(new InetSocketAddress(split[0], Integer.parseInt(split[1])), true, true, 5000);
        e eVar = new e(1001, b(this.b, str2));
        eVar.c = this.f1334a;
        e eVar2 = this.o.a(eVar).get((long) i, TimeUnit.MILLISECONDS);
        if (eVar2 != null && eVar2.b == 1000) {
            String a2 = a(this.b, eVar2.d);
            eVar2.d = a2;
            return b(a2);
        }
        cn.fly.tcp.a.c.a().b("TP rp : " + eVar2);
        return null;
    }

    public HashMap<String, Object> a(int i, int i2, String str) {
        e eVar;
        if (this.o == null) {
            return null;
        }
        try {
            String b = b(this.c.get());
            cn.fly.tcp.a.c.a().b("TP sd ty = " + i + " , bo = " + str + " , out = " + i2);
            if (TextUtils.isEmpty(str)) {
                eVar = new e(i);
            } else {
                eVar = new e(i, b(b, str));
            }
            c a2 = this.o.a(eVar);
            if (a2 != null) {
                e eVar2 = a2.get(i2, TimeUnit.MILLISECONDS);
                if (eVar2 != null && eVar2.b == 1000) {
                    String a3 = a(b, eVar2.d);
                    eVar2.d = a3;
                    return b(a3);
                }
                cn.fly.tcp.a.c.a().b("TP rp : " + eVar2);
                return null;
            }
            cn.fly.tcp.a.c.a().b("TP rp : null");
            return null;
        } catch (Throwable th) {
            cn.fly.tcp.a.c.a().a(th);
            return null;
        }
    }

    private c a(long j) {
        if (this.o == null) {
            return null;
        }
        try {
            e eVar = new e(1005);
            eVar.c = j;
            c a2 = this.o.a(eVar);
            cn.fly.tcp.a.c.a().b("TP sd ty = " + eVar.b + " , u = " + j + " bo : " + eVar.d);
            return a2;
        } catch (Throwable th) {
            cn.fly.tcp.a.c.a().a(th);
            return null;
        }
    }

    private void a(long j, boolean z) {
        if (this.o != null) {
            try {
                String b = b(this.c.get());
                HashMap hashMap = new HashMap();
                hashMap.put("repeat", Boolean.valueOf(z));
                String fromHashMap = HashonHelper.fromHashMap(hashMap);
                e eVar = new e(1007, b(b, fromHashMap));
                eVar.c = j;
                this.o.a(eVar);
                cn.fly.tcp.a.c.a().b("TP sd ty = " + eVar.b + " , u = " + j + " bo : " + fromHashMap);
            } catch (Throwable th) {
                cn.fly.tcp.a.c.a().a(th);
            }
        }
    }

    public boolean a(int i, int i2) {
        if (i2 >= 4) {
            return false;
        }
        if (a(1002, i, (String) null) != null) {
            return true;
        }
        if (i2 != 0 && i2 != 1) {
            a(3000, i2 + 1);
            return false;
        }
        a(1000, i2 + 1);
        return false;
    }

    public void a(BusinessCallBack<Boolean> businessCallBack) {
        boolean c = c();
        if (businessCallBack != null) {
            businessCallBack.callback(Boolean.valueOf(c));
        }
        if (c) {
            return;
        }
        cn.fly.tcp.a.f1306a.execute(new Runnable() { // from class: cn.fly.tcp.impl.h.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (!h.b().d()) {
                        h.b().e();
                    }
                    h.this.a(new cn.fly.tools.utils.d<Boolean>() { // from class: cn.fly.tcp.impl.h.4.1
                        @Override // cn.fly.tools.utils.d
                        public void a(Boolean bool) {
                        }
                    });
                } catch (Throwable unused) {
                }
            }
        });
    }

    private boolean a(HashMap<String, Object> hashMap) {
        try {
            this.i = false;
            HashMap<String, Object> b = b(hashMap);
            if (b.containsKey("domains") && b.containsKey("uniqueId") && b.containsKey("uniqueKey")) {
                this.d = (ArrayList) b.get("domains");
                this.f1334a = ((Long) b.get("uniqueId")).longValue();
                this.b = (String) b.get("uniqueKey");
                this.e = a(b, "tick", this.e);
                this.g = a(b, bf.J, 0) == 1;
                this.h = a(b, "connectSwitch", 0) == 1;
                this.f = a(b, "wr", this.f);
                if (b.containsKey("determineDomain")) {
                    String str = (String) b.get("determineDomain");
                    if (!TextUtils.isEmpty(str)) {
                        if (this.d == null) {
                            this.d = new ArrayList<>();
                        }
                        this.d.remove(str);
                        this.d.add(0, str);
                    }
                }
                ArrayList<String> arrayList = this.d;
                if (arrayList != null && arrayList.size() > 0 && !TextUtils.isEmpty(this.b)) {
                    cn.fly.tcp.a.c.a().b("tp cfg load: s");
                    return true;
                }
            }
        } catch (Throwable th) {
            cn.fly.tcp.a.c.a().a(th);
        }
        cn.fly.tcp.a.c.a().b("tp cfg load: f");
        return false;
    }

    public void a(cn.fly.tools.utils.d<Boolean> dVar) {
        a(5000, dVar);
    }

    public synchronized void a(final int i, final cn.fly.tools.utils.d<Boolean> dVar) {
        try {
            if (d()) {
                b(new cn.fly.tools.utils.d<String>() { // from class: cn.fly.tcp.impl.h.7
                    @Override // cn.fly.tools.utils.d
                    public void a(String str) {
                        h hVar = h.this;
                        boolean a2 = hVar.a(hVar.i, hVar.d.get(0), 0, str, i);
                        cn.fly.tools.utils.d dVar2 = dVar;
                        if (dVar2 != null) {
                            dVar2.a(Boolean.valueOf(a2));
                        }
                    }
                });
            } else {
                b().a(TcpStatus.obtain(21).setDetailedMsg("unavailable(global: " + this.g + ", connect: " + this.h + ", forceClose:" + this.t + ")"));
                if (dVar != null) {
                    dVar.a(Boolean.FALSE);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean a(boolean z, String str, int i, String str2, int i2) {
        String message;
        try {
            if (i < this.d.size() && i < 3) {
                cn.fly.tcp.a.c.a().b("TP rg domain : " + str + " count : " + i);
                try {
                    HashMap<String, Object> a2 = a(str, str2, i2);
                    if (a2 != null && a2.containsKey(x.b("004h>db9ie"))) {
                        int intValue = ((Integer) a2.get(x.b("004h+db ie"))).intValue();
                        if (intValue == 1 && a2.containsKey(x.b("005hNcjdgJed"))) {
                            this.c.set(((Long) a2.get(x.b("005hHcjdg%ed"))).longValue());
                            b.a().b();
                            cn.fly.tcp.a.c.a().a("TP register success");
                            PSIDManager.a().f();
                            b().a(TcpStatus.obtain(10));
                            return true;
                        }
                        if (intValue == 2 && a2.containsKey(x.b("006+cbcjce^cRch d"))) {
                            String str3 = (String) a2.get(x.b("006^cbcjce=c;ch-d"));
                            if (!TextUtils.isEmpty(str3)) {
                                return a(true, str3, 2, str2, i2);
                            }
                        } else if (intValue == 3) {
                            this.t = true;
                            this.o.a();
                            PSIDManager.a().f();
                            b().a(TcpStatus.obtain(24).setDetailedMsg("Connection out of limit"));
                            return false;
                        }
                    }
                } catch (Throwable th) {
                    cn.fly.tcp.a.c.a().b("TP register exp : " + th.getMessage());
                }
                int i3 = i + 1;
                if (i3 < this.d.size() && !z) {
                    return a(false, this.d.get(i3), i3, str2, i2);
                }
            }
            message = null;
            ae.b().a("tcp_config", (String) null);
            this.d = null;
        } catch (Throwable th2) {
            message = th2.getMessage();
            cn.fly.tcp.a.c.a().a(th2);
        }
        PSIDManager.a().f();
        b().a(TcpStatus.obtain(24).setDetailedMsg("Exception: " + message));
        return false;
    }

    @Override // cn.fly.tcp.impl.d
    public void a(a aVar, e eVar) {
        try {
            c a2 = a(eVar.c);
            if (TextUtils.isEmpty(eVar.d)) {
                return;
            }
            if (this.c.get() == 0) {
                cn.fly.tcp.a.c.a().b("rcv pu5h msg, but send token is 0");
                return;
            }
            eVar.d = a(b(this.c.get()), eVar.d);
            int i = eVar.b;
            if (i != 9001) {
                if (i != 9002) {
                    if (i == 9004) {
                        cn.fly.tcp.a.c.a().b("trans-msg msgType: " + eVar.b + " body = " + eVar.d);
                        return;
                    }
                    return;
                }
                cn.fly.tcp.a.c.a().b("redir-msg msgType: " + eVar.b + " body = " + eVar.d);
                final String str = (String) b(eVar.d).get(x.b("006HcbcjceJc)chEd"));
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                this.i = true;
                b(new cn.fly.tools.utils.d<String>() { // from class: cn.fly.tcp.impl.h.8
                    @Override // cn.fly.tools.utils.d
                    public void a(String str2) {
                        h.this.a(true, str, 2, str2, 5000);
                    }
                });
                return;
            }
            cn.fly.tcp.a.c.a().b("pu5h-msg msgType: " + eVar.b + " body = " + eVar.d);
            HashMap<String, Object> b = b(eVar.d);
            if (b.containsKey(x.b("0045cbQchc"))) {
                int a3 = a(b, "expire", 0);
                String str2 = (String) b.get("workId");
                String str3 = (String) b.get(x.b("004 cbQchc"));
                boolean z = a(b, "needRepeat", 0) == 1;
                int a4 = a(b, x.b("004hAdb(ie"), 0);
                if (a4 != 1 && a4 != 2) {
                    cn.fly.tcp.a.c.a().b("innermsg-pu5h msgType: " + eVar.b + " data = " + str3);
                    boolean a5 = a(eVar.c, str2, a3, a4, str3, a2);
                    if (z) {
                        a(eVar.c, a5);
                        return;
                    }
                    return;
                }
                cn.fly.tcp.a.c.a().b("innermsg-mlp msgType: " + eVar.b + " data = " + str3);
            }
        } catch (Throwable th) {
            cn.fly.tcp.a.c.a().a(th);
        }
    }

    private synchronized boolean a(String str, int i) {
        if (i != 0) {
            if (!TextUtils.isEmpty(str)) {
                if (System.currentTimeMillis() <= this.u.a(str)) {
                    return true;
                }
                this.u.a(str, System.currentTimeMillis() + (i * 1000));
            }
        }
        return false;
    }

    public boolean a(final long j, final String str, int i, final int i2, final String str2, final c cVar) {
        try {
            if (a(str, i)) {
                return true;
            }
            ac.f1180a.execute(new i() { // from class: cn.fly.tcp.impl.h.9
                @Override // cn.fly.tools.utils.i
                public void a() throws Throwable {
                    e eVar;
                    int i3;
                    c cVar2 = cVar;
                    if (cVar2 != null) {
                        try {
                            eVar = cVar2.get(h.this.f, TimeUnit.MILLISECONDS);
                        } catch (Throwable th) {
                            cn.fly.tcp.a.c.a().a(th);
                            eVar = null;
                        }
                        if (eVar != null && eVar.b == 1000) {
                            cn.fly.tcp.a.c.a().b("TP rp acked: ");
                            i3 = 1;
                            h.this.a(j, str, i2, str2, i3);
                        }
                        cn.fly.tcp.a.c.a().b("TP rp : " + eVar);
                    }
                    i3 = 0;
                    h.this.a(j, str, i2, str2, i3);
                }
            });
            return false;
        } catch (Throwable th) {
            cn.fly.tcp.a.c.a().a(th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, final String str, int i, String str2, final int i2) {
        try {
            HashMap fromJson = HashonHelper.fromJson(str2);
            fromJson.put("uniqueId", Long.valueOf(j));
            final String fromHashMap = HashonHelper.fromHashMap(fromJson);
            final Integer valueOf = Integer.valueOf(i);
            if (this.s.containsKey(valueOf)) {
                cn.fly.tcp.a.c.a().b("[dealBusinessMsg]TP Biz msg listener detected, callback directly. bisType: " + valueOf);
                Iterator<BusinessMessageListener> it = this.s.get(valueOf).iterator();
                while (it.hasNext()) {
                    final BusinessMessageListener next = it.next();
                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.tcp.impl.h.10
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            try {
                                BusinessMessageListener businessMessageListener = next;
                                if (businessMessageListener != null) {
                                    if (businessMessageListener instanceof BusinessMessageCallback) {
                                        cn.fly.tcp.a.c.a().b("[dealBusinessMsg]TP callback to messageReceived with st. bisType: " + valueOf + ", workId: " + str + ", msg: " + fromHashMap);
                                        ((BusinessMessageCallback) next).messageReceived(i2, valueOf.intValue(), str, fromHashMap);
                                    } else {
                                        cn.fly.tcp.a.c.a().b("[dealBusinessMsg]TP callback to messageReceived. bisType: " + valueOf + ", workId: " + str + ", msg: " + fromHashMap);
                                        next.messageReceived(valueOf.intValue(), str, fromHashMap);
                                    }
                                }
                                return false;
                            } catch (Throwable th) {
                                cn.fly.tcp.a.c.a().a(th);
                                return false;
                            }
                        }
                    });
                }
                return;
            }
            cn.fly.tcp.a.c.a().b("[dealBusinessMsg]TP No biz msg listener detected, cache msg. bisType: " + valueOf);
            HashMap hashMap = new HashMap();
            hashMap.put("bisType", valueOf);
            hashMap.put("workId", str);
            hashMap.put(g.f1333a, fromHashMap);
            g.a().a(hashMap);
        } catch (Throwable th) {
            cn.fly.tcp.a.c.a().a(th);
        }
    }

    @Override // cn.fly.tcp.impl.d
    public void a(a aVar, Throwable th) {
        cn.fly.tcp.a.c a2 = cn.fly.tcp.a.c.a();
        StringBuilder sb = new StringBuilder();
        sb.append("TP exceptionCaught : ");
        sb.append(th != null ? th.getMessage() : "");
        a2.b(sb.toString());
    }

    @Override // cn.fly.tcp.impl.d
    public void a(a aVar) {
        cn.fly.tcp.a.c.a().b("TP sessionOpened");
    }

    @Override // cn.fly.tcp.impl.d
    public void a(a aVar, boolean z) {
        cn.fly.tcp.a.c.a().b("TP sessionClosed " + z);
        b.a().c();
        if (z) {
            j();
        }
    }

    public String a(String str, String str2) throws Throwable {
        return Data.AES128Decode(str, Base64.decode(str2, 2));
    }

    public static int a(HashMap<String, Object> hashMap, String str, int i) {
        if (hashMap != null && hashMap.containsKey(str)) {
            Object obj = hashMap.get(str);
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
        }
        return i;
    }

    public void a(TcpStatusListener tcpStatusListener) {
        cn.fly.tcp.a.c.a().b("reg TpSt lis. prev: " + this.v + ", curr: " + tcpStatusListener);
        this.v = tcpStatusListener;
    }

    public void a(TcpStatus tcpStatus) {
        this.w = tcpStatus;
    }

    public synchronized void a(String str, long j) {
        try {
            if (this.x != null && !String.valueOf(this.j).equals(str)) {
                this.x.onChanged(this.j, str);
            }
            this.j = str;
            this.k = j;
            ae.b().a("suid", this.j);
            ae.b().a("create_suid_time", this.k);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void a(OnIdChangeListener onIdChangeListener) {
        this.x = onIdChangeListener;
    }
}
