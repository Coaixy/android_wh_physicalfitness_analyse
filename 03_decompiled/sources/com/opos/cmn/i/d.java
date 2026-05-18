package com.opos.cmn.i;

import android.util.LruCache;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d<K, V> extends LruCache<K, V> {

    /* renamed from: a, reason: collision with root package name */
    private a f7499a;

    public interface a<K, V> {
        void a(K k, V v);
    }

    public d(int i, a<K, V> aVar) {
        super(i);
        this.f7499a = aVar;
    }

    @Override // android.util.LruCache
    public void entryRemoved(boolean z, K k, V v, V v2) {
        a aVar;
        if (!z || (aVar = this.f7499a) == null) {
            return;
        }
        aVar.a(k, v);
    }
}
