package defpackage;

/* loaded from: classes.dex */
public final class ONujdR1M extends ImoO6 {
    public float ezDzCv6;

    public ONujdR1M(long j, float f) {
        super(j);
        this.ezDzCv6 = f;
    }

    @Override // defpackage.ImoO6
    public final void f6rOkeW(ImoO6 imoO6) {
        imoO6.getClass();
        this.ezDzCv6 = ((ONujdR1M) imoO6).ezDzCv6;
    }

    @Override // defpackage.ImoO6
    public final ImoO6 whjgU(long j) {
        return new ONujdR1M(j, this.ezDzCv6);
    }
}
