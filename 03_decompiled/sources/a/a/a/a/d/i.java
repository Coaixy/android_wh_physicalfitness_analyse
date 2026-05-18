package a.a.a.a.d;

import androidx.annotation.NonNull;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public final class i implements CookieJar {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    @Override // okhttp3.CookieJar
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<okhttp3.Cookie> loadForRequest(okhttp3.HttpUrl r7) {
        /*
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r7.scheme()
            r1.append(r2)
            java.lang.String r2 = "://"
            r1.append(r2)
            java.lang.String r2 = r7.host()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.Class<a.a.a.a.b.d> r2 = a.a.a.a.b.d.class
            monitor-enter(r2)
            java.lang.Class<a.a.a.a.b.d> r3 = a.a.a.a.b.d.class
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L51
            java.net.URL r4 = new java.net.URL     // Catch: java.lang.Throwable -> L3b java.net.MalformedURLException -> L3d
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L3b java.net.MalformedURLException -> L3d
            java.lang.String r1 = r4.getHost()     // Catch: java.lang.Throwable -> L3b java.net.MalformedURLException -> L3d
            android.webkit.CookieManager r4 = android.webkit.CookieManager.getInstance()     // Catch: java.lang.Throwable -> L3b java.net.MalformedURLException -> L3d
            if (r4 == 0) goto L41
            java.lang.String r1 = r4.getCookie(r1)     // Catch: java.lang.Throwable -> L3b java.net.MalformedURLException -> L3d
            goto L42
        L3b:
            r7 = move-exception
            goto L6c
        L3d:
            r1 = move-exception
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L3b
        L41:
            r1 = 0
        L42:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L51
            boolean r3 = a.a.a.a.b.d.b(r1)     // Catch: java.lang.Throwable -> L51
            r4 = 0
            if (r3 == 0) goto L53
            java.lang.String r3 = ";"
            java.lang.String[] r1 = r1.split(r3)     // Catch: java.lang.Throwable -> L51
            goto L55
        L51:
            r7 = move-exception
            goto L6e
        L53:
            java.lang.String[] r1 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L51
        L55:
            monitor-exit(r2)
            int r2 = r1.length
        L57:
            if (r4 >= r2) goto L6b
            r3 = r1[r4]
            boolean r5 = android.text.TextUtils.isEmpty(r3)
            if (r5 != 0) goto L68
            okhttp3.Cookie r3 = okhttp3.Cookie.parse(r7, r3)
            r0.add(r3)
        L68:
            int r4 = r4 + 1
            goto L57
        L6b:
            return r0
        L6c:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L51
            throw r7     // Catch: java.lang.Throwable -> L51
        L6e:
            monitor-exit(r2)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: a.a.a.a.d.i.loadForRequest(okhttp3.HttpUrl):java.util.List");
    }

    @Override // okhttp3.CookieJar
    public void saveFromResponse(@NonNull HttpUrl httpUrl, List<Cookie> list) {
        String str = httpUrl.scheme() + "://" + httpUrl.host();
        ArrayList arrayList = new ArrayList();
        Iterator<Cookie> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Cookie.parse(httpUrl.newBuilder().host(httpUrl.host()).build(), it.next().toString().replace("secure", "")));
        }
        synchronized (a.a.a.a.b.d.class) {
            if (str != null) {
                try {
                    a.a.a.a.b.d.a(new URL(str).getHost(), arrayList);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
