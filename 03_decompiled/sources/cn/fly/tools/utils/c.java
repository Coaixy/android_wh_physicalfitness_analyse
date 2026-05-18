package cn.fly.tools.utils;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.commons.m;
import cn.fly.tools.FlyLog;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final Context f1547a;

    public c(Context context) {
        this.f1547a = context;
    }

    private boolean b() {
        try {
            Object invokeStaticMethodNoThrow = ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(m.a("027fgPfeflfmfkfefnfmhkfngngehk_kh7fhinflfm:lh8fl,k*fkTh3hk"), null), m.a("003Ogl=hk"), "", "ro.build.tags");
            String valueOf = invokeStaticMethodNoThrow != null ? String.valueOf(invokeStaticMethodNoThrow) : null;
            if (valueOf == null || !valueOf.contains(m.a("009khShk$k-jmgjAhEgehk"))) {
                if (!g()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private boolean c() {
        return "0".equals(cn.fly.tools.b.b.a(this.f1547a).a(m.a("0205flfmfnhhfmfmCk4fnghAifYhkAj[fn(i.fmGe)gj_hWfe")));
    }

    private boolean d() {
        String a2 = cn.fly.tools.b.b.a(this.f1547a).a(m.a("025PflfmfnhhfmfmPk]fnff hRflfkghfk.h]fehhfmfm'k^hk1kfkh"));
        if (a2 != null) {
            return TextUtils.equals(a2.toLowerCase(), "orange") || TextUtils.equals(a2.toLowerCase(), "red");
        }
        return false;
    }

    private boolean e() {
        String a2 = cn.fly.tools.b.b.a(this.f1547a).a(m.a("0271flfmfnhhfmfm@k6fnffhhfhHhkf:fnfe1h3fffk3eh.fjhkUkfkh"));
        return a2 != null && TextUtils.equals(m.a("008<fi:gi:fm:e.gjOh[fe"), a2.toLowerCase());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean f() {
        /*
            r11 = this;
            r0 = 1
            r1 = 2
            r2 = 0
            java.lang.String r3 = "007SfeFhWhk?kMflfmge"
            int r4 = android.os.Process.myPid()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r6 = 0
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L87
            r7.<init>()     // Catch: java.lang.Throwable -> L87
            r7.append(r4)     // Catch: java.lang.Throwable -> L87
            java.lang.String r4 = "007n!fhfmfi*gkJhk"
            java.lang.String r4 = cn.fly.commons.m.a(r4)     // Catch: java.lang.Throwable -> L87
            r7.append(r4)     // Catch: java.lang.Throwable -> L87
            java.lang.String r4 = r7.toString()     // Catch: java.lang.Throwable -> L87
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L87
            r7.<init>()     // Catch: java.lang.Throwable -> L87
            java.lang.String r8 = "010efk)khKnlQflfm-en"
            java.lang.String r8 = cn.fly.commons.m.a(r8)     // Catch: java.lang.Throwable -> L87
            r7.append(r8)     // Catch: java.lang.Throwable -> L87
            r7.append(r4)     // Catch: java.lang.Throwable -> L87
            java.lang.String r4 = r7.toString()     // Catch: java.lang.Throwable -> L87
            java.lang.Object r4 = cn.fly.commons.C1257r.c(r4)     // Catch: java.lang.Throwable -> L87
            java.lang.String r7 = "014Fgl8hkWgg2gl6fi(k,gn]k0fl8hfWfh"
            java.lang.String r7 = cn.fly.commons.m.a(r7)     // Catch: java.lang.Throwable -> L83
            java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L83
            java.lang.Object r7 = cn.fly.tools.utils.ReflectHelper.invokeInstanceMethodNoThrow(r4, r7, r6, r8)     // Catch: java.lang.Throwable -> L83
            java.io.InputStream r7 = (java.io.InputStream) r7     // Catch: java.lang.Throwable -> L83
            if (r7 == 0) goto L6d
            java.io.BufferedReader r8 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L6a
            java.io.InputStreamReader r9 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L6a
            java.lang.String r10 = "utf-8"
            r9.<init>(r7, r10)     // Catch: java.lang.Throwable -> L6a
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L6a
        L59:
            java.lang.String r9 = r8.readLine()     // Catch: java.lang.Throwable -> L68
            if (r9 == 0) goto L6e
            r5.append(r9)     // Catch: java.lang.Throwable -> L68
            java.lang.String r9 = "\n"
            r5.append(r9)     // Catch: java.lang.Throwable -> L68
            goto L59
        L68:
            r9 = move-exception
            goto L8b
        L6a:
            r9 = move-exception
            r8 = r6
            goto L8b
        L6d:
            r8 = r6
        L6e:
            java.io.Closeable[] r1 = new java.io.Closeable[r1]
            r1[r2] = r8
            r1[r0] = r7
            cn.fly.commons.C1257r.a(r1)
            if (r4 == 0) goto La6
            java.lang.String r0 = cn.fly.commons.m.a(r3)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            cn.fly.tools.utils.ReflectHelper.invokeInstanceMethodNoThrow(r4, r0, r6, r1)
            goto La6
        L83:
            r9 = move-exception
            r7 = r6
        L85:
            r8 = r7
            goto L8b
        L87:
            r9 = move-exception
            r4 = r6
            r7 = r4
            goto L85
        L8b:
            cn.fly.tools.log.NLog r10 = cn.fly.tools.FlyLog.getInstance()     // Catch: java.lang.Throwable -> Lb5
            r10.d(r9)     // Catch: java.lang.Throwable -> Lb5
            java.io.Closeable[] r1 = new java.io.Closeable[r1]
            r1[r2] = r8
            r1[r0] = r7
            cn.fly.commons.C1257r.a(r1)
            if (r4 == 0) goto La6
            java.lang.String r0 = cn.fly.commons.m.a(r3)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            cn.fly.tools.utils.ReflectHelper.invokeInstanceMethodNoThrow(r4, r0, r6, r1)
        La6:
            java.lang.String r0 = r5.toString()
            java.lang.String r1 = "006Kfh*fUglfkhkgj"
            java.lang.String r1 = cn.fly.commons.m.a(r1)
            boolean r0 = r0.contains(r1)
            return r0
        Lb5:
            r5 = move-exception
            java.io.Closeable[] r1 = new java.io.Closeable[r1]
            r1[r2] = r8
            r1[r0] = r7
            cn.fly.commons.C1257r.a(r1)
            if (r4 == 0) goto Lca
            java.lang.String r0 = cn.fly.commons.m.a(r3)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            cn.fly.tools.utils.ReflectHelper.invokeInstanceMethodNoThrow(r4, r0, r6, r1)
        Lca:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.utils.c.f():boolean");
    }

    private boolean g() {
        try {
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
        }
        if (new File(m.a("025n)hkgehk:khNfhCnfllnPgnfiSlhGflfihk<h7flfn.fl(gj")).exists()) {
            return true;
        }
        String[] strArr = {m.a("012n;fe7fkfni.fmOefin"), m.a("016nAfe<fkfni+fm5efinRhhfk8gn"), m.a("017nQfeXfkfni.fm.efinXgkhhfkWgn"), m.a("006nChkhhfk(gn"), m.a("008nZhkfi6nJhhfk3gn"), m.a("012n[hkgehk]kh4fhLnUhhfkIgn"), m.a("017nZhkgehk:kh?fhOn2hhfkLgn)fnEh:gk3kn"), m.a("021n.hkgehkBkh2fh?n$hhfkMgn,ghHfDfk]i7hkZf*gh$hn"), m.a("016n[hkgehk khCfh@n4hkfe<n.gkhhfk^gn"), m.a("025nIhkgehkZkhJfh_nZfihkflGnQhi@hFjm;ghh%fejmflfmfmKkn"), m.a("013n1hkgehk<kh*fhQn'gkhhfk^gn"), m.a("013n;hkgehk!khSfhLn'hkhhfk0gn"), m.a("012n3ffQhgMfefmfl_n=hhfk gn"), m.a("006nefejh"), m.a("005n+feRfkf"), m.a("004nBfeShDff")};
        for (int i = 0; i < 16; i++) {
            if (new File(strArr[i], m.a("0021hkfi")).exists()) {
                return true;
            }
        }
        for (int i2 = 0; i2 < 16; i2++) {
            if (new File(strArr[i2], m.a("007*hhfihkgehhfmgk")).exists()) {
                return true;
            }
        }
        for (int i3 = 0; i3 < 16; i3++) {
            if (new File(strArr[i3], m.a("006Dfh2f6glfkhkgj")).exists()) {
                return true;
            }
        }
        return false;
    }

    public String a() {
        StringBuilder sb = new StringBuilder("");
        try {
            if (d()) {
                sb.append("1");
            } else {
                sb.append("0");
            }
            if (e()) {
                sb.append("1");
            } else {
                sb.append("0");
            }
            if (c()) {
                sb.append("1");
            } else {
                sb.append("0");
            }
            if (b()) {
                sb.append("1");
            } else {
                sb.append("0");
            }
            if (f()) {
                sb.append("1");
            } else {
                sb.append("0");
            }
        } catch (Throwable unused) {
        }
        return sb.toString();
    }
}
