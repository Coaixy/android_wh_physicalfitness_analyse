package cn.fly.commons;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import com.amap.api.col.p0003nsl.nt;
import com.umeng.analytics.pro.aw;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class k {
    private static k b = new k();
    private volatile boolean c = false;
    private volatile long d = 0;
    private final ConcurrentHashMap<String, Object> e = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Object> f = new ConcurrentHashMap<>();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f1272a = new AtomicBoolean(false);

    private k() {
    }

    private boolean d() {
        long b2 = cn.fly.tools.utils.h.a(FlySDK.getContext()).b("ncat", 0L);
        if (b2 > 0) {
            if (System.currentTimeMillis() - b2 <= 604800000) {
                return true;
            }
            cn.fly.tools.utils.h.a(FlySDK.getContext()).a("ncat");
        }
        return false;
    }

    private boolean e() {
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        DH.requester(FlySDK.getContext()).getCarrierStrict(false).request(new DH.DHResponder() { // from class: cn.fly.commons.k.2
            @Override // cn.fly.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                String carrierStrict = dHResponse.getCarrierStrict(new int[0]);
                if (!TextUtils.isEmpty(carrierStrict) && !TextUtils.equals("-1", carrierStrict)) {
                    linkedBlockingQueue.offer(Boolean.valueOf(!carrierStrict.startsWith("460")));
                }
                linkedBlockingQueue.offer(Boolean.valueOf(!k.this.a(FlySDK.getContext())));
            }
        });
        try {
            Boolean bool = (Boolean) linkedBlockingQueue.poll(120L, TimeUnit.MILLISECONDS);
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean b() {
        return a(false);
    }

    public ConcurrentHashMap<String, Object> c() {
        return this.e;
    }

    private synchronized boolean b(boolean z) {
        long longValue;
        String str;
        boolean z2;
        try {
            if (z) {
                HashMap fromJson = HashonHelper.fromJson(ae.b().e());
                if (fromJson.isEmpty()) {
                    fromJson = HashonHelper.fromJson(ae.b().d());
                }
                longValue = ((Long) ResHelper.forceCast(fromJson.get(cn.fly.commons.a.l.a("004gdg9fj")), 5L)).longValue() * 1000;
                str = (String) ResHelper.forceCast(fromJson.get(cn.fly.commons.a.l.a("002dDed")), cn.fly.commons.a.l.a("006Jififigigigig"));
            } else {
                longValue = ((Long) c.a(cn.fly.commons.a.l.a("004gdg+fj"), 5L)).longValue() * 1000;
                str = (String) c.a(cn.fly.commons.a.l.a("002dIed"), cn.fly.commons.a.l.a("006?ififigigigig"));
            }
            if (this.d != 0 && System.currentTimeMillis() - this.d <= longValue) {
                return this.c;
            }
            if (!a(str) && !d()) {
                z2 = false;
                if (this.d != 0 || z2 != this.c) {
                    c(z2);
                }
                this.d = System.currentTimeMillis();
                this.c = z2;
                return z2;
            }
            z2 = true;
            if (this.d != 0) {
            }
            c(z2);
            this.d = System.currentTimeMillis();
            this.c = z2;
            return z2;
        } catch (Throwable th) {
            FlyLog.getInstance().e(th);
            return true;
        }
    }

    private void c(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(cn.fly.commons.a.l.a("005dhge-ek"), Integer.valueOf(!z ? 1 : 0));
        hashMap.put(cn.fly.commons.a.l.a("002*ehDd"), ResHelper.forceCast(this.e.get(cn.fly.commons.a.l.a("002*ehDd")), 0));
        hashMap.put(cn.fly.commons.a.l.a("002*ehed"), ResHelper.forceCast(this.e.get(cn.fly.commons.a.l.a("002*ehed")), 0));
        hashMap.put(cn.fly.commons.a.l.a("0025ee)k"), ResHelper.forceCast(this.e.get(cn.fly.commons.a.l.a("0025ee)k")), 0));
        hashMap.put(cn.fly.commons.a.l.a("002@ghQk"), ResHelper.forceCast(this.e.get(cn.fly.commons.a.l.a("002@ghQk")), 0));
        hashMap.put(cn.fly.commons.a.l.a("002EekRj"), ResHelper.forceCast(this.e.get(cn.fly.commons.a.l.a("002EekRj")), 0));
        hashMap.put(cn.fly.commons.a.l.a("002Rfj=k"), ResHelper.forceCast(this.e.get(cn.fly.commons.a.l.a("002Rfj=k")), 0));
        hashMap.put("ncr", Integer.valueOf(d() ? 1 : 0));
        long currentTimeMillis = System.currentTimeMillis();
        HashMap<String, Object> hashMap2 = new HashMap<>();
        hashMap2.put(cn.fly.commons.a.l.a("004j8fd(kg"), "ECMT");
        hashMap2.put(cn.fly.commons.a.l.a("004TedTeje"), hashMap);
        hashMap2.put(cn.fly.commons.a.l.a("008+edCejgjQejeg0g"), Long.valueOf(currentTimeMillis));
        d.a().a(currentTimeMillis, hashMap2);
    }

    public static k a() {
        return b;
    }

    public synchronized boolean a(boolean z) {
        return !b(z);
    }

    private boolean a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            char[] charArray = str.toCharArray();
            HashMap hashMap = new HashMap();
            boolean z = false;
            for (int i = 0; i < charArray.length; i++) {
                char c = charArray[i];
                if (c == '1') {
                    z |= a(i);
                } else if (c != '0') {
                    List list = (List) hashMap.get(Character.valueOf(c));
                    if (list == null) {
                        list = new ArrayList();
                    }
                    list.add(Integer.valueOf(i));
                    hashMap.put(Character.valueOf(charArray[i]), list);
                }
            }
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
                boolean z2 = true;
                while (it2.hasNext()) {
                    z2 &= a(((Integer) it2.next()).intValue());
                }
                z |= z2;
            }
            return z;
        } catch (Throwable th) {
            FlyLog.getInstance().e(th);
            return true;
        }
    }

    private boolean b(String str) {
        String d = C1257r.d();
        if (TextUtils.isEmpty(d) || d.length() < str.length()) {
            return false;
        }
        String[] split = d.split("");
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (int i = 0; i < charArray.length; i++) {
            char c = charArray[i];
            if (c == '1') {
                z |= TextUtils.equals(split[i], "1");
            } else if (c == '2') {
                arrayList.add(Integer.valueOf(i));
            }
        }
        if (arrayList.size() <= 0) {
            return z;
        }
        Iterator it = arrayList.iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            z2 &= TextUtils.equals(split[((Integer) it.next()).intValue()], "1");
        }
        return z | z2;
    }

    private boolean a(final int i) {
        final boolean[] zArr = {true};
        DH.RequestBuilder requester = DH.requester(FlySDK.getContext());
        if (i == 0) {
            requester.checkUA();
        } else if (i == 1) {
            requester.usbEnable();
        } else if (i == 2) {
            requester.vpn();
        } else if (i == 3) {
            requester.isMwpy();
        } else if (i == 4) {
            requester.isRooted();
        } else if (i == 5) {
            requester.cx();
        }
        requester.request(new DH.DHResponder() { // from class: cn.fly.commons.k.1
            @Override // cn.fly.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                int i2 = i;
                if (i2 == 0) {
                    zArr[0] = dHResponse.checkUA();
                    k.this.e.put(cn.fly.commons.a.l.a("002TehNd"), Integer.valueOf(zArr[0] ? 1 : 0));
                    return;
                }
                if (i2 == 1) {
                    zArr[0] = dHResponse.usbEnable();
                    k.this.e.put(cn.fly.commons.a.l.a("002^ehed"), Integer.valueOf(zArr[0] ? 1 : 0));
                    return;
                }
                if (i2 == 2) {
                    zArr[0] = dHResponse.vpn();
                    k.this.e.put(cn.fly.commons.a.l.a("002Bee8k"), Integer.valueOf(zArr[0] ? 1 : 0));
                    return;
                }
                if (i2 == 3) {
                    zArr[0] = dHResponse.isMwpy();
                    k.this.e.put(cn.fly.commons.a.l.a("002$ghAk"), Integer.valueOf(zArr[0] ? 1 : 0));
                } else if (i2 == 4) {
                    zArr[0] = dHResponse.isRooted();
                    k.this.e.put(cn.fly.commons.a.l.a("002Eek:j"), Integer.valueOf(zArr[0] ? 1 : 0));
                } else {
                    if (i2 != 5) {
                        return;
                    }
                    zArr[0] = dHResponse.cx();
                    k.this.e.put(cn.fly.commons.a.l.a("002,fjCk"), Integer.valueOf(zArr[0] ? 1 : 0));
                }
            }
        });
        return zArr[0];
    }

    public boolean a(HashMap<String, Object> hashMap) {
        try {
            List<String> list = (List) ResHelper.forceCast(hashMap.get(nt.j), null);
            if (list != null && list.size() > 0) {
                boolean z = false;
                for (String str : list) {
                    if (str.contains(",")) {
                        boolean z2 = true;
                        for (String str2 : str.split(",")) {
                            z2 &= a(str2, hashMap);
                        }
                        z |= z2;
                    } else {
                        z |= a(str, hashMap);
                    }
                }
                this.e.put(cn.fly.commons.a.l.a("006HfkOk0eiekMgXgj"), Boolean.valueOf(!z));
                return !z;
            }
        } catch (Throwable th) {
            FlyLog.getInstance().e(th);
        }
        this.e.put(cn.fly.commons.a.l.a("006CfkMk2eiekWgEgj"), Boolean.TRUE);
        return true;
    }

    private boolean b(final ArrayList<Boolean> arrayList, final List<String> list) {
        DH.RequestBuilder requester = DH.requester(FlySDK.getContext());
        if (list == null || list.size() == 0) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            requester.isPackageInstalled(it.next());
        }
        final boolean[] zArr = {false};
        requester.request(new DH.DHResponder() { // from class: cn.fly.commons.k.4
            @Override // cn.fly.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                for (int i = 0; i < list.size(); i++) {
                    boolean isPackageInstalled = dHResponse.isPackageInstalled(i);
                    arrayList.add(Boolean.valueOf(isPackageInstalled));
                    boolean[] zArr2 = zArr;
                    boolean z = isPackageInstalled | zArr2[0];
                    zArr2[0] = z;
                    if (z) {
                        return;
                    }
                }
            }
        });
        return zArr[0];
    }

    private boolean a(String str, HashMap<String, Object> hashMap) {
        boolean z;
        if (TextUtils.equals(str, "a")) {
            z = ((Integer) ResHelper.forceCast(hashMap.get("a"), 0)).intValue() == 1 && e();
            this.f.put("a", Boolean.valueOf(z));
            return z;
        }
        if (TextUtils.equals(str, "p")) {
            List<String> list = (List) ResHelper.forceCast(hashMap.get("p"), null);
            ArrayList<Boolean> arrayList = new ArrayList<>();
            boolean b2 = b(arrayList, list);
            this.f.put("p", arrayList);
            return b2;
        }
        if (TextUtils.equals(str, "fp")) {
            List<String> list2 = (List) ResHelper.forceCast(hashMap.get("fp"), null);
            ArrayList<Boolean> arrayList2 = new ArrayList<>();
            boolean b3 = b(arrayList2, list2);
            this.f.put("fp", arrayList2);
            return b3;
        }
        if (TextUtils.equals(str, "s")) {
            boolean a2 = a(new ArrayList<>(), (List<String>) ResHelper.forceCast(hashMap.get("s"), null));
            this.f.put("s", Boolean.valueOf(a2));
            return a2;
        }
        if (TextUtils.equals(str, "fs")) {
            boolean a3 = a(new ArrayList<>(), (List<String>) ResHelper.forceCast(hashMap.get("fs"), null));
            this.f.put("fs", Boolean.valueOf(a3));
            return a3;
        }
        if (TextUtils.equals(str, com.kuaishou.weapon.p0.t.t)) {
            z = ((Integer) ResHelper.forceCast(hashMap.get(com.kuaishou.weapon.p0.t.t), 0)).intValue() == 1 && cn.fly.tools.b.c.a(FlySDK.getContext()).d().aE();
            this.f.put(com.kuaishou.weapon.p0.t.t, Boolean.valueOf(z));
            return z;
        }
        if (TextUtils.equals(str, aw.t)) {
            boolean b4 = b((String) ResHelper.forceCast(hashMap.get(aw.t), ""));
            this.f.put(aw.t, Boolean.valueOf(b4));
            return b4;
        }
        if (!TextUtils.equals(str, "fda")) {
            return false;
        }
        boolean a4 = s.a();
        this.f.put("fda", Boolean.valueOf(a4));
        return a4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        return locale.getLanguage().startsWith("zh") && TextUtils.equals(locale.getCountry(), "CN");
    }

    private boolean a(ArrayList<Boolean> arrayList, final List<String> list) {
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        if (list != null && list.size() > 0) {
            DH.RequestBuilder requester = DH.requester(FlySDK.getContext());
            for (int i = 0; i < list.size(); i++) {
                requester.queryIntentServices(new Intent(list.get(i)), 0);
            }
            requester.request(new DH.DHResponder() { // from class: cn.fly.commons.k.3
                @Override // cn.fly.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        List<ResolveInfo> queryIntentServices = dHResponse.queryIntentServices(i2);
                        if (queryIntentServices != null && queryIntentServices.size() > 0) {
                            linkedBlockingQueue.offer(Boolean.TRUE);
                        }
                    }
                    linkedBlockingQueue.offer(Boolean.FALSE);
                }
            });
        }
        try {
            Boolean bool = (Boolean) linkedBlockingQueue.poll(150L, TimeUnit.MILLISECONDS);
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void a(HashMap<String, Object> hashMap, HashMap<String, Object> hashMap2, HashMap<String, Object> hashMap3) {
        try {
            Object obj = this.e.get(cn.fly.commons.a.l.a("006g7egeiekPg?gj"));
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = (Boolean) ResHelper.forceCast(obj, bool);
            boolean booleanValue = bool2.booleanValue();
            Boolean bool3 = (Boolean) ResHelper.forceCast(this.e.get(cn.fly.commons.a.l.a("006Ffk9kPeiek?gVgj")), bool);
            boolean booleanValue2 = bool3.booleanValue();
            HashMap hashMap4 = new HashMap(4);
            hashMap4.put(cn.fly.commons.a.l.a("003(ek]gDgj"), bool2);
            hashMap4.put(cn.fly.commons.a.l.a("0038ekejed"), ResHelper.forceCast(hashMap.get(cn.fly.commons.a.l.a("0038ekejed")), null));
            if (!booleanValue && hashMap2 != null) {
                hashMap4.put(cn.fly.commons.a.l.a("003)gjejed"), ResHelper.forceCast(hashMap2.get(cn.fly.commons.a.l.a("003)gjejed")), null));
            } else {
                hashMap4.put(cn.fly.commons.a.l.a("003^gjejed"), ResHelper.forceCast(hashMap.get(cn.fly.commons.a.l.a("003^gjejed")), null));
            }
            this.e.put(cn.fly.commons.a.l.a("006gMegeiek:g3gj"), HashonHelper.fromHashMap(hashMap4));
            if (booleanValue) {
                HashMap hashMap5 = new HashMap(4);
                hashMap5.put(cn.fly.commons.a.l.a("003:ekJg$gj"), bool3);
                hashMap5.put(cn.fly.commons.a.l.a("003%ekejed"), ResHelper.forceCast(hashMap.get(cn.fly.commons.a.l.a("003%ekejed")), null));
                if (booleanValue2 || hashMap3 == null) {
                    hashMap5.put(cn.fly.commons.a.l.a("003@gjejed"), ResHelper.forceCast(hashMap.get(cn.fly.commons.a.l.a("003@gjejed")), null));
                } else {
                    hashMap5.put(cn.fly.commons.a.l.a("003*gjejed"), ResHelper.forceCast(hashMap3.get(cn.fly.commons.a.l.a("003*gjejed")), null));
                }
                hashMap5.putAll(this.f);
                this.e.put(cn.fly.commons.a.l.a("006QfkKkSeiek5g]gj"), HashonHelper.fromHashMap(hashMap5));
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }
}
