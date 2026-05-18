package com.byazt.gk;

import java.util.LinkedList;

@com.byazt.od.st(st = {0, 1, 1488, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static final LinkedList<com.byazt.oyg.st> st = new LinkedList<>();
    public static final LinkedList<com.byazt.oyg.st> ix = new LinkedList<>();

    public static void st(com.byazt.oyg.st stVar) {
        LinkedList<com.byazt.oyg.st> linkedList = st;
        synchronized (linkedList) {
            try {
                if (linkedList.size() > 200) {
                    com.byazt.oyg.st poll = linkedList.poll();
                    com.byazt.oeb.m.ix("drop event in cache", null);
                    ix.add(poll);
                }
                linkedList.add(stVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void st() {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList<com.byazt.oyg.st> linkedList3 = st;
        synchronized (linkedList3) {
            linkedList.addAll(linkedList3);
            LinkedList<com.byazt.oyg.st> linkedList4 = ix;
            linkedList2.addAll(linkedList4);
            linkedList3.clear();
            linkedList4.clear();
        }
        while (!linkedList.isEmpty()) {
            com.byazt.yw.k.st((com.byazt.oyg.st) linkedList.poll());
        }
    }
}
