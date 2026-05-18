package com.tianmu.g.c;

import android.content.Context;
import com.tianmu.nis.sdkwrapper.Utils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b implements com.tianmu.g.b.b {

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final com.tianmu.g.b.a f11131a;
        final String b;
        final Context c;
        final b d;

        public a(b bVar, com.tianmu.g.b.a aVar, String str, Context context) {
            this.d = bVar;
            this.f11131a = aVar;
            this.b = str;
            this.c = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            Utils.rL(new Object[]{this, 53, 1774515193304L});
        }
    }

    private String a(Context context, String str) {
        return (String) Utils.rL(new Object[]{this, context, str, 55, 1774515193306L});
    }

    private String b(Context context, String str) {
        return (String) Utils.rL(new Object[]{this, context, str, 57, 1774515193308L});
    }

    public static /* synthetic */ String a(b bVar, Context context, String str) {
        Object[] objArr = new Object[6];
        objArr[1] = bVar;
        objArr[2] = context;
        objArr[3] = str;
        objArr[4] = 56;
        objArr[5] = 1774515193307L;
        return (String) Utils.rL(objArr);
    }

    public static /* synthetic */ String b(b bVar, Context context, String str) {
        Object[] objArr = new Object[6];
        objArr[1] = bVar;
        objArr[2] = context;
        objArr[3] = str;
        objArr[4] = 58;
        objArr[5] = 1774515193309L;
        return (String) Utils.rL(objArr);
    }

    @Override // com.tianmu.g.b.b
    public void a(com.tianmu.g.b.a aVar, Context context, String str) {
        Utils.rL(new Object[]{this, aVar, context, str, 59, 1774515193310L});
    }
}
