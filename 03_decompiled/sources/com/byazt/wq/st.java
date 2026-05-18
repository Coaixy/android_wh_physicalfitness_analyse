package com.byazt.wq;

import android.text.TextUtils;
import com.byazt.ys.qj;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.framework.common.BundleUtil;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.Period;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1736, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static final qj st = qj.st("tt_user_live_day_time", com.byazt.cm.ix.getContext());
    public static final SimpleDateFormat ix = new SimpleDateFormat("yyyy-MM-dd");
    public static final Calendar l = Calendar.getInstance();

    public static long dm(String str) {
        if (!com.byazt.cm.ix.ix().tp() || str == null) {
            return -1L;
        }
        String ix2 = ix(str, "_show_current_time_");
        String ix3 = ix(str, "_show_last_time_");
        qj qjVar = st;
        if (!TextUtils.equals(qjVar.ix("_show_gap_time_day"), mi())) {
            return 0L;
        }
        if (qjVar.k(ix3) == 0) {
            return 0L;
        }
        return Math.round((qjVar.k(ix2) - r5) / 1000);
    }

    public static void eb(String str) {
        if (!com.byazt.cm.ix.ix().tp() || str == null) {
            return;
        }
        st(str, "_click_count_");
    }

    public static int ix() {
        if (com.byazt.cm.ix.ix().tp()) {
            return st.ix("user_live_times", 0);
        }
        return -1;
    }

    public static int k(String str) {
        if (!com.byazt.cm.ix.ix().tp() || str == null) {
            return -1;
        }
        return lg(st.ix(ix(str, "_show_count_")));
    }

    public static void l(String str) {
        if (!com.byazt.cm.ix.ix().tp() || str == null) {
            return;
        }
        st(str, "_show_count_");
    }

    private static int lg(String str) {
        String str2;
        if (str == null) {
            return 0;
        }
        String[] split = str.split(BundleUtil.UNDERLINE_TAG);
        if (split.length != 2 || (str2 = split[1]) == null) {
            return 0;
        }
        return Integer.parseInt(str2);
    }

    public static void mi(String str) {
        if (!com.byazt.cm.ix.ix().tp() || str == null) {
            return;
        }
        String ix2 = ix(str, "_show_current_time_");
        String ix3 = ix(str, "_show_last_time_");
        qj qjVar = st;
        String ix4 = qjVar.ix("_show_gap_time_day");
        String mi = mi();
        com.byazt.orw.ix.ix("AdLoadDynamicParamHandler", "recordSameDayTwoAdIntervalTime curKey:" + ix2 + ",lastKey :" + ix3 + ",today:" + mi + ",recordDate:" + ix4);
        if (TextUtils.equals(ix4, mi)) {
            qjVar.st(ix3, qjVar.k(ix2));
            qjVar.st(ix2, System.currentTimeMillis());
        } else {
            qjVar.st(ix3, 0L);
            qjVar.st(ix2, System.currentTimeMillis());
            qjVar.st("_show_gap_time_day", mi);
        }
    }

    public static int re(String str) {
        if (!com.byazt.cm.ix.ix().tp() || str == null) {
            return -1;
        }
        return lg(st.ix(ix(str, "_click_count_")));
    }

    public static void st() {
        com.byazt.orw.ix.ix("AdLoadDynamicParamHandler", "recordUserLiveDay start => enableDynamicPolicy:" + com.byazt.cm.ix.ix().tp());
        if (com.byazt.cm.ix.ix().tp()) {
            long currentTimeMillis = System.currentTimeMillis();
            String mi = mi();
            com.byazt.orw.ix.ix("AdLoadDynamicParamHandler", "当前日期(key)：".concat(String.valueOf(mi)));
            qj qjVar = st;
            if (qjVar.eb(mi)) {
                com.byazt.orw.ix.ix("AdLoadDynamicParamHandler", "key=" + mi + "，同一天，不再重新记录");
                return;
            }
            if (TextUtils.isEmpty(qjVar.ix("start_index"))) {
                qjVar.st("start_index", mi);
                com.byazt.orw.ix.ix("AdLoadDynamicParamHandler", "START_INDEX=".concat(String.valueOf(mi)));
            }
            qjVar.st(mi, true);
            qjVar.st("user_live_times", qjVar.ix("user_live_times", 0) + 1);
            String ix2 = qjVar.ix("start_index");
            if (TextUtils.equals(ix2, mi)) {
                com.byazt.orw.ix.ix("AdLoadDynamicParamHandler", "startDay:" + ix2 + ",key=" + mi + "，同一天，不处理");
            } else {
                try {
                    SimpleDateFormat simpleDateFormat = ix;
                    Date parse = simpleDateFormat.parse(ix2);
                    Date parse2 = simpleDateFormat.parse(mi);
                    if (parse2 == null) {
                        parse2 = new Date();
                    }
                    if (parse != null) {
                        int st2 = st(parse.getTime(), parse2.getTime());
                        int s = com.byazt.cm.ix.ix().s();
                        if (s - st2 < 0) {
                            int i = st2 - s;
                            String st3 = st(parse, i);
                            if (!TextUtils.isEmpty(st3)) {
                                qjVar.st("start_index", st3);
                                st(ix2, parse, i);
                            }
                            com.byazt.orw.ix.ix("AdLoadDynamicParamHandler", "old-startIndex:" + ix2 + ",diff=" + i + ",new-startIndex:" + st3);
                        }
                    }
                } catch (ParseException e) {
                    com.byazt.orw.ix.k("AdLoadDynamicParamHandler", "计算生成日期出错：" + e.getMessage());
                }
            }
            com.byazt.orw.ix.ix("AdLoadDynamicParamHandler", "recordUserLiveDay方法，执行耗时：" + (System.currentTimeMillis() - currentTimeMillis) + "ms");
        }
    }

    public static int eb() {
        if (com.byazt.cm.ix.ix().tp()) {
            return st(com.byazt.cm.st.v().l(), System.currentTimeMillis());
        }
        return -1;
    }

    public static int ix(String str) {
        if (!com.byazt.cm.ix.ix().tp() || str == null) {
            return -1;
        }
        return lg(st.ix(ix(str, "_dislike_count_")));
    }

    public static void l() {
        com.byazt.orw.ix.ix("AdLoadDynamicParamHandler", "recordSameDaySdkStartTimes start => enableDynamicPolicy:" + com.byazt.cm.ix.ix().tp());
        if (com.byazt.cm.ix.ix().tp()) {
            st((String) null, "tt_sdk_start_count_");
        }
    }

    public static int k() {
        if (com.byazt.cm.ix.ix().tp()) {
            return lg(st.ix("tt_sdk_start_count_"));
        }
        return -1;
    }

    public static long re() {
        if (!com.byazt.cm.ix.ix().tp()) {
            return -1L;
        }
        float eb = com.byazt.cm.st.v().eb() / 60000.0f;
        if (eb <= 0.0f || eb >= 1.0f) {
            return Math.round(eb);
        }
        return 1L;
    }

    private static String ix(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str + str2;
    }

    private static String mi() {
        return ix.format(new Date());
    }

    private static void st(String str, Date date, int i) {
        if (i == 1) {
            qj qjVar = st;
            if (qjVar.eb(str)) {
                qjVar.st("user_live_times", Math.max(qjVar.l("user_live_times") - 1, 0));
            }
            qjVar.re(str);
            return;
        }
        int i2 = 0;
        while (i2 < i) {
            i2++;
            String st2 = st(date, i2);
            qj qjVar2 = st;
            if (qjVar2.eb(st2)) {
                qjVar2.st("user_live_times", Math.max(qjVar2.l("user_live_times") - 1, 0));
            }
            qjVar2.re(st2);
        }
    }

    public static void st(String str) {
        if (!com.byazt.cm.ix.ix().tp() || str == null) {
            return;
        }
        st(str, "_dislike_count_");
    }

    private static void st(String str, String str2) {
        String ix2 = ix(str, str2);
        String mi = mi();
        qj qjVar = st;
        String ix3 = qjVar.ix(ix2);
        com.byazt.orw.ix.ix("AdLoadDynamicParamHandler", "saveToSpByAction key:" + ix2 + ",old value:" + ix3);
        int i = 1;
        if (!TextUtils.isEmpty(ix3)) {
            String[] split = ix3.split(BundleUtil.UNDERLINE_TAG);
            if (split.length == 2) {
                String str3 = split[0];
                if (!TextUtils.isEmpty(str3) && TextUtils.equals(mi, str3)) {
                    i = 1 + Integer.parseInt(split[1]);
                    mi = str3;
                }
                ix3 = st(mi, i);
            }
            com.byazt.orw.ix.ix("AdLoadDynamicParamHandler", "saveToSpByAction key:" + ix2 + "，new value：" + ix3);
            qjVar.st(ix2, ix3);
            return;
        }
        qjVar.st(ix2, st(mi, 1));
        com.byazt.orw.ix.ix("AdLoadDynamicParamHandler", "saveToSpByAction 首次记录 key:" + ix2 + "，new value：" + st(mi, 1));
    }

    private static String st(String str, int i) {
        return str + BundleUtil.UNDERLINE_TAG + i;
    }

    private static int st(long j, long j2) {
        return Period.between(Instant.ofEpochMilli(j).atZone(ZoneId.systemDefault()).toLocalDate(), Instant.ofEpochMilli(j2).atZone(ZoneId.systemDefault()).toLocalDate()).getDays();
    }

    private static String st(Date date, int i) {
        if (date == null) {
            return null;
        }
        Calendar calendar = l;
        calendar.setTime(date);
        calendar.add(5, i);
        return ix.format(calendar.getTime());
    }

    public static void st(List<com.byazt.esl.l> list, com.byazt.np.ix ixVar) {
        if (!com.byazt.cm.ix.ix().tp() || list == null || ixVar == null) {
            return;
        }
        for (com.byazt.esl.l lVar : list) {
            if (lVar != null) {
                lVar.z().put(MediationConstant.KEY_GM_PRIME_RIT, ixVar.ut());
            }
        }
    }
}
