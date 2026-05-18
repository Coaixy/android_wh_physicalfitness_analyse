package com.miui.zeus.landingpage.sdk;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public Set<OnAppLaunchListener> f6529a;

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public static final a f6530a = new a();
    }

    public a() {
        this.f6529a = new CopyOnWriteArraySet();
    }

    public static a a() {
        return b.f6530a;
    }

    public Set<OnAppLaunchListener> b() {
        return this.f6529a;
    }

    public void a(OnAppLaunchListener onAppLaunchListener) {
        this.f6529a.add(onAppLaunchListener);
    }

    public void b(OnAppLaunchListener onAppLaunchListener) {
        this.f6529a.remove(onAppLaunchListener);
    }
}
