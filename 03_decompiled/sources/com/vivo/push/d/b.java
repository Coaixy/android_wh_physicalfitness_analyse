package com.vivo.push.d;

import android.app.Activity;
import android.os.SystemClock;
import com.vivo.push.IPushActionListener;
import com.vivo.push.m;
import com.vivo.push.util.t;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private long f11631a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final b f11632a = new b(0);
    }

    private b() {
        this.f11631a = 0L;
    }

    public static /* synthetic */ int a(Activity activity) {
        if (activity == null || activity.isFinishing() || activity.getWindow() == null || activity.getWindow().getDecorView() == null || activity.getWindow().getDecorView().getVisibility() != 0) {
            return 8105;
        }
        if (com.vivo.push.restructure.a.a().g().a(16384)) {
            return com.vivo.push.restructure.a.a().f().b(activity) ? 8107 : 0;
        }
        return 8106;
    }

    public /* synthetic */ b(byte b) {
        this();
    }

    public static b a() {
        return a.f11632a;
    }

    public final void a(Activity activity, IPushActionListener iPushActionListener) {
        if (iPushActionListener == null) {
            return;
        }
        com.vivo.push.util.g.a().execute(new c(this, activity, iPushActionListener));
    }

    public final void a(Activity activity, IPushActionListener iPushActionListener, long j) {
        if (iPushActionListener == null) {
            return;
        }
        m.a();
        if (m.a(this.f11631a)) {
            this.f11631a = SystemClock.elapsedRealtime();
            com.vivo.push.util.g.a().execute(new e(this, activity, iPushActionListener, j));
        } else {
            t.c("NotifyGuideDialogManage", "tryShowGuideDialog: isCallingTooQuick, return");
            iPushActionListener.onStateChanged(1002);
        }
    }
}
