package com.kwad.components.core.pfmonitor;

import androidx.annotation.WorkerThread;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Stack;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class b {

    public interface a {
    }

    /* renamed from: com.kwad.components.core.pfmonitor.b$b, reason: collision with other inner class name */
    public interface InterfaceC0733b {
    }

    @WorkerThread
    public static com.kwad.components.core.pfmonitor.model.c a(File file, a aVar, int i, InterfaceC0733b interfaceC0733b) {
        int i2;
        if (!file.exists() || !file.isDirectory()) {
            com.kwad.sdk.core.d.c.w("DirectoryScanner", "目录不存在或不是有效目录: " + file.getAbsolutePath());
        }
        List synchronizedList = Collections.synchronizedList(new ArrayList());
        List synchronizedList2 = Collections.synchronizedList(new ArrayList());
        HashMap hashMap = new HashMap();
        Stack stack = new Stack();
        stack.push(file);
        while (true) {
            if (stack.isEmpty()) {
                break;
            }
            File file2 = (File) stack.pop();
            File[] listFiles = file2.listFiles();
            if (listFiles != null) {
                if (!file2.equals(file)) {
                    synchronizedList.add(new com.kwad.components.core.pfmonitor.model.d(file2, 0L, true));
                }
                for (File file3 : listFiles) {
                    if (file3.isDirectory()) {
                        stack.push(file3);
                    } else {
                        long length = file3.length();
                        com.kwad.components.core.pfmonitor.model.d dVar = new com.kwad.components.core.pfmonitor.model.d(file3, length, false);
                        synchronizedList.add(dVar);
                        a(dVar, i, synchronizedList2);
                        for (File parentFile = file3.getParentFile(); parentFile != null; parentFile = parentFile.getParentFile()) {
                            Long l = (Long) hashMap.get(parentFile);
                            if (l == null) {
                                hashMap.put(parentFile, Long.valueOf(length));
                            } else {
                                hashMap.put(parentFile, Long.valueOf(l.longValue() + length));
                            }
                        }
                    }
                }
            }
        }
        for (i2 = 0; i2 < synchronizedList.size(); i2++) {
            com.kwad.components.core.pfmonitor.model.d dVar2 = (com.kwad.components.core.pfmonitor.model.d) synchronizedList.get(i2);
            if (dVar2.isDirectory()) {
                Long l2 = (Long) hashMap.get(dVar2.getFile());
                if (l2 == null) {
                    l2 = 0L;
                }
                synchronizedList.set(i2, new com.kwad.components.core.pfmonitor.model.d(dVar2.getFile(), l2.longValue(), true));
            }
        }
        return new com.kwad.components.core.pfmonitor.model.c(synchronizedList, synchronizedList2);
    }

    private static void a(com.kwad.components.core.pfmonitor.model.d dVar, long j, List<com.kwad.components.core.pfmonitor.model.d> list) {
        if (!dVar.isDirectory() && dVar.getFile().length() / 1048576 >= j) {
            list.add(dVar);
        }
    }
}
