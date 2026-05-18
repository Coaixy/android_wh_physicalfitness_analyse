package com.byazt.jq;

import com.byazt.iq.f;
import com.byazt.iq.q;
import com.byazt.iq.sl;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface st {
    public static final st st = new st() { // from class: com.byazt.jq.st.1
        @Override // com.byazt.jq.st
        public void delete(File file) throws IOException {
            if (!file.delete() && file.exists()) {
                throw new IOException("failed to delete ".concat(String.valueOf(file)));
            }
        }

        @Override // com.byazt.jq.st
        public long eb(File file) {
            return file.length();
        }

        @Override // com.byazt.jq.st
        public f ix(File file) throws FileNotFoundException {
            try {
                return sl.ix(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return sl.ix(file);
            }
        }

        @Override // com.byazt.jq.st
        public boolean k(File file) {
            return file.exists();
        }

        @Override // com.byazt.jq.st
        public f l(File file) throws FileNotFoundException {
            try {
                return sl.l(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return sl.l(file);
            }
        }

        @Override // com.byazt.jq.st
        public void re(File file) throws IOException {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                throw new IOException("not a readable directory: ".concat(String.valueOf(file)));
            }
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    re(file2);
                }
                if (!file2.delete()) {
                    throw new IOException("failed to delete ".concat(String.valueOf(file2)));
                }
            }
        }

        @Override // com.byazt.jq.st
        public q st(File file) throws FileNotFoundException {
            return sl.st(file);
        }

        @Override // com.byazt.jq.st
        public void st(File file, File file2) throws IOException {
            delete(file2);
            if (file.renameTo(file2)) {
                return;
            }
            throw new IOException("failed to rename " + file + " to " + file2);
        }
    };

    void delete(File file) throws IOException;

    long eb(File file);

    f ix(File file) throws FileNotFoundException;

    boolean k(File file);

    f l(File file) throws FileNotFoundException;

    void re(File file) throws IOException;

    q st(File file) throws FileNotFoundException;

    void st(File file, File file2) throws IOException;
}
