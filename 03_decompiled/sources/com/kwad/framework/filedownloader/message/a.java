package com.kwad.framework.filedownloader.message;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface a {

    /* renamed from: com.kwad.framework.filedownloader.message.a$a, reason: collision with other inner class name */
    public static class C0765a extends MessageSnapshot implements a {
        private final MessageSnapshot aBN;

        public C0765a(MessageSnapshot messageSnapshot) {
            super(messageSnapshot.getId());
            if (messageSnapshot.AG() != -3) {
                throw new IllegalArgumentException(com.kwad.framework.filedownloader.f.f.c("can't create the block complete message for id[%d], status[%d]", Integer.valueOf(messageSnapshot.getId()), Byte.valueOf(messageSnapshot.AG())));
            }
            this.aBN = messageSnapshot;
        }

        @Override // com.kwad.framework.filedownloader.message.c
        public final byte AG() {
            return (byte) 4;
        }

        @Override // com.kwad.framework.filedownloader.message.a
        public final MessageSnapshot CI() {
            return this.aBN;
        }
    }

    MessageSnapshot CI();
}
