package a.a.a.a.d;

import com.lufunds.sdk.asset.http.LuAssetJson;
import okhttp3.Response;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f1104a;
    public final /* synthetic */ Response b;
    public final /* synthetic */ LuAssetJson c;

    public g(e eVar, a aVar, Response response, LuAssetJson luAssetJson) {
        this.f1104a = aVar;
        this.b = response;
        this.c = luAssetJson;
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar = this.f1104a;
        if (aVar != null) {
            try {
                aVar.a(this.b, this.c.result);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
