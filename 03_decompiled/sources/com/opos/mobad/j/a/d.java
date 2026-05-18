package com.opos.mobad.j.a;

import android.content.Context;
import android.text.TextUtils;
import com.opos.videocache.c;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f8373a = new byte[0];
    private static volatile com.opos.videocache.c b;

    public interface a {
        void a(String str);
    }

    public static final class b implements com.opos.videocache.b.b {

        /* renamed from: a, reason: collision with root package name */
        private Map<String, String> f8376a;

        public b() {
            HashMap hashMap = new HashMap(1);
            this.f8376a = hashMap;
            hashMap.put("Accept-Encoding", "identity");
        }

        @Override // com.opos.videocache.b.b
        public Map<String, String> a(String str) {
            return this.f8376a;
        }
    }

    public static com.opos.videocache.c a(final Context context) {
        com.opos.videocache.c cVar = b;
        if (cVar == null) {
            synchronized (f8373a) {
                try {
                    cVar = b;
                    if (cVar == null) {
                        com.opos.videocache.c a2 = new c.a(context.getApplicationContext()).a(new com.opos.videocache.a.c() { // from class: com.opos.mobad.j.a.d.1
                            @Override // com.opos.videocache.a.c
                            public String a(String str) {
                                return d.b(context, str);
                            }
                        }).a(1073741824L).a(50).a(new b()).a();
                        b = a2;
                        cVar = a2;
                    }
                } finally {
                }
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(Context context, String str) {
        String a2 = com.opos.cmn.d.d.a(context.getApplicationContext(), str);
        return TextUtils.isEmpty(a2) ? com.opos.cmn.d.d.b(context.getApplicationContext(), str) : a2;
    }

    public static String a(Context context, String str, int i) {
        if (i == 3) {
            return str;
        }
        String a2 = (context == null || com.opos.cmn.an.d.a.a(str)) ? "" : a(context).a(str);
        com.opos.cmn.an.f.a.b("VideoProxyUtils", "getProxyUrl=" + a2);
        return a2;
    }

    public static void a(final Context context, final String str, final int i, final a aVar) {
        com.opos.cmn.an.j.b.b(new Runnable() { // from class: com.opos.mobad.j.a.d.2
            @Override // java.lang.Runnable
            public void run() {
                String a2 = d.a(context, str, i);
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(a2);
                }
            }
        });
    }
}
