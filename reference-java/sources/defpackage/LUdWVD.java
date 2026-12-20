package defpackage;

/* loaded from: classes2.dex */
public final class LUdWVD implements Comparable {
    public final boolean AAWjF6fH;
    public final boolean ADIKda;

    public LUdWVD(i42 i42Var, int i) {
        this.ADIKda = 1 == (i42Var.l844Z & 1);
        this.AAWjF6fH = MediaCodec_z42.BeCsUfuE(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        LUdWVD lUdWVD = (LUdWVD) obj;
        return y31.f6rOkeW.ul9uLJUM(this.AAWjF6fH, lUdWVD.AAWjF6fH).ul9uLJUM(this.ADIKda, lUdWVD.ADIKda).l844Z();
    }
}
