package a.a.a.a.b;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static Activity f1088a;
    public static ConcurrentHashMap<String, c> b = new ConcurrentHashMap<>();
    public static a c = new a();
    public Application.ActivityLifecycleCallbacks d = new C0000a(this);
    public FragmentManager.FragmentLifecycleCallbacks e = new b(this);

    /* renamed from: a.a.a.a.b.a$a, reason: collision with other inner class name */
    public class C0000a implements Application.ActivityLifecycleCallbacks {
        public C0000a(a aVar) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NonNull Activity activity) {
            if (a.b.get(d.b(activity)) != null) {
                a.b.get(d.b(activity)).getClass();
            }
            a.b.remove(d.b(activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NonNull Activity activity) {
            if (a.b.get(d.b(activity)) != null) {
                a.b.get(d.b(activity)).getClass();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NonNull Activity activity) {
            if (a.b.get(d.b(activity)) != null) {
                a.b.get(d.b(activity)).getClass();
            }
        }
    }

    public class b extends FragmentManager.FragmentLifecycleCallbacks {
        public b(a aVar) {
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public void onFragmentDestroyed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
            if (a.b.get(d.b(fragment)) != null) {
                a.b.get(d.b(fragment)).getClass();
            }
            a.b.remove(d.b(fragment));
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public void onFragmentPaused(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public void onFragmentResumed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
            if (a.b.get(d.b(fragment)) != null) {
                a.b.get(d.b(fragment)).getClass();
            }
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public void onFragmentStarted(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public void onFragmentStopped(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
            if (a.b.get(d.b(fragment)) != null) {
                a.b.get(d.b(fragment)).getClass();
            }
        }
    }
}
