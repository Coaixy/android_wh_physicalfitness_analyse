package com.kwad.sdk.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.sdk.components.p;
import com.kwad.sdk.core.c.d;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.f;
import com.kwad.sdk.service.a.h;
import com.kwad.sdk.utils.au;
import com.kwad.sdk.utils.n;
import com.kwad.sdk.utils.t;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private static final Map<String, String> aIf = new HashMap();
    private final AtomicBoolean Si;
    private final AtomicBoolean aIg;
    private final AtomicBoolean aIh;
    private final AtomicBoolean aIi;
    private final List<String> aIj;
    private final List<String> aIk;
    private final d aIl;
    private final BroadcastReceiver aIm;
    private Context mContext;
    private final List<com.kwad.sdk.app.a> mListeners;

    public static class a {
        private static final b aIp = new b(0);
    }

    public /* synthetic */ b(byte b) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(Context context, @NonNull String str) {
        c.d("AppInstallManager", "installApp packageName: " + str);
        G(context, str);
        df(str);
        E(context, str);
    }

    private void E(Context context, String str) {
        com.kwad.sdk.core.c.b.LQ();
        if (com.kwad.sdk.core.c.b.isAppOnForeground()) {
            F(context, str);
            return;
        }
        this.aIj.add(str);
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.a(new d() { // from class: com.kwad.sdk.app.b.4
            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            public final void onBackToForeground() {
                if (b.this.aIj.size() > 0) {
                    for (int i = 0; i < b.this.aIj.size(); i++) {
                        b.F(b.this.mContext, (String) b.this.aIj.get(i));
                    }
                    b.this.aIj.clear();
                }
                com.kwad.sdk.core.c.b.LQ();
                com.kwad.sdk.core.c.b.b((com.kwad.sdk.core.c.c) this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void F(Context context, @NonNull String str) {
        try {
            p pVar = (p) com.kwad.sdk.components.d.f(p.class);
            if (pVar == null || !t.UB()) {
                return;
            }
            ((com.kwad.sdk.service.a.b) ServiceProvider.get(com.kwad.sdk.service.a.b.class)).e(pVar.e(context, str), 1);
        } catch (Throwable th) {
            c.printStackTrace(th);
        }
    }

    private static void G(Context context, String str) {
        str.hashCode();
        switch (str) {
            case "com.tencent.mm":
                aIf.put("com.tencent.mm", n.S(context, "com.tencent.mm"));
                break;
            case "com.kuaishou.nebula":
                aIf.put("com.kuaishou.nebula", n.S(context, "com.kuaishou.nebula"));
                break;
            case "com.smile.gifmaker":
                aIf.put("com.smile.gifmaker", n.S(context, "com.smile.gifmaker"));
                break;
        }
    }

    public static b HK() {
        return a.aIp;
    }

    private void HL() {
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.a(new d() { // from class: com.kwad.sdk.app.b.2
            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            public final void onBackToBackground() {
                super.onBackToBackground();
                try {
                    b.this.HP();
                } catch (Throwable th) {
                    c.printStackTraceOnly(th);
                }
            }

            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            public final void onBackToForeground() {
                super.onBackToForeground();
                try {
                    b.this.HO();
                    b.this.HQ();
                } catch (Throwable th) {
                    c.printStackTraceOnly(th);
                }
            }
        });
    }

    private void HM() {
        if (this.aIi.get()) {
            return;
        }
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.a(this.aIl);
        this.aIi.set(true);
    }

    private void HN() {
        if (this.aIi.get()) {
            com.kwad.sdk.core.c.b.LQ();
            com.kwad.sdk.core.c.b.b((com.kwad.sdk.core.c.c) this.aIl);
            this.aIi.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void HO() {
        Context TU = ServiceProvider.TU();
        bw(TU);
        Iterator<AdTemplate> it = ((f) ServiceProvider.get(f.class)).Fz().iterator();
        while (it.hasNext()) {
            AdInfo eM = e.eM(it.next());
            int bF = com.kwad.sdk.core.response.b.a.bF(eM);
            String aC = com.kwad.sdk.core.response.b.a.aC(eM);
            if (bF != 12) {
                if (au.ax(TU, aC)) {
                    D(TU, aC);
                }
            } else if (!au.ax(TU, aC)) {
                dc(aC);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void HP() {
        if (this.Si.get()) {
            ServiceProvider.TU().unregisterReceiver(this.aIm);
            this.Si.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void HQ() {
        if (this.Si.get()) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        ServiceProvider.TU().registerReceiver(this.aIm, intentFilter);
        this.Si.set(true);
    }

    private synchronized void bv(Context context) {
        if (this.aIg.get()) {
            return;
        }
        G(context, "com.smile.gifmaker");
        G(context, "com.kuaishou.nebula");
        G(context, "com.tencent.mm");
        this.aIg.set(true);
    }

    private void bw(Context context) {
        if (this.aIg.get()) {
            for (String str : aIf.keySet()) {
                String str2 = aIf.get(str);
                String S = n.S(context, str);
                if (!TextUtils.isEmpty(S) && !TextUtils.equals(str2, S)) {
                    D(context, str);
                } else if (TextUtils.isEmpty(S) && !TextUtils.isEmpty(str2)) {
                    dc(str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dc(@NonNull String str) {
        c.d("AppInstallManager", "unInstallApp packageName: " + str);
        dh(str);
        dg(str);
        dd(str);
    }

    private void dd(String str) {
        com.kwad.sdk.core.c.b.LQ();
        if (com.kwad.sdk.core.c.b.isAppOnForeground()) {
            de(str);
            return;
        }
        this.aIk.add(str);
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.a(new d() { // from class: com.kwad.sdk.app.b.5
            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            public final void onBackToForeground() {
                if (b.this.aIk.size() > 0) {
                    for (int i = 0; i < b.this.aIk.size(); i++) {
                        b.de((String) b.this.aIk.get(i));
                    }
                    b.this.aIk.clear();
                }
                com.kwad.sdk.core.c.b.LQ();
                com.kwad.sdk.core.c.b.b((com.kwad.sdk.core.c.c) this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void de(@NonNull String str) {
        try {
            p pVar = (p) com.kwad.sdk.components.d.f(p.class);
            if (pVar == null || !t.UB()) {
                return;
            }
            ((com.kwad.sdk.service.a.b) ServiceProvider.get(com.kwad.sdk.service.a.b.class)).e(pVar.B(str), 2);
        } catch (Throwable th) {
            c.printStackTrace(th);
        }
    }

    private void df(String str) {
        Iterator<com.kwad.sdk.app.a> it = this.mListeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().T(str);
            } catch (Throwable th) {
                c.printStackTrace(th);
            }
        }
    }

    private void dg(String str) {
        Iterator<com.kwad.sdk.app.a> it = this.mListeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().U(str);
            } catch (Throwable th) {
                c.printStackTrace(th);
            }
        }
    }

    private static void dh(String str) {
        str.hashCode();
        switch (str) {
            case "com.tencent.mm":
                aIf.put("com.tencent.mm", "");
                break;
            case "com.kuaishou.nebula":
                aIf.put("com.kuaishou.nebula", "");
                break;
            case "com.smile.gifmaker":
                aIf.put("com.smile.gifmaker", "");
                break;
        }
    }

    public final String getVersion(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        bv(context);
        return aIf.get(str);
    }

    public final synchronized void init() {
        try {
            if (this.aIh.get()) {
                return;
            }
            if (((h) ServiceProvider.get(h.class)).Gd()) {
                HN();
                if (((h) ServiceProvider.get(h.class)).Gc()) {
                    com.kwad.sdk.core.c.b.LQ();
                    if (com.kwad.sdk.core.c.b.isAppOnForeground()) {
                        HQ();
                    }
                    HL();
                } else {
                    HQ();
                }
                this.aIh.set(true);
            }
        } catch (Throwable th) {
            c.printStackTraceOnly(th);
        }
    }

    private b() {
        this.aIg = new AtomicBoolean();
        this.aIh = new AtomicBoolean();
        this.Si = new AtomicBoolean();
        this.aIi = new AtomicBoolean();
        this.mListeners = new CopyOnWriteArrayList();
        this.aIj = new CopyOnWriteArrayList();
        this.aIk = new CopyOnWriteArrayList();
        this.aIl = new d() { // from class: com.kwad.sdk.app.b.1
            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            public final void onBackToForeground() {
                super.onBackToForeground();
                try {
                    b.this.HO();
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        };
        this.aIm = new BroadcastReceiver() { // from class: com.kwad.sdk.app.b.3
            Intent aIo;

            private boolean d(Intent intent) {
                boolean z = TextUtils.equals(this.aIo.getAction(), intent.getAction()) && this.aIo.getFlags() == intent.getFlags() && TextUtils.equals(this.aIo.getDataString(), intent.getDataString());
                this.aIo = intent;
                return z;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                Uri data;
                if (intent == null) {
                    return;
                }
                try {
                    if (this.aIo == null) {
                        this.aIo = intent;
                    } else if (d(intent)) {
                        return;
                    }
                    c.d("AppInstallManager", "onReceive intent: " + intent.toString());
                    String action = intent.getAction();
                    if (TextUtils.isEmpty(action) || (data = intent.getData()) == null) {
                        return;
                    }
                    String schemeSpecificPart = data.getSchemeSpecificPart();
                    if (TextUtils.isEmpty(schemeSpecificPart)) {
                        return;
                    }
                    b.this.mContext = context;
                    if (TextUtils.equals("android.intent.action.PACKAGE_ADDED", action)) {
                        b.this.D(context, schemeSpecificPart);
                    } else if (TextUtils.equals("android.intent.action.PACKAGE_REMOVED", action)) {
                        b.this.dc(schemeSpecificPart);
                    }
                } catch (Throwable th) {
                    c.printStackTrace(th);
                }
            }
        };
    }

    public final void b(com.kwad.sdk.app.a aVar) {
        if (aVar == null) {
            return;
        }
        HM();
        this.mListeners.remove(aVar);
    }

    public final void a(com.kwad.sdk.app.a aVar) {
        if (aVar == null) {
            return;
        }
        HM();
        this.mListeners.add(aVar);
    }
}
