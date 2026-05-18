package com.byazt.vs;

import android.text.TextUtils;
import com.byazt.vs.st;
import com.byazt.ys.z;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 965, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements st {
    private int st(int i) {
        switch (i) {
            case 1:
                return 840032;
            case 2:
                return 840033;
            case 3:
                return 840034;
            case 4:
            case 6:
            default:
                return 840029;
            case 5:
                return 840035;
            case 7:
                return 840036;
            case 8:
                return 840037;
            case 9:
                return 840030;
            case 10:
                return 840039;
        }
    }

    @Override // com.byazt.vs.st
    public void ix(st.InterfaceC0299st interfaceC0299st) {
        com.byazt.qjd.ix st = interfaceC0299st.st();
        if (st.re()) {
            com.byazt.orw.ix.k("TTMediationSDK", "调用过销毁方法_destroy()！！！");
            st.st(new com.byazt.rc.st(41044, com.byazt.rc.st.st(41044)));
        } else if (st.t().eb()) {
            st.st(new com.byazt.rc.st(10010, "延长瀑布流总超时时长或者缩短层超时并添加兜底代码位"));
        } else {
            interfaceC0299st.st((String) null);
        }
    }

    @Override // com.byazt.vs.st
    public void st(st.InterfaceC0299st interfaceC0299st) {
        com.byazt.qjd.ix st = interfaceC0299st.st();
        com.byazt.wf.ix q = st.q();
        com.byazt.irm.st stVar = !com.byazt.cm.ix.ix().st(st.q().q(), st.q().f()) ? new com.byazt.irm.st(840031, com.byazt.rc.st.st(840031)) : null;
        if (stVar == null && !com.byazt.cm.ix.ix().ix(st.q().f())) {
            stVar = new com.byazt.irm.st(st(st.q().f()), com.byazt.rc.st.st(st(st.q().f())));
        }
        if (stVar == null && !com.byazt.eex.l.ix()) {
            stVar = new com.byazt.irm.st(1, com.byazt.rc.st.st(1));
        }
        if (stVar == null && st.re()) {
            stVar = new com.byazt.irm.st(41044, com.byazt.rc.st.st(41044));
        }
        if (stVar == null && st.getContext() == null) {
            com.byazt.orw.ix.k("TTMediationSDK", "Context为null！！！");
            stVar = new com.byazt.irm.st(41005, com.byazt.rc.st.st(41005));
        }
        if (stVar == null && TextUtils.isEmpty(st.q().q())) {
            stVar = new com.byazt.irm.st(840026, "广告位id不能为空");
        }
        if (stVar == null && (st.sl() == null || z.st(st.sl().oj()))) {
            if (com.byazt.jyd.k.st().l()) {
                com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(q.q()) + "settings config.......没有settings config配置信息,AdUnitId = " + q.q());
                stVar = new com.byazt.irm.st(840040, com.byazt.rc.st.st(840040));
                com.byazt.vmi.re.ix(q, 1);
            } else if (st.sl() == null || !z.st(st.sl().oj())) {
                com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(q.q()) + "settings config.......注意，AdUnitId = " + q.q() + " 的配置信息为 null ！！");
                stVar = new com.byazt.irm.st(44406, "检查广告位ID的状态是否正常、初始化 useMediation 参数是否为 true、新建广告位ID生效期为20min左右");
                com.byazt.vmi.re.ix(q, 2);
            } else {
                com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(q.q()) + "settings config.......注意，AdUnitId = " + q.q() + "  没有对应的waterfall配置信息");
                com.byazt.vmi.re.ix(q, 3);
            }
            com.byazt.og.ix.st(com.byazt.cm.ix.ix()).ix(1);
        }
        if (stVar == null) {
            String j = q.j();
            if (!TextUtils.isEmpty(j) && !q.yq() && !com.byazt.fcy.k.st(q.q(), j)) {
                stVar = new com.byazt.irm.st(840044, "本次请求未包含聚合广告位头层设价最高的代码位，导致聚合请求失败；请调整请求，确保包含聚合广告位头层设价最高的代码位。");
            }
        }
        com.byazt.irm.st stVar2 = stVar;
        if (stVar2 == null) {
            interfaceC0299st.st(interfaceC0299st.st());
        } else {
            com.byazt.vmi.re.st(q, st.sl() != null ? st.sl().jz() : null, !st.p(), st.vr().st, stVar2.st, (Map<String, Object>) null);
            st.st(stVar2);
        }
    }
}
