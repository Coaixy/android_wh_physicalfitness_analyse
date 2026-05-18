package com.byazt.mn;

import com.byazt.ap.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_ACK_DELAY, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends ix {
    public com.byazt.odn.l lg;

    public re(String str, com.byazt.ag.ix ixVar) {
        super(str, ixVar);
    }

    public void ax() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.re.4
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    com.byazt.okc.st stVar = (com.byazt.okc.st) re.this.lg.jr();
                    if (stVar != null) {
                        stVar.k();
                    }
                }
            });
        }
    }

    public void eb() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.re.3
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    com.byazt.okc.st stVar = (com.byazt.okc.st) re.this.lg.jr();
                    if (stVar != null) {
                        stVar.l();
                    }
                }
            });
        }
    }

    public void ek() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.re.5
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    com.byazt.okc.st stVar = (com.byazt.okc.st) re.this.lg.jr();
                    if (stVar != null) {
                        stVar.eb();
                    }
                }
            });
        }
    }

    public void k() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.re.2
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    re.this.l(new st.InterfaceC0107st() { // from class: com.byazt.mn.re.2.1
                        @Override // com.byazt.ap.st.InterfaceC0107st
                        public void st() {
                            com.byazt.okc.st stVar = (com.byazt.okc.st) re.this.lg.jr();
                            if (stVar != null) {
                                stVar.ix();
                            }
                        }
                    });
                }
            });
        }
    }

    public void l() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.re.1
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    re.this.ix(new st.InterfaceC0107st() { // from class: com.byazt.mn.re.1.1
                        @Override // com.byazt.ap.st.InterfaceC0107st
                        public void st() {
                            com.byazt.okc.st stVar = (com.byazt.okc.st) re.this.lg.jr();
                            if (stVar != null) {
                                stVar.st();
                            }
                        }
                    });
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
        com.byazt.odn.mi miVar = new com.byazt.odn.mi(this, ((ix) this).l);
        this.lg = miVar;
        st(miVar, d, map);
    }

    @Override // com.byazt.mn.ix
    public <T> T st(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        double d;
        Map<String, Object> map;
        if (i == 8123) {
            int intValue = pluginValueSet.intValue(8014);
            String stringValue = pluginValueSet.stringValue(8015);
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom interstitial loader : callLoaderFail  code:" + intValue + " msg:" + stringValue);
            st(intValue, stringValue);
        } else if (i == 8107) {
            if (pluginValueSet != null) {
                d = pluginValueSet.doubleValue(8409);
                map = (Map) pluginValueSet.objectValue(8075, Map.class);
            } else {
                d = 0.0d;
                map = null;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom interstitial loader : callLoadSucceed price:" + d + " mextraMsg:" + map);
            st(d, map);
        } else if (i == 1008) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom interstitial loader : callInterstitialShow");
            l();
        } else if (i == 1009) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom interstitial loader : callInterstitialAdClick");
            k();
        } else if (i == 1014) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom interstitial loader : callInterstitialClosed");
            eb();
        } else if (i == 1015) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom interstitial loader : callInterstitialAdOpened");
            ax();
        } else if (i == 1016) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom interstitial loader : callInterstitialAdLeftApplication");
            ek();
        }
        return null;
    }
}
