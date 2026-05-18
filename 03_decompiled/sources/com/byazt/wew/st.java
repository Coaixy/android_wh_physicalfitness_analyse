package com.byazt.wew;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.ag.dm;
import com.byazt.ag.eb;
import com.byazt.ag.lg;
import com.byazt.ag.mi;
import com.byazt.ag.re;
import com.byazt.np.m;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1922, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements Function<SparseArray<Object>, Object> {
    public com.byazt.rq.ix eb;
    public int ix;
    public Function<SparseArray<Object>, Object> k;
    public int l;
    public m mi;
    public com.byazt.wf.ix re;
    public l st;

    public st(com.byazt.wf.ix ixVar, com.byazt.rq.ix ixVar2, l lVar) {
        this.ix = ixVar.f();
        this.re = ixVar;
        this.l = ixVar2.ek();
        this.eb = ixVar2;
        this.st = lVar;
        this.mi = ixVar2.dm();
    }

    public String st(Context context, String str, Object obj) {
        if (this.k != null) {
            Object apply = this.k.apply(com.byazt.kz.k.st().st(8139).st(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context).st(AVMDLDataLoader.KeyIsLiveCacheThresholdP2pToHttp, str).st(8044, obj).st(String.class).ix());
            if (apply instanceof String) {
                return apply.toString();
            }
        }
        return null;
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        Class cls = (Class) ix.objectValue(-99999985, Class.class);
        if (intValue == 8108) {
            this.st.st(new com.byazt.rc.st(ix.intValue(8014), ix.stringValue(8015)));
        } else if (intValue == 8112) {
            Function function = (Function) ix.objectValue(8303, Function.class);
            int intValue2 = ix.intValue(8014);
            String stringValue = ix.stringValue(8015);
            ArrayList arrayList = new ArrayList(1);
            if (function instanceof com.byazt.esl.l) {
                arrayList.add((com.byazt.esl.l) function);
            } else if (function instanceof Function) {
                Object apply = function.apply(com.byazt.kz.k.st().st(-99999977).ix());
                if (apply instanceof com.byazt.esl.l) {
                    arrayList.add((com.byazt.esl.l) apply);
                }
            }
            this.st.st(arrayList, new com.byazt.rc.st(intValue2, stringValue));
        } else if (intValue == 8107) {
            List list = (List) ix.objectValue(8303, List.class);
            ArrayList arrayList2 = new ArrayList();
            if (list != null && !list.isEmpty()) {
                for (Object obj : list) {
                    if (obj instanceof com.byazt.esl.l) {
                        arrayList2.add((com.byazt.esl.l) obj);
                    } else if (obj instanceof Function) {
                        Object apply2 = ((Function) obj).apply(com.byazt.kz.k.st().st(-99999977).ix());
                        if (apply2 instanceof com.byazt.esl.l) {
                            arrayList2.add((com.byazt.esl.l) apply2);
                        }
                    }
                }
            }
            this.st.st(arrayList2);
        } else {
            if (intValue == 8127) {
                return st();
            }
            if (intValue == 8110) {
                return Boolean.valueOf(this.eb.st());
            }
            if (intValue == 8136) {
                return Boolean.valueOf(this.eb.p());
            }
            if (intValue == 8141) {
                return Boolean.valueOf(this.eb.x());
            }
            if (intValue == 8137) {
                return this.eb.c();
            }
            if (intValue == 8226) {
                return Integer.valueOf(this.eb.q());
            }
            if (intValue == 8138) {
                this.k = (Function) ix.objectValue(8043, Function.class);
            } else if (intValue == 8210) {
                return Boolean.valueOf(this.st.st());
            }
        }
        return com.byazt.fuv.st.st(cls);
    }

    private com.byazt.esl.l st() {
        switch (this.ix) {
            case 1:
                return new com.byazt.ag.l(this.eb);
            case 2:
                return new re(this.eb);
            case 3:
                return new lg(this.eb);
            case 4:
            case 6:
            default:
                return null;
            case 5:
                int i = this.l;
                if (i == 4) {
                    return new mi(this.eb, this.st);
                }
                if (i == 3) {
                    return new com.byazt.ag.l(this.eb);
                }
                if (i == 5) {
                    return new mi(this.eb, this.st);
                }
                return new mi(this.eb, this.st);
            case 7:
                int i2 = this.l;
                if (i2 == 6) {
                    return new dm(this.eb);
                }
                if (i2 == 7) {
                    return new eb(this.eb);
                }
                if (i2 == 8) {
                    return new re(this.eb);
                }
                return new dm(this.eb);
            case 8:
                return new eb(this.eb);
            case 9:
                return new mi(this.eb, this.st);
            case 10:
                int i3 = this.l;
                if (i3 == 1) {
                    return new re(this.eb);
                }
                if (i3 == 2) {
                    return new eb(this.eb);
                }
                return null;
        }
    }
}
