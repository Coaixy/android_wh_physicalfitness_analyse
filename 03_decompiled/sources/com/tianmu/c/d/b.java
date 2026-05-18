package com.tianmu.c.d;

import android.os.Handler;
import com.tianmu.ad.listener.AdInfoListListener;
import com.tianmu.c.b.b.a;
import com.tianmu.c.b.b.b;
import com.tianmu.c.d.f;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class b<K extends f, T extends com.tianmu.c.b.b.b, R extends AdInfoListListener<T>, E extends com.tianmu.c.b.b.a<R>> extends e<K, T, R, E> implements AdInfoListListener<T> {
    public b(E e, Handler handler) {
        super(e, handler);
    }

    @Override // com.tianmu.ad.listener.AdInfoListListener
    public abstract void onAdReceive(List<T> list);
}
