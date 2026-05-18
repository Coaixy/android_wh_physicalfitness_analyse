package com.opos.mobad.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import android.widget.Toast;
import com.heytap.msp.mobad.api.R;
import com.opos.mobad.f.a;
import com.opos.mobad.f.a.c;
import com.opos.mobad.f.a.d;
import com.opos.mobad.f.h;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class DownloadService extends Service {
    private static AtomicInteger c = new AtomicInteger(10000);
    private static boolean f = true;

    /* renamed from: a, reason: collision with root package name */
    private Context f8647a;
    private com.opos.mobad.f.a.c b;
    private ConcurrentHashMap<String, com.opos.mobad.f.a.b> d = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, List<Messenger>> e = new ConcurrentHashMap<>();
    private AtomicBoolean g = new AtomicBoolean(false);
    private Messenger h = new Messenger(new Handler(Looper.getMainLooper()) { // from class: com.opos.mobad.service.DownloadService.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message == null || message.getData() == null) {
                return;
            }
            Bundle data = message.getData();
            String string = data.getString("key_url");
            String string2 = data.getString("key_pkg_name");
            com.opos.cmn.an.f.a.b("DownloadService", "get message actionType:" + message.what + ",url:" + string + ",pkgName:" + string2);
            int i = message.what;
            if (i == 1) {
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                Messenger messenger = message.replyTo;
                String string3 = data.getString("key_apk_md5");
                String string4 = data.getString("key_app_name");
                DownloadService.this.a(messenger, string);
                DownloadService.this.a(string, string2, string3, string4);
                return;
            }
            if (i == 2) {
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                DownloadService.this.g(string);
                return;
            }
            if (i == 3) {
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                DownloadService.this.h(string);
            } else if (i == 4) {
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                DownloadService.this.i(string);
            } else if (i == 5) {
                DownloadService.this.f(string2);
            } else {
                if (i != 7) {
                    return;
                }
                DownloadService.this.a(message.replyTo);
            }
        }
    });
    private a.InterfaceC0933a i = new a.InterfaceC0933a() { // from class: com.opos.mobad.service.DownloadService.2
        private int a(long j, long j2) {
            if (j2 <= 0 || j <= 0) {
                return 0;
            }
            long j3 = (j * 100) / j2;
            if (j3 > 100) {
                return 100;
            }
            if (j3 < 0) {
                return 0;
            }
            return (int) j3;
        }

        @Override // com.opos.mobad.f.a.InterfaceC0933a
        public void b(String str) {
            com.opos.cmn.an.f.a.b("DownloadService", "onMobileNetworkAvailableAndChooseRetry url =" + str);
            com.opos.mobad.f.a.a(DownloadService.this.f8647a).a(str);
            Toast.makeText(DownloadService.this.f8647a, DownloadService.this.f8647a.getResources().getString(R.string.download_toast_in_mobile_txt), 1).show();
        }

        @Override // com.opos.mobad.f.a.InterfaceC0933a
        public void c(final String str, final long j, final long j2) {
            final com.opos.mobad.f.a.b bVar;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            final int a2 = a(j, j2);
            b(str, 103);
            if (DownloadService.this.b() && (bVar = (com.opos.mobad.f.a.b) DownloadService.this.d.get(str)) != null) {
                bVar.f.a(new Runnable() { // from class: com.opos.mobad.service.DownloadService.2.3
                    @Override // java.lang.Runnable
                    public void run() {
                        a(bVar, str, j, j2, a2);
                    }
                }, d.a.PAUSED_STATUS);
            }
            DownloadService.this.a(103, a2, str);
        }

        @Override // com.opos.mobad.f.a.InterfaceC0933a
        public void d(String str, long j, long j2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int a2 = a(j, j2);
            b(str, 104);
            if (DownloadService.this.b()) {
                a(str, a2);
                final com.opos.mobad.f.a.b bVar = (com.opos.mobad.f.a.b) DownloadService.this.d.get(str);
                if (bVar != null) {
                    bVar.f.a(new Runnable() { // from class: com.opos.mobad.service.DownloadService.2.4
                        @Override // java.lang.Runnable
                        public void run() {
                            DownloadService.this.b.a(bVar.c);
                        }
                    }, d.a.END_STATUS);
                }
            }
            DownloadService.this.a(104, a2, str);
            DownloadService.this.e(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(com.opos.mobad.f.a.b bVar, String str) {
            DownloadService.this.b.a(bVar.c, new c.a(bVar.f8216a, "", 106, 0, DownloadService.this.a(str), DownloadService.this.b(str), DownloadService.this.c(str)));
        }

        private void b(String str, int i) {
            com.opos.mobad.f.a.b bVar = (com.opos.mobad.f.a.b) DownloadService.this.d.get(str);
            if (bVar != null) {
                bVar.e = i;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(com.opos.mobad.f.a.b bVar, String str, long j, long j2, int i) {
            a(str, i);
            DownloadService.this.b.a(bVar.c, new c.a(bVar.f8216a, ((((j * 100) / 1024) / 1024) / 100.0f) + "MB/" + ((((100 * j2) / 1024) / 1024) / 100.0f) + "MB", 103, i, DownloadService.this.a(str), DownloadService.this.b(str), DownloadService.this.c(str)));
        }

        @Override // com.opos.mobad.f.a.InterfaceC0933a
        public void b(final String str, final long j, final long j2) {
            final com.opos.mobad.f.a.b bVar;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            final int a2 = a(j, j2);
            b(str, 102);
            if (DownloadService.this.b() && (bVar = (com.opos.mobad.f.a.b) DownloadService.this.d.get(str)) != null) {
                int i = a2 - bVar.d;
                if (i < 0) {
                    bVar.d = 0;
                }
                if (i > 1) {
                    a(str, a2);
                    com.opos.cmn.an.f.a.b("DownloadService", "changePercent:" + i + ",notificationHelper.lastPercent:" + bVar.d);
                    bVar.f.a(new Runnable() { // from class: com.opos.mobad.service.DownloadService.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (bVar != null) {
                                com.opos.mobad.f.a.c cVar = DownloadService.this.b;
                                com.opos.mobad.f.a.b bVar2 = bVar;
                                cVar.a(bVar2.c, new c.a(bVar2.f8216a, ((((j * 100) / 1024) / 1024) / 100.0f) + "MB/" + ((((j2 * 100) / 1024) / 1024) / 100.0f) + "MB", 102, a2, DownloadService.this.a(str), DownloadService.this.b(str), DownloadService.this.c(str)));
                            }
                        }
                    }, d.a.PROGRESS_STATUS);
                }
            }
            DownloadService.this.a(102, a2, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(com.opos.mobad.f.a.b bVar, String str, String str2) {
            DownloadService.this.b.a(bVar.c, new c.a(bVar.f8216a, "", 105, 0, DownloadService.this.d(str2), DownloadService.this.b(str), DownloadService.this.c(str)));
        }

        @Override // com.opos.mobad.f.a.InterfaceC0933a
        public void a(final String str) {
            final com.opos.mobad.f.a.b bVar;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            a(str, 0);
            Toast.makeText(DownloadService.this.f8647a, DownloadService.this.f8647a.getResources().getString(R.string.download_toast_start_txt), 1).show();
            b(str, 101);
            if (DownloadService.this.b() && (bVar = (com.opos.mobad.f.a.b) DownloadService.this.d.get(str)) != null) {
                bVar.f.a(new Runnable() { // from class: com.opos.mobad.service.DownloadService.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.opos.mobad.f.a.c cVar = DownloadService.this.b;
                        com.opos.mobad.f.a.b bVar2 = bVar;
                        cVar.a(bVar2.c, new c.a(bVar2.f8216a, "", 107, 0, DownloadService.this.a(str), DownloadService.this.b(str), DownloadService.this.c(str)));
                    }
                }, d.a.INIT_STATUS);
            }
            DownloadService.this.a(101, 0, str);
        }

        private void a(String str, int i) {
            com.opos.mobad.f.a.b bVar = (com.opos.mobad.f.a.b) DownloadService.this.d.get(str);
            if (bVar != null) {
                bVar.d = i;
            }
        }

        @Override // com.opos.mobad.f.a.InterfaceC0933a
        public void a(final String str, int i, long j, long j2) {
            com.opos.cmn.an.f.a.b("DownloadService", "fail exception:" + i);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int a2 = a(j, j2);
            Toast.makeText(DownloadService.this.f8647a, DownloadService.this.f8647a.getResources().getString(R.string.download_toast_fail_txt), 1).show();
            b(str, 106);
            if (DownloadService.this.b()) {
                a(str, a2);
                final com.opos.mobad.f.a.b bVar = (com.opos.mobad.f.a.b) DownloadService.this.d.get(str);
                if (bVar != null) {
                    bVar.f.a(new Runnable() { // from class: com.opos.mobad.service.DownloadService.2.5
                        @Override // java.lang.Runnable
                        public void run() {
                            a(bVar, str);
                        }
                    }, d.a.FAILED_STATUS);
                }
            }
            DownloadService.this.a(106, a2, str, i + "");
        }

        @Override // com.opos.mobad.f.a.InterfaceC0933a
        public void a(String str, long j, long j2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            b(str, 107);
            DownloadService.this.a(107, a(j, j2), str);
        }

        @Override // com.opos.mobad.f.a.InterfaceC0933a
        public void a(final String str, final String str2) {
            com.opos.cmn.an.f.a.b("DownloadService", "complete ");
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            Toast.makeText(DownloadService.this.f8647a, DownloadService.this.f8647a.getResources().getString(R.string.download_toast_downloaded_txt), 1).show();
            b(str, 105);
            if (DownloadService.this.b()) {
                a(str, 100);
                final com.opos.mobad.f.a.b bVar = (com.opos.mobad.f.a.b) DownloadService.this.d.get(str);
                if (bVar != null) {
                    bVar.f.a(new Runnable() { // from class: com.opos.mobad.service.DownloadService.2.6
                        @Override // java.lang.Runnable
                        public void run() {
                            a(bVar, str, str2);
                        }
                    }, d.a.END_STATUS);
                }
            }
            DownloadService.this.a(105, 100, str);
            com.opos.mobad.f.b.b.a(DownloadService.this.f8647a, str2);
        }
    };

    /* renamed from: com.opos.mobad.service.DownloadService$3, reason: invalid class name */
    public class AnonymousClass3 implements IBinder.DeathRecipient {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Messenger f8656a;

        public AnonymousClass3(Messenger messenger) {
            this.f8656a = messenger;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            com.opos.cmn.an.f.a.a("DownloadService", "download binderDied:" + this.f8656a);
            DownloadService.this.a(this.f8656a);
            this.f8656a.getBinder().unlinkToDeath(this, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native Intent a(String str);

    private native h a();

    /* JADX INFO: Access modifiers changed from: private */
    public native void a(int i, int i2, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void a(int i, int i2, String str, String str2);

    private native void a(Intent intent);

    /* JADX INFO: Access modifiers changed from: private */
    public native void a(Messenger messenger);

    /* JADX INFO: Access modifiers changed from: private */
    public native void a(Messenger messenger, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native Intent b(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native boolean b();

    /* JADX INFO: Access modifiers changed from: private */
    public native Intent c(String str);

    private native void c();

    /* JADX INFO: Access modifiers changed from: private */
    public native Intent d(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void e(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void f(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void g(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void h(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void i(String str);

    private native List<Messenger> j(String str);

    private native void k(String str);

    private native void l(String str);

    public native void a(int i, h hVar, boolean z);

    public native void a(String str, String str2, String str3, String str4);

    @Override // android.app.Service
    public native IBinder onBind(Intent intent);

    @Override // android.app.Service
    public native void onCreate();

    @Override // android.app.Service
    public native void onDestroy();

    @Override // android.app.Service
    public native void onRebind(Intent intent);

    @Override // android.app.Service
    public native int onStartCommand(Intent intent, int i, int i2);

    @Override // android.app.Service
    public native boolean onUnbind(Intent intent);

    public static final void a(boolean z) {
        f = z;
    }
}
