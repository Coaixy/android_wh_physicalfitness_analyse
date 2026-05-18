package cn.fly.tools.b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.location.Location;
import cn.fly.tools.FlyLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class f implements a {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, Object> f1386a;

    public f(HashMap<String, Object> hashMap) {
        this.f1386a = hashMap;
    }

    private Object a(String str, Object... objArr) {
        LinkedList<Object> a2;
        try {
            HashMap<String, Object> hashMap = this.f1386a;
            if (hashMap == null || !hashMap.containsKey(str) || (a2 = cn.fly.commons.cc.a.a(this.f1386a.get(str), objArr)) == null || a2.isEmpty()) {
                return null;
            }
            return a2.get(0);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }

    @Override // cn.fly.tools.b.a
    public String A() {
        return (String) a(String.class, a("golgu", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String B() {
        return (String) a(String.class, a("gocnty", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, Object> C() {
        return (HashMap) a(HashMap.class, a("gcuin", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String D() {
        return (String) a(String.class, a("gabis", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<ArrayList<String>> E() {
        return (ArrayList) a(ArrayList.class, a("gtydvin", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String F() {
        return (String) a(String.class, a("gqmkn", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, HashMap<String, Long>> G() {
        return (HashMap) a(HashMap.class, a("gszin", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, Long> H() {
        return (HashMap) a(HashMap.class, a("gmrin", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String I() {
        return (String) a(String.class, a("galgu", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String J() {
        return (String) a(String.class, a("gscsz", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String K() {
        return (String) a(String.class, a("gnktpfs", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String L() {
        return (String) a(String.class, a("gdtlnktpfs", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public int M() {
        return ((Integer) a(Integer.TYPE, a("gdntp", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.b.a
    public int N() {
        return ((Integer) a(Integer.TYPE, a("gdntpstr", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.b.a
    public String O() {
        return (String) a(String.class, a("gtmne", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String P() {
        return (String) a(String.class, a("gflv", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String Q() {
        return (String) a(String.class, a("gbsbd", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String R() {
        return (String) a(String.class, a("gbfspy", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String S() {
        return (String) a(String.class, a("gbplfo", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String T() {
        return (String) a(String.class, a("giads", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String U() {
        return (String) a(String.class, a("giadsstr", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<HashMap<String, String>> V() {
        return (ArrayList) a(ArrayList.class, a("gal", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<HashMap<String, String>> W() {
        return (ArrayList) a(ArrayList.class, a("gsl", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String X() {
        return (String) a(String.class, a("gdvk", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String Y() {
        return (String) a(String.class, a("gscpt", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String Z() {
        return (String) a(String.class, a("gsnmd", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public int aA() {
        return ((Integer) a(Integer.TYPE, a("gthmpmst", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.b.a
    public int aB() {
        return ((Integer) a(Integer.TYPE, a("gthmepmst", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.b.a
    public String aC() {
        return (String) a(String.class, a("gtinnerlangmt", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public int aD() {
        return ((Integer) a(Integer.TYPE, a("gtgramgendt", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean aE() {
        return ((Boolean) a(Boolean.TYPE, a("ctedebbing", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<HashMap<String, Object>> aF() {
        return (ArrayList) a(ArrayList.class, a("gteacifo", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public boolean aG() {
        return ((Boolean) a(Boolean.TYPE, a("gpsavlb", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean aH() {
        return ((Boolean) a(Boolean.TYPE, a("isaut", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String aI() {
        return (String) a(String.class, a("gtscrpch", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String aa() {
        return (String) a(String.class, a("gpgnm", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String ab() {
        return (String) a(String.class, a("gpnmmt", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public int ac() {
        return ((Integer) a(Integer.TYPE, a("gpvsnm", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.b.a
    public String ad() {
        return (String) a(String.class, a("gpvsme", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public boolean ae() {
        return ((Boolean) a(Boolean.TYPE, a("cinmnps", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String af() {
        return (String) a(String.class, a("gcrtpcnm", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public boolean ag() {
        return ((Boolean) a(Boolean.TYPE, a("ciafgd", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public Context ah() {
        return (Context) a(Context.class, a("gaplcn", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String ai() {
        return (String) a(String.class, a("gdvda", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String aj() {
        return (String) a(String.class, a("gdvdtnas", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public long ak() {
        return ((Long) a(Long.TYPE, a("galtut", (Object[]) null))).longValue();
    }

    @Override // cn.fly.tools.b.a
    public String al() {
        return (String) a(String.class, a("gdvme", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String am() {
        return (String) a(String.class, a("gcrup", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String an() {
        return (String) a(String.class, a("gcifm", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String ao() {
        return (String) a(String.class, a("godm", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String ap() {
        return (String) a(String.class, a("godhm", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, Object> aq() {
        return (HashMap) a(HashMap.class, a("galdm", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public ApplicationInfo ar() {
        return (ApplicationInfo) a(ApplicationInfo.class, a("gtaif", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<HashMap<String, Object>> as() {
        return (ArrayList) a(ArrayList.class, a("gtaifok", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String at() {
        return (String) a(String.class, a("gtdrd", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public long au() {
        return ((Long) a(Long.TYPE, a("gtbdt", (Object[]) null))).longValue();
    }

    @Override // cn.fly.tools.b.a
    public double av() {
        return ((Double) a(Double.TYPE, a("gtscnin", (Object[]) null))).doubleValue();
    }

    @Override // cn.fly.tools.b.a
    public int aw() {
        return ((Integer) a(Integer.TYPE, a("gtscnppi", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean ax() {
        return ((Boolean) a(Boolean.TYPE, a("ishmos", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String ay() {
        return (String) a(String.class, a("gthmosv", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String az() {
        return (String) a(String.class, a("gthmosdtlv", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public boolean b() {
        return ((Boolean) a(Boolean.TYPE, a("cx", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean c() {
        return ((Boolean) a(Boolean.TYPE, a("ckpd", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean d() {
        return ((Boolean) a(Boolean.TYPE, a("degb", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean e() {
        return ((Boolean) a(Boolean.TYPE, a("vnmt", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean f() {
        return ((Boolean) a(Boolean.TYPE, a("ckua", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean g() {
        return ((Boolean) a(Boolean.TYPE, a("dvenbl", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean h() {
        return ((Boolean) a(Boolean.TYPE, a("ubenbl", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean i() {
        return ((Boolean) a(Boolean.TYPE, a("iwpxy", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String j() {
        return (String) a(String.class, a("gavti", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String k() {
        return (String) a(String.class, a("gmivsn", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String l() {
        return (String) a(String.class, a("gmivsn", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String m() {
        return (String) a(String.class, a("bgmdl", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String n() {
        return (String) a(String.class, a("bgmdlfly", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String o() {
        return (String) a(String.class, a("gmnft", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String p() {
        return (String) a(String.class, a("gmnftfly", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String q() {
        return (String) a(String.class, a("gbrd", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String r() {
        return (String) a(String.class, a("gbrdfly", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String s() {
        return (String) a(String.class, a("gdvtp", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public Object t() {
        return a(Object.class, a("gtecloc", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<HashMap<String, Object>> u() {
        return (ArrayList) a(ArrayList.class, a("gnbclin", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, Object> v() {
        return g(false);
    }

    @Override // cn.fly.tools.b.a
    public int w() {
        return ((Integer) a(Integer.TYPE, a("govsit", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.b.a
    public int x() {
        return ((Integer) a(Integer.TYPE, a("govsitfly", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.b.a
    public String y() {
        return (String) a(String.class, a("govsnm", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String z() {
        return (String) a(String.class, a("govsnmfly", (Object[]) null));
    }

    @Override // cn.fly.tools.b.a
    public String b(boolean z) {
        return (String) a(String.class, a("gbsifce", Boolean.valueOf(z)));
    }

    @Override // cn.fly.tools.b.a
    public String c(boolean z) {
        return (String) a(String.class, a("gcriefce", Boolean.valueOf(z)));
    }

    @Override // cn.fly.tools.b.a
    public String d(boolean z) {
        return (String) a(String.class, a("gcriefcestr", Boolean.valueOf(z)));
    }

    @Override // cn.fly.tools.b.a
    public String e(boolean z) {
        return (String) a(String.class, a("gcrnmfce", Boolean.valueOf(z)));
    }

    @Override // cn.fly.tools.b.a
    public String f(boolean z) {
        return (String) a(String.class, a("gcrnmfcestr", Boolean.valueOf(z)));
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, Object> g(boolean z) {
        return (HashMap) a(HashMap.class, a("wmcwifce", Boolean.valueOf(z)));
    }

    @Override // cn.fly.tools.b.a
    public String h(boolean z) {
        return (String) a(String.class, a("gneypfce", Boolean.valueOf(z)));
    }

    @Override // cn.fly.tools.b.a
    public String i(boolean z) {
        return (String) a(String.class, a("gneypnw", Boolean.valueOf(z)));
    }

    @Override // cn.fly.tools.b.a
    public boolean j(boolean z) {
        return ((Boolean) a(Boolean.TYPE, a("cknavblfc", Boolean.valueOf(z)))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String k(boolean z) {
        return (String) a(String.class, a("gdvkfc", Boolean.valueOf(z)));
    }

    @Override // cn.fly.tools.b.a
    public String l(boolean z) {
        return (String) a(String.class, a("gtdm", Boolean.valueOf(z)));
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, Long> m(boolean z) {
        return (HashMap) a(HashMap.class, a("gtrtmey", Boolean.valueOf(z)));
    }

    @Override // cn.fly.tools.b.a
    public boolean b(String str) {
        return ((Boolean) a(Boolean.TYPE, a("ipgist", str))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String c(String str) {
        return (String) a(String.class, a("gsnmdfp", str));
    }

    @Override // cn.fly.tools.b.a
    public String d(String str) {
        return (String) a(String.class, a("gpnmfp", str));
    }

    @Override // cn.fly.tools.b.a
    public boolean e(String str) {
        return ((Boolean) a(Boolean.TYPE, a("ckpmsi", str))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public long f(String str) {
        return ((Long) a(Long.TYPE, a("gtlstactme", str))).longValue();
    }

    @Override // cn.fly.tools.b.a
    public ResolveInfo b(Intent intent, int i) {
        return (ResolveInfo) a(ResolveInfo.class, a("rsaciy", intent, Integer.valueOf(i)));
    }

    @Override // cn.fly.tools.b.a
    public Object b(boolean z, int i, String str, int i2) {
        return a(Object.class, a("gpgiffist", Boolean.valueOf(z), Integer.valueOf(i), str, Integer.valueOf(i2)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0075, code lost:
    
        if (r3 != java.lang.Boolean.TYPE) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:?, code lost:
    
        return (T) java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x007c, code lost:
    
        if (r3 != java.lang.Integer.TYPE) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
    
        return (T) (-1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0087, code lost:
    
        if (r3 != java.lang.Byte.TYPE) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
    
        return (T) (byte) 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0090, code lost:
    
        if (r3 != java.lang.Character.TYPE) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return (T) (char) 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0099, code lost:
    
        if (r3 != java.lang.Short.TYPE) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:?, code lost:
    
        return (T) (short) 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00a2, code lost:
    
        if (r3 != java.lang.Long.TYPE) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:?, code lost:
    
        return (T) 0L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00ad, code lost:
    
        if (r3 != java.lang.Float.TYPE) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:?, code lost:
    
        return (T) java.lang.Float.valueOf(0.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00b7, code lost:
    
        if (r3 != java.lang.Double.TYPE) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00bf, code lost:
    
        return (T) java.lang.Double.valueOf(0.0d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:?, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <T> T a(java.lang.Class<T> r3, java.lang.Object r4) {
        /*
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L71
            if (r4 == 0) goto L71
            java.lang.Class<java.lang.Void> r1 = java.lang.Void.class
            if (r3 != r1) goto Lb
            goto L71
        Lb:
            java.lang.Class r1 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L16
            if (r3 != r1) goto L18
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            java.lang.Object r0 = r1.cast(r4)     // Catch: java.lang.Throwable -> L16
            goto L71
        L16:
            r4 = move-exception
            goto L6a
        L18:
            java.lang.Class r1 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L16
            if (r3 != r1) goto L23
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            java.lang.Object r0 = r1.cast(r4)     // Catch: java.lang.Throwable -> L16
            goto L71
        L23:
            java.lang.Class r1 = java.lang.Byte.TYPE     // Catch: java.lang.Throwable -> L16
            if (r3 != r1) goto L2e
            java.lang.Class<java.lang.Byte> r1 = java.lang.Byte.class
            java.lang.Object r0 = r1.cast(r4)     // Catch: java.lang.Throwable -> L16
            goto L71
        L2e:
            java.lang.Class r1 = java.lang.Character.TYPE     // Catch: java.lang.Throwable -> L16
            if (r3 != r1) goto L39
            java.lang.Class<java.lang.Character> r1 = java.lang.Character.class
            java.lang.Object r0 = r1.cast(r4)     // Catch: java.lang.Throwable -> L16
            goto L71
        L39:
            java.lang.Class r1 = java.lang.Short.TYPE     // Catch: java.lang.Throwable -> L16
            if (r3 != r1) goto L44
            java.lang.Class<java.lang.Short> r1 = java.lang.Short.class
            java.lang.Object r0 = r1.cast(r4)     // Catch: java.lang.Throwable -> L16
            goto L71
        L44:
            java.lang.Class r1 = java.lang.Long.TYPE     // Catch: java.lang.Throwable -> L16
            if (r3 != r1) goto L4f
            java.lang.Class<java.lang.Long> r1 = java.lang.Long.class
            java.lang.Object r0 = r1.cast(r4)     // Catch: java.lang.Throwable -> L16
            goto L71
        L4f:
            java.lang.Class r1 = java.lang.Float.TYPE     // Catch: java.lang.Throwable -> L16
            if (r3 != r1) goto L5a
            java.lang.Class<java.lang.Float> r1 = java.lang.Float.class
            java.lang.Object r0 = r1.cast(r4)     // Catch: java.lang.Throwable -> L16
            goto L71
        L5a:
            java.lang.Class r1 = java.lang.Double.TYPE     // Catch: java.lang.Throwable -> L16
            if (r3 != r1) goto L65
            java.lang.Class<java.lang.Double> r1 = java.lang.Double.class
            java.lang.Object r0 = r1.cast(r4)     // Catch: java.lang.Throwable -> L16
            goto L71
        L65:
            java.lang.Object r0 = r3.cast(r4)     // Catch: java.lang.Throwable -> L16
            goto L71
        L6a:
            cn.fly.tools.log.NLog r1 = cn.fly.tools.FlyLog.getInstance()
            r1.d(r4)
        L71:
            if (r0 != 0) goto Lbf
            java.lang.Class r4 = java.lang.Boolean.TYPE
            if (r3 != r4) goto L7a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto Lbf
        L7a:
            java.lang.Class r4 = java.lang.Integer.TYPE
            if (r3 != r4) goto L84
            r3 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            goto Lbf
        L84:
            java.lang.Class r4 = java.lang.Byte.TYPE
            r1 = 0
            if (r3 != r4) goto L8e
            java.lang.Byte r0 = java.lang.Byte.valueOf(r1)
            goto Lbf
        L8e:
            java.lang.Class r4 = java.lang.Character.TYPE
            if (r3 != r4) goto L97
            java.lang.Character r0 = java.lang.Character.valueOf(r1)
            goto Lbf
        L97:
            java.lang.Class r4 = java.lang.Short.TYPE
            if (r3 != r4) goto La0
            java.lang.Short r0 = java.lang.Short.valueOf(r1)
            goto Lbf
        La0:
            java.lang.Class r4 = java.lang.Long.TYPE
            if (r3 != r4) goto Lab
            r3 = 0
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            goto Lbf
        Lab:
            java.lang.Class r4 = java.lang.Float.TYPE
            if (r3 != r4) goto Lb5
            r3 = 0
            java.lang.Float r0 = java.lang.Float.valueOf(r3)
            goto Lbf
        Lb5:
            java.lang.Class r4 = java.lang.Double.TYPE
            if (r3 != r4) goto Lbf
            r3 = 0
            java.lang.Double r0 = java.lang.Double.valueOf(r3)
        Lbf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.b.f.a(java.lang.Class, java.lang.Object):java.lang.Object");
    }

    @Override // cn.fly.tools.b.a
    public boolean a() {
        return ((Boolean) a(Boolean.TYPE, a("cird", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String a(boolean z) {
        return (String) a(String.class, a("gsimtfce", Boolean.valueOf(z)));
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<HashMap<String, String>> a(boolean z, boolean z2) {
        return (ArrayList) a(ArrayList.class, a("giafce", Boolean.valueOf(z), Boolean.valueOf(z2)));
    }

    @Override // cn.fly.tools.b.a
    public Location a(int i, int i2, boolean z) {
        return (Location) a(Location.class, a("glctn", Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)));
    }

    @Override // cn.fly.tools.b.a
    public String a(String str) {
        return (String) a(String.class, a("gstmpts", str));
    }

    @Override // cn.fly.tools.b.a
    public List<ResolveInfo> a(Intent intent, int i) {
        return (List) a(List.class, a("qritsvc", intent, Integer.valueOf(i)));
    }

    @Override // cn.fly.tools.b.a
    public PackageInfo a(boolean z, int i, String str, int i2) {
        return (PackageInfo) a(PackageInfo.class, a("gpgiffist", Boolean.valueOf(z), Integer.valueOf(i), str, Integer.valueOf(i2)));
    }

    @Override // cn.fly.tools.b.a
    public ApplicationInfo a(String str, int i) {
        return (ApplicationInfo) a(ApplicationInfo.class, a("gtaifprm", str, Integer.valueOf(i)));
    }

    @Override // cn.fly.tools.b.a
    public ApplicationInfo a(boolean z, String str, int i) {
        return (ApplicationInfo) a(ApplicationInfo.class, a("gtaifprmfce", Boolean.valueOf(z), str, Integer.valueOf(i)));
    }

    @Override // cn.fly.tools.b.a
    public List a(int i, int i2, boolean z, boolean z2) {
        return (List) a(List.class, a("gtelcmefce", Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2)));
    }
}
