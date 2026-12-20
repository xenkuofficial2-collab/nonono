package com.google.ai.edge.litert;

import defpackage.xYdseCv;

/* loaded from: classes.dex */
public final class TensorBuffer extends JniHandle {
    public static final Companion Companion = new Companion(null);

    static {
        System.loadLibrary("litert_jni");
    }

    public TensorBuffer(long j) {
        super(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeDestroy(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native boolean[] nativeReadBoolean(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native float[] nativeReadFloat(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int[] nativeReadInt(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native byte[] nativeReadInt8(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long[] nativeReadLong(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeWriteBoolean(long j, boolean[] zArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeWriteFloat(long j, float[] fArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeWriteInt(long j, int[] iArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeWriteInt8(long j, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeWriteLong(long j, long[] jArr);

    @Override // com.google.ai.edge.litert.JniHandle
    public void destroy() {
        Companion.nativeDestroy(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven());
    }

    public final boolean[] readBoolean() {
        assertNotDestroyed();
        return Companion.nativeReadBoolean(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven());
    }

    public final float[] readFloat() {
        assertNotDestroyed();
        return Companion.nativeReadFloat(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven());
    }

    public final int[] readInt() {
        assertNotDestroyed();
        return Companion.nativeReadInt(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven());
    }

    public final byte[] readInt8() {
        assertNotDestroyed();
        return Companion.nativeReadInt8(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven());
    }

    public final long[] readLong() {
        assertNotDestroyed();
        return Companion.nativeReadLong(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven());
    }

    public final void writeBoolean(boolean[] zArr) {
        zArr.getClass();
        assertNotDestroyed();
        Companion.nativeWriteBoolean(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven(), zArr);
    }

    public final void writeFloat(float[] fArr) {
        fArr.getClass();
        assertNotDestroyed();
        Companion.nativeWriteFloat(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven(), fArr);
    }

    public final void writeInt(int[] iArr) {
        iArr.getClass();
        assertNotDestroyed();
        Companion.nativeWriteInt(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven(), iArr);
    }

    public final void writeInt8(byte[] bArr) {
        bArr.getClass();
        assertNotDestroyed();
        Companion.nativeWriteInt8(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven(), bArr);
    }

    public final void writeLong(long[] jArr) {
        jArr.getClass();
        assertNotDestroyed();
        Companion.nativeWriteLong(getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven(), jArr);
    }

    public static final class Companion {
        public /* synthetic */ Companion(xYdseCv xydsecv) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeDestroy(long j) {
            TensorBuffer.nativeDestroy(j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean[] nativeReadBoolean(long j) {
            return TensorBuffer.nativeReadBoolean(j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] nativeReadFloat(long j) {
            return TensorBuffer.nativeReadFloat(j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int[] nativeReadInt(long j) {
            return TensorBuffer.nativeReadInt(j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final byte[] nativeReadInt8(long j) {
            return TensorBuffer.nativeReadInt8(j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long[] nativeReadLong(long j) {
            return TensorBuffer.nativeReadLong(j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeWriteBoolean(long j, boolean[] zArr) {
            TensorBuffer.nativeWriteBoolean(j, zArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeWriteFloat(long j, float[] fArr) {
            TensorBuffer.nativeWriteFloat(j, fArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeWriteInt(long j, int[] iArr) {
            TensorBuffer.nativeWriteInt(j, iArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeWriteInt8(long j, byte[] bArr) {
            TensorBuffer.nativeWriteInt8(j, bArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nativeWriteLong(long j, long[] jArr) {
            TensorBuffer.nativeWriteLong(j, jArr);
        }

        private Companion() {
        }
    }
}
