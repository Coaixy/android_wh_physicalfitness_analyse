package cn.fly.tools.utils;

import android.text.TextUtils;
import cn.fly.commons.x;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class a {

    /* renamed from: cn.fly.tools.utils.a$a, reason: collision with other inner class name */
    public static class C0037a {
        public static int A(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, "getDbm", -1, new Object[0])).intValue();
        }

        public static boolean a(Object obj) {
            return ((Boolean) ReflectHelper.invokeInstanceMethodNoThrow(obj, "isRegistered", Boolean.FALSE, new Object[0])).booleanValue();
        }

        public static boolean b(Object obj) {
            return a.a(obj, x.b("029cdXcbcicjchcbck8hefeig@cjFdEdbckdcTeff*dd$d=decjhcehce"));
        }

        public static boolean c(Object obj) {
            return a.a(obj, x.b("030cdCcbcicjchcbckOhefeigWcjEdDdbckdc'effKdd4dXdecjdccbceJc"));
        }

        public static boolean d(Object obj) {
            return a.a(obj, x.b("031cd*cbcicjchcbckKhefeig)cjQd^dbckdcGeffJdd;d;decjfe+b!cbcePc"));
        }

        public static boolean e(Object obj) {
            return a.a(obj, x.b("029cdNcbcicjchcbck*hefeigNcjRd6dbckdc$eff<dd dAdecjed$he"));
        }

        public static boolean f(Object obj) {
            return a.a(obj, x.b("028cdBcbcicjchcbck)hefeigYcjBdEdbckdc]eff.ddKdYdecjdfci"));
        }

        public static Object g(Object obj) {
            return ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("015.diCehLdcEeff.ddcb@edh6ch9hOdb"), null, new Object[0]);
        }

        public static int h(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("006]di%eh:gbUbb"), -1, new Object[0])).intValue();
        }

        public static int i(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("006;di-ehZgb3db"), -1, new Object[0])).intValue();
        }

        public static int j(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("0064di1ehFed[cb"), -1, new Object[0])).intValue();
        }

        public static int k(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("006.di1ehUdcchcb"), -1, new Object[0])).intValue();
        }

        public static int l(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("006LdiReh-fkeh b"), -1, new Object[0])).intValue();
        }

        public static int m(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("011 di]ehDdkdbehQhe0ceddcb"), -1, new Object[0])).intValue();
        }

        public static int n(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("012Tdi^eh(df$eh)efcjcidgddcb"), -1, new Object[0])).intValue();
        }

        public static int o(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("0118di.eh<ed^chSch+hVcfcbBe"), -1, new Object[0])).intValue();
        }

        public static int p(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("012Cdi1ehMedcj<dUdichKh'cfcbOe"), -1, new Object[0])).intValue();
        }

        public static int q(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, "getBasestationId", -1, new Object[0])).intValue();
        }

        public static int r(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("006Ddi^eh!eb.cb"), -1, new Object[0])).intValue();
        }

        public static int s(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("005+di]ehSdcch"), -1, new Object[0])).intValue();
        }

        public static int t(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("006UdiPehPfk5b(ch"), -1, new Object[0])).intValue();
        }

        public static int u(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("0098diWehIfhWcHcide2bd"), -1, new Object[0])).intValue();
        }

        public static String v(Object obj) {
            return (String) ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("012MdiZeh,gb*bb4dkLh]cich6d_di"), null, new Object[0]);
        }

        public static String w(Object obj) {
            return (String) ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("012JdiQehNgb9dbYdk)hCcichNdDdi"), null, new Object[0]);
        }

        public static long x(Object obj) {
            return ((Long) ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("0060diHehTdf'b8ch"), -1L, new Object[0])).longValue();
        }

        public static int y(Object obj) {
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(obj, x.b("010)diPehBdfci=cBcideCbd"), -1, new Object[0])).intValue();
        }

        public static Object z(Object obj) {
            return ReflectHelper.invokeInstanceMethodNoThrow(obj, "getCellSignalStrength", null, new Object[0]);
        }
    }

    public static boolean a(Object obj, String str) {
        if (obj == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals(obj.getClass().getName());
    }
}
