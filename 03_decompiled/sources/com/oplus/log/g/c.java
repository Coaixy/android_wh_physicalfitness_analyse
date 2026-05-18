package com.oplus.log.g;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.oplus.log.core.e;
import com.oplus.log.g.d;
import com.usertrace.cdo.usertrace.domain.dto.UserTraceConfigDto;
import java.io.File;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private com.oplus.log.g.a f7162a;
    private com.oplus.log.c b;
    private com.oplus.log.a c = new com.oplus.log.f.a();
    private int d = 0;
    private f e;
    private g f;
    private b g;
    private String h;
    private com.oplus.log.a.a i;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        String f7166a;
        String b;
        long c;
        long d;
        boolean e;
        String f;
        String g;
        String h;
        String i;
    }

    public interface b {
        void a(com.oplus.log.g.b bVar);

        void a(String str, a aVar);
    }

    /* renamed from: com.oplus.log.g.c$c, reason: collision with other inner class name */
    public static class C0839c {

        /* renamed from: a, reason: collision with root package name */
        String f7167a;
        String b;
        long c;
        long d;
        boolean e;
        String f;

        public C0839c(String str, long j, long j2, boolean z, String str2, String str3) {
            this.f7167a = str;
            this.c = j;
            this.d = j2;
            this.e = z;
            this.f = str2;
            this.b = str3;
        }
    }

    public class d {

        /* renamed from: a, reason: collision with root package name */
        String f7168a;
        String b;
        e c;

        public d(String str, String str2) {
            this.b = str;
            this.f7168a = str2;
        }

        public void a(e eVar) {
            this.c = eVar;
        }
    }

    public interface e {
        void a(UserTraceConfigDto userTraceConfigDto);

        void a(String str);
    }

    public class f extends Handler {
        public f(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            Object obj = message.obj;
            if (obj instanceof C0839c) {
                c.this.a((C0839c) obj);
            } else if (obj instanceof a) {
                c.this.a((a) obj);
            } else if (obj instanceof d) {
                d dVar = (d) obj;
                c.this.b(dVar.b, dVar.f7168a, dVar.c);
            }
        }
    }

    public interface g {
        void a();

        void a(String str);
    }

    public c(com.oplus.log.c cVar) {
        this.h = null;
        this.b = cVar == null ? new com.oplus.log.c() : cVar;
        this.h = this.b.f() + File.separator + ".zip";
        if (this.b.k() != null) {
            this.f7162a = this.b.k();
        }
        a();
    }

    private void a() {
        HandlerThread handlerThread = new HandlerThread(getClass().getName());
        handlerThread.start();
        this.e = new f(handlerThread.getLooper());
    }

    private void b() {
        this.d = 0;
        com.oplus.log.g.d.a(this.h);
        g gVar = this.f;
        if (gVar != null) {
            gVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(a aVar, int i, String str) {
        com.oplus.log.g.d.a(this.h);
        int i2 = this.d;
        if (i2 < 3) {
            int i3 = i2 + 1;
            this.d = i3;
            a(aVar, i3 * 2000);
        } else {
            this.c.b("report_log_info", "report upload failed");
            this.d = 0;
            b bVar = this.g;
            if (bVar != null) {
                bVar.a("run out of retry:".concat(String.valueOf(str)), aVar);
            }
            a(aVar, i, str);
        }
    }

    public void a(com.oplus.log.a.a aVar) {
        if (aVar != null) {
            this.i = aVar;
        }
    }

    private void a(com.oplus.log.g.b bVar) {
        this.d = 0;
        com.oplus.log.g.d.a(this.h);
        b bVar2 = this.g;
        if (bVar2 != null) {
            bVar2.a(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(C0839c c0839c, int i, String str) {
        com.oplus.log.g.d.a(this.h);
        int i2 = this.d;
        if (i2 < 3) {
            int i3 = i2 + 1;
            this.d = i3;
            a(c0839c, i3 * 2000);
        } else {
            this.c.b("upload_log_info", "upload failed");
            this.d = 0;
            g gVar = this.f;
            if (gVar != null) {
                gVar.a("run out of retry:".concat(String.valueOf(str)));
            }
            a(c0839c, i, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final a aVar) {
        if (aVar.e && !com.oplus.log.d.c.b()) {
            this.c.b("report_log_info", "upload task need wifi connect");
            a(aVar, -121, "upload task need wifi connect");
            b bVar = this.g;
            if (bVar != null) {
                bVar.a("upload task need wifi connect", aVar);
                return;
            }
            return;
        }
        try {
            com.oplus.log.a.a aVar2 = this.i;
            if (aVar2 != null) {
                aVar2.a(new e.b() { // from class: com.oplus.log.g.c.2
                    @Override // com.oplus.log.core.e.b
                    public final void a() {
                        a aVar3 = aVar;
                        com.oplus.log.g.d.a(aVar3.c, aVar3.d, c.this.b, c.this.h, aVar.f, new d.a() { // from class: com.oplus.log.g.c.2.1
                            @Override // com.oplus.log.g.d.a
                            public final void a(int i, File file) {
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                c.this.a(aVar, i, file);
                            }

                            @Override // com.oplus.log.g.d.a
                            public final void a(int i, String str) {
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                c.this.b(aVar, i, str);
                            }
                        });
                    }
                });
            }
        } catch (Exception e2) {
            b(aVar, -1, e2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, String str2, e eVar) {
        if (this.f7162a == null) {
            this.c.c("upload_log_info", "check upload failed : HttpDelegate is null");
            return;
        }
        try {
            String a2 = com.oplus.log.g.a(str, str2, this.b.a(), this.b.b(), TextUtils.isEmpty(this.b.c()) ? com.oplus.log.d.b.b(com.oplus.log.d.b.a()) : this.b.c());
            this.c.a("NearX-HLog", "doUploadChecker: ".concat(String.valueOf(a2)));
            UserTraceConfigDto b2 = this.f7162a.b(a2);
            if (b2 == null || (TextUtils.isEmpty(b2.getImei()) && TextUtils.isEmpty(b2.getOpenId()))) {
                if (eVar != null) {
                    eVar.a("userTraceConfigDto or device id is empty");
                }
            } else if (eVar != null) {
                this.c.b("upload_log_info", "need upload log");
                eVar.a(b2);
            }
        } catch (Exception e2) {
            if (eVar != null) {
                eVar.a(e2.toString());
            }
        }
    }

    public void a(a aVar, int i) {
        Message obtain = Message.obtain();
        obtain.obj = aVar;
        this.e.sendMessageDelayed(obtain, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(a aVar, int i, File file) {
        a aVar2;
        String str;
        String str2;
        String str3;
        String str4 = this.f7162a == null ? "report upload fail : HttpDelegate is null" : "";
        if (aVar == null) {
            str4 = "report upload fail : reportBody is null";
        }
        if (file == null) {
            str4 = "report upload fail : file is null";
        }
        if (!TextUtils.isEmpty(str4)) {
            this.c.c("report_log_info", str4);
            b bVar = this.g;
            if (bVar != null) {
                bVar.a(str4, aVar);
                return;
            }
            return;
        }
        try {
            try {
                try {
                    str = "report_log_info";
                    try {
                        try {
                            String a2 = com.oplus.log.g.a(aVar.f7166a, aVar.f, file.getName(), i, "", aVar.b, this.b.a(), this.b.b(), TextUtils.isEmpty(this.b.c()) ? com.oplus.log.d.b.b(com.oplus.log.d.b.a()) : this.b.c(), aVar.g, aVar.h, aVar.d, this.h, aVar.i, this.c);
                            this.c.a("NearX-HLog", "doReportUpload Code: ".concat(String.valueOf(a2)));
                            com.oplus.log.g.b a3 = this.f7162a.a(a2, file);
                            if (a3 == null || a3.a() != 200) {
                                if (a3 == null) {
                                    str3 = "report upload error:response is null";
                                } else {
                                    str3 = "report upload error:response code is " + a3.a() + ", msg is " + a3.b();
                                }
                                aVar2 = aVar;
                                try {
                                    b(aVar2, -110, str3);
                                    return;
                                } catch (IOException e2) {
                                    e = e2;
                                    str2 = str;
                                    b(aVar2, -111, e.toString());
                                    this.c.c(str2, "report upload network io exception:" + e.toString());
                                    if (com.oplus.log.b.c()) {
                                        e.printStackTrace();
                                        return;
                                    }
                                    return;
                                } catch (Exception e3) {
                                    e = e3;
                                    b(aVar2, -111, e.toString());
                                    this.c.c(str, "report upload network exception:" + e.toString());
                                    if (com.oplus.log.b.c()) {
                                        e.printStackTrace();
                                        return;
                                    }
                                    return;
                                }
                            }
                            a(a3);
                        } catch (IOException e4) {
                            e = e4;
                            aVar2 = aVar;
                        } catch (Exception e5) {
                            e = e5;
                            aVar2 = aVar;
                        }
                    } catch (IOException e6) {
                        e = e6;
                        aVar2 = aVar;
                    } catch (Exception e7) {
                        e = e7;
                        aVar2 = aVar;
                    }
                } catch (IOException e8) {
                    e = e8;
                    aVar2 = aVar;
                    str = "report_log_info";
                }
            } catch (IOException e9) {
                e = e9;
                aVar2 = aVar;
                str2 = "report_log_info";
            }
        } catch (Exception e10) {
            e = e10;
            aVar2 = aVar;
            str = "report_log_info";
        }
    }

    private void a(a aVar, int i, String str) {
        if (this.f7162a == null) {
            this.c.c("report_log_info", "upload code error : HttpDelegate is null");
            return;
        }
        if (aVar == null) {
            this.c.c("report_log_info", "upload code error : UploadBody is null");
            return;
        }
        try {
            String a2 = com.oplus.log.g.a(aVar.f7166a, aVar.f, "", i, str, aVar.b, this.b.a(), this.b.b(), TextUtils.isEmpty(this.b.c()) ? com.oplus.log.d.b.b(com.oplus.log.d.b.a()) : this.b.c(), aVar.g, aVar.h, aVar.d, this.h, aVar.i, this.c);
            this.c.a("NearX-HLog", "reportUpload Error Code: ".concat(String.valueOf(a2)));
            this.f7162a.a(a2);
        } catch (Exception e2) {
            this.c.c("report_log_info", "upload code error:" + e2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final C0839c c0839c) {
        if (c0839c.e && !com.oplus.log.d.c.b()) {
            this.c.b("upload_log_info", "upload task need wifi connect");
            a(c0839c, -121, "upload task need wifi connect");
            g gVar = this.f;
            if (gVar != null) {
                gVar.a("upload task need wifi connect");
                return;
            }
            return;
        }
        try {
            com.oplus.log.a.a aVar = this.i;
            if (aVar != null) {
                aVar.a();
            }
            com.oplus.log.g.d.a(c0839c.c, c0839c.d, this.b, this.h, c0839c.f, new d.a() { // from class: com.oplus.log.g.c.1
                @Override // com.oplus.log.g.d.a
                public final void a(int i, File file) {
                    c.this.a(c0839c, i, file);
                }

                @Override // com.oplus.log.g.d.a
                public final void a(int i, String str) {
                    c.this.b(c0839c, i, str);
                }
            });
        } catch (Exception e2) {
            b(c0839c, -1, e2.toString());
        }
    }

    public void a(C0839c c0839c, int i) {
        Message obtain = Message.obtain();
        obtain.obj = c0839c;
        this.e.sendMessageDelayed(obtain, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(C0839c c0839c, int i, File file) {
        String str;
        String str2 = this.f7162a == null ? "upload fail : HttpDelegate is null" : "";
        if (c0839c == null) {
            str2 = "upload fail : uploadBody is null";
        }
        if (file == null) {
            str2 = "upload fail : file is null";
        }
        if (!TextUtils.isEmpty(str2)) {
            this.c.c("upload_log_info", str2);
            g gVar = this.f;
            if (gVar != null) {
                gVar.a(str2);
                return;
            }
            return;
        }
        try {
            String a2 = com.oplus.log.g.a(c0839c.f7167a, c0839c.f, file.getName(), i, "", c0839c.b, this.b.a(), this.b.b(), TextUtils.isEmpty(this.b.c()) ? com.oplus.log.d.b.b(com.oplus.log.d.b.a()) : this.b.c());
            this.c.a("NearX-HLog", "doUpload Code: ".concat(String.valueOf(a2)));
            com.oplus.log.g.b a3 = this.f7162a.a(a2, file);
            if (a3 != null && a3.a() == 200) {
                b();
                return;
            }
            if (a3 == null) {
                str = "upload error:response is null";
            } else {
                str = "upload error:response code is " + a3.a() + ", msg is " + a3.b();
            }
            b(c0839c, -110, str);
        } catch (IOException e2) {
            b(c0839c, -111, e2.toString());
            this.c.c("upload_log_info", "upload network io exception:" + e2.toString());
            if (com.oplus.log.b.c()) {
                e2.printStackTrace();
            }
        } catch (Exception e3) {
            b(c0839c, -111, e3.toString());
            this.c.c("upload_log_info", "upload network exception:" + e3.toString());
            if (com.oplus.log.b.c()) {
                e3.printStackTrace();
            }
        }
    }

    private void a(C0839c c0839c, int i, String str) {
        com.oplus.log.a aVar;
        String str2;
        if (this.f7162a == null) {
            aVar = this.c;
            str2 = "upload code error : HttpDelegate is null";
        } else {
            if (c0839c != null) {
                try {
                    String a2 = com.oplus.log.g.a(c0839c.f7167a, c0839c.f, "", i, str, c0839c.b, this.b.a(), this.b.b(), TextUtils.isEmpty(this.b.c()) ? com.oplus.log.d.b.b(com.oplus.log.d.b.a()) : this.b.c());
                    this.c.a("NearX-HLog", "upload Error Code: ".concat(String.valueOf(a2)));
                    this.f7162a.a(a2);
                    return;
                } catch (Exception e2) {
                    this.c.c("upload_log_info", "upload code error:" + e2.toString());
                    if (com.oplus.log.b.c()) {
                        e2.printStackTrace();
                        return;
                    }
                    return;
                }
            }
            aVar = this.c;
            str2 = "upload code error : UploadBody is null";
        }
        aVar.c("upload_log_info", str2);
    }

    public void a(g gVar) {
        this.f = gVar;
    }

    public void a(String str, String str2, e eVar) {
        d dVar = new d(str, str2);
        dVar.a(eVar);
        Message obtain = Message.obtain();
        obtain.obj = dVar;
        this.e.sendMessage(obtain);
    }
}
