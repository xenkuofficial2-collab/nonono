package defpackage;

/* loaded from: classes2.dex */
public enum ta implements gn1 {
    UNSPECIFIED(0),
    CONNECTING(1),
    CONNECTED(2),
    DISCONNECTING(3),
    DISCONNECTED(4),
    SUSPENDED(5);

    public final int ADIKda;

    ta(int i) {
        this.ADIKda = i;
    }

    @Override // defpackage.gn1
    public final int f6rOkeW() {
        return this.ADIKda;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.ADIKda);
    }
}
