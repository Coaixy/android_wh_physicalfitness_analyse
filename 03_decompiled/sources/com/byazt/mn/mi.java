package com.byazt.mn;

import com.byazt.ap.st;
import com.byazt.odn.lg;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_ACK_DELAY, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends ix {
    public volatile com.byazt.odn.l lg;

    public mi(String str, com.byazt.ag.ix ixVar) {
        super(str, ixVar);
    }

    public final void ax() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.mi.3
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    com.byazt.ihi.st stVar = (com.byazt.ihi.st) mi.this.lg.jr();
                    if (stVar != null) {
                        stVar.l();
                    }
                }
            });
        }
    }

    public final void e() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.mi.5
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    com.byazt.ihi.st stVar = (com.byazt.ihi.st) mi.this.lg.jr();
                    if (stVar != null) {
                        stVar.eb();
                    }
                }
            });
        }
    }

    public final void eb() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.mi.2
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    mi.this.l(new st.InterfaceC0107st() { // from class: com.byazt.mn.mi.2.1
                        @Override // com.byazt.ap.st.InterfaceC0107st
                        public void st() {
                            com.byazt.ihi.st stVar = (com.byazt.ihi.st) mi.this.lg.jr();
                            if (stVar != null) {
                                stVar.j_();
                            }
                        }
                    });
                }
            });
        }
    }

    public final void ek() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.mi.4
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    com.byazt.ihi.st stVar = (com.byazt.ihi.st) mi.this.lg.jr();
                    if (stVar != null) {
                        stVar.k();
                    }
                }
            });
        }
    }

    public final void iy() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.mi.6
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    com.byazt.ihi.st stVar = (com.byazt.ihi.st) mi.this.lg.jr();
                    if (stVar != null) {
                        stVar.re();
                    }
                }
            });
        }
    }

    public void k() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.mi.1
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    mi.this.ix(new st.InterfaceC0107st() { // from class: com.byazt.mn.mi.1.1
                        @Override // com.byazt.ap.st.InterfaceC0107st
                        public void st() {
                            com.byazt.ihi.st stVar = (com.byazt.ihi.st) mi.this.lg.jr();
                            if (stVar != null) {
                                stVar.i_();
                            }
                        }
                    });
                }
            });
        }
    }

    public void l() {
        if (this.lg == null) {
            this.lg = new lg(this, ((ix) this).l);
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
            this.lg = new lg(this, ((ix) this).l);
        }
        st(this.lg, d, map);
    }

    public final void st(final com.byazt.ucq.st stVar) {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.mi.7
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    com.byazt.ihi.st stVar2 = (com.byazt.ihi.st) mi.this.lg.jr();
                    if (stVar2 != null) {
                        stVar2.st(stVar);
                    }
                }
            });
        }
    }

    @Override // com.byazt.mn.ix
    public <T> T st(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        double d;
        Map<String, Object> map;
        if (i == 8123) {
            int intValue = pluginValueSet.intValue(8014);
            String stringValue = pluginValueSet.stringValue(8015);
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom reward loader : callLoaderFail  code:" + intValue + " msg:" + stringValue);
            st(intValue, stringValue);
        } else if (i == 8107) {
            if (pluginValueSet != null) {
                d = pluginValueSet.doubleValue(8409);
                map = (Map) pluginValueSet.objectValue(8075, Map.class);
            } else {
                d = 0.0d;
                map = null;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom reward loader : callLoadSucceed price:" + d + " mextraMsg:" + map);
            st(d, map);
        } else if (i == 8112) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom reward loader : callAdVideoCache");
            l();
        } else if (i == 1008) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom reward loader : callRewardedAdShow");
            k();
        } else if (i == 1009) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom reward loader : callRewardClick");
            eb();
        } else if (i == 1014) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom reward loader : callRewardedAdClosed");
            ax();
        } else if (i == 1026) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom reward loader : callRewardVideoComplete");
            ek();
        } else if (i == 1021) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom reward loader : callRewardVideoError");
            e();
        } else if (i == 1037) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom reward loader : callRewardSkippedVideo");
            iy();
        } else if (i == 1018 && pluginValueSet != null) {
            final boolean booleanValue = pluginValueSet.booleanValue(8017);
            final float floatValue = pluginValueSet.floatValue(8018);
            final String stringValue2 = pluginValueSet.stringValue(8019);
            final Map map2 = (Map) pluginValueSet.objectValue(8075, Map.class);
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom reward loader : callRewardVerify rewardVerify:" + booleanValue + " amount:" + floatValue + " name:" + stringValue2 + " map:" + map2);
            st(new com.byazt.ucq.st() { // from class: com.byazt.mn.mi.8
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
