package cn.fly.commons.a;

import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.commons.ae;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class k extends c {
    private long b;
    private ArrayList<HashMap<String, String>> c;

    public k() {
        super(cn.fly.commons.m.a("002lf"), 0L, cn.fly.commons.m.a("004lfLhkfl"), 300L, c.a(cn.fly.commons.m.a("002lf"), (Long) 0L));
        this.b = 0L;
        this.c = null;
        this.b = ae.b().b(ae.b, -1L);
    }

    private HashMap<String, String> b(ArrayList<HashMap<String, String>> arrayList, String str) {
        Iterator<HashMap<String, String>> it = arrayList.iterator();
        while (it.hasNext()) {
            HashMap<String, String> next = it.next();
            if (str.equals(next.get(cn.fly.commons.m.a("003l5gjgl")))) {
                return next;
            }
        }
        return new HashMap<>();
    }

    private byte[] c(ArrayList<HashMap<String, String>> arrayList) {
        new HashonHelper();
        String fromObject = HashonHelper.fromObject(arrayList);
        try {
            return Data.AES128Encode(n(), fromObject);
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            return fromObject.getBytes();
        }
    }

    private ArrayList<HashMap<String, String>> m() {
        ArrayList<HashMap<String, String>> o = o();
        if (o == null) {
            o = new ArrayList<>();
        }
        if (o.isEmpty()) {
            ae.b().a("key_rcdat", System.currentTimeMillis());
        }
        ArrayList<HashMap<String, String>> arrayList = this.c;
        if (arrayList == null || arrayList.isEmpty() || cn.fly.commons.c.f1192a) {
            cn.fly.commons.c.f1192a = false;
            DH.requester(FlySDK.getContext()).getIAForce(false, false).request(new DH.DHResponder() { // from class: cn.fly.commons.a.k.1
                @Override // cn.fly.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                    k.this.c = dHResponse.getIAForce(new int[0]);
                }
            });
        }
        ArrayList<HashMap<String, String>> arrayList2 = this.c;
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                HashMap<String, String> hashMap = arrayList2.get(i);
                String str = hashMap != null ? hashMap.get(cn.fly.commons.m.a("003lFgjgl")) : null;
                if (!TextUtils.isEmpty(str) && a(str)) {
                    HashMap<String, String> b = b(o, str);
                    b.put(cn.fly.commons.m.a("003lSgjgl"), str);
                    b.put(cn.fly.commons.m.a("004gfOfh1h"), hashMap.get(cn.fly.commons.m.a("004gfOfh1h")));
                    b.put(cn.fly.commons.m.a("007Aff9h0flhkfkfm.g"), hashMap.get(cn.fly.commons.m.a("007Aff9h0flhkfkfm.g")));
                    int parseInt = b.get(cn.fly.commons.m.a("008>flfi6gkKfkfh$h4hk")) == null ? 0 : Integer.parseInt(String.valueOf(b.get(cn.fly.commons.m.a("008>flfi6gkKfkfh$h4hk"))));
                    b.put(cn.fly.commons.m.a("008Cflfi=gk7fkfhTh<hk"), (parseInt + b()) + "");
                    if (!a(o, str)) {
                        o.add(b);
                    }
                }
            }
        }
        return o;
    }

    private String n() {
        String model = DH.SyncMtd.getModel();
        return TextUtils.isEmpty(model) ? "sdfntdbdxjdsgsxv" : model;
    }

    private ArrayList<HashMap<String, String>> o() {
        String b = ae.b().b("key_pamtb", (String) null);
        return a(TextUtils.isEmpty(b) ? null : Base64.decode(b, 2));
    }

    @Override // cn.fly.commons.a.c
    public void a() {
        ArrayList<HashMap<String, String>> m = m();
        b(m);
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.b >= ((Long) a(cn.fly.commons.m.a("005lf-glIfl"), (String) 3600L)).longValue() * 1000) {
            a(m);
        }
    }

    private void b(ArrayList<HashMap<String, String>> arrayList) {
        byte[] c = c(arrayList);
        if (c != null) {
            ae.b().a("key_pamtb", Base64.encodeToString(c, 2));
        }
    }

    private ArrayList<HashMap<String, String>> b(String str) {
        try {
            ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
            if (TextUtils.isEmpty(str)) {
                return arrayList;
            }
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(HashonHelper.fromJson(jSONArray.getJSONObject(i).toString()));
            }
            return arrayList;
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            return new ArrayList<>();
        }
    }

    private boolean a(final String str) {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        DH.requester(FlySDK.getContext()).getMpfof(true, str, 0).request(new DH.DHResponder() { // from class: cn.fly.commons.a.k.2
            @Override // cn.fly.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                boolean z = false;
                Object mpfof = dHResponse.getMpfof(new int[0]);
                if (mpfof == null) {
                    atomicBoolean.set(false);
                    return;
                }
                ApplicationInfo a2 = cn.fly.tools.c.a(mpfof, str);
                if (a2 != null) {
                    int i = a2.flags;
                    boolean z2 = (i & 1) == 0 && (i & 128) == 0;
                    boolean z3 = (i & 2097152) == 0;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    if (z2 && z3) {
                        z = true;
                    }
                    atomicBoolean2.set(z);
                }
            }
        });
        return atomicBoolean.get();
    }

    private boolean a(ArrayList<HashMap<String, String>> arrayList, String str) {
        Iterator<HashMap<String, String>> it = arrayList.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().get(cn.fly.commons.m.a("003l9gjgl")))) {
                return true;
            }
        }
        return false;
    }

    private void a(ArrayList<HashMap<String, String>> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        try {
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put(cn.fly.commons.m.a("0082flQheHfmflfe!fk"), Long.valueOf(ae.b().b("key_rcdat", -1L)));
            a(0L, "PRTMT", arrayList, hashMap, false);
        } catch (Throwable unused) {
        }
        long currentTimeMillis = System.currentTimeMillis();
        ae.b().a(ae.b, currentTimeMillis);
        ae.b().b("key_pamtb");
        this.b = currentTimeMillis;
    }

    private ArrayList<HashMap<String, String>> a(byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    return b(Data.AES128PaddingDecode(n().getBytes("UTF-8"), bArr));
                }
            } catch (Throwable th) {
                FlyLog.getInstance().w(th);
                return new ArrayList<>();
            }
        }
        return new ArrayList<>();
    }
}
