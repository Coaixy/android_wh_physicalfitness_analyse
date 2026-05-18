package com.igexin.c.a.c.a;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import com.igexin.push.core.ServiceManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d extends Handler {
    public static final int b = 1;
    public static final int c = 2;
    public static final String d = "log_data";
    private static final String e = "d";

    /* renamed from: a, reason: collision with root package name */
    public final Messenger f5975a;
    private final StringBuffer f;
    private Messenger g;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final d f5976a = new d(0);

        private a() {
        }
    }

    private d() {
        super(Looper.getMainLooper());
        this.f5975a = new Messenger(this);
        this.f = new StringBuffer();
    }

    public static d a() {
        return a.f5976a;
    }

    private void b(String str) {
        try {
            Message obtain = Message.obtain();
            obtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putString(d, str);
            obtain.setData(bundle);
            this.g.send(obtain);
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
        }
    }

    private IBinder c() {
        return this.f5975a.getBinder();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what != 1) {
            super.handleMessage(message);
            return;
        }
        this.g = message.replyTo;
        try {
            if (this.f.length() > 0) {
                b(this.f.toString());
                this.f.setLength(0);
                this.f.trimToSize();
            }
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }

    public /* synthetic */ d(byte b2) {
        this();
    }

    private void a(Message message) {
        this.g = message.replyTo;
        try {
            if (this.f.length() > 0) {
                b(this.f.toString());
                this.f.setLength(0);
                this.f.trimToSize();
            }
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }

    private boolean b() {
        return this.f.length() > 0;
    }

    public final void a(String str) {
        if (com.igexin.push.g.c.a(ServiceManager.b)) {
            if (this.g != null) {
                b(str);
                return;
            }
            if (this.f.length() + str.length() < 2560) {
                StringBuffer stringBuffer = this.f;
                stringBuffer.append(str);
                stringBuffer.append("\n");
            } else {
                if (this.f.length() > 2560 || this.f.length() + 135 <= 2560) {
                    return;
                }
                StringBuffer stringBuffer2 = this.f;
                stringBuffer2.append("Warning! the log cache is too long to show the full content,we suggest you call initialize and setDebugLogger in a short time interval.");
                stringBuffer2.append("\n");
            }
        }
    }
}
