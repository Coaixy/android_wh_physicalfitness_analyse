package com.amap.api.col.p0003nsl;

import com.google.android.material.timepicker.TimeModel;
import java.util.Locale;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class dq {

    /* renamed from: a, reason: collision with root package name */
    private static String f2542a = "0123456789";

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private String f2543a;
        private int b;
        private int c;

        public a(String str, int i) {
            this.b = 1103515245;
            this.c = 12345;
            this.f2543a = a(str, i, str.length());
        }

        private char a(int i) {
            this.f2543a.length();
            return this.f2543a.charAt(i);
        }

        private int b(int i) {
            return (int) (((i * this.b) + this.c) & 2147483647L);
        }

        private String b(int i, String str) {
            StringBuilder sb = new StringBuilder();
            int length = this.f2543a.length();
            int length2 = str.length();
            for (int i2 = 0; i2 < length2; i2++) {
                int a2 = a(str.charAt(i2));
                if (a2 < 0) {
                    break;
                }
                sb.append(a(((a2 + i) + i2) % length));
            }
            if (sb.length() == length2) {
                return sb.toString();
            }
            return null;
        }

        private int a(char c) {
            this.f2543a.length();
            return this.f2543a.indexOf(c);
        }

        private String a(String str, int i, int i2) {
            StringBuffer stringBuffer = new StringBuffer(str);
            int length = str.length();
            for (int i3 = 0; i3 < i2; i3++) {
                int b = b(i);
                int i4 = b % length;
                i = b(b);
                int i5 = i % length;
                char charAt = stringBuffer.charAt(i4);
                stringBuffer.setCharAt(i4, stringBuffer.charAt(i5));
                stringBuffer.setCharAt(i5, charAt);
            }
            return stringBuffer.toString();
        }

        public a() {
            this((byte) 0);
        }

        private a(byte b) {
            this("ABCDEFGHIJKLMNOPQRSTUVWXYZ", 11);
        }

        public final String a(int i, String str) {
            return b(i, str);
        }
    }

    public static String a() {
        Random random = new Random();
        int nextInt = random.nextInt(10);
        Locale locale = Locale.US;
        String format = String.format(locale, "%05d", Integer.valueOf(nextInt));
        int nextInt2 = random.nextInt(10);
        int nextInt3 = random.nextInt(100);
        return new a(f2542a, nextInt3).a(nextInt2, format) + String.format(locale, "%01d", Integer.valueOf(nextInt2)) + String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(nextInt3));
    }
}
