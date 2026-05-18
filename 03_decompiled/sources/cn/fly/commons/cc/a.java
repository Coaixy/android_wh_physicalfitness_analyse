package cn.fly.commons.cc;

import android.content.Context;
import android.content.pm.PackageManager;
import cn.fly.commons.cc.l;
import cn.fly.commons.cc.w;
import cn.fly.tools.FlyHandlerThread;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.FlyPersistence;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final q f1219a = new q();
    private static final i b = new i();
    private static final n c = new n();
    private static volatile l d;
    private static volatile l e;

    static {
        try {
            d = new l(new l.a() { // from class: cn.fly.commons.cc.a.1
                @Override // cn.fly.commons.cc.l.a
                public Object a(String str, ArrayList<Object> arrayList) {
                    try {
                        if (a.e != null) {
                            return a.e.a(str, arrayList);
                        }
                        return null;
                    } catch (Throwable unused) {
                        return null;
                    }
                }
            });
            e = new l(new l.a() { // from class: cn.fly.commons.cc.a.2
                @Override // cn.fly.commons.cc.l.a
                public Object a(String str, ArrayList<Object> arrayList) {
                    return str + "" + arrayList;
                }
            });
            d.a(TtmlNode.TAG_TT, null);
        } catch (Throwable unused) {
        }
    }

    public static int a() {
        return w.a();
    }

    public static void a(Context context, byte[] bArr, String str, Method method) throws Throwable {
        a(w.a(bArr), context, str, method);
    }

    public static void a(Context context, String str, String str2, Method method) throws Throwable {
        a(w.a(str), context, str2, method);
    }

    public static void a(Context context, String str, String str2, HashMap<String, Object> hashMap, HashMap<String, Object> hashMap2) throws Throwable {
        w.c a2 = w.a(str);
        a2.a("ss_dhMap", hashMap).a("ss_dataMaps", hashMap2);
        a(a2, context, str2, (Method) null);
    }

    public static LinkedList<Object> a(Object obj, Object... objArr) throws Throwable {
        return ((y) obj).b(objArr);
    }

    private static void a(w.c cVar, Context context, String str, Method method) throws Throwable {
        cVar.a(cn.fly.commons.a.l.a("0127hiIkg-ek-ej3ejelRf>fm_gj"), i.class).a(cn.fly.commons.a.l.a("0034idfhgd"), d.class).a("SBSP", n.class).a(cn.fly.commons.a.l.a("004Oidfmhmgl"), f.class).a(cn.fly.commons.a.l.a("015$fmgkgl^efEedVhgEekgd1i<ekPgeIed"), FlyHandlerThread.class).a(cn.fly.commons.a.l.a("019+fmgkgkekel4eUed+de5gj;jNhk5gdgEejeeGg,ek"), h.class).a(cn.fly.commons.a.l.a("017Ofmgkfeel7fjgfj8hk g_gjelSh.eeNg+ek"), k.class).a(cn.fly.commons.a.l.a("019NfmgkfmFg:ekeeejEdg!feel%ffgdj3ejelMf"), o.class).a(cn.fly.commons.a.l.a("017Pfmgkfeel-fjgfj>higggjMgIekeeAg1ek"), j.class).a(cn.fly.commons.a.l.a("017Qfmgkfh4gj)ghelekfifeLehh@ggCedXfi"), m.class).a(cn.fly.commons.a.l.a("009:fmgkglOef,ed_hg*ek"), l.class).a(cn.fly.commons.a.l.a("003:idfhfe"), NetCommunicator.class).a(cn.fly.commons.a.l.a("004*idfhgdhi"), NetworkHelper.NetworkTimeOut.class).a("NoVaDataException", FlyPersistence.NoValidDataException.class).a(cn.fly.commons.a.l.a("003Dglelff"), cn.fly.commons.t.class).a(h.class, h.class).a(j.class, j.class).a(o.class, p.class).a(m.class, m.class).a(q.class, q.class).a(i.class, i.class).a(d.class, d.class).a(f.class, g.class).a(Context.class, c.class).a(PackageManager.class, e.class).a(n.class, n.class).a(cn.fly.commons.t.class, b.class).a("ss_sdh", c).a("ss_opSet", b).a("ss_suls", f1219a).a(cn.fly.commons.a.l.a("015>gjgjei:dWelOfjg=fj0j[hmQe:ek%eBeg"), context).a(cn.fly.commons.a.l.a("014[gjgjeigj)jeHekFj>hmWeJek0e<eggj"), str).a(cn.fly.commons.a.l.a("012Agjgjeigj-je$ek'j'gdejeg3g"), Long.valueOf(System.currentTimeMillis())).a(cn.fly.commons.a.l.a("006:gjgjeieged(k"), method).a(cn.fly.commons.a.l.a("016d!elegegelUfek emgjedfiemSd=ed4d"));
        cVar.a();
    }
}
