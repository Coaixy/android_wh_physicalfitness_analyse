package com.oplus.instant.router.e;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.oplus.instant.router.callback.Callback;
import com.oplus.instant.router.g.e;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    private static Handler f7105a;
    private static HandlerThread b;
    private static final Object c = new Object();
    private Context d;
    private Map<String, Object> e;
    private Callback f;
    private Uri g;

    public a(Context context, Map<String, Object> map, Callback callback, Uri uri) {
        super(a());
        this.d = context;
        this.e = map;
        this.f = callback;
        this.g = uri;
    }

    public static Handler a() {
        Handler handler;
        synchronized (c) {
            try {
                HandlerThread handlerThread = b;
                if (handlerThread != null) {
                    if (!handlerThread.isAlive()) {
                    }
                    handler = f7105a;
                }
                HandlerThread handlerThread2 = new HandlerThread("instant_callback");
                b = handlerThread2;
                handlerThread2.start();
                Looper looper = b.getLooper();
                f7105a = looper != null ? new Handler(looper) : new Handler();
                handler = f7105a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Uri uri = this.g;
        if (uri != null) {
            onChange(z, uri);
            return;
        }
        Context context = this.d;
        if (context != null) {
            context.getContentResolver().unregisterContentObserver(this);
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        Context context;
        Uri uri2 = this.g;
        if (uri2 == null || !uri2.equals(uri) || (context = this.d) == null) {
            return;
        }
        Callback callback = this.f;
        if (callback != null) {
            callback.onResponse(this.e, e.a(context, uri));
        }
        this.d.getContentResolver().unregisterContentObserver(this);
    }
}
