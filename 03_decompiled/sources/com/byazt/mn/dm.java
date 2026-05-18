package com.byazt.mn;

import com.byazt.ap.st;
import com.byazt.odn.m;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_ACK_DELAY, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm extends ix {
    public com.byazt.odn.l lg;

    public dm(String str, com.byazt.ag.ix ixVar) {
        super(str, ixVar);
    }

    public void ax() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.dm.4
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    com.byazt.eqa.ix ixVar = (com.byazt.eqa.ix) dm.this.lg.jr();
                    if (ixVar != null) {
                        ixVar.ix(2);
                    }
                }
            });
        }
    }

    public void eb() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.dm.3
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    com.byazt.eqa.ix ixVar = (com.byazt.eqa.ix) dm.this.lg.jr();
                    if (ixVar != null) {
                        ixVar.st(1);
                    }
                }
            });
        }
    }

    public void k() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.dm.2
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    dm.this.ix(new st.InterfaceC0107st() { // from class: com.byazt.mn.dm.2.1
                        @Override // com.byazt.ap.st.InterfaceC0107st
                        public void st() {
                            com.byazt.eqa.ix ixVar = (com.byazt.eqa.ix) dm.this.lg.jr();
                            if (ixVar != null) {
                                ixVar.eb();
                            }
                        }
                    });
                }
            });
        }
    }

    public void l() {
        if (this.lg != null) {
            st(new st.InterfaceC0107st() { // from class: com.byazt.mn.dm.1
                @Override // com.byazt.ap.st.InterfaceC0107st
                public void st() {
                    dm.this.l(new st.InterfaceC0107st() { // from class: com.byazt.mn.dm.1.1
                        @Override // com.byazt.ap.st.InterfaceC0107st
                        public void st() {
                            com.byazt.eqa.ix ixVar = (com.byazt.eqa.ix) dm.this.lg.jr();
                            if (ixVar != null) {
                                ixVar.k();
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
        m mVar = new m(this, ((ix) this).l);
        this.lg = mVar;
        st(mVar, d, map);
    }

    @Override // com.byazt.mn.ix
    public <T> T st(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        double d;
        Map<String, Object> map;
        if (i == 8123) {
            int intValue = pluginValueSet.intValue(8014);
            String stringValue = pluginValueSet.stringValue(8015);
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom splash loader : callLoaderFail  code:" + intValue + " msg:" + stringValue);
            st(intValue, stringValue);
        } else if (i == 8107) {
            if (pluginValueSet != null) {
                d = pluginValueSet.doubleValue(8409);
                map = (Map) pluginValueSet.objectValue(8075, Map.class);
            } else {
                d = 0.0d;
                map = null;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom splash loader : callLoadSucceed price:" + d + " mextraMsg:" + map);
            st(d, map);
        } else if (i == 1009) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom splash loader : callSplashAdClicked");
            l();
        } else if (i == 1008) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom splash loader : callSplashAdShow");
            k();
        } else if (i == 1019) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom splash loader : callSplashAdSkip");
            eb();
        } else if (i == 1011) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom splash loader : callSplashAdDismiss");
            ax();
        }
        return null;
    }
}
