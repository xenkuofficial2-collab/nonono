package com.google.ai.edge.litert;

import defpackage.Skjdi;

/* loaded from: classes.dex */
public interface NpuAcceleratorProvider {
    Object downloadLibrary(Skjdi skjdi);

    String getLibraryDir();

    boolean isDeviceSupported();

    boolean isLibraryReady();
}
