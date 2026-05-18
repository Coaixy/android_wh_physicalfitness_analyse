package cn.fly.tools.b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.location.Location;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class g implements a {

    /* renamed from: a, reason: collision with root package name */
    private Context f1387a;

    public g(Context context) {
        this.f1387a = context;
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
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.b.g.a(java.lang.Class, java.lang.Object):java.lang.Object");
    }

    @Override // cn.fly.tools.b.a
    public String A() {
        return (String) a(String.class, cn.fly.tools.c.a.a("golgu", null));
    }

    @Override // cn.fly.tools.b.a
    public String B() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gocnty", null));
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, Object> C() {
        return (HashMap) a(HashMap.class, cn.fly.tools.c.a.a("gcuin", null));
    }

    @Override // cn.fly.tools.b.a
    public String D() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gabis", null));
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<ArrayList<String>> E() {
        return (ArrayList) a(ArrayList.class, cn.fly.tools.c.a.a("gtydvin", null));
    }

    @Override // cn.fly.tools.b.a
    public String F() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gqmkn", null));
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, HashMap<String, Long>> G() {
        return (HashMap) a(HashMap.class, cn.fly.tools.c.a.a("gszin", null));
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, Long> H() {
        return (HashMap) a(HashMap.class, cn.fly.tools.c.a.a("gmrin", null));
    }

    @Override // cn.fly.tools.b.a
    public String I() {
        return (String) a(String.class, cn.fly.tools.c.a.a("galgu", null));
    }

    @Override // cn.fly.tools.b.a
    public String J() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gscsz", null));
    }

    @Override // cn.fly.tools.b.a
    public String K() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gnktpfs", null));
    }

    @Override // cn.fly.tools.b.a
    public String L() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gdtlnktpfs", null));
    }

    @Override // cn.fly.tools.b.a
    public int M() {
        return ((Integer) a(Integer.TYPE, cn.fly.tools.c.a.a("gdntp", null))).intValue();
    }

    @Override // cn.fly.tools.b.a
    public int N() {
        return ((Integer) a(Integer.TYPE, cn.fly.tools.c.a.a("gdntpstr", null))).intValue();
    }

    @Override // cn.fly.tools.b.a
    public String O() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gtmne", null));
    }

    @Override // cn.fly.tools.b.a
    public String P() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gflv", null));
    }

    @Override // cn.fly.tools.b.a
    public String Q() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gbsbd", null));
    }

    @Override // cn.fly.tools.b.a
    public String R() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gbfspy", null));
    }

    @Override // cn.fly.tools.b.a
    public String S() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gbplfo", null));
    }

    @Override // cn.fly.tools.b.a
    public String T() {
        return (String) a(String.class, cn.fly.tools.c.a.a("giads", null));
    }

    @Override // cn.fly.tools.b.a
    public String U() {
        return (String) a(String.class, cn.fly.tools.c.a.a("giadsstr", null));
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<HashMap<String, String>> V() {
        return (ArrayList) a(ArrayList.class, cn.fly.tools.c.a.a("gal", null));
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<HashMap<String, String>> W() {
        return (ArrayList) a(ArrayList.class, cn.fly.tools.c.a.a("gsl", null));
    }

    @Override // cn.fly.tools.b.a
    public String X() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gdvk", null));
    }

    @Override // cn.fly.tools.b.a
    public String Y() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gscpt", null));
    }

    @Override // cn.fly.tools.b.a
    public String Z() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gsnmd", null));
    }

    @Override // cn.fly.tools.b.a
    public int aA() {
        return ((Integer) a(Integer.TYPE, cn.fly.tools.c.a.a("gthmpmst", null))).intValue();
    }

    @Override // cn.fly.tools.b.a
    public int aB() {
        return ((Integer) a(Integer.TYPE, cn.fly.tools.c.a.a("gthmepmst", null))).intValue();
    }

    @Override // cn.fly.tools.b.a
    public String aC() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gtinnerlangmt", null));
    }

    @Override // cn.fly.tools.b.a
    public int aD() {
        return ((Integer) a(Integer.TYPE, cn.fly.tools.c.a.a("gtgramgendt", null))).intValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean aE() {
        return ((Boolean) a(Boolean.TYPE, cn.fly.tools.c.a.a("ctedebbing", null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<HashMap<String, Object>> aF() {
        return (ArrayList) a(ArrayList.class, cn.fly.tools.c.a.a("gteacifo", null));
    }

    @Override // cn.fly.tools.b.a
    public boolean aG() {
        return ((Boolean) a(Boolean.TYPE, cn.fly.tools.c.a.a("gpsavlb", null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean aH() {
        return ((Boolean) a(Boolean.TYPE, cn.fly.tools.c.a.a("isaut", null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String aI() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gtscrpch", null));
    }

    @Override // cn.fly.tools.b.a
    public String aa() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gpgnm", null));
    }

    @Override // cn.fly.tools.b.a
    public String ab() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gpnmmt", null));
    }

    @Override // cn.fly.tools.b.a
    public int ac() {
        return ((Integer) a(Integer.TYPE, cn.fly.tools.c.a.a("gpvsnm", null))).intValue();
    }

    @Override // cn.fly.tools.b.a
    public String ad() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gpvsme", null));
    }

    @Override // cn.fly.tools.b.a
    public boolean ae() {
        return ((Boolean) a(Boolean.TYPE, cn.fly.tools.c.a.a("cinmnps", null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String af() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gcrtpcnm", null));
    }

    @Override // cn.fly.tools.b.a
    public boolean ag() {
        return ((Boolean) a(Boolean.TYPE, cn.fly.tools.c.a.a("ciafgd", null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public Context ah() {
        return (Context) a(Context.class, cn.fly.tools.c.a.a("gaplcn", null));
    }

    @Override // cn.fly.tools.b.a
    public String ai() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gdvda", null));
    }

    @Override // cn.fly.tools.b.a
    public String aj() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gdvdtnas", null));
    }

    @Override // cn.fly.tools.b.a
    public long ak() {
        return ((Long) a(Long.TYPE, cn.fly.tools.c.a.a("galtut", null))).longValue();
    }

    @Override // cn.fly.tools.b.a
    public String al() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gdvme", null));
    }

    @Override // cn.fly.tools.b.a
    public String am() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gcrup", null));
    }

    @Override // cn.fly.tools.b.a
    public String an() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gcifm", null));
    }

    @Override // cn.fly.tools.b.a
    public String ao() {
        return (String) a(String.class, cn.fly.tools.c.a.a("godm", null));
    }

    @Override // cn.fly.tools.b.a
    public String ap() {
        return (String) a(String.class, cn.fly.tools.c.a.a("godhm", null));
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, Object> aq() {
        return (HashMap) a(HashMap.class, cn.fly.tools.c.a.a("galdm", null));
    }

    @Override // cn.fly.tools.b.a
    public ApplicationInfo ar() {
        return (ApplicationInfo) a(ApplicationInfo.class, cn.fly.tools.c.a.a("gtaif", null));
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<HashMap<String, Object>> as() {
        return (ArrayList) a(ArrayList.class, cn.fly.tools.c.a.a("gtaifok", null));
    }

    @Override // cn.fly.tools.b.a
    public String at() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gtdrd", null));
    }

    @Override // cn.fly.tools.b.a
    public long au() {
        return ((Long) a(Long.TYPE, cn.fly.tools.c.a.a("gtbdt", null))).longValue();
    }

    @Override // cn.fly.tools.b.a
    public double av() {
        return ((Double) a(Double.TYPE, cn.fly.tools.c.a.a("gtscnin", null))).doubleValue();
    }

    @Override // cn.fly.tools.b.a
    public int aw() {
        return ((Integer) a(Integer.TYPE, cn.fly.tools.c.a.a("gtscnppi", null))).intValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean ax() {
        return ((Boolean) a(Boolean.TYPE, cn.fly.tools.c.a.a("ishmos", null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String ay() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gthmosv", null));
    }

    @Override // cn.fly.tools.b.a
    public String az() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gthmosdtlv", null));
    }

    @Override // cn.fly.tools.b.a
    public boolean b() {
        return ((Boolean) a(Boolean.TYPE, cn.fly.tools.c.a.a("cx", null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean c() {
        return ((Boolean) a(Boolean.TYPE, cn.fly.tools.c.a.a("ckpd", null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean d() {
        return ((Boolean) a(Boolean.TYPE, cn.fly.tools.c.a.a("degb", null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean e() {
        return ((Boolean) a(Boolean.TYPE, cn.fly.tools.c.a.a("vnmt", null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean f() {
        return ((Boolean) a(Boolean.TYPE, cn.fly.tools.c.a.a("ckua", null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean g() {
        return ((Boolean) a(Boolean.TYPE, cn.fly.tools.c.a.a("dvenbl", null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean h() {
        return ((Boolean) a(Boolean.TYPE, cn.fly.tools.c.a.a("ubenbl", null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public boolean i() {
        return ((Boolean) a(Boolean.TYPE, cn.fly.tools.c.a.a("iwpxy", null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String j() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gavti", null));
    }

    @Override // cn.fly.tools.b.a
    public String k() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gmivsn", null));
    }

    @Override // cn.fly.tools.b.a
    public String l() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gmivsnfly", null));
    }

    @Override // cn.fly.tools.b.a
    public String m() {
        return (String) a(String.class, cn.fly.tools.c.a.a("bgmdl", null));
    }

    @Override // cn.fly.tools.b.a
    public String n() {
        return (String) a(String.class, cn.fly.tools.c.a.a("bgmdlfly", null));
    }

    @Override // cn.fly.tools.b.a
    public String o() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gmnft", null));
    }

    @Override // cn.fly.tools.b.a
    public String p() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gmnftfly", null));
    }

    @Override // cn.fly.tools.b.a
    public String q() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gbrd", null));
    }

    @Override // cn.fly.tools.b.a
    public String r() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gbrdfly", null));
    }

    @Override // cn.fly.tools.b.a
    public String s() {
        return (String) a(String.class, cn.fly.tools.c.a.a("gdvtp", null));
    }

    @Override // cn.fly.tools.b.a
    public Object t() {
        return a(Object.class, cn.fly.tools.c.a.a("gtecloc", null));
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<HashMap<String, Object>> u() {
        return (ArrayList) a(ArrayList.class, cn.fly.tools.c.a.a("gnbclin", null));
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, Object> v() {
        return g(false);
    }

    @Override // cn.fly.tools.b.a
    public int w() {
        return ((Integer) a(Integer.TYPE, cn.fly.tools.c.a.a("govsit", null))).intValue();
    }

    @Override // cn.fly.tools.b.a
    public int x() {
        return ((Integer) a(Integer.TYPE, cn.fly.tools.c.a.a("govsitfly", null))).intValue();
    }

    @Override // cn.fly.tools.b.a
    public String y() {
        return (String) a(String.class, cn.fly.tools.c.a.a("govsnm", null));
    }

    @Override // cn.fly.tools.b.a
    public String z() {
        return (String) a(String.class, cn.fly.tools.c.a.a("govsnmfly", null));
    }

    @Override // cn.fly.tools.b.a
    public String b(boolean z) {
        return (String) a(String.class, cn.fly.tools.c.a.a("gbsifce", new ArrayList(Arrays.asList(Boolean.valueOf(z)))));
    }

    @Override // cn.fly.tools.b.a
    public String c(boolean z) {
        return (String) a(String.class, cn.fly.tools.c.a.a("gcriefce", new ArrayList(Arrays.asList(Boolean.valueOf(z)))));
    }

    @Override // cn.fly.tools.b.a
    public String d(boolean z) {
        return (String) a(String.class, cn.fly.tools.c.a.a("gcriefcestr", new ArrayList(Arrays.asList(Boolean.valueOf(z)))));
    }

    @Override // cn.fly.tools.b.a
    public String e(boolean z) {
        return (String) a(String.class, cn.fly.tools.c.a.a("gcrnmfce", new ArrayList(Arrays.asList(Boolean.valueOf(z)))));
    }

    @Override // cn.fly.tools.b.a
    public String f(boolean z) {
        return (String) a(String.class, cn.fly.tools.c.a.a("gcrnmfcestr", new ArrayList(Arrays.asList(Boolean.valueOf(z)))));
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, Object> g(boolean z) {
        return (HashMap) a(HashMap.class, cn.fly.tools.c.a.a("wmcwifce", new ArrayList(Arrays.asList(Boolean.valueOf(z)))));
    }

    @Override // cn.fly.tools.b.a
    public String h(boolean z) {
        return (String) a(String.class, cn.fly.tools.c.a.a("gneypfce", new ArrayList(Arrays.asList(Boolean.valueOf(z)))));
    }

    @Override // cn.fly.tools.b.a
    public String i(boolean z) {
        return (String) a(String.class, cn.fly.tools.c.a.a("gneypnw", new ArrayList(Arrays.asList(Boolean.valueOf(z)))));
    }

    @Override // cn.fly.tools.b.a
    public boolean j(boolean z) {
        return ((Boolean) a(Boolean.TYPE, cn.fly.tools.c.a.a("cknavblfc", new ArrayList(Arrays.asList(Boolean.valueOf(z)))))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String k(boolean z) {
        return (String) a(String.class, cn.fly.tools.c.a.a("gdvkfc", new ArrayList(Arrays.asList(Boolean.valueOf(z)))));
    }

    @Override // cn.fly.tools.b.a
    public String l(boolean z) {
        return (String) a(String.class, cn.fly.tools.c.a.a("gtdm", new ArrayList(Arrays.asList(Boolean.valueOf(z)))));
    }

    @Override // cn.fly.tools.b.a
    public HashMap<String, Long> m(boolean z) {
        return (HashMap) a(HashMap.class, cn.fly.tools.c.a.a("gtrtmey", new ArrayList(Arrays.asList(Boolean.valueOf(z)))));
    }

    @Override // cn.fly.tools.b.a
    public boolean b(String str) {
        return ((Boolean) a(Boolean.TYPE, cn.fly.tools.c.a.a("ipgist", new ArrayList(Arrays.asList(str))))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String c(String str) {
        return (String) a(String.class, cn.fly.tools.c.a.a("gsnmdfp", new ArrayList(Arrays.asList(str))));
    }

    @Override // cn.fly.tools.b.a
    public String d(String str) {
        return (String) a(String.class, cn.fly.tools.c.a.a("gpnmfp", new ArrayList(Arrays.asList(str))));
    }

    @Override // cn.fly.tools.b.a
    public boolean e(String str) {
        return ((Boolean) a(Boolean.TYPE, cn.fly.tools.c.a.a("ckpmsi", new ArrayList(Arrays.asList(str))))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public long f(String str) {
        return ((Long) a(Long.TYPE, cn.fly.tools.c.a.a("gtlstactme", new ArrayList(Arrays.asList(str))))).longValue();
    }

    @Override // cn.fly.tools.b.a
    public ResolveInfo b(Intent intent, int i) {
        return (ResolveInfo) a(ResolveInfo.class, cn.fly.tools.c.a.a("rsaciy", new ArrayList(Arrays.asList(intent, Integer.valueOf(i)))));
    }

    @Override // cn.fly.tools.b.a
    public Object b(boolean z, int i, String str, int i2) {
        return a(PackageInfo.class, cn.fly.tools.c.a.a("gmpfis", new ArrayList(Arrays.asList(Boolean.valueOf(z), Integer.valueOf(i), str, Integer.valueOf(i2)))));
    }

    @Override // cn.fly.tools.b.a
    public boolean a() {
        return ((Boolean) a(Boolean.TYPE, cn.fly.tools.c.a.a("cird", null))).booleanValue();
    }

    @Override // cn.fly.tools.b.a
    public String a(boolean z) {
        return (String) a(String.class, cn.fly.tools.c.a.a("gsimtfce", new ArrayList(Arrays.asList(Boolean.valueOf(z)))));
    }

    @Override // cn.fly.tools.b.a
    public ArrayList<HashMap<String, String>> a(boolean z, boolean z2) {
        return (ArrayList) a(ArrayList.class, cn.fly.tools.c.a.a("giafce", new ArrayList(Arrays.asList(Boolean.valueOf(z), Boolean.valueOf(z2)))));
    }

    @Override // cn.fly.tools.b.a
    public Location a(int i, int i2, boolean z) {
        return (Location) a(Location.class, cn.fly.tools.c.a.a("glctn", new ArrayList(Arrays.asList(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)))));
    }

    @Override // cn.fly.tools.b.a
    public String a(String str) {
        return (String) a(String.class, cn.fly.tools.c.a.a("gstmpts", new ArrayList(Arrays.asList(str))));
    }

    @Override // cn.fly.tools.b.a
    public List<ResolveInfo> a(Intent intent, int i) {
        return (List) a(List.class, cn.fly.tools.c.a.a("qritsvc", new ArrayList(Arrays.asList(intent, Integer.valueOf(i)))));
    }

    @Override // cn.fly.tools.b.a
    public PackageInfo a(boolean z, int i, String str, int i2) {
        return (PackageInfo) a(PackageInfo.class, cn.fly.tools.c.a.a("gpgiffist", new ArrayList(Arrays.asList(Boolean.valueOf(z), Integer.valueOf(i), str, Integer.valueOf(i2)))));
    }

    @Override // cn.fly.tools.b.a
    public ApplicationInfo a(String str, int i) {
        return (ApplicationInfo) a(ApplicationInfo.class, cn.fly.tools.c.a.a("gtaifprm", new ArrayList(Arrays.asList(str, Integer.valueOf(i)))));
    }

    @Override // cn.fly.tools.b.a
    public ApplicationInfo a(boolean z, String str, int i) {
        return (ApplicationInfo) a(ApplicationInfo.class, cn.fly.tools.c.a.a("gtaifprmfce", new ArrayList(Arrays.asList(Boolean.valueOf(z), str, Integer.valueOf(i)))));
    }

    @Override // cn.fly.tools.b.a
    public List a(int i, int i2, boolean z, boolean z2) {
        return (List) a(List.class, cn.fly.tools.c.a.a("gtelcmefce", new ArrayList(Arrays.asList(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2)))));
    }
}
