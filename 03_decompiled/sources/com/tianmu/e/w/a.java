package com.tianmu.e.w;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.weapon.p0.t;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static final AtomicReference<byte[]> f11106a = new AtomicReference<>();

    /* renamed from: com.tianmu.e.w.a$a, reason: collision with other inner class name */
    public static class C1130a extends InputStream {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        private final ByteBuffer f11107a;
        private int b = -1;

        public C1130a(@NonNull ByteBuffer byteBuffer) {
            this.f11107a = byteBuffer;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f11107a.remaining();
        }

        @Override // java.io.InputStream
        public void mark(int i) {
            synchronized (this) {
                this.b = this.f11107a.position();
            }
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f11107a.hasRemaining()) {
                return this.f11107a.get() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public void reset() {
            synchronized (this) {
                int i = this.b;
                if (i == -1) {
                    throw new IOException("Cannot reset to unset mark position");
                }
                this.f11107a.position(i);
            }
        }

        @Override // java.io.InputStream
        public long skip(long j) {
            if (!this.f11107a.hasRemaining()) {
                return -1L;
            }
            long min = Math.min(j, available());
            this.f11107a.position((int) (r0.position() + min));
            return min;
        }

        @Override // java.io.InputStream
        public int read(@NonNull byte[] bArr, int i, int i2) {
            if (!this.f11107a.hasRemaining()) {
                return -1;
            }
            int min = Math.min(i2, available());
            this.f11107a.get(bArr, i, min);
            return min;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        final int f11108a;
        final int b;
        final byte[] c;

        public b(@NonNull byte[] bArr, int i, int i2) {
            this.c = bArr;
            this.f11108a = i;
            this.b = i2;
        }
    }

    @Nullable
    private static b a(@NonNull ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly() || !byteBuffer.hasArray()) {
            return null;
        }
        return new b(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
    }

    public static ByteBuffer b(ByteBuffer byteBuffer) {
        return (ByteBuffer) byteBuffer.position(0);
    }

    @NonNull
    public static byte[] c(@NonNull ByteBuffer byteBuffer) {
        b a2 = a(byteBuffer);
        if (a2 != null && a2.f11108a == 0 && a2.b == a2.c.length) {
            return byteBuffer.array();
        }
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byte[] bArr = new byte[asReadOnlyBuffer.limit()];
        b(asReadOnlyBuffer);
        asReadOnlyBuffer.get(bArr);
        return bArr;
    }

    @NonNull
    public static InputStream d(@NonNull ByteBuffer byteBuffer) {
        return new C1130a(byteBuffer);
    }

    @NonNull
    public static ByteBuffer a(@NonNull File file) {
        long length = file.length();
        if (length > 2147483647L) {
            throw new IOException("File too large to map into memory");
        }
        if (length == 0) {
            throw new IOException("File unsuitable for memory mapping");
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, t.k);
        FileChannel channel = randomAccessFile.getChannel();
        MappedByteBuffer load = channel.map(FileChannel.MapMode.READ_ONLY, 0L, length).load();
        try {
            channel.close();
        } catch (IOException unused) {
        }
        try {
            randomAccessFile.close();
        } catch (IOException unused2) {
        }
        return load;
    }

    @NonNull
    public static ByteBuffer a(@NonNull InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        byte[] andSet = f11106a.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[16384];
        }
        while (true) {
            int read = inputStream.read(andSet);
            if (read < 0) {
                f11106a.set(andSet);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return b(ByteBuffer.allocateDirect(byteArray.length).put(byteArray));
            }
            byteArrayOutputStream.write(andSet, 0, read);
        }
    }

    public static void a(@NonNull ByteBuffer byteBuffer, @NonNull File file) {
        RandomAccessFile randomAccessFile;
        b(byteBuffer);
        FileChannel fileChannel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                fileChannel = randomAccessFile.getChannel();
                fileChannel.write(byteBuffer);
                fileChannel.force(false);
                fileChannel.close();
                randomAccessFile.close();
                try {
                    fileChannel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
            } catch (Throwable th) {
                th = th;
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (IOException unused4) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }
}
