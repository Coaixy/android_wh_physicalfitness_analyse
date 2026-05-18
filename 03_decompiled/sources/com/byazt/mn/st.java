package com.byazt.mn;

import android.view.View;
import com.byazt.ap.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_ACK_DELAY, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends ix {
    public com.byazt.odn.l lg;

    public st(String str, com.byazt.ag.ix ixVar) {
        super(str, ixVar);
    }

    public void eb() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.st.3
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    com.byazt.sx.st stVar = (com.byazt.sx.st) st.this.lg.jr();
                    if (stVar != null) {
                        stVar.f_();
                    }
                }
            });
        }
    }

    public void k() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.st.2
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    st.this.l(new st.InterfaceC0107st() { // from class: com.byazt.mn.st.2.1
                        @Override // com.byazt.ap.st.InterfaceC0107st
                        public void st() {
                            com.byazt.sx.st stVar = (com.byazt.sx.st) st.this.lg.jr();
                            if (stVar != null) {
                                stVar.st((View) null);
                            }
                        }
                    });
                }
            });
        }
    }

    public void l() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.st.1
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    com.byazt.sx.st stVar = (com.byazt.sx.st) st.this.lg.jr();
                    if (stVar != null) {
                        stVar.ix(null);
                    }
                }
            });
        }
    }

    public void st(double d, Map<String, Object> map) {
        if (ix()) {
            com.byazt.orw.ix.k("TTMediationSDK", "自定义Adapter 加载成功或者失败回调只能调用一次");
            return;
        }
        com.byazt.orw.ix.k("TTMediationSDK", "自定义Adapter callLoadSuccess");
        com.byazt.odn.ix ixVar = new com.byazt.odn.ix(this, ((ix) this).l);
        this.lg = ixVar;
        ixVar.l(this.eb);
        this.lg.ax(this.k.dw());
        if (d > 0.0d && lg() == 1) {
            this.lg.st(d);
        }
        if (map != null) {
            this.eb.putAll(map);
        }
        this.lg.k(this.eb);
        st(this.lg);
    }

    @Override // com.byazt.mn.ix
    public <T> T st(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        double d;
        Map<String, Object> map;
        if (i == 8123) {
            int intValue = pluginValueSet.intValue(8014);
            String stringValue = pluginValueSet.stringValue(8015);
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom banner loader : callLoaderFail  code:" + intValue + " msg:" + stringValue);
            st(intValue, stringValue);
        } else if (i == 8107) {
            if (pluginValueSet != null) {
                d = pluginValueSet.doubleValue(8409);
                map = (Map) pluginValueSet.objectValue(8075, Map.class);
            } else {
                d = 0.0d;
                map = null;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom banner loader : callLoadSucceed price:" + d + " mextraMsg:" + map);
            st(d, map);
        } else if (i == 1008) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom banner loader : callBannerAdShow");
            l();
        } else if (i == 1009) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom banner loader : callBannerAdClick");
            k();
        } else if (i == 1014) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom banner loader : callBannerAdClosed");
            eb();
        }
        return null;
    }
}
