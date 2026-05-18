package com.byazt.mn;

import com.byazt.ap.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_ACK_DELAY, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends ix {
    public volatile com.byazt.odn.l lg;

    public eb(String str, com.byazt.ag.ix ixVar) {
        super(str, ixVar);
    }

    public void ax() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.eb.3
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    com.byazt.rnh.st stVar = (com.byazt.rnh.st) eb.this.lg.jr();
                    if (stVar != null) {
                        stVar.l();
                    }
                }
            });
        }
    }

    public void e() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.eb.5
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    com.byazt.rnh.st stVar = (com.byazt.rnh.st) eb.this.lg.jr();
                    if (stVar != null) {
                        stVar.eb();
                    }
                }
            });
        }
    }

    public void eb() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.eb.2
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    eb.this.l(new st.InterfaceC0107st() { // from class: com.byazt.mn.eb.2.1
                        @Override // com.byazt.ap.st.InterfaceC0107st
                        public void st() {
                            com.byazt.rnh.st stVar = (com.byazt.rnh.st) eb.this.lg.jr();
                            if (stVar != null) {
                                stVar.h_();
                            }
                        }
                    });
                }
            });
        }
    }

    public void ek() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.eb.4
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    com.byazt.rnh.st stVar = (com.byazt.rnh.st) eb.this.lg.jr();
                    if (stVar != null) {
                        stVar.k();
                    }
                }
            });
        }
    }

    public void iy() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.eb.6
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    com.byazt.rnh.st stVar = (com.byazt.rnh.st) eb.this.lg.jr();
                    if (stVar != null) {
                        stVar.re();
                    }
                }
            });
        }
    }

    public void k() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.eb.1
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    eb.this.ix(new st.InterfaceC0107st() { // from class: com.byazt.mn.eb.1.1
                        @Override // com.byazt.ap.st.InterfaceC0107st
                        public void st() {
                            com.byazt.rnh.st stVar = (com.byazt.rnh.st) eb.this.lg.jr();
                            if (stVar != null) {
                                stVar.g_();
                            }
                        }
                    });
                }
            });
        }
    }

    public void l() {
        if (this.lg == null) {
            this.lg = new com.byazt.odn.re(this, ((ix) this).l);
        }
        st(this.lg, (com.byazt.rc.st) null);
    }

    public void st(double d, Map<String, Object> map) {
        if (ix()) {
            com.byazt.orw.ix.k("TTMediationSDK", "自定义Adapter 加载成功或者失败回调只能调用一次");
            return;
        }
        com.byazt.orw.ix.k("TTMediationSDK", "自定义Adapter callLoadSuccess");
        if (this.lg == null) {
            this.lg = new com.byazt.odn.re(this, ((ix) this).l);
        }
        st(this.lg, d, map);
    }

    public void st(final com.byazt.ucq.st stVar) {
        if (stVar == null || this.lg == null) {
            return;
        }
        st(new st.InterfaceC0107st() { // from class: com.byazt.mn.eb.7
            @Override // com.byazt.ap.st.InterfaceC0107st
            public void st() {
                com.byazt.rnh.st stVar2 = (com.byazt.rnh.st) eb.this.lg.jr();
                if (stVar2 != null) {
                    stVar2.st(stVar);
                }
            }
        });
    }

    @Override // com.byazt.mn.ix
    public <T> T st(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        double d;
        Map<String, Object> map;
        if (i == 8123) {
            int intValue = pluginValueSet.intValue(8014);
            String stringValue = pluginValueSet.stringValue(8015);
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom full loader : callLoaderFail  code:" + intValue + " msg:" + stringValue);
            st(intValue, stringValue);
        } else if (i == 8107) {
            if (pluginValueSet != null) {
                d = pluginValueSet.doubleValue(8409);
                map = (Map) pluginValueSet.objectValue(8075, Map.class);
            } else {
                d = 0.0d;
                map = null;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom full loader : callLoadSucceed price:" + d + " mextraMsg:" + map);
            st(d, map);
        } else if (i == 8112) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom full loader : callAdVideoCache");
            l();
        } else if (i == 1008) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom full loader : callFullVideoAdShow");
            k();
        } else if (i == 1009) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom full loader : callFullVideoAdClick");
            eb();
        } else if (i == 1014) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom full loader : callFullVideoAdClosed");
            ax();
        } else if (i == 1026) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom full loader : callFullVideoComplete");
            ek();
        } else if (i == 1021) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom full loader : callFullVideoError");
            e();
        } else if (i == 1037) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom full loader : callFullVideoSkippedVideo");
            iy();
        } else if (i == 1018 && pluginValueSet != null) {
            final boolean booleanValue = pluginValueSet.booleanValue(8017);
            final float floatValue = pluginValueSet.floatValue(8018);
            final String stringValue2 = pluginValueSet.stringValue(8019);
            final Map map2 = (Map) pluginValueSet.objectValue(8075, Map.class);
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom full loader : callFullVideoRewardVerify rewardVerify:" + booleanValue + " amount:" + floatValue + " name:" + stringValue2 + " map:" + map2);
            st(new com.byazt.ucq.st() { // from class: com.byazt.mn.eb.8
                @Override // com.byazt.ucq.st
                public float ix() {
                    return floatValue;
                }

                @Override // com.byazt.ucq.st
                public Map<String, Object> k() {
                    return map2;
                }

                @Override // com.byazt.ucq.st
                public String l() {
                    return stringValue2;
                }

                @Override // com.byazt.ucq.st
                public boolean st() {
                    return booleanValue;
                }
            });
        }
        return null;
    }
}
