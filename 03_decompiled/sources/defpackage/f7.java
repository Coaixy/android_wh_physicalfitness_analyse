package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public final /* synthetic */ class f7 implements Executor {
    public final /* synthetic */ Handler OooO00o;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.OooO00o.post(runnable);
    }
}
