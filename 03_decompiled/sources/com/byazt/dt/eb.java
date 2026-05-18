package com.byazt.dt;

import com.byazt.gq.f;
import com.byazt.gq.q;
import com.byazt.gq.t;
import com.byazt.gq.z;
import com.google.common.net.HttpHeaders;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Collections;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;

@com.byazt.od.st(st = {0, 1, 1320, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class eb {
    public static final Pattern st = Pattern.compile(" +([^ \"=]*)=(:?\"([^\"]*)\"|([^ \"=]*)) *(:?,|$)");

    public static Set<String> ix(f fVar) {
        Set<String> emptySet = Collections.emptySet();
        int st2 = fVar.st();
        for (int i = 0; i < st2; i++) {
            if (HttpHeaders.VARY.equalsIgnoreCase(fVar.st(i))) {
                String ix = fVar.ix(i);
                if (emptySet.isEmpty()) {
                    emptySet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : ix.split(",")) {
                    emptySet.add(str.trim());
                }
            }
        }
        return emptySet;
    }

    public static boolean l(z zVar) {
        if (zVar.st().ix().equals("HEAD")) {
            return false;
        }
        int l = zVar.l();
        return (((l >= 100 && l < 200) || l == 204 || l == 304) && st(zVar) == -1 && !"chunked".equalsIgnoreCase(zVar.st(HttpHeaders.TRANSFER_ENCODING))) ? false : true;
    }

    public static long st(z zVar) {
        return st(zVar.mi());
    }

    public static long st(f fVar) {
        return st(fVar.st("Content-Length"));
    }

    private static long st(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static f st(f fVar, f fVar2) {
        Set<String> ix = ix(fVar2);
        if (ix.isEmpty()) {
            return new f.st().st();
        }
        f.st stVar = new f.st();
        int st2 = fVar.st();
        for (int i = 0; i < st2; i++) {
            String st3 = fVar.st(i);
            if (ix.contains(st3)) {
                stVar.st(st3, fVar.ix(i));
            }
        }
        return stVar.st();
    }

    public static f ix(z zVar) {
        return st(zVar.m().st().l(), zVar.mi());
    }

    public static int ix(String str, int i) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (parseLong < 0) {
                return 0;
            }
            return (int) parseLong;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static void st(t tVar, q qVar, f fVar) {
        if (tVar == t.st) {
            return;
        }
        com.byazt.gq.sl.st(qVar, fVar).isEmpty();
    }

    public static int st(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static int st(String str, int i) {
        char charAt;
        while (i < str.length() && ((charAt = str.charAt(i)) == ' ' || charAt == '\t')) {
            i++;
        }
        return i;
    }
}
