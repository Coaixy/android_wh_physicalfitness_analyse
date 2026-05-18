package defpackage;

import androidx.camera.core.Preview;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public final /* synthetic */ class qj0 implements Runnable {
    public final /* synthetic */ Preview OooO00o;

    public /* synthetic */ qj0(Preview preview) {
        this.OooO00o = preview;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.OooO00o.notifyReset();
    }
}
