package com.tianmu.c.p;

import com.tianmu.biz.utils.h1;
import com.tianmu.biz.widget.AdVideoView;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g {
    private static g c;

    /* renamed from: a, reason: collision with root package name */
    private Map<Integer, AdVideoView> f10749a = new HashMap(5);
    private Set<Integer> b = new LinkedHashSet(5);

    private g() {
    }

    public AdVideoView a(Integer num) {
        AdVideoView adVideoView;
        synchronized (this) {
            Map<Integer, AdVideoView> map = this.f10749a;
            if (map == null || this.b == null) {
                adVideoView = null;
            } else {
                adVideoView = map.get(num);
                if (adVideoView != null) {
                    this.b.remove(num);
                    this.b.add(num);
                }
            }
        }
        return adVideoView;
    }

    public void b(Integer num) {
        synchronized (this) {
            try {
                Map<Integer, AdVideoView> map = this.f10749a;
                if (map != null && this.b != null) {
                    if (map.get(num) != null) {
                        this.f10749a.get(num).r();
                    }
                    this.f10749a.remove(num);
                    this.b.remove(num);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static g a() {
        if (c == null) {
            synchronized (g.class) {
                try {
                    if (c == null) {
                        c = new g();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public void a(Integer num, AdVideoView adVideoView) {
        synchronized (this) {
            try {
                Map<Integer, AdVideoView> map = this.f10749a;
                if (map != null && this.b != null) {
                    if (map.size() == 5) {
                        Integer next = this.b.iterator().next();
                        h1.a(this.f10749a.get(next));
                        b(next);
                    }
                    this.b.add(num);
                    this.f10749a.put(num, adVideoView);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
