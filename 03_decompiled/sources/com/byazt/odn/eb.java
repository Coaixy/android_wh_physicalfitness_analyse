package com.byazt.odn;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.byazt.hd.ax;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.tencent.smtt.sdk.TbsListener;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 482, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends dm {
    public eb(com.byazt.mn.ix ixVar, Function<SparseArray<Object>, Object> function) {
        super(ixVar, function);
        if (function != null) {
            function.apply(com.byazt.kz.k.st().st(8127).st(Void.class).st(8034, this).ix());
            iz();
        }
    }

    private void iz() {
        PluginValueSet ix = com.byazt.kz.l.ix(((l) this).lg);
        if (ix != null) {
            Map<String, Object> map = (Map) ix.objectValue(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p, Map.class);
            String stringValue = ix.stringValue(8045);
            String stringValue2 = ix.stringValue(8046);
            String stringValue3 = ix.stringValue(8048);
            String stringValue4 = ix.stringValue(8049);
            String stringValue5 = ix.stringValue(8050);
            int intValue = ix.intValue(8051);
            int intValue2 = ix.intValue(8052);
            List<String> list = (List) ix.objectValue(8053, List.class);
            String stringValue6 = ix.stringValue(8054);
            double doubleValue = ix.doubleValue(8016);
            boolean booleanValue = ix.booleanValue(8033);
            int intValue3 = ix.intValue(8060);
            String stringValue7 = ix.stringValue(8061);
            double doubleValue2 = ix.doubleValue(8082);
            int intValue4 = ix.intValue(8420);
            int intValue5 = ix.intValue(8421);
            int intValue6 = ix.intValue(8059);
            Function function = (Function) ix.objectValue(8315, Function.class);
            if (doubleValue > 0.0d) {
                st(doubleValue);
            }
            l(map);
            wy(stringValue);
            mp(stringValue2);
            gi(stringValue3);
            qj(stringValue5);
            f(intValue2);
            q(intValue);
            z(stringValue7);
            ab(stringValue6);
            jf(intValue4);
            i(intValue5);
            k(doubleValue2);
            st(list);
            y(stringValue4);
            mi(booleanValue);
            v(intValue3);
            sl(intValue6);
            if (function != null) {
                com.byazt.ngh.st stVar = new com.byazt.ngh.st(function);
                i(stVar.l());
                p(stVar.k());
                ix(stVar.eb());
                x(stVar.re());
                c(stVar.dm());
                dw(stVar.lg());
                eb(stVar.mi());
                sl(stVar.ix());
                m(stVar.st());
            }
        }
    }

    @Override // com.byazt.esl.l, com.byazt.ls.k
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 8134) {
            int intValue = pluginValueSet.intValue(8014);
            String stringValue = pluginValueSet.stringValue(8015);
            View view = (View) pluginValueSet.objectValue(8042, View.class);
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeRenderFail code:" + intValue + " msg:" + stringValue + " view" + view);
            st(view, stringValue, intValue);
        } else if (i == 8133) {
            float floatValue = pluginValueSet.floatValue(8040);
            float floatValue2 = pluginValueSet.floatValue(8041);
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeRenderSuccess width:" + floatValue + " height:" + floatValue2);
            st(floatValue, floatValue2);
        } else if (i == 8130) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeAdClick");
            yj();
        } else if (i == 8113) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeAdShow");
            iv();
        } else if (i == 8145) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeVideoStart");
            ey();
        } else if (i == 8146) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeVideoPause");
            ps();
        } else if (i == 8150) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeVideoResume");
            oe();
        } else if (i == 8118) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeVideoCompleted");
            ik();
        } else if (i == 8117) {
            int intValue2 = pluginValueSet.intValue(8014);
            String stringValue2 = pluginValueSet.stringValue(8015);
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeVideoError code:" + intValue2 + " msg:" + stringValue2);
            st(new com.byazt.iz.st(intValue2, stringValue2));
        } else if (i == 8154) {
            long longValue = pluginValueSet.longValue(8072);
            long longValue2 = pluginValueSet.longValue(8073);
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeVideoError current:" + longValue + " duration:" + longValue2);
            st(longValue, longValue2);
        } else if (i == 8152) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeOnIdle");
            rr();
        } else if (i == 8187) {
            long longValue3 = pluginValueSet.longValue(8062);
            long longValue4 = pluginValueSet.longValue(8063);
            pluginValueSet.intValue(8064);
            pluginValueSet.intValue(8065);
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeOnDownloadActive totalBytes:" + longValue3 + " curlBytes:" + longValue4);
            st(longValue3, longValue4, "", "");
        } else if (i == 8158) {
            long longValue5 = pluginValueSet.longValue(8062);
            long longValue6 = pluginValueSet.longValue(8063);
            String stringValue3 = pluginValueSet.stringValue(8066);
            String stringValue4 = pluginValueSet.stringValue(8056);
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeOnDownloadPaused totalBytes:" + longValue5 + " curlBytes:" + longValue6 + " fileName:" + stringValue3 + " appName:" + stringValue4);
            ix(longValue5, longValue6, stringValue3, stringValue4);
        } else if (i == 8157) {
            long longValue7 = pluginValueSet.longValue(8062);
            long longValue8 = pluginValueSet.longValue(8063);
            String stringValue5 = pluginValueSet.stringValue(8066);
            String stringValue6 = pluginValueSet.stringValue(8056);
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeOnDownloadFailed totalBytes:" + longValue7 + " curlBytes:" + longValue8 + " fileName:" + stringValue5 + " appName:" + stringValue6);
            l(longValue7, longValue8, stringValue5, stringValue6);
        } else if (i == 8155) {
            long longValue9 = pluginValueSet.longValue(8062);
            String stringValue7 = pluginValueSet.stringValue(8066);
            String stringValue8 = pluginValueSet.stringValue(8056);
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeOnDownloadFinished totalBytes:" + longValue9 + " fileName:" + stringValue7 + " appName:" + stringValue8);
            st(longValue9, stringValue7, stringValue8);
        } else if (i == 8156) {
            String stringValue9 = pluginValueSet.stringValue(8066);
            String stringValue10 = pluginValueSet.stringValue(8056);
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeOnDownloadFinished  fileName:" + stringValue9 + " appName:" + stringValue10);
            st(stringValue9, stringValue10);
        } else if (i == 8185) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeDislikeShow");
            kr();
        } else if (i == 8184) {
            com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeDislikeCancel");
            bq();
        } else if (i != 6085) {
            if (i == 8110) {
                boolean wd = wd();
                com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : isClientBiddingAd :".concat(String.valueOf(wd)));
                return (T) Boolean.valueOf(wd);
            }
            if (i == 8136) {
                boolean co = co();
                com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : isServerBiddingAd :".concat(String.valueOf(co)));
                return (T) Boolean.valueOf(co);
            }
            if (i == 8160) {
                boolean vr = vr();
                com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : isUseCustomVideo :".concat(String.valueOf(vr)));
                return (T) Boolean.valueOf(vr);
            }
            if (i == 8226) {
                int od = od();
                com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : getBiddingType :".concat(String.valueOf(od)));
                return (T) Integer.valueOf(od);
            }
            if (i == 8132) {
                int intValue3 = pluginValueSet.intValue(8038);
                String stringValue11 = pluginValueSet.stringValue(8039);
                com.byazt.orw.ix.ix("TTMediationSDK", "Adn custom feed ad : callNativeDislikeSelected postion:" + intValue3 + " value:" + stringValue11);
                st(intValue3, stringValue11);
            }
        }
        return (T) com.byazt.fuv.st.st(cls);
    }

    public void bq() {
        if (q() != null) {
            q().ix();
        }
    }

    @Override // com.byazt.esl.l
    public com.byazt.tuv.eb dm() {
        if (((l) this).lg != null) {
            Object apply = ((l) this).lg.apply(com.byazt.kz.k.st().st(8320).st(Function.class).ix());
            if (apply instanceof Function) {
                return com.byazt.jv.st.st((Function) apply);
            }
        }
        return super.dm();
    }

    @Override // com.byazt.odn.l, com.byazt.esl.l
    public void e() {
        if (((l) this).lg != null) {
            ((l) this).lg.apply(com.byazt.kz.k.st().st(8149).st(Void.class).ix());
        }
    }

    public void ey() {
        if (t() != null) {
            t().ix();
        }
    }

    @Override // com.byazt.odn.l, com.byazt.esl.l
    public void f() {
        if (((l) this).lg != null) {
            ((l) this).lg.apply(com.byazt.kz.k.st().st(8109).st(Void.class).ix());
        }
    }

    @Override // com.byazt.esl.l
    public boolean g() {
        if (((l) this).lg == null) {
            return super.g();
        }
        Object apply = ((l) this).lg.apply(com.byazt.kz.k.st().st(8135).st(Boolean.class).ix());
        return (apply instanceof Boolean) && ((Boolean) apply).booleanValue();
    }

    public void ik() {
        if (t() != null) {
            t().eb();
        }
    }

    public void iv() {
        ix(new st() { // from class: com.byazt.odn.eb.3
            @Override // com.byazt.odn.st
            public void st() {
                if (eb.this.sl() != null) {
                    eb.this.sl().st();
                }
            }
        });
    }

    public void ix(long j, long j2, String str, String str2) {
        if (ax() != null) {
            ax().st(j, j2, str, str2);
        }
    }

    @Override // com.byazt.odn.l, com.byazt.esl.l
    public void iy() {
        if (((l) this).lg != null) {
            ((l) this).lg.apply(com.byazt.kz.k.st().st(8148).st(Void.class).ix());
        }
    }

    public void kr() {
        if (q() != null) {
            q().st();
        }
    }

    public void l(long j, long j2, String str, String str2) {
        if (ax() != null) {
            ax().ix(j, j2, str, str2);
        }
    }

    @Override // com.byazt.esl.l
    public View lg() {
        if (((l) this).lg == null) {
            return super.lg();
        }
        Object apply = ((l) this).lg.apply(com.byazt.kz.k.st().st(6081).st(View.class).ix());
        if (apply instanceof View) {
            return (View) apply;
        }
        return null;
    }

    @Override // com.byazt.esl.l
    public View m() {
        if (((l) this).lg == null) {
            return super.m();
        }
        Object apply = ((l) this).lg.apply(com.byazt.kz.k.st().st(6164).st(View.class).ix());
        if (apply instanceof View) {
            return (View) apply;
        }
        return null;
    }

    @Override // com.byazt.esl.l
    public String mi() {
        if (((l) this).lg == null) {
            return super.mi();
        }
        Object apply = ((l) this).lg.apply(com.byazt.kz.k.st().st(8228).st(String.class).ix());
        if (apply instanceof String) {
            return apply.toString();
        }
        return null;
    }

    public void oe() {
        if (t() != null) {
            t().k();
        }
    }

    public void ps() {
        if (t() != null) {
            t().l();
        }
    }

    @Override // com.byazt.odn.l, com.byazt.esl.l
    public Integer re() {
        if (((l) this).lg != null) {
            Integer st = com.byazt.lf.st.st(((l) this).lg.apply(com.byazt.kz.k.st().st(8121).st(Object.class).st(20068, 1).ix()));
            if (st != null) {
                return st;
            }
        }
        return 1;
    }

    public void rr() {
        if (ax() != null) {
            ax().st();
        }
    }

    @Override // com.byazt.esl.l
    public com.byazt.uj.mi st(Activity activity) {
        if (((l) this).lg == null) {
            return null;
        }
        Object apply = ((l) this).lg.apply(com.byazt.kz.k.st().st(6072).st(Function.class).st(20033, activity).ix());
        if (!(apply instanceof Function)) {
            return null;
        }
        final com.byazt.nk.re reVar = new com.byazt.nk.re((Function) apply);
        return new com.byazt.uj.mi() { // from class: com.byazt.odn.eb.1
            @Override // com.byazt.uj.mi
            public void ix() {
            }

            @Override // com.byazt.uj.mi
            public boolean l() {
                return false;
            }

            @Override // com.byazt.uj.mi
            public void st(String str) {
            }

            @Override // com.byazt.uj.mi
            public void st() {
                reVar.st();
            }

            @Override // com.byazt.uj.mi
            public void st(com.byazt.pz.st stVar) {
                reVar.st(new com.byazt.ngh.ix(stVar));
            }
        };
    }

    public void yj() {
        st(new st() { // from class: com.byazt.odn.eb.2
            @Override // com.byazt.odn.st
            public void st() {
                if (eb.this.sl() != null) {
                    eb.this.sl().st(null);
                }
            }
        });
    }

    @Override // com.byazt.odn.l
    public void st(boolean z, double d, int i, Map<String, Object> map) {
        super.st(z, d, i, map);
        if (((l) this).lg != null) {
            ((l) this).lg.apply(com.byazt.kz.k.st().st(8225).st(Void.class).st(8406, Boolean.valueOf(z)).st(8407, Double.valueOf(d)).st(8408, Integer.valueOf(i)).st(8075, map).ix());
        }
    }

    @Override // com.byazt.odn.dm
    public void st(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.byazt.tuv.m mVar) {
        if (((l) this).lg != null) {
            ((l) this).lg.apply(com.byazt.kz.k.st().st(8159).st(Void.class).st(20033, activity).st(8067, viewGroup).st(8068, list).st(8069, list2).st(8070, list3).st(8071, com.byazt.tuv.m.st(mVar)).ix());
        }
    }

    public void st(View view, String str, int i) {
        if (sl() instanceof com.byazt.tuv.re) {
            try {
                ((com.byazt.tuv.re) sl()).st(view, str, i);
            } catch (Exception e) {
                ax.st(e);
            }
        }
    }

    public void st(float f, float f2) {
        if (sl() instanceof com.byazt.tuv.re) {
            try {
                ((com.byazt.tuv.re) sl()).st(f, f2);
            } catch (Exception e) {
                ax.st(e);
            }
        }
    }

    public void st(com.byazt.iz.st stVar) {
        if (t() != null) {
            t().st(new com.byazt.rc.st(49012, com.byazt.rc.st.st(49012), stVar == null ? -1 : stVar.st(), stVar == null ? "" : stVar.ix()));
        }
    }

    public void st(long j, long j2) {
        if (t() != null) {
            t().st(j, j2);
        }
    }

    public void st(long j, long j2, String str, String str2) {
        if (ax() != null) {
            ax().st(j, j2, -1, 1, str, str2);
        }
    }

    public void st(long j, String str, String str2) {
        if (ax() != null) {
            ax().st(j, str, str2);
        }
    }

    public void st(String str, String str2) {
        if (ax() != null) {
            ax().st(str, str2);
        }
    }

    public void st(int i, String str) {
        com.byazt.mn.ix ixVar = ((l) this).dm;
        if (ixVar != null) {
            ixVar.st(this, str);
        }
        if (q() != null) {
            q().st(i, str, false);
        }
    }
}
