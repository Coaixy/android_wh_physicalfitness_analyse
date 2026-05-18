package com.byazt.mk;

import com.byazt.cvx.sl;
import com.byazt.cvx.t;
import com.byazt.gxl.e;
import com.huawei.openalliance.ad.constant.ai;

@com.byazt.od.st(st = {0, 1, 58, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {
    public static boolean ix = false;
    public static final String st = "lg";

    @com.byazt.od.st(st = {0, 1, 58, ai.s})
    public static class st {
        public static lg st = new lg();
    }

    public static lg st() {
        return st.st;
    }

    private lg() {
    }

    public void st(com.byazt.bgu.eb ebVar, final com.byazt.js.ix ixVar) {
        if (!com.byazt.cvx.eb.l(ixVar)) {
            sl.st().st(st, "checkMarketInstallFinishEvent", "开关未开启, 不使用动态广播监听能力");
            return;
        }
        if (ixVar == null) {
            sl.st().ix(st, "checkMarketInstallFinishEvent", "nativeDownloadModel为空,不符合预期");
            return;
        }
        if (ixVar.s()) {
            sl.st().ix(st, "checkMarketInstallFinishEvent", "正在监听中,不重复监听");
            return;
        }
        try {
            sl st2 = sl.st();
            String str = st;
            st2.st(str, "checkMarketInstallFinishEvent", "针对商店直投广告,开始检测安装完成事件");
            if (com.byazt.cvx.eb.k(ixVar)) {
                sl.st().st(str, "checkMarketInstallFinishEvent", "开始进行动态广播监听");
                int optInt = com.byazt.yyx.sl.lg().optInt("market_install_finish_check_time", 600);
                if (ixVar.n() != 0 && System.currentTimeMillis() - ixVar.n() <= optInt * 1000) {
                    sl.st().st(str, "checkMarketInstallFinishEvent", "目前仍在广播监听的生效期内,不进行重复注册");
                }
                ixVar.m(System.currentTimeMillis());
                st(optInt, new e() { // from class: com.byazt.mk.lg.1
                    @Override // com.byazt.gxl.e
                    public void ix() {
                        sl.st().st(lg.st, "checkMarketInstallFinishEvent", "广播监听时间结束,主动解除了广播监听");
                        if (!t.ix(ixVar)) {
                            sl.st().st(lg.st, "checkMarketInstallFinishEvent", "监听结束依然没有完成安装");
                        }
                        ixVar.m(false);
                        com.byazt.bgu.re.st().st(ixVar);
                    }

                    @Override // com.byazt.gxl.e
                    public void st() {
                        sl.st().st(lg.st, "checkMarketInstallFinishEvent", "注册广播监听成功,注册耗时" + (System.currentTimeMillis() - ixVar.n()));
                        ixVar.m(true);
                        com.byazt.bgu.re.st().st(ixVar);
                    }
                });
            }
            if (com.byazt.cvx.eb.eb(ixVar)) {
                sl.st().st(str, "checkMarketInstallFinishEvent", "开启轮询线程能力,作为容灾手段");
                com.byazt.yyx.t.st().st(ixVar);
            }
            com.byazt.bgu.lg.st().st(ixVar);
        } catch (Exception unused) {
            com.byazt.uzz.l.st().st(false, "监听商店场景安装完成事件发生异常");
        }
    }

    public void st(final com.byazt.js.ix ixVar) {
        if (!com.byazt.cvx.eb.l(ixVar)) {
            sl.st().st(st, "checkMarketInstallFinishEventForReboot", "线程轮询总开关未开启,因此不执行兜底逻辑");
            return;
        }
        if (ixVar == null) {
            sl.st().ix(st, "checkMarketInstallFinishEventForReboot", "nativeDownloadModel为空,不符合预期");
            return;
        }
        if (ixVar.eb.get() && System.currentTimeMillis() - ixVar.n() > 30000) {
            sl.st().st(st, "checkMarketInstallFinishEventForReboot", "兜底过一次了,不进行重复兜底");
            return;
        }
        if (com.byazt.cvx.eb.k(ixVar)) {
            long optInt = com.byazt.yyx.sl.lg().optInt("market_install_finish_check_time", 600) * 1000;
            if (System.currentTimeMillis() - ixVar.n() >= optInt) {
                sl.st().st(st, "checkMarketInstallFinishEventForReboot", "当前时间距离首次检测时间超出了广播生效期,不再执行兜底策略");
            } else {
                st((int) (((ixVar.n() + optInt) - System.currentTimeMillis()) / 1000), new e() { // from class: com.byazt.mk.lg.2
                    @Override // com.byazt.gxl.e
                    public void ix() {
                        sl.st().st(lg.st, "checkMarketInstallFinishEventForReboot", "兜底监听执行完毕,解除广播监听");
                        if (!t.ix(ixVar)) {
                            sl.st().st(lg.st, "checkMarketInstallFinishEventForReboot", "监听结束依然没有完成安装");
                        }
                        ixVar.eb.compareAndSet(true, false);
                        ixVar.m(false);
                        com.byazt.bgu.lg.st().st(ixVar);
                    }

                    @Override // com.byazt.gxl.e
                    public void st() {
                        sl.st().st(lg.st, "checkMarketInstallFinishEventForReboot", "进程被杀,重新注册广播监听成功,正式执行冷启兜底逻辑");
                        ixVar.eb.compareAndSet(false, true);
                        com.byazt.bgu.lg.st().st(ixVar);
                    }
                });
            }
        }
    }

    public void st(int i, e eVar) {
        sl.st().st(st, "registerMarketInstallFinishBroadcast", "动态广播监听的持续时间为:".concat(String.valueOf(i)));
        if (!ix) {
            com.byazt.hx.k.v().st(eVar);
            ix = true;
        }
        com.byazt.hx.k.v().st(i);
    }
}
