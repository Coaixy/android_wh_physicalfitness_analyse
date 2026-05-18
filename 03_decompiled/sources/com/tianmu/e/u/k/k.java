package com.tianmu.e.u.k;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.tianmu.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Deprecated
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class k<T extends View, Z> extends com.tianmu.e.u.k.a<Z> {
    private static int f = R.id.tianmu_custom_view_target_tag;

    /* renamed from: a, reason: collision with root package name */
    protected final T f11101a;
    private final a b;

    @Nullable
    private View.OnAttachStateChangeListener c;
    private boolean d;
    private boolean e;

    @VisibleForTesting
    public static final class a {

        @Nullable
        @VisibleForTesting
        static Integer e;

        /* renamed from: a, reason: collision with root package name */
        private final View f11102a;
        private final List<i> b = new ArrayList();
        boolean c;

        @Nullable
        private ViewTreeObserverOnPreDrawListenerC1128a d;

        /* renamed from: com.tianmu.e.u.k.k$a$a, reason: collision with other inner class name */
        public static final class ViewTreeObserverOnPreDrawListenerC1128a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a, reason: collision with root package name */
            private final WeakReference<a> f11103a;

            public ViewTreeObserverOnPreDrawListenerC1128a(@NonNull a aVar) {
                this.f11103a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("OnGlobalLayoutListener called attachStateListener=");
                    sb.append(this);
                }
                a aVar = this.f11103a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        public a(@NonNull View view) {
            this.f11102a = view;
        }

        private int a(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (!this.c || !this.f11102a.isLayoutRequested()) {
                int i5 = i - i3;
                if (i5 > 0) {
                    return i5;
                }
                if (!this.f11102a.isLayoutRequested() && i2 == -2) {
                    return a(this.f11102a.getContext());
                }
            }
            return 0;
        }

        private int c() {
            int paddingTop = this.f11102a.getPaddingTop();
            int paddingBottom = this.f11102a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f11102a.getLayoutParams();
            return a(this.f11102a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingBottom + paddingTop);
        }

        private int d() {
            int paddingLeft = this.f11102a.getPaddingLeft();
            int paddingRight = this.f11102a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f11102a.getLayoutParams();
            return a(this.f11102a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight + paddingLeft);
        }

        public void b() {
            ViewTreeObserver viewTreeObserver = this.f11102a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.d);
            }
            this.d = null;
            this.b.clear();
        }

        private static int a(@NonNull Context context) {
            if (e == null) {
                Display defaultDisplay = ((WindowManager) com.tianmu.e.w.k.a((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return e.intValue();
        }

        private void b(int i, int i2) {
            Iterator it = new ArrayList(this.b).iterator();
            while (it.hasNext()) {
                ((i) it.next()).a(i, i2);
            }
        }

        public void a() {
            if (this.b.isEmpty()) {
                return;
            }
            int d = d();
            int c = c();
            if (a(d, c)) {
                b(d, c);
                b();
            }
        }

        public void b(@NonNull i iVar) {
            this.b.remove(iVar);
        }

        public void a(@NonNull i iVar) {
            int d = d();
            int c = c();
            if (a(d, c)) {
                iVar.a(d, c);
                return;
            }
            if (!this.b.contains(iVar)) {
                this.b.add(iVar);
            }
            if (this.d == null) {
                ViewTreeObserver viewTreeObserver = this.f11102a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC1128a viewTreeObserverOnPreDrawListenerC1128a = new ViewTreeObserverOnPreDrawListenerC1128a(this);
                this.d = viewTreeObserverOnPreDrawListenerC1128a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC1128a);
            }
        }

        private boolean a(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        private boolean a(int i, int i2) {
            return a(i) && a(i2);
        }
    }

    public k(@NonNull T t) {
        this.f11101a = (T) com.tianmu.e.w.k.a(t);
        this.b = new a(t);
    }

    @Nullable
    private Object e() {
        return this.f11101a.getTag(f);
    }

    private void f() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.c;
        if (onAttachStateChangeListener == null || this.e) {
            return;
        }
        this.f11101a.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.e = true;
    }

    private void g() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.c;
        if (onAttachStateChangeListener == null || !this.e) {
            return;
        }
        this.f11101a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.e = false;
    }

    @Override // com.tianmu.e.u.k.a, com.tianmu.e.u.k.j
    @CallSuper
    public void a(@Nullable Drawable drawable) {
        super.a(drawable);
        this.b.b();
        if (this.d) {
            return;
        }
        g();
    }

    @Override // com.tianmu.e.u.k.a, com.tianmu.e.u.k.j
    @CallSuper
    public void b(@Nullable Drawable drawable) {
        super.b(drawable);
        f();
    }

    @Override // com.tianmu.e.u.k.j
    @Nullable
    public com.tianmu.e.u.d d() {
        Object e = e();
        if (e == null) {
            return null;
        }
        if (e instanceof com.tianmu.e.u.d) {
            return (com.tianmu.e.u.d) e;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    public String toString() {
        return "Target for: " + this.f11101a;
    }

    @Override // com.tianmu.e.u.k.j
    public void a(@Nullable com.tianmu.e.u.d dVar) {
        a((Object) dVar);
    }

    @Override // com.tianmu.e.u.k.j
    @CallSuper
    public void b(@NonNull i iVar) {
        this.b.a(iVar);
    }

    @Override // com.tianmu.e.u.k.j
    @CallSuper
    public void a(@NonNull i iVar) {
        this.b.b(iVar);
    }

    private void a(@Nullable Object obj) {
        this.f11101a.setTag(f, obj);
    }
}
