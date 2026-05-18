package defpackage;

import androidx.work.impl.background.systemalarm.DelayMetCommandHandler;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public final /* synthetic */ class qg implements Runnable {
    public final /* synthetic */ DelayMetCommandHandler OooO00o;

    public /* synthetic */ qg(DelayMetCommandHandler delayMetCommandHandler) {
        this.OooO00o = delayMetCommandHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.OooO00o.stopWork();
    }
}
