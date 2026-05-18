package com.tianmu.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.tianmu.glide.manager.o;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class m {

    /* renamed from: a, reason: collision with root package name */
    final Map<Lifecycle, com.tianmu.e.m> f11137a = new HashMap();

    @NonNull
    private final o.b b;

    public class a implements l {

        /* renamed from: a, reason: collision with root package name */
        final Lifecycle f11138a;
        final m b;

        public a(m mVar, Lifecycle lifecycle) {
            this.b = mVar;
            this.f11138a = lifecycle;
        }

        @Override // com.tianmu.glide.manager.l
        public void a() {
        }

        @Override // com.tianmu.glide.manager.l
        public void b() {
        }

        @Override // com.tianmu.glide.manager.l
        public void c() {
            this.b.f11137a.remove(this.f11138a);
        }
    }

    public final class b implements p {

        /* renamed from: a, reason: collision with root package name */
        private final FragmentManager f11139a;
        final m b;

        public b(m mVar, FragmentManager fragmentManager) {
            this.b = mVar;
            this.f11139a = fragmentManager;
        }

        @Override // com.tianmu.glide.manager.p
        @NonNull
        public Set<com.tianmu.e.m> a() {
            HashSet hashSet = new HashSet();
            a(this.f11139a, hashSet);
            return hashSet;
        }

        private void a(FragmentManager fragmentManager, Set<com.tianmu.e.m> set) {
            List<Fragment> fragments = fragmentManager.getFragments();
            int size = fragments.size();
            for (int i = 0; i < size; i++) {
                Fragment fragment = fragments.get(i);
                a(fragment.getChildFragmentManager(), set);
                com.tianmu.e.m a2 = this.b.a(fragment.getLifecycle());
                if (a2 != null) {
                    set.add(a2);
                }
            }
        }
    }

    public m(@NonNull o.b bVar) {
        this.b = bVar;
    }

    public com.tianmu.e.m a(Context context, com.tianmu.e.c cVar, Lifecycle lifecycle, FragmentManager fragmentManager, boolean z) {
        com.tianmu.e.w.l.a();
        com.tianmu.e.m a2 = a(lifecycle);
        if (a2 != null) {
            return a2;
        }
        k kVar = new k(lifecycle);
        com.tianmu.e.m a3 = this.b.a(cVar, kVar, new b(this, fragmentManager), context);
        this.f11137a.put(lifecycle, a3);
        kVar.b(new a(this, lifecycle));
        if (z) {
            a3.b();
        }
        return a3;
    }

    public com.tianmu.e.m a(Lifecycle lifecycle) {
        com.tianmu.e.w.l.a();
        return this.f11137a.get(lifecycle);
    }
}
