package com.byazt.id;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

@com.byazt.od.st(st = {0, 1, 116, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends re {
    public static st ix;
    public static final int st = Runtime.getRuntime().availableProcessors();
    public static boolean l = true;
    public static int k = 120;

    public static boolean eb() {
        return l;
    }

    public static void ix(lg lgVar) {
        st().execute(lgVar);
    }

    public static void k(lg lgVar) {
        v.ix.t().execute(lgVar);
    }

    public static void l(lg lgVar) {
        ix().execute(lgVar);
    }

    public static void st(lg lgVar) {
        lgVar.setPriority(10);
        v.ix.m().execute(lgVar);
    }

    public static void eb(lg lgVar) {
        v.ix.m().execute(lgVar);
    }

    public static ThreadPoolExecutor ix() {
        return v.ix.lg();
    }

    public static ScheduledExecutorService k() {
        return v.ix.sl();
    }

    public static ExecutorService l() {
        return st();
    }

    public static void ix(lg lgVar, int i) {
        lgVar.setPriority(i);
        v.ix.t().execute(lgVar);
    }

    public static ExecutorService st() {
        return v.ix.t();
    }

    public static void st(lg lgVar, int i) {
        lgVar.setPriority(i);
        v.ix.t().execute(lgVar);
    }

    public static void st(boolean z) {
        l = z;
    }

    public static void st(st stVar) {
        ix = stVar;
    }

    public static void st(int i) {
        k = i;
    }
}
