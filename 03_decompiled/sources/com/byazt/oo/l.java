package com.byazt.oo;

import android.text.TextUtils;
import android.util.SparseArray;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.de.k;
import com.byazt.np.m;
import com.byazt.tcp.eb;
import com.byazt.ys.qj;
import com.byazt.ys.wy;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1308, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static String ix = "KEY_LOAD_SEQ";
    public static String l = "KEY_LOAD_SEQ_TIME";
    public static Comparator<com.byazt.esl.l> st;

    public static boolean ix(String str) {
        return true;
    }

    public static int k() {
        long ix2 = qj.st((String) null, com.byazt.cm.ix.getContext()).ix(l, 0L);
        long currentTimeMillis = System.currentTimeMillis();
        boolean st2 = st(new Date(ix2), new Date(currentTimeMillis));
        qj.st((String) null, com.byazt.cm.ix.getContext()).st(l, currentTimeMillis);
        int ix3 = (st2 ? qj.st((String) null, com.byazt.cm.ix.getContext()).ix(ix, 0) : 0) + 1;
        qj.st((String) null, com.byazt.cm.ix.getContext()).st(ix, ix3);
        return ix3;
    }

    public static String l() {
        return UUID.randomUUID().toString();
    }

    public static Comparator<com.byazt.esl.l> st() {
        Comparator<com.byazt.esl.l> comparator = st;
        return comparator != null ? comparator : ix();
    }

    public static Comparator<com.byazt.esl.l> ix() {
        Comparator<com.byazt.esl.l> comparator = new Comparator<com.byazt.esl.l>() { // from class: com.byazt.oo.l.1
            @Override // java.util.Comparator
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public int compare(com.byazt.esl.l lVar, com.byazt.esl.l lVar2) {
                if (lVar.w() > lVar2.w()) {
                    return -1;
                }
                if (lVar.w() < lVar2.w()) {
                    return 1;
                }
                return (lVar.w() == lVar2.w() && lVar.tf() == 1) ? -1 : 0;
            }
        };
        st = comparator;
        return comparator;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cc, code lost:
    
        if (r10 == 2) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00da, code lost:
    
        if (r10 == 8) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e5, code lost:
    
        if (r10 == 3) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String ix(com.byazt.np.m r15) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.oo.l.ix(com.byazt.np.m):java.lang.String");
    }

    public static void st(List<com.byazt.esl.l> list, Comparator<com.byazt.esl.l> comparator) {
        if (comparator == null) {
            wy.st(list);
        } else {
            wy.st(list, comparator);
        }
    }

    public static String st(String str, String str2, String str3) {
        return "com.bytedance.msdk.adapter." + com.byazt.esl.st.st(str2) + FileUtil.FILE_EXTENSION_SEPARATOR + String.format(str, str2, str3);
    }

    public static boolean st(m mVar) {
        if (mVar != null && TextUtils.equals(mVar.ek(), MediationConstant.ADN_PANGLE)) {
            return true;
        }
        if (mVar != null && eb.st(mVar.ek())) {
            return true;
        }
        if (mVar == null) {
            return false;
        }
        Function<SparseArray<Object>, Object> re = com.byazt.dg.st.st().re();
        if (re != null) {
            String ix2 = ix(mVar);
            String ix3 = k.ix(mVar.ek());
            if (TextUtils.isEmpty(ix2)) {
                return false;
            }
            com.byazt.n.st st2 = com.byazt.n.st.st();
            st2.st(AVMDLDataLoader.KeyIsLiveMobileUploadAllow, ix2);
            st2.st(8560, ix3);
            st2.st(-99999987, 8229);
            st2.st(-99999985, Boolean.class);
            return ((Boolean) re.apply(st2.ix().sparseArray())).booleanValue();
        }
        com.byazt.orw.ix.ix("TTMediationSDK", "load ad check class loader is null ");
        return false;
    }

    public static String st(String str) {
        return !TextUtils.isEmpty(str) ? str.substring(0, 1).toUpperCase().concat(str.substring(1).toLowerCase()) : str;
    }

    private static boolean ix(String str, com.byazt.esl.l lVar) {
        if (lVar == null) {
            return false;
        }
        com.byazt.np.ix st2 = com.byazt.cm.ix.ix().st(str, lVar.h(), 101);
        return com.byazt.cm.ix.ix().ix(str, lVar.h()) && st2 != null && st2.vr() != null && st2.vr().size() > 0 && st2.gi() != null && st2.gi().size() > 0;
    }

    public static m st(String str, String str2, int i, int i2) {
        m mVar = new m();
        mVar.l(str2);
        mVar.eb(str);
        mVar.m(0);
        mVar.re("0");
        mVar.ix("1");
        mVar.v(i);
        mVar.sl(i2);
        mVar.lg(3);
        mVar.st("%1$s%2$sAdapter");
        return mVar;
    }

    private static boolean st(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }

    public static void st(com.byazt.rc.st stVar, m mVar) {
        if (!com.byazt.cm.ix.ix().oj() || stVar == null || mVar == null) {
            return;
        }
        if (820001 == stVar.st) {
            com.byazt.rc.k.st(com.byazt.cm.ix.getContext(), String.format("error_adn:%1$s no ads，please check ad network", mVar.iy()));
        } else {
            com.byazt.rc.k.st(com.byazt.cm.ix.getContext(), String.format("test error_adn:%1$s  error_slot_id: %2$s  error_code:%3$d  error_message:%4$s", mVar.iy(), mVar.f(), Integer.valueOf(stVar.l), stVar.k));
        }
    }

    public static void st(String str, m mVar, com.byazt.esl.l lVar) {
        if (com.byazt.cm.ix.ix().oj() && mVar != null && ix(str, lVar)) {
            com.byazt.rc.k.st(com.byazt.cm.ix.getContext(), String.format("fill_suceess ,test_adn:%1$s,slot_id : %2$s", mVar.ek(), Integer.valueOf(mVar.q())));
        }
    }

    public static void st(String str, com.byazt.esl.l lVar) {
        if (com.byazt.cm.ix.ix().oj() && lVar != null && ix(str, lVar)) {
            com.byazt.rc.k.st(com.byazt.cm.ix.getContext(), String.format("test_suceess ,test_adn:%1$s,slot_id : %2$s", com.byazt.esl.st.st(lVar.tf()), lVar.oy()));
        }
    }
}
