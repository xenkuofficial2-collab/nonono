package com.google.ai.edge.litert;

import android.content.Context;
import defpackage.RHta768t;
import defpackage.Skjdi;
import defpackage.xYdseCv;

/* loaded from: classes.dex */
public final class BuiltinNpuAcceleratorProvider implements NpuAcceleratorProvider {
    private final Context context;
    private final NpuCompatibilityChecker npuCompatibilityChecker;

    public BuiltinNpuAcceleratorProvider(Context context, NpuCompatibilityChecker npuCompatibilityChecker) {
        context.getClass();
        npuCompatibilityChecker.getClass();
        this.context = context;
        this.npuCompatibilityChecker = npuCompatibilityChecker;
    }

    @Override // com.google.ai.edge.litert.NpuAcceleratorProvider
    public Object downloadLibrary(Skjdi skjdi) {
        return RHta768t.f6rOkeW;
    }

    @Override // com.google.ai.edge.litert.NpuAcceleratorProvider
    public String getLibraryDir() {
        String str = this.context.getApplicationInfo().nativeLibraryDir;
        str.getClass();
        return str;
    }

    @Override // com.google.ai.edge.litert.NpuAcceleratorProvider
    public boolean isDeviceSupported() {
        return this.npuCompatibilityChecker.isDeviceSupported();
    }

    @Override // com.google.ai.edge.litert.NpuAcceleratorProvider
    public boolean isLibraryReady() {
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BuiltinNpuAcceleratorProvider(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ BuiltinNpuAcceleratorProvider(Context context, NpuCompatibilityChecker npuCompatibilityChecker, int i, xYdseCv xydsecv) {
        this(context, (i & 2) != 0 ? NpuCompatibilityChecker.Companion.getDefault() : npuCompatibilityChecker);
    }
}
