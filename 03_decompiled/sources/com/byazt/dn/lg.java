package com.byazt.dn;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.byazt.dm.st;
import com.byazt.dn.re;
import com.byazt.mjh.ix;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.openalliance.ad.constant.ai;
import com.huawei.openalliance.ad.constant.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_PREFER_NEAREST_SAMPLE, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg implements v {
    public boolean dm;
    public ax eb;
    public Map<String, List<com.byazt.mjh.ix>> ix;
    public com.byazt.pvb.re k;
    public com.byazt.lr.l l;
    public boolean lg;
    public boolean m;
    public com.byazt.lib.st mi;
    public t re;
    public st st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_PREFER_NEAREST_SAMPLE, ai.s})
    public static class st {
        public Map<String, com.byazt.mjh.ix> ix;
        public Map<String, List<com.byazt.mjh.ix>> st;

        public st(Map<String, List<com.byazt.mjh.ix>> map, Map<String, com.byazt.mjh.ix> map2) {
            this.st = map;
            this.ix = map2;
        }
    }

    public lg(com.byazt.lr.l lVar, st stVar) {
        this.l = lVar;
        this.st = stVar;
        if (stVar != null) {
            this.ix = stVar.st;
        }
        if (lVar != null && lVar.ja() && this.mi == null) {
            this.mi = new com.byazt.lib.st();
        }
    }

    public void eb() {
        List<com.byazt.mjh.ix> st2 = st("animateState");
        if (st2 == null || st2.isEmpty()) {
            return;
        }
        for (com.byazt.mjh.ix ixVar : st2) {
            if (ixVar != null) {
                ixVar.st(this);
                ixVar.st(new Object[0]);
            }
        }
    }

    public void ix() {
        List<com.byazt.mjh.ix> st2 = st("shake");
        if (st2 == null || st2.isEmpty()) {
            return;
        }
        for (com.byazt.mjh.ix ixVar : st2) {
            if (ixVar != null) {
                ixVar.st(this);
                ixVar.st(new Object[0]);
            }
        }
    }

    public void k() {
        List<com.byazt.mjh.ix> value;
        st stVar = this.st;
        if (stVar == null) {
            return;
        }
        for (Map.Entry<String, List<com.byazt.mjh.ix>> entry : stVar.st.entrySet()) {
            if (entry != null && (value = entry.getValue()) != null && !value.isEmpty()) {
                for (com.byazt.mjh.ix ixVar : value) {
                    if (ixVar instanceof com.byazt.mjh.l) {
                        ixVar.st(this);
                        ixVar.st(new Object[0]);
                    }
                }
            }
        }
    }

    public void l() {
        List<com.byazt.mjh.ix> st2 = st(x.cB);
        if (st2 == null || st2.isEmpty()) {
            return;
        }
        for (com.byazt.mjh.ix ixVar : st2) {
            if (ixVar != null) {
                ixVar.st(this);
                ixVar.st(new Object[0]);
            }
        }
    }

    public void re() {
        List<com.byazt.mjh.ix> st2 = st("timer");
        if (st2 == null || st2.isEmpty()) {
            return;
        }
        for (com.byazt.mjh.ix ixVar : st2) {
            if (ixVar != null) {
                ixVar.st(this);
                ixVar.st(new Object[0]);
            }
        }
    }

    public void st(com.byazt.pvb.re reVar) {
        this.k = reVar;
    }

    public void st(ax axVar) {
        this.eb = axVar;
    }

    public void st(t tVar) {
        this.re = tVar;
    }

    public t st() {
        return this.re;
    }

    public boolean st(MotionEvent motionEvent) {
        List<com.byazt.mjh.ix> st2 = st("touchStart");
        if (st2 != null && !st2.isEmpty()) {
            for (com.byazt.mjh.ix ixVar : st2) {
                if (ixVar instanceof com.byazt.mjh.dm) {
                    ixVar.st(this);
                    ixVar.st(motionEvent);
                }
            }
        }
        List<com.byazt.mjh.ix> st3 = st("touchEnd");
        List<com.byazt.mjh.ix> st4 = st("tap");
        List<com.byazt.mjh.ix> st5 = st("slide");
        if (st3 != null && !st3.isEmpty()) {
            for (com.byazt.mjh.ix ixVar2 : st3) {
                if (ixVar2 instanceof com.byazt.mjh.mi) {
                    ixVar2.st(this);
                    this.m = ixVar2.st(motionEvent);
                }
            }
        }
        if ((st4 != null && !st4.isEmpty()) || (st5 != null && !st5.isEmpty())) {
            if (this.m && motionEvent.getAction() == 1) {
                return true;
            }
            com.byazt.lib.st stVar = this.mi;
            if (stVar != null) {
                if (stVar.st(motionEvent)) {
                    return false;
                }
                this.mi.st(this.l, motionEvent);
            }
            if (st4 != null && !st4.isEmpty()) {
                for (com.byazt.mjh.ix ixVar3 : st4) {
                    if (ixVar3 instanceof com.byazt.mjh.eb) {
                        ((com.byazt.mjh.eb) ixVar3).st(this.eb);
                        ixVar3.st(this);
                        this.dm = ixVar3.st(motionEvent);
                    }
                }
            }
            int action = motionEvent.getAction();
            if ((action == 1 || action == 3) && this.dm) {
                com.byazt.lib.st stVar2 = this.mi;
                if (stVar2 != null) {
                    stVar2.st();
                }
                return true;
            }
            if (st5 != null && !st5.isEmpty()) {
                for (com.byazt.mjh.ix ixVar4 : st5) {
                    if (ixVar4 instanceof com.byazt.mjh.k) {
                        ((com.byazt.mjh.k) ixVar4).st(this.re);
                        ixVar4.st(this);
                        this.lg = ixVar4.st(motionEvent);
                    }
                }
            }
            if (action == 1 || action == 3) {
                if (this.lg) {
                    com.byazt.lib.st stVar3 = this.mi;
                    if (stVar3 != null) {
                        stVar3.st();
                    }
                    return true;
                }
                com.byazt.lib.st stVar4 = this.mi;
                if (stVar4 != null) {
                    stVar4.st(this.l);
                }
            }
            return this.dm || this.lg;
        }
        return this.m;
    }

    public com.byazt.mjh.ix ix(String str) {
        Map<String, com.byazt.mjh.ix> map;
        if (this.st == null || TextUtils.isEmpty(str) || (map = this.st.ix) == null) {
            return null;
        }
        return map.get(str);
    }

    private void st(String str, List<re.st> list) {
        com.byazt.dm.st st2;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (re.st stVar : list) {
            if (stVar != null && (st2 = st.C0145st.st(this.l, str, stVar)) != null) {
                st2.st();
                st2.ix();
            }
        }
    }

    public List<com.byazt.mjh.ix> st(String str) {
        Map<String, List<com.byazt.mjh.ix>> map = this.ix;
        if (map == null || map.isEmpty() || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.ix.get(str);
    }

    public void st(String str, Object... objArr) {
        com.byazt.mjh.ix ix = ix(str);
        if (ix != null) {
            ix.st(this);
            ix.st(objArr);
        }
    }

    @Override // com.byazt.dn.v
    public void st(com.byazt.lr.l lVar, String str, List<re.st> list) {
        com.byazt.pvb.re reVar = this.k;
        if (reVar != null) {
            reVar.st(lVar, str, list);
        }
        st(str, list);
    }

    public static lg st(com.byazt.lr.l lVar, String str) {
        com.byazt.mjh.ix st2;
        if (lVar != null && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() <= 0) {
                    return null;
                }
                st stVar = new st(new HashMap(), new HashMap());
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i);
                    if (optJSONObject != null && (st2 = ix.st.st(lVar.lg().getContext(), lVar, optJSONObject, lVar.m())) != null) {
                        if (stVar.st.containsKey(st2.mi())) {
                            List<com.byazt.mjh.ix> list = stVar.st.get(st2.mi());
                            if (list == null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(st2);
                                stVar.st.put(st2.mi(), arrayList);
                            } else {
                                list.add(st2);
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(st2);
                            stVar.st.put(st2.mi(), arrayList2);
                        }
                        stVar.ix.put(st2.dm(), st2);
                    }
                }
                return new lg(lVar, stVar);
            } catch (JSONException e) {
                com.byazt.hd.ax.st(e);
            }
        }
        return null;
    }
}
