package com.byazt.iv;

import android.content.Context;
import java.io.BufferedReader;
import java.io.InputStreamReader;

@com.byazt.od.st(st = {0, 1, 111, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {
    public static boolean st() {
        if (com.byazt.hv.dm.iy().oj()) {
            return true;
        }
        Context context = com.byazt.hv.jf.getContext();
        if (context.getApplicationInfo() != null) {
            if ((context.getApplicationInfo().flags & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    public static void st(com.byazt.cy.st stVar) {
        try {
            if (!stVar.dm() || com.byazt.hd.ax.st()) {
                return;
            }
            System.currentTimeMillis();
            if (Boolean.parseBoolean(new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop debug.ttcsj.debugmode").getInputStream())).readLine())) {
                com.byazt.hd.ax.ix();
                com.byazt.k.l.st();
                com.byazt.kf.st.st();
                com.byazt.br.l.ix();
                com.byazt.hi.ix.st().openDebugLog(true);
            }
        } catch (Exception unused) {
        }
    }
}
