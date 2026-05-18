package com.opos.mobad.service.f;

import android.content.Context;
import android.text.TextUtils;
import com.opos.cmn.biz.monitor.MonitorEvent;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static volatile com.opos.mobad.provider.monitor.a f8706a;

    /* JADX INFO: Access modifiers changed from: private */
    public static com.opos.mobad.provider.monitor.a b(Context context) {
        com.opos.mobad.provider.monitor.a aVar = f8706a;
        if (aVar == null) {
            synchronized (c.class) {
                try {
                    aVar = f8706a;
                    if (aVar == null) {
                        aVar = new com.opos.mobad.provider.monitor.a(context.getApplicationContext());
                        f8706a = aVar;
                    }
                } finally {
                }
            }
        }
        return aVar;
    }

    public static final b a() {
        return new b();
    }

    private static final void b(final Context context, final List<String> list, final MonitorEvent monitorEvent) {
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.service.f.c.1
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    try {
                        c.b(context).a((String) it.next(), monitorEvent);
                    } catch (Exception unused) {
                        com.opos.cmn.an.f.a.b("", "monitor fail");
                    }
                }
            }
        });
    }

    public static final String a(Context context, String str, b bVar) {
        return (context == null || TextUtils.isEmpty(str) || bVar == null) ? str : bVar.a(context, str);
    }

    public static final void a(Context context, List<String> list) {
        if (context == null || list == null || list.size() <= 0) {
            return;
        }
        b(context, list, null);
    }

    public static final void a(Context context, List<String> list, MonitorEvent monitorEvent) {
        if (context == null || list == null || list.size() <= 0) {
            return;
        }
        b(context, list, monitorEvent);
    }
}
