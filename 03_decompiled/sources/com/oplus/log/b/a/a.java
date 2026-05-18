package com.oplus.log.b.a;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Message;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.analytics.pro.f;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements c {

    /* renamed from: a, reason: collision with root package name */
    static com.oplus.log.f.d f7121a;
    private int b = 0;
    private boolean c = false;
    private Handler d;

    /* renamed from: com.oplus.log.b.a.a$a, reason: collision with other inner class name */
    public static class HandlerC0838a extends Handler {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference<Activity> f7122a;

        public HandlerC0838a(Activity activity) {
            this.f7122a = new WeakReference<>(activity);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Activity activity = this.f7122a.get();
            if (activity != null) {
                int i = message.what;
                if (i != 123) {
                    if (i == 124) {
                        a.f7121a.a(new com.oplus.log.b.b("Network_Info", com.oplus.log.d.c.a(), (byte) 4, null, null));
                        return;
                    }
                    return;
                }
                Bitmap a2 = com.oplus.log.d.c.a(activity);
                if (a2 != null) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("activity_name", (String) message.obj);
                    a.f7121a.a(new com.oplus.log.b.b("screenshot", a2, (byte) 4, null, hashMap));
                }
            }
        }
    }

    public a(com.oplus.log.f.d dVar) {
        f7121a = dVar;
    }

    @Override // com.oplus.log.b.a.c
    public final void a(Context context) {
        if (f7121a == null) {
            return;
        }
        String simpleName = ((Activity) context).getClass().getSimpleName();
        a(true, this.c, context);
        this.c = false;
        f7121a.a(new com.oplus.log.b.b("activity_lifecycle", simpleName + " start ", (byte) 4, null, null));
    }

    @Override // com.oplus.log.b.a.c
    public final void b(Context context) {
        if (f7121a == null) {
            return;
        }
        Activity activity = (Activity) context;
        f7121a.a(new com.oplus.log.b.b("activity_lifecycle", activity.getClass().getSimpleName() + " stop ", (byte) 4, null, null));
        boolean z = activity.getChangingConfigurations() != 0;
        this.c = z;
        a(false, z, null);
    }

    private void a(boolean z, boolean z2, Context context) {
        if (f7121a == null) {
            return;
        }
        if (!z) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0 || z2) {
                f7121a.a(new com.oplus.log.b.b(f.aC, "session end", (byte) 4, null, null));
                return;
            }
            return;
        }
        int i2 = this.b;
        this.b = i2 + 1;
        if (i2 != 0 || z2) {
            return;
        }
        f7121a.a(new com.oplus.log.b.b(f.aC, "session start", (byte) 4, null, null));
        if (this.d == null) {
            this.d = new HandlerC0838a((Activity) context);
        }
        this.d.sendEmptyMessage(TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY);
    }
}
