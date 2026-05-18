package cn.fly.commons.cc;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class c implements s<Context> {
    @Override // cn.fly.commons.cc.s
    public boolean a(Context context, Class<Context> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if (cn.fly.commons.n.a("016'ch8dg=cjcadgQgd:bdcjYdZbhbbbg;ad").equals(str) && objArr.length == 1) {
            Object obj = objArr[0];
            if (obj instanceof String) {
                try {
                    objArr2[0] = context.getSystemService((String) obj);
                } catch (Throwable th) {
                    objArr2[0] = null;
                    thArr[0] = th;
                }
                return true;
            }
        }
        if ("getApplicationInfo".equals(str) && objArr.length == 0) {
            objArr2[0] = context.getApplicationInfo();
            return true;
        }
        if (cn.fly.commons.n.a("018+ch*dgJcbbiMcgdcgLeh'dBdgbi[eRbbDdLbh").equals(str) && objArr.length == 0) {
            objArr2[0] = context.getContentResolver();
            return true;
        }
        if (cn.fly.commons.n.a("014!ch<dg>ejKbaIcfTbUchZdOceXbEbd(d").equals(str) && objArr.length == 0) {
            objArr2[0] = context.getPackageName();
            return true;
        }
        if (cn.fly.commons.n.a("017YchGdg3ej8ba1cfWb!chCd)faKbcbKch+d%bh").equals(str) && objArr.length == 0) {
            objArr2[0] = context.getPackageManager();
            return true;
        }
        if (cn.fly.commons.n.a("013<dg1gb>bhJg6db@ag7bgbbbgUgCca").equals(str) && objArr.length == 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof Intent) {
                context.startActivity((Intent) obj2);
                return true;
            }
        }
        if (cn.fly.commons.n.a("011Qch+dg)eabgVedYdgdjbgbh").equals(str)) {
            objArr2[0] = context.getFilesDir();
            return true;
        }
        if (cn.fly.commons.n.a("009.chTdgFdbdgdgCdg=dg").equals(str)) {
            objArr2[0] = context.getAssets();
            return true;
        }
        if (cn.fly.commons.n.a("019afdaXcfcjYdeHcdej;dJbhbdbgdgdgbgbi7c").equals(str) && objArr.length == 1) {
            Object obj3 = objArr[0];
            if (obj3 instanceof String) {
                objArr2[0] = Integer.valueOf(context.checkSelfPermission((String) obj3));
                return true;
            }
        }
        if (cn.fly.commons.n.a("011Gddbg1cGbacj;d]bhbbbg;ad").equals(str) && objArr.length == 3) {
            objArr2[0] = Boolean.valueOf(context.bindService((Intent) objArr[0], (ServiceConnection) objArr[1], ((Integer) objArr[2]).intValue()));
            return true;
        }
        if (cn.fly.commons.n.a("0138be[c]ddbg(cQbacj>dFbhbbbgKad").equals(str) && objArr.length == 1) {
            Object obj4 = objArr[0];
            if (obj4 instanceof ServiceConnection) {
                context.unbindService((ServiceConnection) obj4);
                return true;
            }
        }
        return false;
    }
}
