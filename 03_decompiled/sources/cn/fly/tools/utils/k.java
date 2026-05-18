package cn.fly.tools.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C1257r;
import cn.fly.commons.a.l;
import cn.fly.commons.ae;
import cn.fly.commons.o;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import com.google.android.exoplayer2.ExoPlayer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private static volatile k f1562a;
    private BroadcastReceiver b;
    private final ConcurrentHashMap<String, a> c = new ConcurrentHashMap<>();
    private volatile long d = 0;

    public interface a {
        void a();
    }

    private k() {
        this.b = null;
        if (cn.fly.commons.e.c() || cn.fly.commons.e.d()) {
            this.b = new BroadcastReceiver() { // from class: cn.fly.tools.utils.k.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    k.a().a(context, intent);
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(o.a("029deEdcdjdkdidcdl=efi3dlfgdiefdidlelfcfdfcgidhedfkfdegidgi"));
            C1257r.a(this.b, intentFilter);
        }
    }

    public static k a() {
        if (f1562a == null) {
            synchronized (k.class) {
                try {
                    if (f1562a == null) {
                        f1562a = new k();
                    }
                } finally {
                }
            }
        }
        return f1562a;
    }

    public void a(String str, a aVar) {
        if (aVar == null || str == null || this.c.containsKey(str)) {
            return;
        }
        this.c.put(str, aVar);
    }

    public void a(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            if (!o.a("029deAdcdjdkdidcdl)efiRdlfgdiefdidlelfcfdfcgidhedfkfdegidgi").equals(intent.getAction()) || intent.getParcelableExtra(o.a("011efi fgdkdjehee2e$efdk")) == null) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.d > ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                this.d = currentTimeMillis;
                l.a().b(2500L, new i() { // from class: cn.fly.tools.utils.k.2
                    @Override // cn.fly.tools.utils.i
                    public void a() {
                        if (cn.fly.commons.e.j()) {
                            DH.requester(FlySDK.getContext()).getMwfoForce(true).request(new DH.DHResponder() { // from class: cn.fly.tools.utils.k.2.1
                                @Override // cn.fly.tools.utils.DH.DHResponder
                                public void onResponse(DH.DHResponse dHResponse) {
                                    HashMap<String, Object> mwfoForce = dHResponse.getMwfoForce(new int[0]);
                                    if (mwfoForce == null) {
                                        return;
                                    }
                                    String str = (String) mwfoForce.get("ssmt");
                                    String str2 = (String) mwfoForce.get("bsmt");
                                    FlyLog.getInstance().d("[MCM] cdi " + str + " bcdi " + str2 + " len " + k.a().c.size(), new Object[0]);
                                    if (TextUtils.isEmpty(str2) && (TextUtils.isEmpty(str) || o.a("0140iedgTeJeh4eVdkfg5eViffifididcig").equalsIgnoreCase(str))) {
                                        return;
                                    }
                                    TreeMap treeMap = new TreeMap();
                                    treeMap.put("ssmt", str);
                                    treeMap.put("bsmt", str2);
                                    String MD5 = Data.MD5(new JSONObject(treeMap).toString());
                                    String b = ae.b().b(ae.i, (String) null);
                                    if (b == null || !b.equals(MD5)) {
                                        Iterator it = k.this.c.values().iterator();
                                        while (it.hasNext()) {
                                            ((a) it.next()).a();
                                        }
                                    }
                                }
                            });
                        }
                    }
                });
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }
}
