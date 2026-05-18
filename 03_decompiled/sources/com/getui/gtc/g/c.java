package com.getui.gtc.g;

import android.text.TextUtils;
import com.getui.gtc.api.SdkInfo;
import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.util.ScheduleQueue;
import com.getui.gtc.e.c;
import com.getui.gtc.entity.a;
import com.getui.gtc.f.c;
import com.getui.gtc.f.e;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    String f4750a;
    String b;
    final Map<String, a.C0407a> c;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final c f4756a = new c(0);
    }

    private c() {
        com.getui.gtc.e.c cVar;
        com.getui.gtc.e.c cVar2;
        this.c = new HashMap();
        try {
            this.f4750a = GtcProvider.context().getFilesDir().getAbsolutePath();
            File file = new File(this.f4750a);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.b = this.f4750a + File.separator + "libs";
            File file2 = new File(this.b);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            cVar = c.a.f4735a;
            HashSet<String> hashSet = new HashSet(cVar.f4734a.r);
            for (String str : hashSet) {
                if (a(str)) {
                    cVar2 = c.a.f4735a;
                    cVar2.f4734a.h(str);
                    com.getui.gtc.i.c.a.a("remove: ".concat(String.valueOf(hashSet)));
                }
            }
            com.getui.gtc.dyc.b.a.a(GtcProvider.context(), new e() { // from class: com.getui.gtc.g.c.1
                @Override // com.getui.gtc.f.e
                public final void a(String str2) {
                }

                @Override // com.getui.gtc.f.e
                public final void a(Map<String, String> map, Map<String, String> map2) {
                    com.getui.gtc.e.c cVar3;
                    if (map == null || map2 == null) {
                        return;
                    }
                    com.getui.gtc.entity.a a2 = com.getui.gtc.entity.a.a(map2);
                    com.getui.gtc.entity.a a3 = com.getui.gtc.entity.a.a(map);
                    if (a3 != null) {
                        int size = a3.f4738a.size();
                        HashSet hashSet2 = new HashSet();
                        for (int i = 0; i < size; i++) {
                            a.C0407a a4 = a3.a(i);
                            if (a2 == null || a2.b(a4.f4739a) == null || !a2.b(a4.f4739a).b.equalsIgnoreCase(a4.b) || !a2.b(a4.f4739a).c.equalsIgnoreCase(a4.c)) {
                                hashSet2.add(a4.c);
                            }
                        }
                        com.getui.gtc.i.c.a.a("wait remove: ".concat(String.valueOf(hashSet2)));
                        cVar3 = c.a.f4735a;
                        cVar3.f4734a.a(hashSet2);
                    }
                    if (a2 != null) {
                        int size2 = a2.f4738a.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            a.C0407a a5 = a2.a(i2);
                            if (!c.this.a(a5)) {
                                try {
                                    com.getui.gtc.h.b.a(a5, c.this.b + File.separator + a5.c);
                                } catch (Exception e) {
                                    com.getui.gtc.i.c.a.b(e);
                                }
                            }
                        }
                    }
                }
            }.c);
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
        }
    }

    private void b(SdkInfo sdkInfo) {
        List<a.C0407a> stubs = sdkInfo.getStubs();
        for (int i = 0; i < stubs.size(); i++) {
            final a.C0407a c0407a = stubs.get(i);
            if (!b(c0407a)) {
                this.c.put(c0407a.d, c0407a);
                if (c0407a.j) {
                    b.a(GtcProvider.context(), null, null, c0407a.d, sdkInfo.getAppid(), sdkInfo.getCid(), new com.getui.gtc.g.a.b() { // from class: com.getui.gtc.g.c.2
                        @Override // com.getui.gtc.g.a.b
                        public final void a(boolean z) {
                            if (z) {
                                return;
                            }
                            c.this.c.remove(c0407a.d);
                        }
                    });
                } else {
                    try {
                        b.a(GtcProvider.context(), c0407a.d, sdkInfo.getAppid(), sdkInfo.getCid());
                    } catch (Throwable th) {
                        this.c.remove(c0407a.d);
                        com.getui.gtc.i.c.a.b("local gtcFile failed: ".concat(String.valueOf(th)));
                    }
                }
            }
        }
    }

    private com.getui.gtc.entity.a c(final SdkInfo sdkInfo) {
        Map<String, String> a2 = com.getui.gtc.f.c.a(sdkInfo, new c.a() { // from class: com.getui.gtc.g.c.3
            @Override // com.getui.gtc.f.c.a
            public final void a(Map<String, String> map) {
                c.this.a(sdkInfo, com.getui.gtc.entity.a.a(map));
            }
        });
        if (a2 == null) {
            return null;
        }
        return com.getui.gtc.entity.a.a(a2);
    }

    public final String a(SdkInfo sdkInfo, a.C0407a c0407a) {
        com.getui.gtc.entity.a a2;
        a.C0407a b;
        File file = new File(this.b + File.separator + c0407a.c);
        if (a(c0407a)) {
            return file.getAbsolutePath();
        }
        try {
            Map<String, String> a3 = com.getui.gtc.dyc.b.a.a(GtcProvider.context(), sdkInfo.getModuleName());
            if (a3 == null || (a2 = com.getui.gtc.entity.a.a(a3)) == null || (b = a2.b(c0407a.f4739a)) == null || !b.e.equals(c0407a.e)) {
                return null;
            }
            com.getui.gtc.h.b.a(c0407a, file.getAbsolutePath());
            if (com.getui.gtc.i.b.a.a(file.getAbsolutePath()).equals(c0407a.e)) {
                return file.getAbsolutePath();
            }
            com.getui.gtc.i.b.a.a(file);
            throw new Exception("The net gtcFile save failed or has a wrong checksum");
        } catch (Exception e) {
            com.getui.gtc.i.c.a.b(e);
            return null;
        }
    }

    public /* synthetic */ c(byte b) {
        this();
    }

    private boolean b(a.C0407a c0407a) {
        return this.c.containsKey(c0407a.d);
    }

    private static boolean c(a.C0407a c0407a) {
        c0407a.d.endsWith(".gws.stub.PushExtension");
        return false;
    }

    public final void a(SdkInfo sdkInfo) {
        b(sdkInfo);
        a(sdkInfo, c(sdkInfo));
    }

    public final void a(final SdkInfo sdkInfo, com.getui.gtc.entity.a aVar) {
        com.getui.gtc.e.c cVar;
        if (aVar == null) {
            return;
        }
        ArrayList<Integer> arrayList = new ArrayList();
        for (int i = 0; i < aVar.f4738a.size(); i++) {
            final a.C0407a a2 = aVar.a(i);
            if (!aVar.b && c(a2)) {
                com.getui.gtc.i.c.a.a("no push, no gws");
            } else if (!b(a2)) {
                cVar = c.a.f4735a;
                final long a3 = cVar.b.a(a2.f4739a);
                if ((a2.g <= 0 || a3 <= 0 || System.currentTimeMillis() - a3 <= a2.g) && (a3 <= 0 || !a2.i)) {
                    this.c.put(a2.d, a2);
                    ScheduleQueue.getInstance().addSchedule(new Runnable() { // from class: com.getui.gtc.g.c.4
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.getui.gtc.e.c cVar2;
                            String a4 = c.this.a(sdkInfo, a2);
                            if (a4 == null) {
                                c.this.c.remove(a2.d);
                                return;
                            }
                            File file = new File(a4);
                            final File file2 = new File(a4 + com.getui.gtc.c.a.b);
                            com.getui.gtc.i.a.a.a(file, file2, a2.f);
                            if (a2.j) {
                                b.a(GtcProvider.context(), file2.getAbsolutePath(), c.this.f4750a, a2.d, sdkInfo.getAppid(), sdkInfo.getCid(), new com.getui.gtc.g.a.b() { // from class: com.getui.gtc.g.c.4.1
                                    @Override // com.getui.gtc.g.a.b
                                    public final void a(boolean z) {
                                        com.getui.gtc.e.c cVar3;
                                        com.getui.gtc.i.b.a.a(file2);
                                        if (!z) {
                                            AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                            c.this.c.remove(a2.d);
                                        } else if (a3 == 0) {
                                            cVar3 = c.a.f4735a;
                                            cVar3.b.a(a2.f4739a, System.currentTimeMillis());
                                        }
                                    }
                                });
                                return;
                            }
                            try {
                                b.a(GtcProvider.context(), file2.getAbsolutePath(), c.this.f4750a, a2.d, sdkInfo.getAppid(), sdkInfo.getCid());
                                if (a3 == 0) {
                                    cVar2 = c.a.f4735a;
                                    cVar2.b.a(a2.f4739a, System.currentTimeMillis());
                                }
                            } catch (Throwable th) {
                                try {
                                    c.this.c.remove(a2.d);
                                    com.getui.gtc.i.c.a.b("net gtcFile filed: ".concat(String.valueOf(th)));
                                } finally {
                                    com.getui.gtc.i.b.a.a(file2);
                                }
                            }
                        }
                    });
                } else {
                    arrayList.add(Integer.valueOf(i));
                }
            }
        }
        for (Integer num : arrayList) {
            a(aVar.a(num.intValue()).c);
            aVar.c(num.intValue());
        }
    }

    public final boolean a(a.C0407a c0407a) {
        File file = new File(this.b + File.separator + c0407a.c);
        if (file.exists() && file.isFile()) {
            return com.getui.gtc.i.b.a.a(file.getAbsolutePath()).equals(c0407a.e);
        }
        return false;
    }

    public final boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            com.getui.gtc.i.b.a.a(this.f4750a, str);
            String a2 = com.getui.gtc.g.a.a(str);
            if (TextUtils.isEmpty(a2)) {
                return true;
            }
            com.getui.gtc.i.b.a.a(new File(this.f4750a + "/" + a2));
            return true;
        } catch (Exception e) {
            com.getui.gtc.i.c.a.c(e);
            return false;
        }
    }
}
