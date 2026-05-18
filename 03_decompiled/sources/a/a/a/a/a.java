package a.a.a.a;

import com.lufunds.sdk.asset.impl.AuthorizeEncryptDataCallBack;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static a f1087a;
    public boolean b = false;
    public boolean c = false;
    public int d = 0;
    public String e = "";
    public AuthorizeEncryptDataCallBack f;

    public static a a() {
        a aVar;
        a aVar2 = f1087a;
        if (aVar2 != null) {
            return aVar2;
        }
        synchronized (a.class) {
            try {
                if (f1087a == null) {
                    f1087a = new a();
                }
                aVar = f1087a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }
}
