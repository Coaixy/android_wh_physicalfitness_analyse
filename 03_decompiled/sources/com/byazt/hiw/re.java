package com.byazt.hiw;

import android.os.SystemClock;
import com.byazt.qi.lg;
import com.byazt.qi.t;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 465, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class re {

    public interface st {
        boolean st(String str, int i);
    }

    public static synchronized void ix() {
        synchronized (re.class) {
            try {
                Map<String, ?> all = ix.st(Zeus.getAppApplication()).getAll();
                if (all.size() > 0) {
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        ZeusLogger.i(ZeusLogger.TAG_LOAD, "fullDex2oat start:" + entry.getKey());
                        if (l().st(entry.getKey(), ((Integer) entry.getValue()).intValue())) {
                            ix.st(Zeus.getAppApplication()).edit().remove(entry.getKey()).apply();
                            ZeusLogger.i(ZeusLogger.TAG_LOAD, "fullDex2oat success:" + entry.getKey());
                            t.st().l(entry.getKey(), ((Integer) entry.getValue()).intValue(), true);
                            ZeusLogger.i(ZeusLogger.TAG_LOAD, "fullDex2oat markDexOptState:" + entry.getKey());
                        } else {
                            ZeusLogger.i(ZeusLogger.TAG_LOAD, "fullDex2oat failed:" + entry.getKey());
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static st l() {
        return lg.lg() ? new eb() : lg.mi() ? new k() : lg.l() ? new l() : new st() { // from class: com.byazt.hiw.re.2
            @Override // com.byazt.hiw.re.st
            public boolean st(String str, int i) {
                return true;
            }
        };
    }

    public static void st() {
        GlobalParam.getInstance().getReporter().st("zeus_stage_dex_opt", "start");
        if (GlobalParam.getInstance().isCloseBgDex2oat()) {
            return;
        }
        if ((lg.mi() || lg.lg() || lg.l()) && com.byazt.flx.k.ix(Zeus.getAppApplication())) {
            GlobalParam.getInstance().getReporter().st("zeus_stage_dex_opt", "post");
            com.byazt.flx.eb.ix(new Runnable() { // from class: com.byazt.hiw.re.1
                @Override // java.lang.Runnable
                public void run() {
                    GlobalParam.getInstance().getReporter().st("zeus_stage_dex_opt", "exec");
                    SystemClock.sleep(GlobalParam.getInstance().getDexOptDelayTime());
                    re.ix();
                }
            });
        }
    }
}
