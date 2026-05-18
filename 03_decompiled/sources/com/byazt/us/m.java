package com.byazt.us;

import android.util.SparseArray;
import com.byazt.us.lg;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 176, 104})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m implements lg.st, Function {
    public lg.st ix;
    public Function st;

    public m(lg.st stVar) {
        this.ix = stVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                Object obj2 = sparseArray.get(1);
                if (obj2 != null) {
                    obj2 = new v((Function) obj2);
                }
                this.ix.onCompletion((lg) obj2);
                break;
            case 2:
                Object obj3 = sparseArray.get(1);
                Object obj4 = sparseArray.get(2);
                if (obj3 != null) {
                    obj3 = new v((Function) obj3);
                }
                this.ix.onRenderStart((lg) obj3, ((Long) obj4).longValue());
                break;
            case 3:
                Object obj5 = sparseArray.get(1);
                if (obj5 != null) {
                    obj5 = new v((Function) obj5);
                }
                this.ix.onPrepared((lg) obj5);
                break;
            case 4:
                Object obj6 = sparseArray.get(1);
                Object obj7 = sparseArray.get(2);
                if (obj6 != null) {
                    obj6 = new v((Function) obj6);
                }
                if (obj7 != null) {
                    obj7 = new re((Function) obj7);
                }
                this.ix.onError((lg) obj6, (eb) obj7);
                break;
            case 5:
                Object obj8 = sparseArray.get(1);
                Object obj9 = sparseArray.get(2);
                if (obj8 != null) {
                    obj8 = new v((Function) obj8);
                }
                this.ix.onSeekCompletion((lg) obj8, ((Boolean) obj9).booleanValue());
                break;
            case 6:
                Object obj10 = sparseArray.get(1);
                if (obj10 != null) {
                    obj10 = new v((Function) obj10);
                }
                this.ix.onRelease((lg) obj10);
                break;
            case 7:
                Object obj11 = sparseArray.get(1);
                Object obj12 = sparseArray.get(2);
                Object obj13 = sparseArray.get(3);
                if (obj11 != null) {
                    obj11 = new v((Function) obj11);
                }
                this.ix.onVideoSizeChanged((lg) obj11, ((Integer) obj12).intValue(), ((Integer) obj13).intValue());
                break;
            case 8:
                Object obj14 = sparseArray.get(1);
                Object obj15 = sparseArray.get(2);
                Object obj16 = sparseArray.get(3);
                Object obj17 = sparseArray.get(4);
                if (obj14 != null) {
                    obj14 = new v((Function) obj14);
                }
                this.ix.onBufferStart((lg) obj14, ((Integer) obj15).intValue(), ((Integer) obj16).intValue(), ((Integer) obj17).intValue());
                break;
            case 9:
                Object obj18 = sparseArray.get(1);
                Object obj19 = sparseArray.get(2);
                if (obj18 != null) {
                    obj18 = new v((Function) obj18);
                }
                this.ix.onBufferEnd((lg) obj18, ((Integer) obj19).intValue());
                break;
            case 10:
                Object obj20 = sparseArray.get(1);
                Object obj21 = sparseArray.get(2);
                if (obj20 != null) {
                    obj20 = new v((Function) obj20);
                }
                this.ix.onBufferingUpdate((lg) obj20, ((Integer) obj21).intValue());
                break;
            case 11:
                Object obj22 = sparseArray.get(1);
                Object obj23 = sparseArray.get(2);
                Object obj24 = sparseArray.get(3);
                if (obj22 != null) {
                    obj22 = new v((Function) obj22);
                }
                this.ix.onPlayPositionUpdate((lg) obj22, ((Long) obj23).longValue(), ((Long) obj24).longValue());
                break;
            case 12:
                Object obj25 = sparseArray.get(1);
                Object obj26 = sparseArray.get(2);
                Object obj27 = sparseArray.get(3);
                if (obj25 != null) {
                    obj25 = new v((Function) obj25);
                }
                this.ix.onMonitorLog((lg) obj25, (JSONObject) obj26, (String) obj27);
                break;
            case 13:
                Object obj28 = sparseArray.get(1);
                if (obj28 != null) {
                    obj28 = new v((Function) obj28);
                }
                this.ix.onPause((lg) obj28);
                break;
            case 14:
                Object obj29 = sparseArray.get(1);
                if (obj29 != null) {
                    obj29 = new v((Function) obj29);
                }
                this.ix.onResume((lg) obj29);
                break;
        }
        return null;
    }

    @Override // com.byazt.us.lg.st
    public void onBufferEnd(lg lgVar, int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        if (lgVar != null) {
            lgVar = new v(lgVar);
        }
        sparseArray.put(1, lgVar);
        sparseArray.put(2, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg.st
    public void onBufferStart(lg lgVar, int i, int i2, int i3) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        if (lgVar != null) {
            lgVar = new v(lgVar);
        }
        sparseArray.put(1, lgVar);
        sparseArray.put(2, Integer.valueOf(i));
        sparseArray.put(3, Integer.valueOf(i2));
        sparseArray.put(4, Integer.valueOf(i3));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg.st
    public void onBufferingUpdate(lg lgVar, int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        if (lgVar != null) {
            lgVar = new v(lgVar);
        }
        sparseArray.put(1, lgVar);
        sparseArray.put(2, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg.st
    public void onCompletion(lg lgVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        if (lgVar != null) {
            lgVar = new v(lgVar);
        }
        sparseArray.put(1, lgVar);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg.st
    public void onError(lg lgVar, eb ebVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        if (lgVar != null) {
            lgVar = new v(lgVar);
        }
        sparseArray.put(1, lgVar);
        if (ebVar != null) {
            ebVar = new re(ebVar);
        }
        sparseArray.put(2, ebVar);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg.st
    public void onMonitorLog(lg lgVar, JSONObject jSONObject, String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        if (lgVar != null) {
            lgVar = new v(lgVar);
        }
        sparseArray.put(1, lgVar);
        sparseArray.put(2, jSONObject);
        sparseArray.put(3, str);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg.st
    public void onPause(lg lgVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        if (lgVar != null) {
            lgVar = new v(lgVar);
        }
        sparseArray.put(1, lgVar);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg.st
    public void onPlayPositionUpdate(lg lgVar, long j, long j2) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        if (lgVar != null) {
            lgVar = new v(lgVar);
        }
        sparseArray.put(1, lgVar);
        sparseArray.put(2, Long.valueOf(j));
        sparseArray.put(4, Long.valueOf(j2));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg.st
    public void onPrepared(lg lgVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        if (lgVar != null) {
            lgVar = new v(lgVar);
        }
        sparseArray.put(1, lgVar);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg.st
    public void onRelease(lg lgVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        if (lgVar != null) {
            lgVar = new v(lgVar);
        }
        sparseArray.put(1, lgVar);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg.st
    public void onRenderStart(lg lgVar, long j) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        if (lgVar != null) {
            lgVar = new v(lgVar);
        }
        sparseArray.put(1, lgVar);
        sparseArray.put(2, Long.valueOf(j));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg.st
    public void onResume(lg lgVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 14);
        if (lgVar != null) {
            lgVar = new v(lgVar);
        }
        sparseArray.put(1, lgVar);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg.st
    public void onSeekCompletion(lg lgVar, boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        if (lgVar != null) {
            lgVar = new v(lgVar);
        }
        sparseArray.put(1, lgVar);
        sparseArray.put(2, Boolean.valueOf(z));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg.st
    public void onVideoSizeChanged(lg lgVar, int i, int i2) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        if (lgVar != null) {
            lgVar = new v(lgVar);
        }
        sparseArray.put(1, lgVar);
        sparseArray.put(2, Integer.valueOf(i));
        sparseArray.put(3, Integer.valueOf(i2));
        this.st.apply(sparseArray);
    }

    public m(Function function) {
        this.st = function;
    }
}
