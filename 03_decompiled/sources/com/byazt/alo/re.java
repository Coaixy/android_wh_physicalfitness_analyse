package com.byazt.alo;

import android.util.ArrayMap;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.RequiresApi;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.DigestException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

@com.byazt.od.st(st = {0, 1, 212, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class re {
    public static final HashMap<String, SparseArray<t>> st = new HashMap<>();

    @com.byazt.od.st(st = {0, 1, 212, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public static class st implements m {
        public final MessageDigest[] st;

        public st(MessageDigest[] messageDigestArr) {
            this.st = messageDigestArr;
        }

        @Override // com.byazt.alo.m
        public void st(ByteBuffer byteBuffer) {
            ByteBuffer slice = byteBuffer.slice();
            for (MessageDigest messageDigest : this.st) {
                slice.position(0);
                messageDigest.update(slice);
            }
        }
    }

    private static int eb(int i) {
        if (i == 1) {
            return 32;
        }
        if (i == 2) {
            return 64;
        }
        if (i == 3) {
            return 32;
        }
        throw new IllegalArgumentException("Unknown content digest algorthm: ".concat(String.valueOf(i)));
    }

    private static int ix(int i, int i2) {
        if (i == 1) {
            if (i2 == 1) {
                return 0;
            }
            if (i2 == 2 || i2 == 3) {
                return -1;
            }
            throw new IllegalArgumentException("Unknown digestAlgorithm2: ".concat(String.valueOf(i2)));
        }
        if (i == 2) {
            if (i2 != 1) {
                if (i2 == 2) {
                    return 0;
                }
                if (i2 != 3) {
                    throw new IllegalArgumentException("Unknown digestAlgorithm2: ".concat(String.valueOf(i2)));
                }
            }
            return 1;
        }
        if (i != 3) {
            throw new IllegalArgumentException("Unknown digestAlgorithm1: ".concat(String.valueOf(i)));
        }
        if (i2 == 1) {
            return 1;
        }
        if (i2 == 2) {
            return -1;
        }
        if (i2 == 3) {
            return 0;
        }
        throw new IllegalArgumentException("Unknown digestAlgorithm2: ".concat(String.valueOf(i2)));
    }

    public static Pair<String, ? extends AlgorithmParameterSpec> k(int i) {
        if (i != 513) {
            if (i == 514) {
                return Pair.create("SHA512withECDSA", null);
            }
            if (i != 769) {
                if (i != 1057) {
                    if (i != 1059) {
                        if (i != 1061) {
                            switch (i) {
                                case 257:
                                    return Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                                case 258:
                                    return Pair.create("SHA512withRSA/PSS", new PSSParameterSpec(MessageDigestAlgorithms.SHA_512, "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                                case 259:
                                    break;
                                case 260:
                                    return Pair.create("SHA512withRSA", null);
                                default:
                                    throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i));
                            }
                        }
                    }
                }
                return Pair.create("SHA256withRSA", null);
            }
            return Pair.create("SHA256withDSA", null);
        }
        return Pair.create("SHA256withECDSA", null);
    }

    public static String l(int i) {
        if (i == 513 || i == 514) {
            return "EC";
        }
        if (i == 769) {
            return "DSA";
        }
        if (i == 1057) {
            return "RSA";
        }
        if (i == 1059) {
            return "EC";
        }
        if (i == 1061) {
            return "DSA";
        }
        switch (i) {
            case 257:
            case 258:
            case 259:
            case 260:
                return "RSA";
            default:
                throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i));
        }
    }

    @RequiresApi(api = 21)
    public static void st(Map<Integer, byte[]> map, RandomAccessFile randomAccessFile, t tVar) throws SecurityException {
        if (map.isEmpty()) {
            throw new SecurityException("No digests provided");
        }
        ArrayMap arrayMap = new ArrayMap();
        boolean z = true;
        if (map.containsKey(1)) {
            arrayMap.put(1, map.get(1));
        }
        if (map.containsKey(2)) {
            arrayMap.put(2, map.get(2));
        }
        boolean z2 = false;
        if (!arrayMap.isEmpty()) {
            try {
                st(arrayMap, randomAccessFile.getFD(), tVar);
                z = false;
            } catch (IOException e) {
                throw new SecurityException("Cannot get FD", e);
            }
        }
        if (map.containsKey(3)) {
            st(map.get(3), randomAccessFile, tVar);
        } else {
            z2 = z;
        }
        if (z2) {
            throw new SecurityException("No known digest exists for integrity check");
        }
    }

    private static void l(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    public static String ix(int i) {
        if (i == 1) {
            return "SHA-256";
        }
        if (i == 2) {
            return MessageDigestAlgorithms.SHA_512;
        }
        if (i != 3) {
            throw new IllegalArgumentException("Unknown content digest algorthm: ".concat(String.valueOf(i)));
        }
        return "SHA-256";
    }

    public static byte[] ix(ByteBuffer byteBuffer) throws IOException {
        int i = byteBuffer.getInt();
        if (i >= 0) {
            if (i <= byteBuffer.remaining()) {
                byte[] bArr = new byte[i];
                byteBuffer.get(bArr);
                return bArr;
            }
            throw new IOException("Underflow while reading length-prefixed value. Length: " + i + ", available: " + byteBuffer.remaining());
        }
        throw new IOException("Negative length");
    }

    private static void st(Map<Integer, byte[]> map, FileDescriptor fileDescriptor, t tVar) throws SecurityException {
        sl slVar = new sl(fileDescriptor, 0L, tVar.ix);
        long j = tVar.l;
        sl slVar2 = new sl(fileDescriptor, j, tVar.k - j);
        ByteBuffer duplicate = tVar.eb.duplicate();
        duplicate.order(ByteOrder.LITTLE_ENDIAN);
        q.st(duplicate, tVar.ix);
        dm dmVar = new dm(duplicate);
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        try {
            byte[][] st2 = st(iArr, new v[]{slVar, slVar2, dmVar});
            for (int i2 = 0; i2 < size; i2++) {
                int i3 = iArr[i2];
                if (!MessageDigest.isEqual(map.get(Integer.valueOf(i3)), st2[i2])) {
                    throw new SecurityException(ix(i3) + " digest of contents did not verify");
                }
            }
        } catch (DigestException e) {
            throw new SecurityException("Failed to compute digest(s) of contents", e);
        }
    }

    private static byte[][] st(int[] iArr, v[] vVarArr) throws DigestException {
        String str;
        v[] vVarArr2 = vVarArr;
        long j = 0;
        long j2 = 0;
        for (v vVar : vVarArr2) {
            j2 += st(vVar.st());
        }
        if (j2 < 2097151) {
            int i = (int) j2;
            byte[][] bArr = new byte[iArr.length][];
            for (int i2 = 0; i2 < iArr.length; i2++) {
                byte[] bArr2 = new byte[(eb(iArr[i2]) * i) + 5];
                bArr2[0] = 90;
                st(i, bArr2, 1);
                bArr[i2] = bArr2;
            }
            byte[] bArr3 = new byte[5];
            bArr3[0] = -91;
            int length = iArr.length;
            MessageDigest[] messageDigestArr = new MessageDigest[length];
            int i3 = 0;
            while (true) {
                str = " digest not supported";
                if (i3 >= iArr.length) {
                    break;
                }
                String ix = ix(iArr[i3]);
                try {
                    messageDigestArr[i3] = MessageDigest.getInstance(ix);
                    i3++;
                } catch (NoSuchAlgorithmException e) {
                    throw new RuntimeException(ix + " digest not supported", e);
                }
            }
            st stVar = new st(messageDigestArr);
            int length2 = vVarArr2.length;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (i4 < length2) {
                v vVar2 = vVarArr2[i4];
                int i7 = length2;
                int i8 = i6;
                st stVar2 = stVar;
                String str2 = str;
                long st2 = vVar2.st();
                long j3 = j;
                while (st2 > j) {
                    int min = (int) Math.min(st2, 1048576L);
                    st(min, bArr3, 1);
                    for (int i9 = 0; i9 < length; i9++) {
                        messageDigestArr[i9].update(bArr3);
                    }
                    st stVar3 = stVar2;
                    try {
                        vVar2.st(stVar3, j3, min);
                        stVar2 = stVar3;
                        int i10 = 0;
                        while (i10 < iArr.length) {
                            int i11 = iArr[i10];
                            byte[] bArr4 = bArr3;
                            byte[] bArr5 = bArr[i10];
                            int eb = eb(i11);
                            v vVar3 = vVar2;
                            MessageDigest messageDigest = messageDigestArr[i10];
                            int i12 = length;
                            int digest = messageDigest.digest(bArr5, (i8 * eb) + 5, eb);
                            if (digest != eb) {
                                throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + digest);
                            }
                            i10++;
                            bArr3 = bArr4;
                            vVar2 = vVar3;
                            length = i12;
                        }
                        long j4 = min;
                        j3 += j4;
                        st2 -= j4;
                        i8++;
                        bArr3 = bArr3;
                        j = 0;
                    } catch (IOException e2) {
                        throw new DigestException("Failed to digest chunk #" + i8 + " of section #" + i5, e2);
                    }
                }
                i5++;
                i4++;
                vVarArr2 = vVarArr;
                i6 = i8;
                stVar = stVar2;
                str = str2;
                length2 = i7;
                j = 0;
            }
            String str3 = str;
            byte[][] bArr6 = new byte[iArr.length][];
            for (int i13 = 0; i13 < iArr.length; i13++) {
                int i14 = iArr[i13];
                byte[] bArr7 = bArr[i13];
                String ix2 = ix(i14);
                try {
                    bArr6[i13] = MessageDigest.getInstance(ix2).digest(bArr7);
                } catch (NoSuchAlgorithmException e3) {
                    throw new RuntimeException(ix2 + str3, e3);
                }
            }
            return bArr6;
        }
        throw new DigestException("Too many chunks: ".concat(String.valueOf(j2)));
    }

    public static byte[] st(byte[] bArr, long j, t tVar) throws SecurityException {
        if (bArr.length == 40) {
            ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            order.position(32);
            if (order.getLong() == j - (tVar.l - tVar.ix)) {
                return Arrays.copyOfRange(bArr, 0, 32);
            }
            throw new SecurityException("APK content size did not verify");
        }
        throw new SecurityException("Verity digest size is wrong: " + bArr.length);
    }

    private static void st(byte[] bArr, RandomAccessFile randomAccessFile, t tVar) throws SecurityException {
        try {
            if (Arrays.equals(st(bArr, randomAccessFile.length(), tVar), mi.st(randomAccessFile, tVar, new lg() { // from class: com.byazt.alo.re.1
                @Override // com.byazt.alo.lg
                public ByteBuffer st(int i) {
                    return ByteBuffer.allocate(i);
                }
            }).ix)) {
            } else {
                throw new SecurityException("APK verity digest of contents did not verify");
            }
        } catch (IOException | DigestException | NoSuchAlgorithmException e) {
            throw new SecurityException("Error during verification", e);
        }
    }

    public static Pair<ByteBuffer, Long> st(RandomAccessFile randomAccessFile) throws IOException, ax {
        Pair<ByteBuffer, Long> st2 = q.st(randomAccessFile);
        if (st2 != null) {
            return st2;
        }
        throw new ax("Not an APK file: ZIP End of Central Directory record not found");
    }

    public static long st(ByteBuffer byteBuffer, long j) throws ax {
        long st2 = q.st(byteBuffer);
        if (st2 <= j) {
            if (q.ix(byteBuffer) + st2 == j) {
                return st2;
            }
            throw new ax("ZIP Central Directory is not immediately followed by End of Central Directory");
        }
        throw new ax("ZIP Central Directory offset out of range: " + st2 + ". ZIP End of Central Directory offset: " + j);
    }

    private static long st(long j) {
        return (j + 1048575) / 1048576;
    }

    public static int st(int i, int i2) {
        return ix(st(i), st(i2));
    }

    public static int st(int i) {
        if (i == 513) {
            return 1;
        }
        if (i == 514) {
            return 2;
        }
        if (i == 769) {
            return 1;
        }
        if (i == 1057 || i == 1059 || i == 1061) {
            return 3;
        }
        switch (i) {
            case 257:
            case 259:
                return 1;
            case 258:
            case 260:
                return 2;
            default:
                throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i));
        }
    }

    public static ByteBuffer st(ByteBuffer byteBuffer, int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("start: ".concat(String.valueOf(i)));
        }
        if (i2 >= i) {
            int capacity = byteBuffer.capacity();
            if (i2 <= byteBuffer.capacity()) {
                int limit = byteBuffer.limit();
                int position = byteBuffer.position();
                try {
                    byteBuffer.position(0);
                    byteBuffer.limit(i2);
                    byteBuffer.position(i);
                    ByteBuffer slice = byteBuffer.slice();
                    slice.order(byteBuffer.order());
                    return slice;
                } finally {
                    byteBuffer.position(0);
                    byteBuffer.limit(limit);
                    byteBuffer.position(position);
                }
            }
            throw new IllegalArgumentException("end > capacity: " + i2 + " > " + capacity);
        }
        throw new IllegalArgumentException("end < start: " + i2 + " < " + i);
    }

    public static ByteBuffer st(ByteBuffer byteBuffer, int i) throws BufferUnderflowException {
        if (i >= 0) {
            int limit = byteBuffer.limit();
            int position = byteBuffer.position();
            int i2 = i + position;
            if (i2 >= position && i2 <= limit) {
                byteBuffer.limit(i2);
                try {
                    ByteBuffer slice = byteBuffer.slice();
                    slice.order(byteBuffer.order());
                    byteBuffer.position(i2);
                    return slice;
                } finally {
                    byteBuffer.limit(limit);
                }
            }
            throw new BufferUnderflowException();
        }
        throw new IllegalArgumentException("size: ".concat(String.valueOf(i)));
    }

    public static ByteBuffer st(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() >= 4) {
            int i = byteBuffer.getInt();
            if (i >= 0) {
                if (i <= byteBuffer.remaining()) {
                    return st(byteBuffer, i);
                }
                throw new IOException("Length-prefixed field longer than remaining buffer. Field length: " + i + ", remaining: " + byteBuffer.remaining());
            }
            throw new IllegalArgumentException("Negative length");
        }
        throw new IOException("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
    }

    public static void st(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i & 255);
        bArr[i2 + 1] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 3] = (byte) ((i >>> 24) & 255);
    }

    public static Pair<ByteBuffer, Long> st(RandomAccessFile randomAccessFile, long j) throws IOException, ax {
        if (j >= 32) {
            ByteBuffer allocate = ByteBuffer.allocate(24);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            allocate.order(byteOrder);
            randomAccessFile.seek(j - allocate.capacity());
            randomAccessFile.readFully(allocate.array(), allocate.arrayOffset(), allocate.capacity());
            if (allocate.getLong(8) != 2334950737559900225L || allocate.getLong(16) != 3617552046287187010L) {
                return null;
            }
            long j2 = allocate.getLong(0);
            if (j2 < allocate.capacity() || j2 > 2147483639) {
                throw new ax("APK Signing Block size out of range: ".concat(String.valueOf(j2)));
            }
            int i = (int) (8 + j2);
            long j3 = j - i;
            if (j3 >= 0) {
                ByteBuffer allocate2 = ByteBuffer.allocate(i);
                allocate2.order(byteOrder);
                randomAccessFile.seek(j3);
                randomAccessFile.readFully(allocate2.array(), allocate2.arrayOffset(), allocate2.capacity());
                long j4 = allocate2.getLong(0);
                if (j4 == j2) {
                    return Pair.create(allocate2, Long.valueOf(j3));
                }
                throw new ax("APK Signing Block sizes in header and footer do not match: " + j4 + " vs " + j2);
            }
            throw new ax("APK Signing Block offset out of range: ".concat(String.valueOf(j3)));
        }
        throw new ax("APK too small for APK Signing Block. ZIP Central Directory offset: ".concat(String.valueOf(j)));
    }

    public static void st(String str, RandomAccessFile randomAccessFile, int... iArr) throws ax, IOException {
        HashSet hashSet;
        int i;
        long j;
        int i2;
        ByteBuffer byteBuffer;
        String str2 = str;
        st.put(str2, new SparseArray<>());
        Pair<ByteBuffer, Long> st2 = st(randomAccessFile);
        ByteBuffer byteBuffer2 = (ByteBuffer) st2.first;
        long longValue = ((Long) st2.second).longValue();
        if (!q.st(randomAccessFile, longValue)) {
            long st3 = st(byteBuffer2, longValue);
            Pair<ByteBuffer, Long> st4 = st(randomAccessFile, st3);
            if (st4 == null) {
                return;
            }
            ByteBuffer byteBuffer3 = (ByteBuffer) st4.first;
            long longValue2 = ((Long) st4.second).longValue();
            l(byteBuffer3);
            int i3 = 8;
            ByteBuffer st5 = st(byteBuffer3, 8, byteBuffer3.capacity() - 24);
            HashSet hashSet2 = new HashSet();
            for (int i4 : iArr) {
                hashSet2.add(Integer.valueOf(i4));
            }
            while (st5.hasRemaining() && st5.remaining() >= i3) {
                long j2 = st5.getLong();
                if (j2 < 4 || j2 > 2147483647L) {
                    return;
                }
                int i5 = (int) j2;
                int position = st5.position() + i5;
                if (i5 > st5.remaining()) {
                    return;
                }
                int i6 = st5.getInt();
                if (hashSet2.contains(Integer.valueOf(i6))) {
                    hashSet = hashSet2;
                    i = position;
                    j = st3;
                    i2 = i3;
                    st.get(str2).put(i6, new t(st(st5, i5 - 4), longValue2, st3, longValue, byteBuffer2));
                    byteBuffer = st5;
                } else {
                    hashSet = hashSet2;
                    i = position;
                    j = st3;
                    i2 = i3;
                    byteBuffer = st5;
                }
                byteBuffer.position(i);
                hashSet2 = hashSet;
                st5 = byteBuffer;
                st3 = j;
                i3 = i2;
                str2 = str;
            }
            return;
        }
        throw new ax("ZIP64 APK not supported");
    }
}
