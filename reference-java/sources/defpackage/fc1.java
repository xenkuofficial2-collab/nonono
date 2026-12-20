package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public class fc1 {
    public final long[] ezDzCv6;
    public final long[] f6rOkeW;
    public final long[] whjgU;

    public fc1() {
        fc1 fc1Var = ModelVideoImportPipeline.yzolvGg;
        this.f6rOkeW = Arrays.copyOf(fc1Var.f6rOkeW, 10);
        this.whjgU = Arrays.copyOf(fc1Var.whjgU, 10);
        this.ezDzCv6 = Arrays.copyOf(fc1Var.ezDzCv6, 10);
    }

    public void f6rOkeW(long[] jArr, long[] jArr2) {
        System.arraycopy(jArr2, 0, jArr, 0, 10);
    }

    public final void whjgU(fc1 fc1Var, int i) {
        PoseTrack_RG1xsfDXV.YjE2wtb2(this.f6rOkeW, fc1Var.f6rOkeW, i);
        PoseTrack_RG1xsfDXV.YjE2wtb2(this.whjgU, fc1Var.whjgU, i);
        PoseTrack_RG1xsfDXV.YjE2wtb2(this.ezDzCv6, fc1Var.ezDzCv6, i);
    }

    public fc1(long[] jArr, long[] jArr2, long[] jArr3) {
        this.f6rOkeW = jArr;
        this.whjgU = jArr2;
        this.ezDzCv6 = jArr3;
    }
}
