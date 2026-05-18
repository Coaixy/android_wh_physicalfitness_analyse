package com.tianmu.e;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, b> f10845a;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, b> f10846a = new HashMap();

        public f a() {
            return new f(this);
        }
    }

    public interface b {
    }

    public f(a aVar) {
        this.f10845a = Collections.unmodifiableMap(new HashMap(aVar.f10846a));
    }

    public boolean a(Class<? extends b> cls) {
        return this.f10845a.containsKey(cls);
    }
}
