package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.internal.aa;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    private static volatile s f3620a;
    private List<aa.a> b = new CopyOnWriteArrayList();

    private s() {
    }

    public static s a() {
        if (f3620a == null) {
            synchronized (s.class) {
                try {
                    if (f3620a == null) {
                        f3620a = new s();
                    }
                } finally {
                }
            }
        }
        return f3620a;
    }

    private void b(aa.a aVar) {
        if (this.b.contains(aVar)) {
            this.b.remove(aVar);
        }
    }

    public void a(aa.a aVar) {
        if (aVar == null || this.b.contains(aVar)) {
            return;
        }
        this.b.add(aVar);
    }

    public void a(int i) {
        for (aa.a aVar : this.b) {
            if (i == 1) {
                aVar.onSuccess();
            } else if (i == 2) {
                aVar.onFailure();
            }
            b(aVar);
        }
    }
}
