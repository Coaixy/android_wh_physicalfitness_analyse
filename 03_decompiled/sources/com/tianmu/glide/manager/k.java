package com.tianmu.glide.manager;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class k implements j, LifecycleObserver {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    private final Set<l> f11136a = new HashSet();

    @NonNull
    private final Lifecycle b;

    public k(Lifecycle lifecycle) {
        this.b = lifecycle;
        lifecycle.addObserver(this);
    }

    @Override // com.tianmu.glide.manager.j
    public void a(@NonNull l lVar) {
        this.f11136a.remove(lVar);
    }

    @Override // com.tianmu.glide.manager.j
    public void b(@NonNull l lVar) {
        this.f11136a.add(lVar);
        if (this.b.getState() == Lifecycle.State.DESTROYED) {
            lVar.c();
        } else if (this.b.getState().isAtLeast(Lifecycle.State.STARTED)) {
            lVar.b();
        } else {
            lVar.a();
        }
    }
}
