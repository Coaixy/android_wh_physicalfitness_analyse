package s_a.s_a.s_a.a;

import android.content.Context;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f12784a;
    public final /* synthetic */ List b;
    public final /* synthetic */ b c;

    public a(b bVar, Context context, List list) {
        this.c = bVar;
        this.f12784a = context;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.a(this.f12784a, this.b, true);
    }
}
