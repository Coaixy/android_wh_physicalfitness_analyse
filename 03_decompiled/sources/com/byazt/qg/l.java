package com.byazt.qg;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.ku.dm;
import com.byazt.xe.m;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.igexin.sdk.PushConsts;
import com.uc.crashsdk.export.LogType;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1591, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static volatile boolean st = true;
    public volatile long eb;
    public st ix;
    public final Context k;
    public k l;
    public final SharedPreferences mi;
    public volatile boolean re = false;

    public l(Context context) {
        if (context == null || !(context instanceof Application)) {
            throw new IllegalArgumentException("context must not be null or not application");
        }
        this.k = context;
        SharedPreferences ix = com.byazt.nt.ix.ix(context, "anr_monitor_table", 0);
        this.mi = ix;
        this.eb = ix.getLong("trace_anr_happen_time", 0L);
    }

    public void st() {
        if (this.re) {
            return;
        }
        this.l = new k(this);
        this.re = true;
    }

    public boolean st(int i, String str, int i2) {
        JSONObject jSONObject;
        JSONObject st2;
        try {
            jSONObject = eb.st(st);
        } catch (Throwable th) {
            ax.st(th);
            jSONObject = null;
        }
        String st3 = eb.st(this.k, i2);
        if (TextUtils.isEmpty(st3)) {
            return false;
        }
        try {
            com.byazt.ku.re k = dm.ix().k();
            if (k != null) {
                if (k.st()) {
                    if (i == 200 && (st2 = st(str, Process.myPid(), this.k.getPackageName())) != null && st2.length() > 0) {
                        jSONObject = st2;
                    }
                    if (jSONObject != null && jSONObject.length() > 0) {
                        try {
                            jSONObject.put(PushConsts.KEY_SERVICE_PIT, Process.myPid());
                            jSONObject.put("package", this.k.getPackageName());
                            jSONObject.put("is_remote_process", 0);
                            com.byazt.ja.st stVar = new com.byazt.ja.st(new JSONObject());
                            stVar.st("data", jSONObject.toString());
                            stVar.st("is_anr", (Object) 1);
                            stVar.st("timestamp", Long.valueOf(System.currentTimeMillis()));
                            stVar.st("event_type", LogType.ANR_TYPE);
                            stVar.st("anr_time", Long.valueOf(System.currentTimeMillis()));
                            stVar.st("crash_time", Long.valueOf(System.currentTimeMillis()));
                            stVar.st("anr_info", st3);
                            com.byazt.ud.eb st4 = com.byazt.ud.eb.st();
                            com.byazt.ku.l lVar = com.byazt.ku.l.ANR;
                            com.byazt.ja.st st5 = st4.st(lVar, stVar);
                            com.byazt.xe.k.st(this.k, lVar.st(), (String) null);
                            com.byazt.yz.st.st().ix(st5.st());
                            st(st3);
                        } catch (Throwable th2) {
                            m.ix(th2);
                        }
                    }
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static void st(String str) {
        Iterator<Object> it = dm.ix().l().iterator();
        while (it.hasNext()) {
            it.next();
            com.byazt.ku.l lVar = com.byazt.ku.l.ANR;
        }
    }

    public JSONObject st(String str, int i, String str2) {
        BufferedReader bufferedReader;
        int i2;
        BufferedReader bufferedReader2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (!file.exists() || !file.canRead()) {
            return null;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            try {
                try {
                    Pattern compile = Pattern.compile("-{5}\\spid\\s\\d+\\sat\\s\\d+-\\d+-\\d+\\s\\d{2}:\\d{2}:\\d{2}\\s-{5}");
                    Pattern compile2 = Pattern.compile("-{5}\\send\\s\\d+\\s-{5}");
                    Pattern compile3 = Pattern.compile("Cmd\\sline:\\s(\\S+)");
                    Pattern compile4 = Pattern.compile("\".+\"\\s(daemon\\s){0,1}prio=\\d+\\stid=\\d+\\s.*");
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
                    Object[] st2 = st(bufferedReader, compile);
                    if (st2 != null) {
                        long parseLong = Long.parseLong(st2[1].toString().split("\\s")[2]);
                        long time = simpleDateFormat.parse(st2[1].toString().split("\\s")[4] + PPSLabelView.Code + st2[1].toString().split("\\s")[5]).getTime();
                        Object[] st3 = st(bufferedReader, compile3);
                        if (st3 != null) {
                            String str3 = st3[1].toString().split("\\s")[2];
                            if (parseLong == i && str3.equalsIgnoreCase(str2)) {
                                if (this.eb != 0 && Math.abs(this.eb - time) < SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US) {
                                    com.byazt.xe.re.st(bufferedReader);
                                    return null;
                                }
                                this.eb = time;
                                SharedPreferences sharedPreferences = this.mi;
                                if (sharedPreferences != null) {
                                    sharedPreferences.edit().putLong("trace_anr_happen_time", this.eb).apply();
                                }
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("anrTime", time);
                                while (true) {
                                    Object[] st4 = st(bufferedReader, compile2, compile4);
                                    if (st4 == null || st4[0] != compile4) {
                                        break;
                                    }
                                    String str4 = "";
                                    Matcher matcher = Pattern.compile("\".+\"").matcher(st4[1].toString());
                                    if (matcher.find()) {
                                        str4 = matcher.group().substring(1, matcher.group().length() - 1);
                                    }
                                    Matcher matcher2 = Pattern.compile("tid=\\d+").matcher(st4[1].toString());
                                    if (matcher2.find()) {
                                        String group = matcher2.group();
                                        i2 = Integer.parseInt(group.substring(group.indexOf(ContainerUtils.KEY_VALUE_DELIMITER) + 1));
                                    } else {
                                        i2 = -1;
                                    }
                                    String st5 = st(bufferedReader);
                                    if (i2 != -1 && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(st5) && str4.equalsIgnoreCase("main")) {
                                        jSONObject.put("mainStackFromTrace", st5);
                                        jSONObject.put("thread_number", 1);
                                        com.byazt.xe.re.st(bufferedReader);
                                        return jSONObject;
                                    }
                                }
                                com.byazt.xe.re.st(bufferedReader);
                                return null;
                            }
                            com.byazt.xe.re.st(bufferedReader);
                            return null;
                        }
                        com.byazt.xe.re.st(bufferedReader);
                        return null;
                    }
                    com.byazt.xe.re.st(bufferedReader);
                    return null;
                } catch (Exception e) {
                    e = e;
                    ax.st(e);
                    com.byazt.xe.re.st(bufferedReader);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                com.byazt.xe.re.st(bufferedReader2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            com.byazt.xe.re.st(bufferedReader2);
            throw th;
        }
    }

    private Object[] st(BufferedReader bufferedReader, Pattern... patternArr) throws IOException {
        if (bufferedReader != null && patternArr != null && patternArr.length > 0) {
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    for (Pattern pattern : patternArr) {
                        if (pattern.matcher(readLine).matches()) {
                            return new Object[]{pattern, readLine};
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }

    private String st(BufferedReader bufferedReader) throws IOException {
        if (bufferedReader == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null || readLine.trim().length() <= 0) {
                break;
            }
            sb.append(readLine);
            sb.append("\n");
        }
        return sb.toString();
    }
}
