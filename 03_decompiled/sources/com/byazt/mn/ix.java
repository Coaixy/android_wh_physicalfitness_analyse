package com.byazt.mn;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.ap.st;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_ACK_DELAY, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix extends com.byazt.wew.ix {
    public int dm;
    public Map<String, Object> eb;
    public com.byazt.exi.l ix;
    public com.byazt.rq.ix k;
    public Function<SparseArray<Object>, Object> l;
    public String lg;
    public String m;
    public int mi;
    public boolean re;
    public com.byazt.wf.ix v;

    public ix(String str, com.byazt.ag.ix ixVar) {
        super(ixVar);
        this.eb = new ConcurrentHashMap();
        this.re = false;
        this.mi = 0;
        this.dm = 0;
        this.m = str;
    }

    @Override // com.byazt.wew.ix, com.byazt.ls.k
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 8221) {
            this.l = (Function) pluginValueSet.objectValue(8405, Function.class);
        } else {
            if (i == 8137) {
                T t = (T) mi();
                com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom loader : getAdm = ".concat(String.valueOf(t)));
                return t;
            }
            if (i == 8224) {
                T t2 = (T) dm();
                com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom loader : getExtraDataNoParse = ".concat(String.valueOf(t2)));
                return t2;
            }
            if (i == 8226) {
                T t3 = (T) Integer.valueOf(lg());
                com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom loader : getBiddingType = ".concat(String.valueOf(t3)));
                return t3;
            }
            if (i == 8227 && pluginValueSet != null) {
                Map<String, Object> map = (Map) pluginValueSet.objectValue(8075, Map.class);
                com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom loader : setExtraInfo map =".concat(String.valueOf(map)));
                st(map);
            }
        }
        return (T) st(i, pluginValueSet, cls);
    }

    public Object dm() {
        com.byazt.rq.ix ixVar = this.k;
        return ixVar != null ? ixVar.ut() : "";
    }

    @Override // com.byazt.wew.ix
    public final void ix(Context context, com.byazt.rq.ix ixVar, com.byazt.wf.ix ixVar2, Map<String, Object> map) {
        this.k = ixVar;
        this.v = ixVar2;
        this.ix = new com.byazt.exi.l(ixVar.i(), ixVar.sl(), ixVar.ax(), ixVar.ek(), ixVar.vr());
        com.byazt.bx.st st = com.byazt.de.st.st(ixVar.t());
        this.lg = st != null ? st.l() : "";
        com.byazt.kz.k st2 = com.byazt.kz.k.st();
        st2.st(AVMDLDataLoader.KeyIsLiveMobileDownloadAllow, this);
        if (com.byazt.ra.ix.st() >= 5900) {
            st2.st(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, com.byazt.orw.st.st(context));
        } else {
            st2.st(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context);
        }
        st2.st(AVMDLDataLoader.KeyIsLiveMobileUploadAllow, this.m);
        st2.st(8546, com.byazt.th.k.st(this.ix.st()));
        if (ixVar2.vr() != null) {
            st2.st(8548, com.byazt.th.k.st(ixVar2.vr()));
        }
        Function<SparseArray<Object>, Object> re = com.byazt.dg.st.st().re();
        if (re == null) {
            st(new com.byazt.rc.st("Adn custom class loader is null"));
            return;
        }
        st2.st(Void.class);
        st2.st(8106);
        re.apply(st2.ix());
    }

    public final void l(st.InterfaceC0107st interfaceC0107st) {
        int i = this.dm;
        if (i >= 60) {
            com.byazt.orw.ix.k("TTMediationSDK", "自定义Adapter click方法回调次数需要小于60次");
            return;
        }
        this.dm = i + 1;
        if (interfaceC0107st != null) {
            interfaceC0107st.st();
        }
    }

    public int lg() {
        com.byazt.rq.ix ixVar = this.k;
        if (ixVar != null) {
            return ixVar.q();
        }
        return 0;
    }

    public Integer m() {
        if (this.l == null) {
            return 1;
        }
        Integer st = com.byazt.lf.st.st(this.l.apply(com.byazt.kz.k.st().st(8121).st(Object.class).st(20068, 1).ix()));
        if (st == null) {
            return 1;
        }
        return st;
    }

    public String mi() {
        com.byazt.rq.ix ixVar = this.k;
        return ixVar != null ? ixVar.c() : "";
    }

    public void re() {
        this.re = true;
    }

    public void sl() {
        if (this.l != null) {
            this.l.apply(com.byazt.kz.k.st().st(8148).st(Void.class).ix());
        }
    }

    public abstract <T> T st(int i, PluginValueSet pluginValueSet, Class<T> cls);

    public void st(int i, String str) {
        st(new com.byazt.rc.st(i, str));
    }

    public void t() {
        if (this.l != null) {
            this.l.apply(com.byazt.kz.k.st().st(8109).st(Void.class).ix());
        }
    }

    public void v() {
        if (this.l != null) {
            this.l.apply(com.byazt.kz.k.st().st(8149).st(Void.class).ix());
        }
    }

    @Override // com.byazt.ag.st
    public String st(String str) {
        return this.lg;
    }

    public void st(Map<String, Object> map) {
        if (map != null) {
            this.eb.clear();
            this.eb.putAll(map);
        }
    }

    public void st(boolean z, double d, int i, Map<String, Object> map) {
        if (this.l != null) {
            this.l.apply(com.byazt.kz.k.st().st(8225).st(Void.class).st(8406, Boolean.valueOf(z)).st(8407, Double.valueOf(d)).st(8408, Integer.valueOf(i)).st(8075, map).ix());
        }
    }

    public final void st(st.InterfaceC0107st interfaceC0107st) {
        if (!ix()) {
            com.byazt.orw.ix.k("TTMediationSDK", "自定义Adapter 调用错误需要在load成功之后才可以调用");
        } else if (interfaceC0107st != null) {
            interfaceC0107st.st();
        }
    }

    @Override // com.byazt.wew.ix
    public void st(com.byazt.esl.l lVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(lVar);
        st(arrayList);
    }

    public void st(com.byazt.esl.l lVar, double d, Map<String, Object> map) {
        if (d > 0.0d && lg() == 1) {
            lVar.st(d);
        }
        if (map != null) {
            this.eb.putAll(map);
        }
        lVar.k(this.eb);
        st(lVar);
    }

    public final void ix(st.InterfaceC0107st interfaceC0107st) {
        if (this.re) {
            int i = this.mi;
            if (i < 2) {
                this.mi = i + 1;
                if (interfaceC0107st != null) {
                    interfaceC0107st.st();
                    return;
                }
                return;
            }
            com.byazt.orw.ix.k("TTMediationSDK", "自定义Adapter show方法回调次数需要小于2次");
            return;
        }
        com.byazt.orw.ix.k("TTMediationSDK", "自定义Adapter show方法回调必须由GroMore触发show时才会生效");
    }

    @Override // com.byazt.wew.ix, com.byazt.ag.ix
    public void st(List<com.byazt.esl.l> list) {
        for (com.byazt.esl.l lVar : list) {
            lVar.l(this.eb);
            lVar.ax(this.k.dw());
        }
        super.st(list);
    }
}
