package com.opos.cmn.biz.ststrategy.utils;

import android.content.Context;
import android.text.TextUtils;
import com.opos.cmn.biz.ststrategy.entity.STConfigEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class g {
    public static STConfigEntity a(Context context) {
        JSONObject b;
        if (context == null || (b = e.b(context)) == null) {
            return null;
        }
        return a(b);
    }

    private static String b(String str) {
        String str2 = "";
        if (!TextUtils.isEmpty(str)) {
            try {
                str2 = com.opos.cmn.an.b.d.b(str);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("WrapSTConfigUtil", "", e);
            }
        }
        com.opos.cmn.an.f.a.b("WrapSTConfigUtil", "urlDecodeString before:" + str + ",after:" + str2);
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02a8 A[Catch: JSONException -> 0x00b2, TryCatch #0 {JSONException -> 0x00b2, blocks: (B:167:0x008f, B:169:0x0095, B:171:0x00a4, B:173:0x00aa, B:174:0x00b5, B:176:0x00bb, B:178:0x00c1, B:179:0x00c8, B:181:0x00ce, B:183:0x00d4, B:184:0x00df, B:186:0x00e5, B:188:0x00eb, B:189:0x00f6, B:191:0x00fc, B:193:0x0102, B:194:0x010d, B:196:0x0113, B:198:0x0119, B:199:0x0124, B:201:0x012a, B:203:0x0130, B:204:0x0137, B:206:0x013d, B:208:0x0143, B:209:0x014a, B:211:0x0150, B:213:0x0156, B:214:0x015d, B:216:0x0163, B:218:0x0169, B:219:0x0170, B:221:0x0176, B:223:0x017c, B:224:0x0187, B:226:0x018d, B:228:0x0193, B:229:0x019e, B:231:0x01a4, B:233:0x01aa, B:234:0x01b5, B:236:0x01bd, B:238:0x01c3, B:239:0x01ce, B:241:0x01d6, B:243:0x01dc, B:244:0x01e3, B:246:0x01eb, B:248:0x01f1, B:249:0x0200, B:23:0x020e, B:25:0x0216, B:27:0x021e, B:29:0x022f, B:31:0x0235, B:32:0x0240, B:34:0x0246, B:36:0x024c, B:37:0x0257, B:39:0x025d, B:41:0x0263, B:42:0x026e, B:44:0x0274, B:46:0x027a, B:47:0x0285, B:48:0x028c, B:50:0x0294, B:52:0x029c, B:54:0x02a8, B:55:0x02ae, B:57:0x02b4, B:59:0x02ba, B:61:0x02c9, B:63:0x02d1, B:64:0x02da, B:66:0x02e2, B:68:0x02ea, B:69:0x02f3, B:71:0x02fb, B:73:0x0303, B:74:0x030c, B:76:0x0314, B:78:0x031c, B:79:0x0325, B:81:0x032d, B:83:0x0335, B:84:0x033e, B:86:0x0346, B:88:0x034e, B:89:0x035b, B:91:0x0363, B:93:0x036b, B:94:0x0374, B:96:0x037c, B:98:0x0384, B:99:0x038d, B:101:0x0393, B:103:0x0399, B:104:0x03a0, B:106:0x03a8, B:108:0x03b0, B:109:0x03b9, B:111:0x03bf, B:113:0x03c5, B:114:0x03cc, B:116:0x03d4, B:118:0x03dc, B:119:0x03e5, B:121:0x03ed, B:123:0x03f5, B:124:0x0402, B:126:0x040a, B:128:0x0410, B:129:0x041b, B:131:0x0423, B:133:0x042b, B:134:0x0434, B:136:0x043a, B:138:0x0440, B:139:0x044b, B:141:0x0453, B:143:0x045b, B:144:0x0464, B:146:0x046e, B:150:0x0474, B:151:0x0477, B:152:0x0484), top: B:166:0x008f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.opos.cmn.biz.ststrategy.entity.STConfigEntity a(org.json.JSONObject r23) {
        /*
            Method dump skipped, instructions count: 1203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.cmn.biz.ststrategy.utils.g.a(org.json.JSONObject):com.opos.cmn.biz.ststrategy.entity.STConfigEntity");
    }

    private static List<String> a(String str) {
        if (f.a(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        while (stringTokenizer.hasMoreTokens()) {
            arrayList.add(stringTokenizer.nextToken().trim());
        }
        return arrayList;
    }
}
