package com.zjwh.sw.sport;

import Decoder.BASE64Decoder;
import Decoder.BASE64Encoder;
import com.igexin.push.g.s;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class SWAesUtils {
    public static String decryptByJni(String str, String str2) {
        try {
            return new String(SportJniUtils.decodeByAES(str2.getBytes(), new BASE64Decoder().decodeBuffer(str)));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String encrtpyByJni(String str, String str2) {
        try {
            return new BASE64Encoder().encode(SportJniUtils.encodeByAES(str2.getBytes(), str.getBytes(s.b)));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }
}
