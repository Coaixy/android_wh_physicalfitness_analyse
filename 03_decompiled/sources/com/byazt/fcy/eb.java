package com.byazt.fcy;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.np.m;
import com.kuaishou.weapon.p0.t;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 211, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {
    public static final Map<String, st> st = new ConcurrentHashMap();

    @com.byazt.od.st(st = {0, 1, 211, 163})
    public static class st {
        public int eb;
        public int ix;
        public Set<String> k;
        public Set<String> l;
        public String st;
    }

    private static String ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        str.hashCode();
        switch (str) {
            case "pangle":
                return "376434";
            case "sigmob":
                return "476747";
            case "ks":
                return "575683";
            case "gdt":
                return "384735";
            case "admob":
                return "547957";
            case "baidu":
                return "476385";
            case "unity":
                return "846469";
            case "mintegral":
                return "765380";
            default:
                return str;
        }
    }

    public static void st(JSONArray jSONArray) {
        int optInt;
        if (jSONArray == null || jSONArray.length() <= 0) {
            st.clear();
            return;
        }
        st.clear();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("id");
                if (!TextUtils.isEmpty(optString)) {
                    st stVar = new st();
                    int optInt2 = optJSONObject.optInt("t");
                    stVar.st = optString;
                    stVar.ix = optInt2;
                    if (optInt2 == 1) {
                        JSONArray optJSONArray = optJSONObject.optJSONArray("a");
                        if (optJSONArray != null && optJSONArray.length() > 0) {
                            stVar.k = new HashSet();
                            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                                stVar.k.add(optJSONArray.optString(i2));
                            }
                            st.put(optString, stVar);
                        }
                    } else if (optInt2 == 2) {
                        JSONArray optJSONArray2 = optJSONObject.optJSONArray(t.k);
                        if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                            stVar.l = new HashSet();
                            for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                                stVar.l.add(optJSONArray2.optString(i3));
                            }
                            st.put(optString, stVar);
                        }
                    } else if ((optInt2 == 3 || optInt2 == 4) && (optInt = optJSONObject.optInt("c", -1)) != -1) {
                        stVar.eb = optInt;
                        st.put(optString, stVar);
                    }
                }
            }
        }
    }

    public static st st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return st.get(str);
    }

    private static boolean st(st stVar, double d, String str, String str2) {
        if (!st.isEmpty() && stVar != null) {
            int i = stVar.ix;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && d > 0.0d && d <= stVar.eb) {
                            return true;
                        }
                    } else if (d > 0.0d && d >= stVar.eb) {
                        return true;
                    }
                } else if (stVar.l.contains(str2)) {
                    return true;
                }
            } else if (stVar.k.contains(ix(str))) {
                return true;
            }
        }
        return false;
    }

    public static st st(com.byazt.wf.ix ixVar, m mVar) {
        if (st.isEmpty()) {
            return null;
        }
        Map<String, Object> y = ixVar.y();
        Object obj = y.get("on_shield");
        Object obj2 = y.get("id_list");
        if ((obj instanceof Integer) && (obj2 instanceof List) && mVar != null && ((Integer) obj).intValue() == 1) {
            ArrayList<st> arrayList = new ArrayList();
            try {
                Iterator it = ((List) obj2).iterator();
                boolean z = false;
                boolean z2 = false;
                while (it.hasNext()) {
                    st st2 = st((String) it.next());
                    if (st2 != null) {
                        int i = st2.ix;
                        if (i == 3) {
                            if (!z) {
                                arrayList.add(st2);
                                z = true;
                            }
                        } else if (i != 4) {
                            arrayList.add(st2);
                        } else if (!z2) {
                            arrayList.add(st2);
                            z2 = true;
                        }
                    }
                }
                Collections.sort(arrayList, new Comparator<st>() { // from class: com.byazt.fcy.eb.1
                    @Override // java.util.Comparator
                    /* renamed from: st, reason: merged with bridge method [inline-methods] */
                    public int compare(st stVar, st stVar2) {
                        return stVar.ix - stVar2.ix;
                    }
                });
            } catch (Throwable th) {
                ax.st(th);
            }
            if (!arrayList.isEmpty()) {
                st(arrayList);
                for (st stVar : arrayList) {
                    if (st(stVar, mVar.p(), mVar.iy(), mVar.f())) {
                        return stVar;
                    }
                }
            }
        }
        return null;
    }

    private static void st(List<st> list) {
        if (list.size() >= 2) {
            int size = list.size();
            int i = size - 1;
            if (list.get(i).ix != 4) {
                return;
            }
            int i2 = size - 2;
            if (list.get(i2).ix == 3 && list.get(i2).eb <= list.get(i).eb) {
                list.remove(list.size() - 1);
                list.remove(list.size() - 1);
            }
        }
    }
}
