package com.tianmu.glide.manager;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.RequiresApi;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

@RequiresApi(26)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class h implements i {

    /* renamed from: a, reason: collision with root package name */
    final Set<Activity> f11133a = Collections.newSetFromMap(new WeakHashMap());
    volatile boolean b;

    public class a implements ViewTreeObserver.OnDrawListener {

        /* renamed from: a, reason: collision with root package name */
        final View f11134a;
        final ViewTreeObserver.OnDrawListener[] b;
        final h c;

        /* renamed from: com.tianmu.glide.manager.h$a$a, reason: collision with other inner class name */
        public class RunnableC1133a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final a f11135a;

            public RunnableC1133a(a aVar) {
                this.f11135a = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.tianmu.e.r.s.d.r.c().a();
                a aVar = this.f11135a;
                aVar.c.b = true;
                aVar.f11134a.getViewTreeObserver().removeOnDrawListener(this.f11135a.b[0]);
                this.f11135a.c.f11133a.clear();
            }
        }

        public a(h hVar, View view, ViewTreeObserver.OnDrawListener[] onDrawListenerArr) {
            this.c = hVar;
            this.f11134a = view;
            this.b = onDrawListenerArr;
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            com.tianmu.e.w.l.a(new RunnableC1133a(this));
        }
    }

    @Override // com.tianmu.glide.manager.i
    public void a(Activity activity) {
        if (this.b || !this.f11133a.add(activity)) {
            return;
        }
        View decorView = activity.getWindow().getDecorView();
        ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
        a aVar = new a(this, decorView, new ViewTreeObserver.OnDrawListener[]{aVar});
        viewTreeObserver.addOnDrawListener(aVar);
    }
}
