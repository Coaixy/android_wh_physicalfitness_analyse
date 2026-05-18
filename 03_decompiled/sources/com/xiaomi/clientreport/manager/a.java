package com.xiaomi.clientreport.manager;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.b;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.clientreport.processor.IEventProcessor;
import com.xiaomi.clientreport.processor.IPerfProcessor;
import com.xiaomi.push.af;
import com.xiaomi.push.bc;
import com.xiaomi.push.bj;
import com.xiaomi.push.bk;
import com.xiaomi.push.bl;
import com.xiaomi.push.bm;
import com.xiaomi.push.bn;
import com.xiaomi.push.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final int f11778a;

    /* renamed from: a, reason: collision with other field name */
    private static volatile a f39a;

    /* renamed from: a, reason: collision with other field name */
    private Context f40a;

    /* renamed from: a, reason: collision with other field name */
    private Config f41a;

    /* renamed from: a, reason: collision with other field name */
    private IEventProcessor f42a;

    /* renamed from: a, reason: collision with other field name */
    private IPerfProcessor f43a;

    /* renamed from: a, reason: collision with other field name */
    private String f44a;

    /* renamed from: a, reason: collision with other field name */
    private ExecutorService f46a = Executors.newSingleThreadExecutor();

    /* renamed from: a, reason: collision with other field name */
    private HashMap<String, HashMap<String, com.xiaomi.clientreport.data.a>> f45a = new HashMap<>();
    private HashMap<String, ArrayList<com.xiaomi.clientreport.data.a>> b = new HashMap<>();

    static {
        f11778a = j.m707a() ? 30 : 10;
    }

    private a(Context context) {
        this.f40a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a() {
        HashMap<String, ArrayList<com.xiaomi.clientreport.data.a>> hashMap = this.b;
        if (hashMap == null) {
            return 0;
        }
        Iterator<String> it = hashMap.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            ArrayList<com.xiaomi.clientreport.data.a> arrayList = this.b.get(it.next());
            i += arrayList != null ? arrayList.size() : 0;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b() {
        HashMap<String, HashMap<String, com.xiaomi.clientreport.data.a>> hashMap = this.f45a;
        int i = 0;
        if (hashMap != null) {
            Iterator<String> it = hashMap.keySet().iterator();
            while (it.hasNext()) {
                HashMap<String, com.xiaomi.clientreport.data.a> hashMap2 = this.f45a.get(it.next());
                if (hashMap2 != null) {
                    Iterator<String> it2 = hashMap2.keySet().iterator();
                    while (it2.hasNext()) {
                        com.xiaomi.clientreport.data.a aVar = hashMap2.get(it2.next());
                        if (aVar instanceof PerfClientReport) {
                            i = (int) (i + ((PerfClientReport) aVar).perfCounts);
                        }
                    }
                }
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        try {
            this.f42a.b();
        } catch (Exception e) {
            b.d("we: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            this.f43a.b();
        } catch (Exception e) {
            b.d("wp: " + e.getMessage());
        }
    }

    private void f() {
        if (a(this.f40a).m140a().isEventUploadSwitchOpen()) {
            final bj bjVar = new bj(this.f40a);
            int eventUploadFrequency = (int) a(this.f40a).m140a().getEventUploadFrequency();
            if (eventUploadFrequency < 1800) {
                eventUploadFrequency = 1800;
            }
            if (System.currentTimeMillis() - bn.a(this.f40a).a("sp_client_report_status", "event_last_upload_time", 0L) > eventUploadFrequency * 1000) {
                af.a(this.f40a).a(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.5
                    @Override // java.lang.Runnable
                    public void run() {
                        bjVar.run();
                    }
                }, 10);
            }
            synchronized (a.class) {
                try {
                    if (!af.a(this.f40a).a((af.a) bjVar, eventUploadFrequency)) {
                        af.a(this.f40a).m214a("100886");
                        af.a(this.f40a).a((af.a) bjVar, eventUploadFrequency);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void g() {
        if (a(this.f40a).m140a().isPerfUploadSwitchOpen()) {
            final bk bkVar = new bk(this.f40a);
            int perfUploadFrequency = (int) a(this.f40a).m140a().getPerfUploadFrequency();
            if (perfUploadFrequency < 1800) {
                perfUploadFrequency = 1800;
            }
            if (System.currentTimeMillis() - bn.a(this.f40a).a("sp_client_report_status", "perf_last_upload_time", 0L) > perfUploadFrequency * 1000) {
                af.a(this.f40a).a(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.6
                    @Override // java.lang.Runnable
                    public void run() {
                        bkVar.run();
                    }
                }, 15);
            }
            synchronized (a.class) {
                try {
                    if (!af.a(this.f40a).a((af.a) bkVar, perfUploadFrequency)) {
                        af.a(this.f40a).m214a("100887");
                        af.a(this.f40a).a((af.a) bkVar, perfUploadFrequency);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void c() {
        if (m140a().isPerfUploadSwitchOpen()) {
            bl blVar = new bl();
            blVar.a(this.f43a);
            blVar.a(this.f40a);
            this.f46a.execute(blVar);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized Config m140a() {
        try {
            if (this.f41a == null) {
                this.f41a = Config.defaultConfig(this.f40a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f41a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m142b() {
        if (m140a().isEventUploadSwitchOpen()) {
            bl blVar = new bl();
            blVar.a(this.f40a);
            blVar.a(this.f42a);
            this.f46a.execute(blVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(EventClientReport eventClientReport) {
        IEventProcessor iEventProcessor = this.f42a;
        if (iEventProcessor != null) {
            iEventProcessor.mo143a(eventClientReport);
            if (a() < 10) {
                a(new af.a() { // from class: com.xiaomi.clientreport.manager.a.3
                    @Override // com.xiaomi.push.af.a
                    /* renamed from: a */
                    public String mo266a() {
                        return "100888";
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (a.this.a() > 0) {
                            a.this.f46a.execute(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.3.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    a.this.d();
                                }
                            });
                        }
                    }
                }, f11778a);
            } else {
                d();
                af.a(this.f40a).m214a("100888");
            }
        }
    }

    public EventClientReport a(int i, String str) {
        EventClientReport eventClientReport = new EventClientReport();
        eventClientReport.eventContent = str;
        eventClientReport.eventTime = System.currentTimeMillis();
        eventClientReport.eventType = i;
        eventClientReport.eventId = bc.a(6);
        eventClientReport.production = 1000;
        eventClientReport.reportType = 1001;
        eventClientReport.clientInterfaceId = "E100004";
        eventClientReport.setAppPackageName(this.f40a.getPackageName());
        eventClientReport.setSdkVersion(this.f44a);
        return eventClientReport;
    }

    public static a a(Context context) {
        if (f39a == null) {
            synchronized (a.class) {
                try {
                    if (f39a == null) {
                        f39a = new a(context);
                    }
                } finally {
                }
            }
        }
        return f39a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(PerfClientReport perfClientReport) {
        IPerfProcessor iPerfProcessor = this.f43a;
        if (iPerfProcessor != null) {
            iPerfProcessor.mo143a(perfClientReport);
            if (b() < 10) {
                a(new af.a() { // from class: com.xiaomi.clientreport.manager.a.4
                    @Override // com.xiaomi.push.af.a
                    /* renamed from: a */
                    public String mo266a() {
                        return "100889";
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (a.this.b() > 0) {
                            a.this.f46a.execute(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    a.this.e();
                                }
                            });
                        }
                    }
                }, f11778a);
            } else {
                e();
                af.a(this.f40a).m214a("100889");
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m141a() {
        a(this.f40a).f();
        a(this.f40a).g();
    }

    public void a(Config config, IEventProcessor iEventProcessor, IPerfProcessor iPerfProcessor) {
        this.f41a = config;
        this.f42a = iEventProcessor;
        this.f43a = iPerfProcessor;
        iEventProcessor.setEventMap(this.b);
        this.f43a.setPerfMap(this.f45a);
    }

    public void a(final EventClientReport eventClientReport) {
        if (m140a().isEventUploadSwitchOpen()) {
            this.f46a.execute(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.1
                @Override // java.lang.Runnable
                public void run() {
                    a.this.b(eventClientReport);
                }
            });
        }
    }

    public void a(final PerfClientReport perfClientReport) {
        if (m140a().isPerfUploadSwitchOpen()) {
            this.f46a.execute(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.2
                @Override // java.lang.Runnable
                public void run() {
                    a.this.b(perfClientReport);
                }
            });
        }
    }

    private void a(af.a aVar, int i) {
        af.a(this.f40a).b(aVar, i);
    }

    public void a(String str) {
        this.f44a = str;
    }

    public void a(boolean z, boolean z2, long j, long j2) {
        Config config = this.f41a;
        if (config != null) {
            if (z == config.isEventUploadSwitchOpen() && z2 == this.f41a.isPerfUploadSwitchOpen() && j == this.f41a.getEventUploadFrequency() && j2 == this.f41a.getPerfUploadFrequency()) {
                return;
            }
            long eventUploadFrequency = this.f41a.getEventUploadFrequency();
            long perfUploadFrequency = this.f41a.getPerfUploadFrequency();
            Config build = Config.getBuilder().setAESKey(bm.a(this.f40a)).setEventEncrypted(this.f41a.isEventEncrypted()).setEventUploadSwitchOpen(z).setEventUploadFrequency(j).setPerfUploadSwitchOpen(z2).setPerfUploadFrequency(j2).build(this.f40a);
            this.f41a = build;
            if (!build.isEventUploadSwitchOpen()) {
                af.a(this.f40a).m214a("100886");
            } else if (eventUploadFrequency != build.getEventUploadFrequency()) {
                b.c(this.f40a.getPackageName() + "reset event job " + build.getEventUploadFrequency());
                f();
            }
            if (!this.f41a.isPerfUploadSwitchOpen()) {
                af.a(this.f40a).m214a("100887");
                return;
            }
            if (perfUploadFrequency != build.getPerfUploadFrequency()) {
                b.c(this.f40a.getPackageName() + " reset perf job " + build.getPerfUploadFrequency());
                g();
            }
        }
    }
}
