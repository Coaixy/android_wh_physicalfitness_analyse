package cn.fly.commons.a;

import cn.fly.FlySDK;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.ResHelper;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class b extends c {
    public b() {
        super(cn.fly.commons.n.a("002@dddg"), 0L, cn.fly.commons.n.a("005UdddgchYbh"), 86400L, c.a(cn.fly.commons.n.a("002@dddg"), (Long) 0L));
    }

    private void m() {
        DH.RequestBuilder mnbclfo = DH.requester(FlySDK.getContext()).getCarrierStrict(false).getCarrierNameStrict(false).getMnbclfo();
        final int oSVersionIntForFly = DH.SyncMtd.getOSVersionIntForFly();
        (oSVersionIntForFly >= 17 ? mnbclfo.getACIfo() : mnbclfo.getCLoc()).request(new DH.DHResponder() { // from class: cn.fly.commons.a.b.1
            @Override // cn.fly.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                int i;
                HashMap<String, Object> hashMap;
                HashMap hashMap2;
                int i2;
                long j;
                int intValue;
                int i3;
                int i4;
                int i5;
                int i6;
                long j2;
                int i7;
                long longValue;
                int i8;
                int i9;
                try {
                    i = Integer.parseInt(dHResponse.getCarrierStrict(new int[0]));
                } catch (Throwable unused) {
                    i = -1;
                }
                if (oSVersionIntForFly < 17 || dHResponse.getACIfo() == null || dHResponse.getACIfo().isEmpty()) {
                    hashMap = null;
                    if (dHResponse.getCLoc() != null) {
                        hashMap2 = (HashMap) dHResponse.getCLoc();
                        hashMap2.put("dbm", -1);
                    } else {
                        hashMap2 = null;
                    }
                } else {
                    ArrayList<HashMap<String, Object>> aCIfo = dHResponse.getACIfo();
                    hashMap = new HashMap<>();
                    hashMap.put("bsd", aCIfo);
                    HashMap<String, Object> hashMap3 = aCIfo.get(0);
                    hashMap2 = new HashMap();
                    if (((Integer) hashMap3.get(cn.fly.commons.n.a("004g7ca=hd"))).intValue() == 2) {
                        hashMap2.put(cn.fly.commons.n.a("016Rcbbabd(bWcbJdeeFdcbi>abg9bgbi*c"), 1);
                        hashMap2.put(cn.fly.commons.n.a("003Hddbgba"), hashMap3.get(cn.fly.commons.n.a("004adee")));
                        hashMap2.put(cn.fly.commons.n.a("003<dgbgba"), hashMap3.get(cn.fly.commons.n.a("003<dgbgba")));
                        hashMap2.put(cn.fly.commons.n.a("003c?bgba"), hashMap3.get(cn.fly.commons.n.a("003c?bgba")));
                        hashMap2.put(cn.fly.commons.n.a("003ebg"), hashMap3.get(cn.fly.commons.n.a("003ebg")));
                        hashMap2.put(cn.fly.commons.n.a("003eEbi%c"), hashMap3.get(cn.fly.commons.n.a("003eEbi%c")));
                    } else {
                        hashMap2.put(cn.fly.commons.n.a("016HcbbabdXbXcb8deeZdcbi$abg?bgbiFc"), -1);
                        hashMap2.put(cn.fly.commons.n.a("003hNdgSa"), hashMap3.get(cn.fly.commons.n.a("003hNdgSa")));
                        hashMap2.put(cn.fly.commons.n.a("003eba"), hashMap3.get(cn.fly.commons.n.a("003eba")));
                        hashMap2.put(cn.fly.commons.n.a("004adee"), hashMap3.get(cn.fly.commons.n.a("004adee")));
                    }
                    hashMap2.put("dbm", hashMap3.get("dbm"));
                }
                if (hashMap2 != null) {
                    if (((Integer) ResHelper.forceCast(hashMap2.get(cn.fly.commons.n.a("016Gcbbabd*bMcb4dee1dcbiVabg<bgbi!c")), -1)).intValue() == 1) {
                        i4 = ((Integer) ResHelper.forceCast(hashMap2.get(cn.fly.commons.n.a("003ebg")), -1)).intValue();
                        i3 = ((Integer) ResHelper.forceCast(hashMap2.get(cn.fly.commons.n.a("003eVbi_c")), -1)).intValue();
                        j2 = ((Long) ResHelper.forceCast(hashMap2.get(cn.fly.commons.n.a("003Dddbgba")), -1L)).longValue();
                        i2 = -1;
                        int intValue2 = ((Integer) ResHelper.forceCast(hashMap2.get(cn.fly.commons.n.a("003+dgbgba")), -1)).intValue();
                        i6 = ((Integer) ResHelper.forceCast(hashMap2.get(cn.fly.commons.n.a("003c'bgba")), -1)).intValue();
                        intValue = -1;
                        i7 = -1;
                        i5 = intValue2;
                        j = -1;
                        longValue = -1;
                    } else {
                        i2 = -1;
                        int intValue3 = ((Integer) ResHelper.forceCast(hashMap2.get(cn.fly.commons.n.a("003h)dg8a")), -1)).intValue();
                        j = -1;
                        intValue = ((Integer) ResHelper.forceCast(hashMap2.get(cn.fly.commons.n.a("003eba")), -1)).intValue();
                        i3 = -1;
                        i4 = -1;
                        i5 = -1;
                        i6 = -1;
                        j2 = -1;
                        i7 = intValue3;
                        longValue = ((Long) ResHelper.forceCast(hashMap2.get(cn.fly.commons.n.a("004adee")), -1L)).longValue();
                    }
                    if (i != i2 && intValue != i2 && longValue != j) {
                        if (hashMap == null) {
                            hashMap = new HashMap<>();
                        }
                        hashMap.put(cn.fly.commons.n.a("003eba"), Integer.valueOf(intValue));
                        hashMap.put(cn.fly.commons.n.a("004adee"), Long.valueOf(longValue));
                        int i10 = i7;
                        if (i10 != -1) {
                            hashMap.put(cn.fly.commons.n.a("003h(dg.a"), Integer.valueOf(i10));
                        }
                    }
                    if (i != -1 && j2 != -1 && (i8 = i5) != -1 && (i9 = i6) != -1) {
                        if (hashMap == null) {
                            hashMap = new HashMap<>();
                        }
                        hashMap.put(cn.fly.commons.n.a("003Dddbgba"), Long.valueOf(j2));
                        hashMap.put(cn.fly.commons.n.a("0039dgbgba"), Integer.valueOf(i8));
                        hashMap.put(cn.fly.commons.n.a("003cObgba"), Integer.valueOf(i9));
                        if (i4 != -1) {
                            hashMap.put(cn.fly.commons.n.a("003ebg"), Integer.valueOf(i4));
                        }
                        if (i3 != -1) {
                            hashMap.put(cn.fly.commons.n.a("003eWbiKc"), Integer.valueOf(i3));
                        }
                    }
                    Integer num = (Integer) ResHelper.forceCast(hashMap2.get("dbm"), -1);
                    num.intValue();
                    hashMap.put("dbm", num);
                    hashMap.put(cn.fly.commons.n.a("007ab!bhbhbg$dPbh"), Integer.valueOf(i));
                    hashMap.put(cn.fly.commons.n.a("009EdgbgbdbiEhcb6bd%d"), dHResponse.getCarrierNameStrict(new int[0]));
                    ArrayList<HashMap<String, Object>> mnbclfo2 = dHResponse.getMnbclfo();
                    if (mnbclfo2 != null && mnbclfo2.size() > 0) {
                        hashMap.put(cn.fly.commons.n.a("006cdb7bhddca"), mnbclfo2);
                    }
                    b.this.a("BSIOMT", hashMap, true);
                }
            }
        });
    }

    @Override // cn.fly.commons.a.c
    public void a() {
        m();
    }
}
