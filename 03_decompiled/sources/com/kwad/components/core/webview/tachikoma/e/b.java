package com.kwad.components.core.webview.tachikoma.e;

import com.kwad.components.core.webview.tachikoma.f.f;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private final Set<Integer> auu = new HashSet();
    private final ConcurrentHashMap<Integer, Set<f>> auv = new ConcurrentHashMap<>();

    public static class a {
        private static final b auw = new b();
    }

    private void cd(int i) {
        Set<f> set;
        this.auu.remove(Integer.valueOf(i));
        if (this.auv.isEmpty() || this.auv.get(Integer.valueOf(i)) == null || (set = this.auv.get(Integer.valueOf(i))) == null || set.isEmpty()) {
            return;
        }
        Iterator<f> it = set.iterator();
        while (it.hasNext()) {
            it.next().zo();
        }
        this.auv.remove(Integer.valueOf(i));
    }

    public static b zD() {
        return a.auw;
    }

    public final void a(int i, f fVar) {
        Set<f> set = this.auv.get(Integer.valueOf(i));
        if (set != null) {
            set.add(fVar);
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(fVar);
        this.auv.put(Integer.valueOf(i), hashSet);
    }

    public final void b(int i, String str, String str2) {
        a(i, str, str2);
    }

    public final boolean cc(int i) {
        if (this.auu.contains(Integer.valueOf(i))) {
            return false;
        }
        this.auu.add(Integer.valueOf(i));
        return true;
    }

    public final void ce(int i) {
        cd(i);
    }

    private void a(int i, String str, String str2) {
        Set<f> set;
        this.auu.remove(Integer.valueOf(i));
        if (this.auv.isEmpty() || this.auv.get(Integer.valueOf(i)) == null || (set = this.auv.get(Integer.valueOf(i))) == null || set.isEmpty()) {
            return;
        }
        this.auv.remove(Integer.valueOf(i));
        Iterator<f> it = set.iterator();
        while (it.hasNext()) {
            it.next().zn();
        }
    }
}
