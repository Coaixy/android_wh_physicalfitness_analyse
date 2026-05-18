package io.flutter.embedding.engine.dart;

import io.flutter.embedding.engine.dart.DartMessenger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final /* synthetic */ class OooO0O0 implements Runnable {
    public final /* synthetic */ DartMessenger.SerialTaskQueue OooO00o;

    public /* synthetic */ OooO0O0(DartMessenger.SerialTaskQueue serialTaskQueue) {
        this.OooO00o = serialTaskQueue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.OooO00o.flush();
    }
}
