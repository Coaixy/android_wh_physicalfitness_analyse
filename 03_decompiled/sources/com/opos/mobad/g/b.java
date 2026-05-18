package com.opos.mobad.g;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.heytap.msp.opos.sv.api.params.ErrorCode;
import com.opos.mobad.ad.c;
import com.opos.mobad.ad.g;
import com.opos.mobad.c.a.d;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {
    private Handler c;

    /* renamed from: a, reason: collision with root package name */
    private HashMap<Integer, com.opos.mobad.ad.c> f8336a = new HashMap<>();
    private HashMap<Integer, Boolean> b = new HashMap<>();
    private boolean d = false;

    public int a(int i) {
        if (!this.b.containsKey(Integer.valueOf(i))) {
            return 2;
        }
        if (com.opos.mobad.c.b.a().a(i)) {
            return this.b.get(Integer.valueOf(i)).booleanValue() ? 0 : 1;
        }
        return 3;
    }

    public com.opos.mobad.ad.c b(int i) {
        return this.f8336a.get(Integer.valueOf(i));
    }

    public synchronized c.a a(Context context, Integer num, com.opos.mobad.ad.c cVar) {
        if (this.f8336a.containsKey(num)) {
            return new c.a(true, "");
        }
        c.a a2 = cVar.a(context);
        if (a2 == null) {
            com.opos.cmn.an.f.a.c("AdCreatorController", "creator check null:" + num);
            return new c.a(false, ErrorCode.ERROR_MSG_UNKNOWN_ERROR);
        }
        if (a2.f7972a) {
            this.f8336a.put(num, cVar);
            this.b.put(num, Boolean.FALSE);
            return a2;
        }
        com.opos.cmn.an.f.a.d("AdCreatorController", "error:" + a2.b);
        return a2;
    }

    public synchronized void b() {
        Iterator<Integer> it = this.f8336a.keySet().iterator();
        while (it.hasNext()) {
            this.f8336a.get(it.next()).b();
        }
    }

    private void a(Context context) {
        if (this.c != null) {
            return;
        }
        synchronized (this) {
            try {
                if (this.c == null) {
                    this.c = new Handler(context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context, com.opos.mobad.c.a.d dVar, boolean z) {
        com.opos.cmn.an.f.a.b("DispatchController", "initCreatorIfNeed done");
        com.opos.cmn.an.f.a.a("AdCreatorController", "init creator size:" + this.f8336a.size() + ".CreateMap:" + this.f8336a.toString());
        String str = context.getApplicationInfo().name;
        if (TextUtils.isEmpty(str)) {
            str = context.getPackageName();
        }
        boolean z2 = true;
        for (Integer num : this.f8336a.keySet()) {
            String b = dVar.b(num.intValue());
            String c = dVar.c(num.intValue());
            String d = dVar.d(num.intValue());
            com.opos.mobad.ad.c cVar = this.f8336a.get(num);
            com.opos.cmn.an.f.a.a("AdCreatorController", "init creator channelAppId:" + b + "," + d);
            if ((!TextUtils.isEmpty(b) || num.intValue() == d.a.g) && !((num.intValue() == d.a.i && TextUtils.isEmpty(d)) || ((num.intValue() == d.a.l && TextUtils.isEmpty(d)) || !com.opos.mobad.c.b.a().a(num.intValue()) || a(num.intValue(), b)))) {
                this.b.put(num, Boolean.TRUE);
                cVar.a(context, b, str, c, z, new g() { // from class: com.opos.mobad.g.b.2
                    @Override // com.opos.mobad.ad.g
                    public void a() {
                        com.opos.cmn.an.f.a.b("AdCreatorController", "init channel success:");
                    }

                    @Override // com.opos.mobad.ad.g
                    public void a(String str2) {
                        com.opos.cmn.an.f.a.b("AdCreatorController", "init channel fail:" + str2);
                    }
                });
            } else {
                z2 = false;
            }
        }
        this.d = z2;
    }

    public void a(final Context context, final com.opos.mobad.c.a.d dVar, final boolean z) {
        com.opos.cmn.an.f.a.b("DispatchController", "initCreatorIfNeed");
        if (context.getMainLooper().getThread() == Thread.currentThread()) {
            b(context, dVar, z);
        } else {
            a(context);
            this.c.post(new Runnable() { // from class: com.opos.mobad.g.b.1
                @Override // java.lang.Runnable
                public void run() {
                    b.this.b(context, dVar, z);
                }
            });
        }
    }

    public boolean a() {
        return this.f8336a.containsKey(Integer.valueOf(d.a.f8034a));
    }

    private boolean a(int i, String str) {
        if (i == d.a.d && !TextUtils.isEmpty(str)) {
            return "1200431650".equals(str);
        }
        return false;
    }
}
