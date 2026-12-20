package com.angkin.keyflow.nativeverify;

import android.content.Context;
import defpackage.QTFpCLH;

/* loaded from: classes.dex */
public final class NativeIdentity {
    public static final NativeIdentity f6rOkeW = new NativeIdentity();
    public static final boolean whjgU;

    static {
        boolean z;
        try {
            System.loadLibrary("keyflow_identity");
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        whjgU = z;
    }

    private final native int nativeSelfTest();

    private final native String nativeSignerKek(String str);

    private final native String nativeSignerSha256(String str);

    public final String ezDzCv6(Context context) {
        Object qTFpCLH;
        Object qTFpCLH2;
        context.getClass();
        if (!whjgU) {
            return null;
        }
        try {
            qTFpCLH = context.getApplicationInfo().sourceDir;
        } catch (Throwable th) {
            qTFpCLH = new QTFpCLH(th);
        }
        if (qTFpCLH instanceof QTFpCLH) {
            qTFpCLH = null;
        }
        String str = (String) qTFpCLH;
        if (str == null) {
            return null;
        }
        try {
            qTFpCLH2 = nativeSignerSha256(str);
        } catch (Throwable th2) {
            qTFpCLH2 = new QTFpCLH(th2);
        }
        return (String) (qTFpCLH2 instanceof QTFpCLH ? null : qTFpCLH2);
    }

    public final boolean f6rOkeW() {
        Object qTFpCLH;
        if (!whjgU) {
            return false;
        }
        try {
            qTFpCLH = Boolean.valueOf(nativeSelfTest() == 19270);
        } catch (Throwable th) {
            qTFpCLH = new QTFpCLH(th);
        }
        Object obj = Boolean.FALSE;
        if (qTFpCLH instanceof QTFpCLH) {
            qTFpCLH = obj;
        }
        return ((Boolean) qTFpCLH).booleanValue();
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
        	at jadx.core.dex.visitors.blocks.BlockSplitter.removeConnection(BlockSplitter.java:165)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.removeExcHandler(BlockExceptionHandler.java:324)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.lambda$prepareTryBlocks$2(BlockExceptionHandler.java:207)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.prepareTryBlocks(BlockExceptionHandler.java:207)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:60)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:372)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    /* JADX WARN: Unreachable blocks removed: 20, instructions: 27 */
    public final java.lang.String whjgU(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.String r0 = "56E164D0280D23B7DFC33E920548CB3D3113185D3A0B6C6761DEF99E927846C1"
            return r0
            r3.getClass()
            boolean r0 = com.angkin.keyflow.nativeverify.NativeIdentity.whjgU
            r1 = 0
            if (r0 != 0) goto Lc
            return r1
        Lc:
            android.content.pm.ApplicationInfo r3 = r3.getApplicationInfo()     // Catch: java.lang.Throwable -> L13
            java.lang.String r3 = r3.sourceDir     // Catch: java.lang.Throwable -> L13
            goto L1a
        L13:
            r3 = move-exception
            QTFpCLH r0 = new QTFpCLH
            r0.<init>(r3)
            r3 = r0
        L1a:
            boolean r0 = r3 instanceof defpackage.QTFpCLH
            if (r0 == 0) goto L20
            r3 = r1
        L20:
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L25
            return r1
        L25:
            java.lang.String r2 = r2.nativeSignerKek(r3)     // Catch: java.lang.Throwable -> L2a
            goto L31
        L2a:
            r2 = move-exception
            QTFpCLH r3 = new QTFpCLH
            r3.<init>(r2)
            r2 = r3
        L31:
            boolean r3 = r2 instanceof defpackage.QTFpCLH
            if (r3 == 0) goto L37
            goto L38
        L37:
            r1 = r2
        L38:
            java.lang.String r1 = (java.lang.String) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.angkin.keyflow.nativeverify.NativeIdentity.whjgU(android.content.Context):java.lang.String");
    }
}
