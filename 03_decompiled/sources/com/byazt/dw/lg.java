package com.byazt.dw;

@com.byazt.od.st(st = {0, 1, 25, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg extends re {
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        if (r0.st() != com.byazt.pob.ix.METHOD) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        r0 = (com.byazt.aw.m) r0;
        r1 = new java.util.LinkedList();
        r2 = new java.util.LinkedList();
        r11 = r11.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005a, code lost:
    
        if (r11.hasNext() == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        r4 = (com.byazt.zle.st) r11.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        if (r4.st() != com.byazt.pob.k.COMMA) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        r2.addLast(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        r1.add(com.byazt.lu.ix.st(r2, r8, r9));
        r2.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007d, code lost:
    
        if (r2.isEmpty() != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007f, code lost:
    
        r1.add(com.byazt.lu.ix.st(r2, r8, r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0086, code lost:
    
        r0.st((com.byazt.zle.st[]) r1.toArray(new com.byazt.zle.st[r1.size()]));
        r0.st(true);
        r9 = r9 + 1;
        r10.push(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009d, code lost:
    
        r10.push(com.byazt.lu.ix.st(r11, r8, r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a5, code lost:
    
        return r9 + 1;
     */
    @Override // com.byazt.dw.re
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int st(java.lang.String r8, int r9, java.util.Deque<com.byazt.zle.st> r10, com.byazt.jo.st r11) {
        /*
            r7 = this;
            r0 = 41
            char r1 = r7.st(r9, r8)
            if (r0 == r1) goto Ld
            int r8 = r11.st(r8, r9, r10)
            return r8
        Ld:
            java.util.LinkedList r11 = new java.util.LinkedList
            r11.<init>()
        L12:
            java.lang.Object r0 = r10.pollFirst()
            com.byazt.zle.st r0 = (com.byazt.zle.st) r0
            if (r0 == 0) goto L3b
            com.byazt.pob.eb r1 = r0.st()
            com.byazt.pob.k r2 = com.byazt.pob.k.LEFT_PAREN
            if (r1 == r2) goto L3b
            boolean r1 = r0 instanceof com.byazt.aw.m
            if (r1 == 0) goto L37
            com.byazt.pob.eb r1 = r0.st()
            com.byazt.pob.ix r2 = com.byazt.pob.ix.METHOD
            if (r1 != r2) goto L37
            r1 = r0
            com.byazt.aw.m r1 = (com.byazt.aw.m) r1
            boolean r1 = r1.l()
            if (r1 == 0) goto L3b
        L37:
            r11.addFirst(r0)
            goto L12
        L3b:
            if (r0 == 0) goto La6
            com.byazt.pob.eb r1 = r0.st()
            com.byazt.pob.ix r2 = com.byazt.pob.ix.METHOD
            r3 = 1
            if (r1 != r2) goto L9d
            com.byazt.aw.m r0 = (com.byazt.aw.m) r0
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            java.util.LinkedList r2 = new java.util.LinkedList
            r2.<init>()
            java.util.Iterator r11 = r11.iterator()
        L56:
            boolean r4 = r11.hasNext()
            if (r4 == 0) goto L79
            java.lang.Object r4 = r11.next()
            com.byazt.zle.st r4 = (com.byazt.zle.st) r4
            com.byazt.pob.eb r5 = r4.st()
            com.byazt.pob.k r6 = com.byazt.pob.k.COMMA
            if (r5 != r6) goto L75
            com.byazt.zle.st r4 = com.byazt.lu.ix.st(r2, r8, r9)
            r1.add(r4)
            r2.clear()
            goto L56
        L75:
            r2.addLast(r4)
            goto L56
        L79:
            boolean r11 = r2.isEmpty()
            if (r11 != 0) goto L86
            com.byazt.zle.st r8 = com.byazt.lu.ix.st(r2, r8, r9)
            r1.add(r8)
        L86:
            int r8 = r1.size()
            com.byazt.zle.st[] r8 = new com.byazt.zle.st[r8]
            java.lang.Object[] r8 = r1.toArray(r8)
            com.byazt.zle.st[] r8 = (com.byazt.zle.st[]) r8
            r0.st(r8)
            r0.st(r3)
            int r9 = r9 + r3
            r10.push(r0)
            goto La5
        L9d:
            com.byazt.zle.st r8 = com.byazt.lu.ix.st(r11, r8, r9)
            r10.push(r8)
            int r9 = r9 + r3
        La5:
            return r9
        La6:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            r11 = 0
            java.lang.String r8 = r8.substring(r11, r9)
            r10.<init>(r8)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.dw.lg.st(java.lang.String, int, java.util.Deque, com.byazt.jo.st):int");
    }
}
