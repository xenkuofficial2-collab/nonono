package com.google.mediapipe.framework;

/* loaded from: classes2.dex */
public interface GlSyncToken {
    long nativeToken();

    void release();

    void waitOnCpu();

    void waitOnGpu();
}
