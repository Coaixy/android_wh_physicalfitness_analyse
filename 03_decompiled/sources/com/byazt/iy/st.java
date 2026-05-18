package com.byazt.iy;

import com.alibaba.idst.nui.FileUtil;
import com.kuaishou.weapon.p0.bg;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.RENAME_EXCEPTION, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static String st(byte[] bArr, int i) {
        StringBuilder sb = new StringBuilder(FileUtil.FILE_EXTENSION_SEPARATOR);
        for (int i2 = 0; i2 < bArr.length; i2++) {
            sb.append(String.format("%02X", Byte.valueOf(bArr[i2])));
            if (i2 > 0 && i2 % i == 0 && i2 != bArr.length - 1) {
                sb.append(bg.j);
            }
        }
        return sb.toString();
    }

    public static byte[] st(String str) {
        String replaceAll = str.replaceAll("/", "").replaceAll("\\.", "");
        int length = replaceAll.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(replaceAll.charAt(i), 16) << 4) + Character.digit(replaceAll.charAt(i + 1), 16));
        }
        return bArr;
    }
}
