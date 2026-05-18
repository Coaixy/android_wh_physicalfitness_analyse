package defpackage;

import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import io.flutter.embedding.engine.loader.FlutterLoader;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* synthetic */ class hd0 implements Runnable {
    public final /* synthetic */ FlutterLoader OooO00o;
    public final /* synthetic */ MyApplication OooO0O0;

    public /* synthetic */ hd0(FlutterLoader flutterLoader, MyApplication myApplication) {
        this.OooO00o = flutterLoader;
        this.OooO0O0 = myApplication;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MyApplication.warmupFlutterLoader$lambda$5(this.OooO00o, this.OooO0O0);
    }
}
