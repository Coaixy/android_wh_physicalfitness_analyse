package org.videolan.libvlc;

import android.annotation.TargetApi;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class VLCUtil {
    private static final int ELF_HEADER_SIZE = 52;
    private static final int EM_386 = 3;
    private static final int EM_AARCH64 = 183;
    private static final int EM_ARM = 40;
    private static final int EM_MIPS = 8;
    private static final int EM_X86_64 = 62;
    private static final int SECTION_HEADER_SIZE = 40;
    private static final int SHT_ARM_ATTRIBUTES = 1879048195;
    private static String errorMsg = null;
    private static boolean isCompatible = false;
    private static MachineSpecs machineSpecs;
    public static final String TAG = s.d(new byte[]{53, 124, 118, 73, 117, 81, 3, 51, 126, 115, Ascii.CAN, 51, Ascii.ETB, 89, 89}, "c05f98");
    private static final String URI_AUTHORIZED_CHARS = s.d(new byte[]{Ascii.ETB, Ascii.CAN, 26, Ascii.FS}, "0036ba");
    private static final String[] CPU_archs = {s.d(new byte[]{Ascii.CAN, 101, 67, 85, 73, 67, 85}, "2510d5"), s.d(new byte[]{75, 16, 82}, "afff4e"), s.d(new byte[]{26, Ascii.DC4, 0, 108}, "0b4895"), s.d(new byte[]{65, 5, 100}, "700f5f"), s.d(new byte[]{71, 3, 102, 112}, "162528"), s.d(new byte[]{67, 5, 53, 33, 41}, "50adc5"), s.d(new byte[]{19, 80}, "efb7ff"), s.d(new byte[]{68, 3, 121, 59}, "252aef"), s.d(new byte[]{16, 80, 103, 5}, "ff3765"), s.d(new byte[]{16, 1, 114}, "f7976e"), s.d(new byte[]{Ascii.DC2, 5}, "d2f95d"), s.d(new byte[]{Ascii.DC2, Ascii.DC4, 6, Ascii.CAN, 120}, "8b055b"), s.d(new byte[]{Ascii.DC2, 67, 1, 49, Ascii.US, 43}, "857b2f"), s.d(new byte[]{Ascii.GS, 68, 2, 119, Ascii.CAN, 121}, "725254"), s.d(new byte[]{19, 79, 11}, "993ab9")};

    public static class ElfData {
        public String att_arch;
        public boolean att_fpu;
        public int e_machine;
        public int e_shnum;
        public int e_shoff;
        public boolean is64bits;
        public ByteOrder order;
        public int sh_offset;
        public int sh_size;

        private ElfData() {
        }
    }

    public static class MachineSpecs {
        public float bogoMIPS;
        public float frequency;
        public boolean hasArmV6;
        public boolean hasArmV7;
        public boolean hasFpu;
        public boolean hasMips;
        public boolean hasNeon;
        public boolean hasX86;
        public boolean is64bits;
        public int processors;
    }

    public static Uri UriFromMrl(String str) {
        int parseInt;
        char[] charArray = str.toCharArray();
        StringBuilder sb = new StringBuilder(charArray.length * 2);
        int i = 0;
        while (i < charArray.length) {
            char c = charArray[i];
            if (c == '%' && charArray.length - i >= 3) {
                try {
                    parseInt = Integer.parseInt(new String(charArray, i + 1, 2), 16);
                } catch (NumberFormatException unused) {
                }
                if (URI_AUTHORIZED_CHARS.indexOf(parseInt) != -1) {
                    sb.append((char) parseInt);
                    i += 2;
                    i++;
                }
            }
            sb.append(c);
            i++;
        }
        return Uri.parse(sb.toString());
    }

    private static void close(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static String encodeVLCString(String str) {
        char[] charArray = str.toCharArray();
        StringBuilder sb = new StringBuilder(charArray.length * 2);
        for (char c : charArray) {
            if (URI_AUTHORIZED_CHARS.indexOf(c) != -1) {
                sb.append(s.d(new byte[]{68}, "ab3539"));
                sb.append(Integer.toHexString(c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static String encodeVLCUri(Uri uri) {
        return encodeVLCString(uri.toString());
    }

    public static String[] getABIList() {
        return new String[]{Build.CPU_ABI, Build.CPU_ABI2};
    }

    @TargetApi(21)
    public static String[] getABIList21() {
        String[] strArr = Build.SUPPORTED_ABIS;
        return (strArr == null || strArr.length == 0) ? getABIList() : strArr;
    }

    public static String getErrorMsg() {
        return errorMsg;
    }

    public static MachineSpecs getMachineSpecs() {
        return machineSpecs;
    }

    private static String getString(ByteBuffer byteBuffer) {
        char c;
        StringBuilder sb = new StringBuilder(byteBuffer.limit());
        while (byteBuffer.remaining() > 0 && (c = (char) byteBuffer.get()) != 0) {
            sb.append(c);
        }
        return sb.toString();
    }

    public static byte[] getThumbnail(LibVLC libVLC, Uri uri, int i, int i2) {
        if (uri.getLastPathSegment().endsWith(s.d(new byte[]{76, 8, 75, 93}, "ba827b"))) {
            uri = Uri.parse(s.d(new byte[]{5, 71, 80, 17, 88, 94, 17, 9, 87, 10, Ascii.CAN, 73}, "a14b13") + uri.getEncodedPath());
        }
        Media media = new Media(libVLC, uri);
        byte[] thumbnail = getThumbnail(media, i, i2);
        media.release();
        return thumbnail;
    }

    private static int getUleb128(ByteBuffer byteBuffer) {
        byte b;
        int i = 0;
        do {
            b = byteBuffer.get();
            i = (i << 7) | (b & Byte.MAX_VALUE);
        } while ((b & 128) > 0);
        return i;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(28:5|(4:8|(2:10|11)(2:13|(2:15|16)(2:17|(2:19|20)(2:21|(2:23|24)(2:25|(2:27|28)(1:29)))))|12|6)|30|31|(2:33|(31:35|(1:222)(1:39)|(1:221)(1:43)|(1:45)(1:220)|46|(1:48)(1:(1:218)(1:219))|49|(1:51)(1:216)|52|53|54|55|56|57|(2:58|(3:59|60|(17:62|(15:98|(1:100)(3:101|(2:107|(1:109)(2:110|(3:115|116|(1:118))(1:114)))|104)|66|(1:95)|70|(8:72|(1:76)|77|78|(1:80)|81|(2:92|93)(4:85|86|87|89)|90)|94|77|78|(0)|81|(1:83)|92|93|90)|65|66|(1:68)|95|70|(0)|94|77|78|(0)|81|(0)|92|93|90)(1:119)))|120|121|(1:123)(1:199)|124|(1:(8:(2:162|159)|(6:(1:157)|135|(1:140)|141|(3:143|(2:148|(1:151))(1:146)|147)|(1:154))(1:133)|134|135|(2:137|140)|141|(0)|(1:154))(1:(9:158|159|(0)|(2:157|134)|135|(0)|141|(0)|(0))(8:130|(0)|(0)|135|(0)|141|(0)|(0))))|163|164|165|166|167|168|169|(4:171|172|173|174)|177|173|174))(1:224)|223|53|54|55|56|57|(2:58|(4:59|60|(0)(0)|90))|120|121|(0)(0)|124|(0)|163|164|165|166|167|168|169|(0)|177|173|174) */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x04b2, code lost:
    
        ijiami_1011.s.s.s.d(new byte[]{34, 88, com.google.common.base.Ascii.ETB, 9, 1, 19, 15, 10, 70, 16, 81, 15, 15, 83, 66, 8, 4, 75, 8, 8, 71, 93, com.google.common.base.Ascii.ETB, 37, 49, 98, 66, 3, com.google.common.base.Ascii.ETB, 86, 16, 16, 87, 94, 84, com.google.common.base.Ascii.US, com.google.common.primitives.SignedBytes.MAX_POWER_OF_TWO}, "a7bee3");
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x048d, code lost:
    
        ijiami_1011.s.s.s.d(new byte[]{122, 13, 68, 91, 87, 70, 15, 10, 70, 16, 71, 7, 75, 17, 84, com.google.common.base.Ascii.ETB, 94, 7, com.google.common.base.Ascii.EM, 12, 95, 69, 90, 70, 122, 50, 100, com.google.common.base.Ascii.ETB, 85, com.google.common.base.Ascii.DC4, 4, com.google.common.base.Ascii.DC4, 71, 85, 89, 5, com.google.common.primitives.SignedBytes.MAX_POWER_OF_TWO, 67}, "9b173f");
        r13 = new java.lang.StringBuilder();
        r13.append(ijiami_1011.s.s.s.d(new byte[]{37, 82, 13, 93, 87, 86, 65, 17, 93, 16, 71, 7, 17, com.google.common.primitives.SignedBytes.MAX_POWER_OF_TWO, 1, 11, com.google.common.base.Ascii.DC2}, "c3d122"));
        r13.append("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0482, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0480, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x047b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x047c, code lost:
    
        r12 = r5;
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0534, code lost:
    
        close(r1);
        close(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x053a, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x04b0, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0489, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0484, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0485, code lost:
    
        r1 = null;
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x032a, code lost:
    
        r1 = r16;
        r2 = r17;
        r6 = r18;
        r7 = r19;
        r3 = null;
        r5 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0333, code lost:
    
        r9 = false;
        r10 = false;
        r11 = -1.0f;
        r21 = false;
        r23 = false;
        r24 = 0;
        r5 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0326, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0327, code lost:
    
        r12 = r5;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0348, code lost:
    
        r1 = r16;
        r2 = r17;
        r6 = r18;
        r7 = r19;
        r3 = null;
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x033e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x033f, code lost:
    
        r3 = null;
        r12 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0317 A[EDGE_INSN: B:119:0x0317->B:120:0x0317 BREAK  A[LOOP:1: B:58:0x0199->B:91:0x030f, LOOP_LABEL: LOOP:1: B:58:0x0199->B:91:0x030f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x043a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x046d A[Catch: all -> 0x0475, NumberFormatException -> 0x048b, IOException -> 0x04b2, TRY_LEAVE, TryCatch #9 {all -> 0x0475, blocks: (B:169:0x0467, B:171:0x046d, B:182:0x048d, B:179:0x04b2), top: B:164:0x0450 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a1 A[Catch: all -> 0x0245, IOException -> 0x0317, TryCatch #16 {IOException -> 0x0317, all -> 0x0245, blocks: (B:60:0x019b, B:62:0x01a1, B:66:0x025b, B:68:0x026c, B:70:0x0280, B:72:0x0291, B:74:0x02a4, B:78:0x02bd, B:80:0x02ce, B:83:0x02d5, B:85:0x02ee, B:87:0x0300, B:96:0x01b3, B:98:0x01cb, B:101:0x01e1, B:105:0x01f3, B:107:0x0207, B:110:0x021b, B:112:0x022e, B:116:0x0248), top: B:59:0x019b }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0291 A[Catch: all -> 0x0245, IOException -> 0x0317, TryCatch #16 {IOException -> 0x0317, all -> 0x0245, blocks: (B:60:0x019b, B:62:0x01a1, B:66:0x025b, B:68:0x026c, B:70:0x0280, B:72:0x0291, B:74:0x02a4, B:78:0x02bd, B:80:0x02ce, B:83:0x02d5, B:85:0x02ee, B:87:0x0300, B:96:0x01b3, B:98:0x01cb, B:101:0x01e1, B:105:0x01f3, B:107:0x0207, B:110:0x021b, B:112:0x022e, B:116:0x0248), top: B:59:0x019b }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02ce A[Catch: all -> 0x0245, IOException -> 0x0317, TryCatch #16 {IOException -> 0x0317, all -> 0x0245, blocks: (B:60:0x019b, B:62:0x01a1, B:66:0x025b, B:68:0x026c, B:70:0x0280, B:72:0x0291, B:74:0x02a4, B:78:0x02bd, B:80:0x02ce, B:83:0x02d5, B:85:0x02ee, B:87:0x0300, B:96:0x01b3, B:98:0x01cb, B:101:0x01e1, B:105:0x01f3, B:107:0x0207, B:110:0x021b, B:112:0x022e, B:116:0x0248), top: B:59:0x019b }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02d5 A[Catch: all -> 0x0245, IOException -> 0x0317, TryCatch #16 {IOException -> 0x0317, all -> 0x0245, blocks: (B:60:0x019b, B:62:0x01a1, B:66:0x025b, B:68:0x026c, B:70:0x0280, B:72:0x0291, B:74:0x02a4, B:78:0x02bd, B:80:0x02ce, B:83:0x02d5, B:85:0x02ee, B:87:0x0300, B:96:0x01b3, B:98:0x01cb, B:101:0x01e1, B:105:0x01f3, B:107:0x0207, B:110:0x021b, B:112:0x022e, B:116:0x0248), top: B:59:0x019b }] */
    /* JADX WARN: Type inference failed for: r12v32, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v64 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean hasCompatibleCPU(android.content.Context r26) {
        /*
            Method dump skipped, instructions count: 1978
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.videolan.libvlc.VLCUtil.hasCompatibleCPU(android.content.Context):boolean");
    }

    private static native byte[] nativeGetThumbnail(Media media, int i, int i2);

    private static boolean readArmAttributes(RandomAccessFile randomAccessFile, ElfData elfData) {
        byte[] bArr = new byte[elfData.sh_size];
        randomAccessFile.seek(elfData.sh_offset);
        randomAccessFile.readFully(bArr);
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        wrap.order(elfData.order);
        if (wrap.get() != 65) {
            return false;
        }
        while (true) {
            if (wrap.remaining() <= 0) {
                break;
            }
            int position = wrap.position();
            int i = wrap.getInt();
            if (getString(wrap).equals(s.d(new byte[]{2, 85, 88, 85, 89}, "c0970c"))) {
                while (wrap.position() < position + i) {
                    int position2 = wrap.position();
                    byte b = wrap.get();
                    int i2 = wrap.getInt();
                    if (b != 1) {
                        wrap.position(position2 + i2);
                    } else {
                        while (wrap.position() < position2 + i2) {
                            int uleb128 = getUleb128(wrap);
                            if (uleb128 == 6) {
                                elfData.att_arch = CPU_archs[getUleb128(wrap)];
                            } else if (uleb128 == 27) {
                                getUleb128(wrap);
                                elfData.att_fpu = true;
                            } else {
                                int i3 = uleb128 % 128;
                                if (i3 == 4 || i3 == 5 || i3 == 32 || (i3 > 32 && (i3 & 1) != 0)) {
                                    getString(wrap);
                                } else {
                                    getUleb128(wrap);
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    private static boolean readHeader(RandomAccessFile randomAccessFile, ElfData elfData) {
        byte b;
        byte[] bArr = new byte[52];
        randomAccessFile.readFully(bArr);
        if (bArr[0] != Byte.MAX_VALUE || bArr[1] != 69 || bArr[2] != 76 || bArr[3] != 70 || ((b = bArr[4]) != 1 && b != 2)) {
            Log.e(TAG, s.d(new byte[]{117, 121, 114, 67, 95, 83, 0, 1, 87, 66, Ascii.ETB, 15, 94, 67, 85, 15, 94, 82}, "054c76"));
            return false;
        }
        elfData.is64bits = b == 2;
        elfData.order = bArr[5] == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        wrap.order(elfData.order);
        elfData.e_machine = wrap.getShort(18);
        elfData.e_shoff = wrap.getInt(32);
        elfData.e_shnum = wrap.getShort(48);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static ElfData readLib(File file) {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        Object[] objArr = 0;
        try {
            RandomAccessFile randomAccessFile3 = new RandomAccessFile(file, s.d(new byte[]{74}, "8202d1"));
            try {
                ElfData elfData = new ElfData();
                if (!readHeader(randomAccessFile3, elfData)) {
                    close(randomAccessFile3);
                    return null;
                }
                int i = elfData.e_machine;
                if (i != 3 && i != 8) {
                    if (i == 40) {
                        randomAccessFile3.close();
                        randomAccessFile = new RandomAccessFile(file, s.d(new byte[]{Ascii.SYN}, "d3ca37"));
                        try {
                            try {
                                if (!readSection(randomAccessFile, elfData)) {
                                    close(randomAccessFile);
                                    return null;
                                }
                                randomAccessFile.close();
                                randomAccessFile3 = new RandomAccessFile(file, s.d(new byte[]{67}, "19d08c"));
                                boolean readArmAttributes = readArmAttributes(randomAccessFile3, elfData);
                                close(randomAccessFile3);
                                if (readArmAttributes) {
                                    return elfData;
                                }
                                return null;
                            } catch (IOException e) {
                                e = e;
                                e.printStackTrace();
                                close(randomAccessFile);
                                return null;
                            }
                        } catch (Throwable th) {
                            th = th;
                            randomAccessFile2 = randomAccessFile;
                            close(randomAccessFile2);
                            throw th;
                        }
                    }
                    if (i != 62 && i != 183) {
                        close(randomAccessFile3);
                        return null;
                    }
                }
                close(randomAccessFile3);
                return elfData;
            } catch (IOException e2) {
                e = e2;
                randomAccessFile = randomAccessFile3;
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile2 = randomAccessFile3;
                close(randomAccessFile2);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            randomAccessFile = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static boolean readSection(RandomAccessFile randomAccessFile, ElfData elfData) {
        byte[] bArr = new byte[40];
        randomAccessFile.seek(elfData.e_shoff);
        for (int i = 0; i < elfData.e_shnum; i++) {
            randomAccessFile.readFully(bArr);
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            wrap.order(elfData.order);
            if (wrap.getInt(4) == SHT_ARM_ATTRIBUTES) {
                elfData.sh_offset = wrap.getInt(16);
                elfData.sh_size = wrap.getInt(20);
                return true;
            }
        }
        return false;
    }

    @TargetApi(9)
    private static File searchLibrary(ApplicationInfo applicationInfo) {
        String str;
        String d;
        String[] split = (applicationInfo.flags & 1) != 0 ? System.getProperty(s.d(new byte[]{88, 82, 71, 86, Ascii.GS, 90, 8, 7, SignedBytes.MAX_POWER_OF_TWO, 81, 69, Ascii.US, Ascii.FS, 67, 80, 67, 91}, "231736")).split(s.d(new byte[]{12}, "6f19aa")) : new String[]{applicationInfo.nativeLibraryDir};
        if (split[0] == null) {
            str = TAG;
            d = s.d(new byte[]{85, 82, 8, Ascii.DC4, SignedBytes.MAX_POWER_OF_TWO, 68, 7, 12, 92, 84, Ascii.ETB, 10, 95, 81, Ascii.DC4, 82, 70, Ascii.GS, 65, Ascii.NAK, 83, 68, 95}, "63f34d");
        } else {
            for (String str2 : split) {
                File file = new File(str2, s.d(new byte[]{14, 88, 6, 19, 91, 82, 11, 11, 91, Ascii.RS, 68, 9}, "b1de71"));
                if (file.exists() && file.canRead()) {
                    return file;
                }
            }
            str = TAG;
            d = s.d(new byte[]{102, 35, 106, 123, 121, 123, 38, 95, Ascii.DC2, 115, 86, 8, Ascii.SYN, Ascii.SYN, Ascii.CAN, 83, 89, 91, 5, 69, 65, 88, 86, Ascii.DC4, 84, 6, Ascii.CAN, 89, 89, 87, 19, 4, SignedBytes.MAX_POWER_OF_TWO, 73}, "1b8505");
        }
        Log.e(str, d);
        return null;
    }

    public static byte[] getThumbnail(Media media, int i, int i2) {
        media.addOption(s.d(new byte[]{88, 90, 12, 78, 84, 16, 5, 12, 93}, "b4cc5e"));
        media.addOption(s.d(new byte[]{10, 87, 95, 79, 71, 17, Ascii.DC4}, "090b4a"));
        media.addOption(s.d(new byte[]{15, 92, 90, Ascii.NAK, 89, SignedBytes.MAX_POWER_OF_TWO, 5}, "525863"));
        media.addOption(s.d(new byte[]{12, 88, 13, 17, 76, 66, 76, 3, 83, 67, 67, 75, 69, 84, 6, 10}, "61ca96"));
        return nativeGetThumbnail(media, i, i2);
    }
}
