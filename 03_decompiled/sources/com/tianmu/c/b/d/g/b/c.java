package com.tianmu.c.b.d.g.b;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tianmu.ad.SplashAd;
import com.tianmu.ad.bean.SplashAdInfo;
import com.tianmu.biz.activity.AdDetailActivity;
import com.tianmu.biz.activity.AdDownloadDetailActivity;
import com.tianmu.biz.activity.AppPermissionsActivity;
import com.tianmu.biz.activity.LandscapeAdDetailActivity;
import com.tianmu.biz.activity.LandscapeAdDownloadDetailActivity;
import com.tianmu.biz.activity.TargetViewFeedbackActivity;
import com.tianmu.biz.activity.WebViewActivity;
import com.tianmu.biz.utils.h;
import com.tianmu.biz.utils.h1;
import com.tianmu.c.d.g;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class c extends com.tianmu.c.b.d.g.b.a {
    private boolean A;
    private long B;
    private boolean C;
    private Application.ActivityLifecycleCallbacks D;
    private boolean u;
    private long v;
    private CountDownTimer w;
    private List<Long> x;
    private View y;
    private Application z;

    public class a implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a, reason: collision with root package name */
        final c f10551a;

        public a(c cVar) {
            this.f10551a = cVar;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NonNull Activity activity) {
            this.f10551a.i();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NonNull Activity activity) {
            if (this.f10551a.getContext() != activity || !this.f10551a.u) {
                if (this.f10551a.A) {
                    if (activity.getClass().getName().equals(WebViewActivity.class.getName()) || activity.getClass().getName().equals(AppPermissionsActivity.class.getName()) || activity.getClass().getName().equals(TargetViewFeedbackActivity.class.getName())) {
                        return;
                    }
                    c cVar = this.f10551a;
                    cVar.a(cVar.B);
                    return;
                }
                if (!this.f10551a.u || activity.getClass().getName().equals(AdDetailActivity.class.getName()) || activity.getClass().getName().equals(LandscapeAdDetailActivity.class.getName()) || activity.getClass().getName().equals(AdDownloadDetailActivity.class.getName()) || activity.getClass().getName().equals(LandscapeAdDownloadDetailActivity.class.getName())) {
                    return;
                }
            }
            this.f10551a.o();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NonNull Activity activity) {
        }
    }

    public class b extends CountDownTimer {

        /* renamed from: a, reason: collision with root package name */
        final c f10552a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c cVar, long j, long j2) {
            super(j, j2);
            this.f10552a = cVar;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.f10552a.o();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            this.f10552a.B = j;
            this.f10552a.setOverTime(j);
        }
    }

    /* renamed from: com.tianmu.c.b.d.g.b.c$c, reason: collision with other inner class name */
    public class C1078c extends com.tianmu.biz.listener.a {
        final c d;

        public C1078c(c cVar) {
            this.d = cVar;
        }

        @Override // com.tianmu.biz.listener.a
        public void onSingleClick(View view) {
            if (((g) this.d).n == null || ((g) this.d).o == null || ((SplashAdInfo) ((g) this.d).o).getAdInfoStatus() == null) {
                return;
            }
            ((SplashAdInfo) ((g) this.d).o).getAdInfoStatus().b(true);
            this.d.j();
            this.d.h();
            if (((SplashAd) ((g) this.d).n).getListener() != null) {
                ((SplashAd) ((g) this.d).n).onAdSkip((SplashAdInfo) ((g) this.d).o);
            }
            ((SplashAd) ((g) this.d).n).onAdClose(((g) this.d).o);
        }
    }

    public c(@NonNull SplashAd splashAd, @NonNull SplashAdInfo splashAdInfo) {
        super(splashAd, splashAdInfo);
        this.A = false;
        this.D = new a(this);
        this.v = splashAd.getCountDownTime();
        this.z = (getContext() == null || !(getContext() instanceof Activity) || ((Activity) getContext()).getApplication() == null || this.D == null) ? h.b().a() : ((Activity) getContext()).getApplication();
        Application application = this.z;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(this.D);
        }
    }

    private View getSkipView() {
        View a2;
        if (g()) {
            a2 = ((SplashAd) this.n).getSkipView();
        } else {
            a2 = h1.a(getContext());
            AD ad = this.n;
            addView(a2, h1.a(ad != 0 ? ((SplashAd) ad).isImmersive() : true, 12, getCloseBtnPosition()));
        }
        a2.setOnClickListener(new C1078c(this));
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        com.tianmu.c.b.b.b bVar;
        h();
        AD ad = this.n;
        if (ad == 0 || (bVar = this.o) == null) {
            return;
        }
        ((SplashAd) ad).onAdClose(bVar);
    }

    public abstract void j();

    public void n() {
        this.u = true;
        this.A = false;
    }

    public void setOverTime(long j) {
        try {
            if (this.y.getVisibility() == 8) {
                this.y.setVisibility(0);
                if (((SplashAd) this.n).getCountDownTime() - j >= 1000) {
                    this.y.setAlpha(1.0f);
                    this.y.setClickable(true);
                }
            }
            long min = Math.min(((SplashAd) this.n).getCountDownTime() / 1000, Math.round(j / 1000.0f));
            if (((SplashAd) this.n).getSkipView() == null && min >= 0) {
                ((TextView) this.y).setText(min + " | 跳过");
            }
            if (((SplashAd) this.n).getListener() != null) {
                if (this.x == null) {
                    this.x = new ArrayList();
                }
                if (this.x.contains(Long.valueOf(min)) || min < 0) {
                    return;
                }
                ((SplashAd) this.n).getListener().onAdTick(min);
                this.x.add(Long.valueOf(min));
            }
        } catch (Exception unused) {
            o();
        }
    }

    public void a(int i) {
        if (i != 0 || this.C) {
            return;
        }
        this.C = true;
        k();
    }

    @Override // com.tianmu.c.d.g
    public void e() {
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks;
        super.e();
        Application application = this.z;
        if (application != null && (activityLifecycleCallbacks = this.D) != null) {
            application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
        this.z = null;
        this.D = null;
        h();
    }

    public void h() {
        CountDownTimer countDownTimer = this.w;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.w = null;
        }
    }

    public void i() {
    }

    public void k() {
    }

    public void l() {
        this.A = true;
        h();
    }

    public void m() {
        a(this, getSkipView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        h();
        b bVar = new b(this, j, 200L);
        this.w = bVar;
        bVar.start();
    }

    public void a(View view, View view2) {
        this.y = view2;
        a(this.v);
    }
}
