package org.videolan.libvlc.util;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class HWDecoderUtil {
    private static final AudioOutputBySOC[] sAudioOutputBySOCList;
    private static final DecoderBySOC[] sBlacklistedDecoderBySOCList;
    private static final DecoderBySOC[] sDecoderBySOCList;
    private static final HashMap<String, String> sSystemPropertyMap;

    public enum AudioOutput {
        OPENSLES,
        AUDIOTRACK,
        ALL
    }

    public static class AudioOutputBySOC {
        public final AudioOutput aout;
        public final String key;
        public final String value;

        public AudioOutputBySOC(String str, String str2, AudioOutput audioOutput) {
            this.key = str;
            this.value = str2;
            this.aout = audioOutput;
        }
    }

    public enum Decoder {
        UNKNOWN,
        NONE,
        OMX,
        MEDIACODEC,
        ALL
    }

    public static class DecoderBySOC {
        public final Decoder dec;
        public final String key;
        public final String value;

        public DecoderBySOC(String str, String str2, Decoder decoder) {
            this.key = str;
            this.value = str2;
            this.dec = decoder;
        }
    }

    static {
        Decoder decoder = Decoder.NONE;
        sBlacklistedDecoderBySOCList = new DecoderBySOC[]{new DecoderBySOC(s.d(new byte[]{70, 89, Ascii.EM, Ascii.DC4, Ascii.DC4, 94, 5, 16, 81, 68, Ascii.EM, 4, 91, 87, 69, 0}, "467df1"), s.d(new byte[]{125, 101, 125, 91, 87, 81, 84}, "060cec"), decoder), new DecoderBySOC(s.d(new byte[]{65, 91, 77, 68, 71, 91, 5, 16, 81, 68, Ascii.EM, 4, 92, 85, 17, 80}, "34c454"), s.d(new byte[]{81, 7, 66, 82, 94, 94}, "9f5377"), decoder)};
        DecoderBySOC decoderBySOC = new DecoderBySOC(s.d(new byte[]{67, 9, Ascii.US, Ascii.DC4, Ascii.SYN, 87, 5, 16, 81, 68, Ascii.EM, 4, 67, 7, 95, 0}, "1f1dd8"), s.d(new byte[]{53, 112, 124, 115}, "f51027"), decoder);
        DecoderBySOC decoderBySOC2 = new DecoderBySOC(s.d(new byte[]{70, 12, 77, 87, 10, 7, 19, 1, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 91, 7, SignedBytes.MAX_POWER_OF_TWO, 5, 12, 71, 8}, "4cc5ef"), s.d(new byte[]{11, 74, 9, 6, 3, 87, 86}, "f9d15e"), decoder);
        Decoder decoder2 = Decoder.MEDIACODEC;
        DecoderBySOC decoderBySOC3 = new DecoderBySOC(s.d(new byte[]{69, 92, Ascii.RS, 69, 70, 86, 5, 16, 81, 68, Ascii.EM, 4, 69, 82, 94, 81}, "730549"), s.d(new byte[]{37, 91, 7, Ascii.FS, 86, 8}, "d6ff9f"), decoder2);
        Decoder decoder3 = Decoder.OMX;
        DecoderBySOC decoderBySOC4 = new DecoderBySOC(s.d(new byte[]{70, 90, Ascii.ESC, 84, 91, 83, 19, 1, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 91, 7, SignedBytes.MAX_POWER_OF_TWO, 83, 90, 68, 89}, "455642"), s.d(new byte[]{11, 93, 86, 19, 86}, "d07ce7"), decoder3);
        DecoderBySOC decoderBySOC5 = new DecoderBySOC(s.d(new byte[]{68, 95, 74, 81, 88, 87, 19, 1, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 91, 7, 66, 86, 11, 65, 90}, "60d376"), s.d(new byte[]{71, 88, 84, 93, 86, 88, 8, Ascii.NAK}, "577650"), decoder3);
        DecoderBySOC decoderBySOC6 = new DecoderBySOC(s.d(new byte[]{71, 10, 79, 86, 14, 7, 19, 1, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 91, 7, 65, 3, 14, 70, 12}, "5ea4af"), s.d(new byte[]{17, 89, 0, 8}, "c22105"), decoder3);
        DecoderBySOC decoderBySOC7 = new DecoderBySOC(s.d(new byte[]{17, 92, 72, 4, 11, 7, 19, 1, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 91, 7, Ascii.ETB, 85, 9, Ascii.DC4, 9}, "c3ffdf"), s.d(new byte[]{11, 66, 89, 0, 85, 2, 81}, "f147c1"), decoder3);
        DecoderBySOC decoderBySOC8 = new DecoderBySOC(s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 13, 76, 82, 9, 4, 19, 1, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 91, 7, 70, 4, 13, 66, 11}, "2bb0fe"), s.d(new byte[]{66, 6, SignedBytes.MAX_POWER_OF_TWO, 80}, "13036f"), decoder3);
        DecoderBySOC decoderBySOC9 = new DecoderBySOC(s.d(new byte[]{68, 13, 76, 90, 90, 2, 19, 1, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 91, 7, 66, 4, 13, 74, 88}, "6bb85c"), s.d(new byte[]{8, 12, 91, 17, 85, 93, 0, 11, 81}, "ec5e71"), decoder3);
        DecoderBySOC decoderBySOC10 = new DecoderBySOC(s.d(new byte[]{74, 12, Ascii.RS, 82, 12, 5, 19, 1, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 91, 7, 76, 5, 95, 66, 14}, "8c00cd"), s.d(new byte[]{0, Ascii.GS, 93, SignedBytes.MAX_POWER_OF_TWO, 13, 88, 5}, "ee92b1"), decoder3);
        DecoderBySOC decoderBySOC11 = new DecoderBySOC(s.d(new byte[]{75, 11, 26, 7, 94, 89, 19, 1, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 91, 7, 77, 2, 91, Ascii.ETB, 92}, "9d4e18"), s.d(new byte[]{68, 66, 11, 3, 12}, "77e5ef"), decoder3);
        DecoderBySOC decoderBySOC12 = new DecoderBySOC(s.d(new byte[]{65, 89, Ascii.SYN, 7, 91, 85, 19, 1, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 91, 7, 71, 80, 87, Ascii.ETB, 89}, "368e44"), s.d(new byte[]{6, 26, 77, 87, 94, 69, 85}, "cb4916"), decoder2);
        Decoder decoder4 = Decoder.ALL;
        sDecoderBySOCList = new DecoderBySOC[]{decoderBySOC, decoderBySOC2, decoderBySOC3, decoderBySOC4, decoderBySOC5, decoderBySOC6, decoderBySOC7, decoderBySOC8, decoderBySOC9, decoderBySOC10, decoderBySOC11, decoderBySOC12, new DecoderBySOC(s.d(new byte[]{Ascii.DC4, 87, 74, 90, 88, 85, 19, 1, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 91, 7, Ascii.DC2, 94, 11, 74, 90}, "f8d874"), s.d(new byte[]{10, 90, 88, Ascii.DC2, 0}, "e79b49"), decoder4), new DecoderBySOC(s.d(new byte[]{66, 87, Ascii.US, 87, 89, 86, 19, 1, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 91, 7, 68, 94, 94, 71, 91}, "081567"), s.d(new byte[]{77, 93, 84, 19, 80}, "983a1a"), decoder4), new DecoderBySOC(s.d(new byte[]{71, 92, Ascii.US, 85, 89, 0, 19, 1, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 91, 7, 65, 85, 94, 69, 91}, "53176a"), s.d(new byte[]{67, 6, 84, Ascii.SYN, 85, 3}, "7c3d40"), decoder4), new DecoderBySOC(s.d(new byte[]{19, 95, Ascii.SYN, 81, 87, 2, 19, 1, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 91, 7, Ascii.NAK, 86, 87, 65, 85}, "a0838c"), s.d(new byte[]{95, 66, 9, 89, 80, 5, 81}, "21daf3"), decoder4), new DecoderBySOC(s.d(new byte[]{65, 90, Ascii.RS, 0, 94, 86, 19, 1, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 91, 7, 71, 83, 95, 16, 92}, "350b17"), s.d(new byte[]{93, Ascii.ESC, Ascii.FS, 10, 13, 16, 84}, "8cedbc"), decoder4), new DecoderBySOC(s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 95, Ascii.RS, 86, 90, 5, 19, 1, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 91, 7, 70, 86, 95, 70, 88}, "20045d"), s.d(new byte[]{Ascii.SYN, 8, 86, 9}, "dce910"), decoder4), new DecoderBySOC(s.d(new byte[]{71, 95, 77, 7, 12, 85, 19, 1, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 91, 7, 65, 86, 12, Ascii.ETB, 14}, "50cec4"), s.d(new byte[]{19, 89, 4, 87}, "a27f12"), decoder4), new DecoderBySOC(s.d(new byte[]{19, 12, Ascii.ETB, 84, 92, 7, 19, 1, Ascii.FS, SignedBytes.MAX_POWER_OF_TWO, 91, 7, Ascii.NAK, 5, 86, 68, 94}, "ac963f"), s.d(new byte[]{92, 70, 9, 9, 83, 84, 82, 84, 2, 0}, "101171"), decoder4), new DecoderBySOC(s.d(new byte[]{71, 12, Ascii.CAN, 14, 89, 75, 5, Ascii.DC2, 83, 66, 82}, "5c6f89"), s.d(new byte[]{84, Ascii.DC2, 10, 80}, "9f2cbf"), decoder4)};
        AudioOutput audioOutput = AudioOutput.OPENSLES;
        sAudioOutputBySOCList = new AudioOutputBySOC[]{new AudioOutputBySOC(s.d(new byte[]{Ascii.ETB, 14, Ascii.SYN, Ascii.SYN, 70, 93, 5, 16, 81, 68, Ascii.EM, 4, Ascii.ETB, 0, 86, 2}, "ea8f42"), s.d(new byte[]{39, 89, 82, Ascii.CAN, 14, 91}, "f43ba5"), audioOutput), new AudioOutputBySOC(s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 92, Ascii.SYN, 69, 75, 87, 5, 16, 81, 68, Ascii.EM, 11, 83, 93, 77, 83, 88, 91, Ascii.NAK, 16, SignedBytes.MAX_POWER_OF_TWO, 85, 69}, "238598"), s.d(new byte[]{120, 89, 0, Ascii.FS, 89, 91}, "94af65"), audioOutput)};
        sSystemPropertyMap = new HashMap<>();
    }

    public static AudioOutput getAudioOutputFromDevice() {
        for (AudioOutputBySOC audioOutputBySOC : sAudioOutputBySOCList) {
            String systemPropertyCached = getSystemPropertyCached(audioOutputBySOC.key);
            if (systemPropertyCached != null && systemPropertyCached.contains(audioOutputBySOC.value)) {
                return audioOutputBySOC.aout;
            }
        }
        return AudioOutput.ALL;
    }

    public static Decoder getDecoderFromDevice() {
        for (DecoderBySOC decoderBySOC : sBlacklistedDecoderBySOCList) {
            String systemPropertyCached = getSystemPropertyCached(decoderBySOC.key);
            if (systemPropertyCached != null && systemPropertyCached.contains(decoderBySOC.value)) {
                return decoderBySOC.dec;
            }
        }
        if (AndroidUtil.isJellyBeanMR2OrLater) {
            return Decoder.ALL;
        }
        for (DecoderBySOC decoderBySOC2 : sDecoderBySOCList) {
            String systemPropertyCached2 = getSystemPropertyCached(decoderBySOC2.key);
            if (systemPropertyCached2 != null && systemPropertyCached2.contains(decoderBySOC2.value)) {
                return decoderBySOC2.dec;
            }
        }
        return Decoder.UNKNOWN;
    }

    private static String getSystemProperty(String str, String str2) {
        try {
            Class<?> loadClass = ClassLoader.getSystemClassLoader().loadClass(s.d(new byte[]{82, 8, 82, SignedBytes.MAX_POWER_OF_TWO, 89, 81, 5, 75, 93, 67, Ascii.EM, 53, 74, Ascii.NAK, 66, 87, 91, 104, 19, 10, 66, 85, 69, Ascii.DC2, 90, 3, 69}, "3f6268"));
            return (String) loadClass.getMethod(s.d(new byte[]{86, 85, 17}, "10eb68"), String.class, String.class).invoke(loadClass, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    private static String getSystemPropertyCached(String str) {
        HashMap<String, String> hashMap = sSystemPropertyMap;
        String str2 = hashMap.get(str);
        if (str2 != null) {
            return str2;
        }
        String systemProperty = getSystemProperty(str, s.d(new byte[]{13, 91, 93, 4}, "c43a4f"));
        hashMap.put(str, systemProperty);
        return systemProperty;
    }
}
