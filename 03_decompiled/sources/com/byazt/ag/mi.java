package com.byazt.ag;

import android.app.Activity;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.byazt.hd.i;
import com.byazt.tuv.m;
import com.byazt.uj.sl;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.umeng.analytics.pro.q;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1682, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi extends k {
    public com.byazt.pz.st m;
    public com.byazt.wew.l v;

    public mi(com.byazt.rq.st stVar, com.byazt.wew.l lVar) {
        super(stVar);
        this.v = lVar;
    }

    private void ix(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, m mVar, List<View> list4) {
        if (((k) this).dm != null) {
            ((k) this).dm.apply(com.byazt.kz.k.st().st(8159).st(Void.class).st(20033, activity).st(8067, viewGroup).st(8068, list).st(8069, list2).st(8070, list3).st(8071, m.st(mVar)).st(8053, list4).ix());
        }
    }

    @Override // com.byazt.esl.l
    public com.byazt.tuv.eb dm() {
        if (((k) this).dm == null) {
            return null;
        }
        Object apply = ((k) this).dm.apply(com.byazt.kz.k.st().st(8320).st(Function.class).ix());
        if (apply instanceof Function) {
            return com.byazt.jv.st.st((Function) apply);
        }
        return null;
    }

    @Override // com.byazt.esl.l
    public String fq() {
        if (((k) this).dm == null) {
            return super.fq();
        }
        Object apply = ((k) this).dm.apply(com.byazt.kz.k.st().st(8147).st(String.class).ix());
        if (apply instanceof String) {
            return apply.toString();
        }
        return null;
    }

    @Override // com.byazt.esl.l
    public boolean g() {
        try {
            if (((k) this).dm != null) {
                Object apply = ((k) this).dm.apply(com.byazt.kz.k.st().st(8135).st(Boolean.class).ix());
                if (apply instanceof Boolean) {
                    return ((Boolean) apply).booleanValue();
                }
                return false;
            }
        } catch (Exception unused) {
        }
        return super.g();
    }

    @Override // com.byazt.esl.l
    public int hb() {
        if (((k) this).dm == null) {
            return super.hb();
        }
        Object apply = ((k) this).dm.apply(com.byazt.kz.k.st().st(8161).st(Integer.class).ix());
        if (apply instanceof Integer) {
            return ((Integer) apply).intValue();
        }
        return 0;
    }

    @Override // com.byazt.esl.l
    public sl jm() {
        if (((k) this).dm != null) {
            Object apply = ((k) this).dm.apply(com.byazt.kz.k.st().st(8269).st(Map.class).ix());
            if (apply instanceof Map) {
                Map map = (Map) apply;
                Object obj = map.get("imgUrl");
                final Object obj2 = map.get("width");
                final Object obj3 = map.get("height");
                final Object obj4 = map.get("valid");
                final Object obj5 = map.get("duration");
                if (obj instanceof String) {
                    final String str = (String) obj;
                    if (!TextUtils.isEmpty(str)) {
                        return new sl() { // from class: com.byazt.ag.mi.1
                            @Override // com.byazt.uj.sl
                            public boolean eb() {
                                Object obj6 = obj4;
                                return (obj6 instanceof Boolean) && ((Boolean) obj6).booleanValue();
                            }

                            @Override // com.byazt.uj.sl
                            public int ix() {
                                Object obj6 = obj2;
                                if (obj6 instanceof Integer) {
                                    return ((Integer) obj6).intValue();
                                }
                                return 0;
                            }

                            @Override // com.byazt.uj.sl
                            public double k() {
                                Object obj6 = obj5;
                                if (obj6 instanceof Double) {
                                    return ((Double) obj6).doubleValue();
                                }
                                return 0.0d;
                            }

                            @Override // com.byazt.uj.sl
                            public String l() {
                                return str;
                            }

                            @Override // com.byazt.uj.sl
                            public int st() {
                                Object obj6 = obj3;
                                if (obj6 instanceof Integer) {
                                    return ((Integer) obj6).intValue();
                                }
                                return 0;
                            }
                        };
                    }
                }
            }
        }
        return super.jm();
    }

    @Override // com.byazt.esl.l
    public int k() {
        if (((k) this).dm == null) {
            return super.k();
        }
        Object apply = ((k) this).dm.apply(com.byazt.kz.k.st().st(q.a.r).st(Integer.class).ix());
        if (apply instanceof Integer) {
            return ((Integer) apply).intValue();
        }
        return 0;
    }

    @Override // com.byazt.esl.l
    public void l() {
        if (((k) this).dm != null) {
            ((k) this).dm.apply(com.byazt.kz.k.st().st(6093).st(Void.class).ix());
        }
    }

    @Override // com.byazt.esl.l
    public View lg() {
        if (((k) this).dm == null) {
            return super.lg();
        }
        Object apply = ((k) this).dm.apply(com.byazt.kz.k.st().st(6081).st(View.class).ix());
        if (apply instanceof View) {
            return (View) apply;
        }
        return null;
    }

    @Override // com.byazt.esl.l
    public View m() {
        if (((k) this).dm == null) {
            return super.m();
        }
        Object apply = ((k) this).dm.apply(com.byazt.kz.k.st().st(6164).st(View.class).ix());
        if (apply instanceof View) {
            return (View) apply;
        }
        return null;
    }

    @Override // com.byazt.esl.l
    public String mi() {
        if (((k) this).dm == null) {
            return super.mi();
        }
        Object apply = ((k) this).dm.apply(com.byazt.kz.k.st().st(8163).st(String.class).ix());
        return apply instanceof String ? apply.toString() : "";
    }

    @Override // com.byazt.esl.l
    public int nx() {
        if (((k) this).dm == null) {
            return super.hb();
        }
        Object apply = ((k) this).dm.apply(com.byazt.kz.k.st().st(8162).st(Integer.class).ix());
        if (apply instanceof Integer) {
            return ((Integer) apply).intValue();
        }
        return 0;
    }

    @Override // com.byazt.esl.l
    public double r() {
        if (((k) this).dm == null) {
            return super.r();
        }
        Object apply = ((k) this).dm.apply(com.byazt.kz.k.st().st(8268).st(Double.class).ix());
        if (apply instanceof Double) {
            return ((Double) apply).doubleValue();
        }
        return 0.0d;
    }

    @Override // com.byazt.esl.l
    public Integer re() {
        return k.st(((k) this).dm);
    }

    @Override // com.byazt.ag.k
    public <T> T st(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        com.byazt.lfw.st stVar;
        com.byazt.lfw.st stVar2;
        if (i == 8130) {
            if (h() == 5) {
                if (tp() == 5) {
                    com.byazt.lfw.st stVar3 = this.re;
                    if (stVar3 != null) {
                        stVar3.st(null);
                    }
                } else {
                    com.byazt.tuv.ix ixVar = this.st;
                    if (ixVar != null) {
                        ixVar.st(null);
                    }
                }
            } else if (h() == 9 && (stVar2 = this.re) != null) {
                stVar2.st(null);
            }
        } else if (i == 8113) {
            if (h() == 5) {
                if (tp() == 5) {
                    com.byazt.lfw.st stVar4 = this.re;
                    if (stVar4 != null) {
                        stVar4.st();
                    }
                } else {
                    com.byazt.tuv.ix ixVar2 = this.st;
                    if (ixVar2 != null) {
                        ixVar2.st();
                    }
                }
            } else if (h() == 9 && (stVar = this.re) != null) {
                stVar.st();
            }
        } else if (i == 8131) {
            if (this.v != null) {
                this.v.st(this, pluginValueSet.stringValue(8036));
            }
        } else if (i == 8132) {
            com.byazt.rq.st stVar5 = ((k) this).lg;
            if (stVar5 != null) {
                com.byazt.wq.st.st(stVar5.ix());
            }
            if (this.m != null) {
                this.m.st(pluginValueSet.intValue(8038), pluginValueSet.stringValue(8039), false);
            }
        } else if (i == 8133) {
            float floatValue = pluginValueSet.floatValue(8040);
            float floatValue2 = pluginValueSet.floatValue(8041);
            if (h() == 5) {
                if (tp() == 5) {
                    com.byazt.lfw.st stVar6 = this.re;
                    if (stVar6 instanceof com.byazt.lfw.k) {
                        ((com.byazt.lfw.k) stVar6).st(floatValue, floatValue2);
                    }
                } else {
                    com.byazt.tuv.ix ixVar3 = this.st;
                    if (ixVar3 instanceof com.byazt.tuv.re) {
                        ((com.byazt.tuv.re) ixVar3).st(floatValue, floatValue2);
                    }
                }
            } else if (h() == 9) {
                com.byazt.lfw.st stVar7 = this.re;
                if (stVar7 instanceof com.byazt.lfw.k) {
                    ((com.byazt.lfw.k) stVar7).st(floatValue, floatValue2);
                }
            }
        } else if (i == 8134) {
            int intValue = pluginValueSet.intValue(8014);
            String stringValue = pluginValueSet.stringValue(8015);
            View view = (View) pluginValueSet.objectValue(8042, View.class);
            if (h() == 5) {
                if (tp() == 5) {
                    com.byazt.lfw.st stVar8 = this.re;
                    if (stVar8 instanceof com.byazt.lfw.k) {
                        ((com.byazt.lfw.k) stVar8).st(view, stringValue, intValue);
                    }
                } else {
                    com.byazt.tuv.ix ixVar4 = this.st;
                    if (ixVar4 instanceof com.byazt.tuv.re) {
                        ((com.byazt.tuv.re) ixVar4).st(view, stringValue, intValue);
                    }
                }
            } else if (h() == 9) {
                com.byazt.lfw.st stVar9 = this.re;
                if (stVar9 instanceof com.byazt.lfw.k) {
                    ((com.byazt.lfw.k) stVar9).st(view, stringValue, intValue);
                }
            }
        } else if (i == 8140) {
            String stringValue2 = pluginValueSet.stringValue(8045);
            String stringValue3 = pluginValueSet.stringValue(8046);
            int intValue2 = pluginValueSet.intValue(8047);
            String stringValue4 = pluginValueSet.stringValue(8048);
            String stringValue5 = pluginValueSet.stringValue(8049);
            String stringValue6 = pluginValueSet.stringValue(8050);
            int intValue3 = pluginValueSet.intValue(8051);
            int intValue4 = pluginValueSet.intValue(8052);
            List<String> list = (List) pluginValueSet.objectValue(8053, List.class);
            String stringValue7 = pluginValueSet.stringValue(8054);
            boolean booleanValue = pluginValueSet.booleanValue(8055);
            String stringValue8 = pluginValueSet.stringValue(8056);
            String stringValue9 = pluginValueSet.stringValue(8057);
            Object objectValue = pluginValueSet.objectValue(8036, Object.class);
            String stringValue10 = pluginValueSet.stringValue(8058);
            double doubleValue = pluginValueSet.doubleValue(8016);
            boolean booleanValue2 = pluginValueSet.booleanValue(8033);
            int intValue5 = pluginValueSet.intValue(8060);
            String stringValue11 = pluginValueSet.stringValue(8061);
            String stringValue12 = pluginValueSet.stringValue(8061);
            long longValue = pluginValueSet.longValue(8078);
            String stringValue13 = pluginValueSet.stringValue(8079);
            Map<String, String> map = (Map) pluginValueSet.objectValue(8427, Map.class);
            String stringValue14 = pluginValueSet.stringValue(8080);
            String stringValue15 = pluginValueSet.stringValue(8081);
            double doubleValue2 = pluginValueSet.doubleValue(8082);
            int intValue6 = pluginValueSet.intValue(8059);
            String stringValue16 = pluginValueSet.stringValue(8551);
            String stringValue17 = pluginValueSet.stringValue(8559);
            int intValue7 = pluginValueSet.intValue(8553);
            wy(stringValue2);
            mp(stringValue3);
            g(intValue2);
            gi(stringValue4);
            y(stringValue5);
            qj(stringValue6);
            q(intValue3);
            f(intValue4);
            st(list);
            ab(stringValue7);
            dm(booleanValue);
            i(stringValue8);
            p(stringValue9);
            if (TextUtils.equals(px(), "baidu")) {
                st(MediationConstant.BAIDU_DISLIKE_INFO, objectValue);
            }
            ax(stringValue10);
            st(doubleValue);
            mi(booleanValue2);
            v(intValue5);
            z(stringValue11);
            jf(stringValue12);
            ix(longValue);
            x(stringValue13);
            eb(map);
            c(stringValue14);
            dw(stringValue15);
            k(doubleValue2);
            sl(intValue6);
            sl(stringValue16);
            m(stringValue17);
            ix(intValue7);
        } else {
            if (i == 8143) {
                return (T) Double.valueOf(w());
            }
            if (i == 8145) {
                com.byazt.tuv.dm dmVar = this.ix;
                if (dmVar != null) {
                    dmVar.ix();
                }
            } else if (i == 8146) {
                com.byazt.tuv.dm dmVar2 = this.ix;
                if (dmVar2 != null) {
                    dmVar2.l();
                }
            } else if (i == 8118) {
                com.byazt.tuv.dm dmVar3 = this.ix;
                if (dmVar3 != null) {
                    dmVar3.eb();
                }
            } else if (i == 8117) {
                int intValue8 = pluginValueSet.intValue(8014);
                String stringValue18 = pluginValueSet.stringValue(8015);
                com.byazt.tuv.dm dmVar4 = this.ix;
                if (dmVar4 != null) {
                    dmVar4.st(new com.byazt.rc.st(intValue8, stringValue18));
                }
            } else if (i == 8150) {
                com.byazt.tuv.dm dmVar5 = this.ix;
                if (dmVar5 != null) {
                    dmVar5.k();
                }
            } else if (i == 1025) {
                if (this.ix != null) {
                    this.ix.st(pluginValueSet.longValue(8072), pluginValueSet.longValue(8073));
                }
            } else if (i == 8152) {
                com.byazt.bru.ix ixVar5 = this.l;
                if (ixVar5 != null) {
                    ixVar5.st();
                }
            } else if (i == 8153) {
                com.byazt.bru.ix ixVar6 = this.l;
                if (ixVar6 != null) {
                    ixVar6.ix();
                }
            } else if (i == 8187) {
                if (this.l != null) {
                    this.l.st(pluginValueSet.longValue(8062), pluginValueSet.longValue(8063), pluginValueSet.intValue(8064), pluginValueSet.intValue(8065), "", "");
                }
            } else if (i == 8155) {
                if (this.l != null) {
                    this.l.st(pluginValueSet.longValue(8062), pluginValueSet.stringValue(8066), pluginValueSet.stringValue(8056));
                }
            } else if (i == 8156) {
                if (this.l != null) {
                    this.l.st(pluginValueSet.stringValue(8066), pluginValueSet.stringValue(8056));
                }
            } else if (i == 8157) {
                if (this.l != null) {
                    this.l.ix(pluginValueSet.longValue(8062), pluginValueSet.longValue(8063), pluginValueSet.stringValue(8066), pluginValueSet.stringValue(8056));
                }
            } else if (i == 8158) {
                if (this.l != null) {
                    this.l.st(pluginValueSet.longValue(8062), pluginValueSet.longValue(8063), pluginValueSet.stringValue(8066), pluginValueSet.stringValue(8056));
                }
            } else {
                if (i == 8160) {
                    return (T) Boolean.valueOf(vr());
                }
                if (i == 6069) {
                    return (T) Integer.valueOf(n());
                }
                if (i == 8185) {
                    com.byazt.pz.st stVar10 = this.m;
                    if (stVar10 != null) {
                        stVar10.st();
                    }
                } else if (i == 8184) {
                    com.byazt.pz.st stVar11 = this.m;
                    if (stVar11 != null) {
                        stVar11.ix();
                    }
                } else {
                    if (i == 8196) {
                        return (T) Boolean.valueOf(o());
                    }
                    if (i == 8197) {
                        com.byazt.bru.eb ebVar = this.k;
                        if (ebVar != null) {
                            ebVar.st();
                        }
                    } else if (i == 8227) {
                        if (pluginValueSet != null) {
                            k((Map<String, Object>) pluginValueSet.objectValue(8075, Map.class));
                        }
                    } else if (i == 6107 && this.eb != null) {
                        this.eb.st(pluginValueSet.intValue(20055));
                    }
                }
            }
        }
        return (T) com.byazt.fuv.st.st(cls);
    }

    @Override // com.byazt.esl.l
    public Bitmap us() {
        if (TextUtils.equals(ds(), MediationConstant.ADN_GDT)) {
            return i.k(com.byazt.cm.ix.getContext(), "tt_adapter_gdt_logo");
        }
        if (TextUtils.equals(ds(), MediationConstant.ADN_KS) && com.byazt.tcp.eb.st(MediationConstant.ADN_KS)) {
            return i.k(com.byazt.cm.ix.getContext(), "tt_adapter_ks_logo");
        }
        if (TextUtils.equals(ds(), "baidu") && com.byazt.tcp.eb.st("baidu")) {
            return i.k(com.byazt.cm.ix.getContext(), "tt_adapter_baidu_logo");
        }
        if (((k) this).dm == null) {
            return super.us();
        }
        Object apply = ((k) this).dm.apply(com.byazt.kz.k.st().st(8267).st(Bitmap.class).ix());
        if (apply instanceof Bitmap) {
            return (Bitmap) apply;
        }
        return null;
    }

    @Override // com.byazt.esl.l
    public void v() {
        super.v();
        if (((k) this).dm != null) {
            ((k) this).dm.apply(com.byazt.kz.k.st().st(6083).st(Void.class).ix());
        }
    }

    @Override // com.byazt.esl.l
    public void ix() {
        if (((k) this).dm != null) {
            ((k) this).dm.apply(com.byazt.kz.k.st().st(8192).st(Void.class).ix());
        }
    }

    @Override // com.byazt.esl.l
    public void st(Activity activity, com.byazt.pz.st stVar) {
        this.m = stVar;
        if (((k) this).dm != null) {
            ((k) this).dm.apply(com.byazt.kz.k.st().st(6085).st(Void.class).st(20033, activity).ix());
        }
    }

    @Override // com.byazt.esl.l
    public void st(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, m mVar, List<View> list4) {
        super.st(activity, viewGroup, list, list2, list3, mVar, list4);
        ix(activity, viewGroup, list, list2, list3, mVar, list4);
    }

    @Override // com.byazt.esl.l
    public void st() {
        if (((k) this).dm != null) {
            ((k) this).dm.apply(com.byazt.kz.k.st().st(8191).st(Void.class).ix());
        }
    }
}
