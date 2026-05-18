package com.efs.sdk.base.core.c;

import android.os.Handler;
import android.os.Message;
import com.efs.sdk.base.core.b.a;
import com.efs.sdk.base.core.b.h;
import com.efs.sdk.base.core.c.f;
import com.efs.sdk.base.core.config.b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.f.f;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.concurrent.WorkThreadUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class d extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public int f4060a;
    public c b;
    private c c;
    private List<String> d;
    private AtomicInteger e;
    private com.efs.sdk.base.core.b.f f;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final d f4061a = new d(0);
    }

    public /* synthetic */ d(byte b) {
        this();
    }

    public static d a() {
        return a.f4061a;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        f fVar;
        com.efs.sdk.base.core.config.b bVar;
        com.efs.sdk.base.core.b.a aVar;
        List<File> list;
        com.efs.sdk.base.core.f.f fVar2;
        super.handleMessage(message);
        fVar = f.a.f4065a;
        if (fVar.a()) {
            int i = message.what;
            if (i != 0) {
                if (i != 1) {
                    return;
                }
                Object obj = message.obj;
                if (obj != null) {
                    this.d.remove(obj.toString());
                }
                int incrementAndGet = message.arg1 != 0 ? this.e.incrementAndGet() : 0;
                if (this.d.isEmpty()) {
                    if (incrementAndGet < 5) {
                        sendEmptyMessage(0);
                        return;
                    }
                    this.e.set(0);
                    sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendDelayMills());
                    Log.i("efs.send_log", "request error cnt gt 5, next request delay 10s");
                    return;
                }
                return;
            }
            bVar = b.a.f4076a;
            String b = bVar.b();
            if (NetworkUtil.NETWORK_CLASS_DENIED.equalsIgnoreCase(b) || NetworkUtil.NETWORK_CLASS_DISCONNECTED.equalsIgnoreCase(b)) {
                Log.i("efs.send_log", "log cann't be send because net status is ".concat(String.valueOf(b)));
                sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendIntervalMills());
                return;
            }
            List<com.efs.sdk.base.core.d.b> emptyList = Collections.emptyList();
            try {
                aVar = a.b.f4052a;
                int i2 = this.f4060a;
                com.efs.sdk.base.core.b.f fVar3 = this.f;
                aVar.a();
                aVar.a();
                File f = com.efs.sdk.base.core.util.a.f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
                if (f.exists()) {
                    List<File> d = com.efs.sdk.base.core.util.b.d(f);
                    if (aVar.b) {
                        fVar2 = f.a.f4091a;
                        int size = d.size();
                        if (fVar2.b != null && ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                            com.efs.sdk.base.core.f.b bVar2 = new com.efs.sdk.base.core.f.b("efs_core", "log_lag", fVar2.f4090a.c);
                            bVar2.put("cnt", Integer.valueOf(size));
                            fVar2.b.send(bVar2);
                        }
                        aVar.b = false;
                    }
                    Collections.sort(d, aVar.d);
                    ArrayList arrayList = new ArrayList(i2);
                    for (int size2 = d.size() - 1; size2 >= 0 && arrayList.size() < i2; size2--) {
                        File file = d.get(size2);
                        if (file.exists() && (fVar3 == null || !fVar3.a(file))) {
                            arrayList.add(file);
                        }
                    }
                    list = arrayList;
                } else {
                    list = Collections.emptyList();
                }
                ArrayList arrayList2 = new ArrayList(i2);
                for (File file2 : list) {
                    com.efs.sdk.base.core.d.b a2 = aVar.a(file2);
                    if (a2 == null) {
                        Log.w("efs.cache", "file upload error, name is " + file2.getName());
                    } else {
                        arrayList2.add(a2);
                    }
                }
                emptyList = arrayList2;
            } catch (Throwable unused) {
            }
            for (com.efs.sdk.base.core.d.b bVar3 : emptyList) {
                if ("wa".equals(bVar3.f4080a.f4079a) || b.a().a(bVar3.f4080a.f4079a, bVar3.a())) {
                    c cVar = this.b;
                    if ("wa".equals(bVar3.f4080a.f4079a)) {
                        cVar = this.c;
                    }
                    String uuid = UUID.randomUUID().toString();
                    this.d.add(uuid);
                    if (WorkThreadUtil.submit(new e(bVar3, cVar, uuid)) == null) {
                        a(uuid, -1);
                    }
                }
            }
            if (this.d.size() <= 0) {
                sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendIntervalMills());
            }
        }
    }

    private d() {
        super(com.efs.sdk.base.core.util.concurrent.a.f4102a.getLooper());
        this.f4060a = 5;
        this.d = new ArrayList();
        this.e = new AtomicInteger(0);
        this.b = new com.efs.sdk.base.core.c.a();
        this.c = new com.efs.sdk.base.core.f.e();
        this.f = new h();
    }

    public final void a(Object obj, int i) {
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = obj;
        obtain.arg1 = i;
        sendMessage(obtain);
    }
}
