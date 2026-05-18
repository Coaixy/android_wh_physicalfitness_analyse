package a.a.a.a.d;

import a.a.a.a.b.c;
import java.io.IOException;
import okhttp3.Request;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f1103a;
    public final /* synthetic */ Request b;
    public final /* synthetic */ IOException c;

    public f(e eVar, a aVar, Request request, IOException iOException) {
        this.f1103a = aVar;
        this.b = request;
        this.c = iOException;
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar = this.f1103a;
        IOException iOException = this.c;
        ((c.a) aVar).getClass();
        a.a.a.a.b.d.a("onFailure", iOException.toString());
    }
}
