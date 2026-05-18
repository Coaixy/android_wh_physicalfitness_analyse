package cn.fly.commons.cc;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class g implements s<f> {
    @Override // cn.fly.commons.cc.s
    public boolean a(f fVar, Class<f> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if ("new".equals(str) && objArr.length == 2) {
            objArr2[0] = new f((String) objArr[0], ((Integer) objArr[1]).intValue());
        } else if (cn.fly.commons.n.a("009hCbeTgJcj(gEbhbg>cNch").equals(str) && objArr.length == 2) {
            fVar.a((String) objArr[0], (String) objArr[1]);
        } else if (cn.fly.commons.n.a("009^chOdg1cj8g]bhbgTcGch").equals(str) && objArr.length == 2) {
            objArr2[0] = fVar.b((String) objArr[0], (String) objArr[1]);
        } else {
            if (cn.fly.commons.n.a("010hEbeTgCdhbibi(edbc").equals(str) && objArr.length == 2) {
                Object obj = objArr[1];
                if (obj instanceof Boolean) {
                    fVar.a((String) objArr[0], ((Boolean) obj).booleanValue());
                }
            }
            if (cn.fly.commons.n.a("010RchZdgEdhbibi=edbc").equals(str) && objArr.length == 2) {
                Object obj2 = objArr[1];
                if (obj2 instanceof Boolean) {
                    objArr2[0] = Boolean.valueOf(fVar.b((String) objArr[0], ((Boolean) obj2).booleanValue()));
                }
            }
            if (cn.fly.commons.n.a("007h3be4gEdcbi0c0ch").equals(str) && objArr.length == 2) {
                Object obj3 = objArr[1];
                if (obj3 instanceof Long) {
                    fVar.a((String) objArr[0], ((Long) obj3).longValue());
                }
            }
            if (cn.fly.commons.n.a("0070ch*dg+dcbiAc3ch").equals(str) && objArr.length == 2) {
                Object obj4 = objArr[1];
                if (obj4 instanceof Long) {
                    objArr2[0] = Long.valueOf(fVar.b((String) objArr[0], ((Long) obj4).longValue()));
                }
            }
            if (cn.fly.commons.n.a("006h%beJg$cc.cg").equals(str) && objArr.length == 2) {
                Object obj5 = objArr[1];
                if (obj5 instanceof Integer) {
                    fVar.a((String) objArr[0], ((Integer) obj5).intValue());
                }
            }
            if (cn.fly.commons.n.a("006Zch3dg@cc;cg").equals(str) && objArr.length == 2) {
                objArr2[0] = Integer.valueOf(fVar.b((String) objArr[0], ((Integer) objArr[1]).intValue()));
            } else if (cn.fly.commons.n.a("006h=be:gQefddfe").equals(str) && objArr.length == 2) {
                fVar.a((String) objArr[0], objArr[1]);
            } else if (cn.fly.commons.n.a("006Rch_dgFefddfe").equals(str) && objArr.length == 1) {
                objArr2[0] = fVar.a((String) objArr[0]);
            } else {
                if (!"clr".equals(str)) {
                    return false;
                }
                fVar.a();
            }
        }
        return true;
    }
}
