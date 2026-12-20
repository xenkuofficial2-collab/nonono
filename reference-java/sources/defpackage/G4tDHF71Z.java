package defpackage;

/* loaded from: classes.dex */
public final class G4tDHF71Z implements de0C1i {
    public final DataModel_V5wTnZ AAWjF6fH;
    public final UXKMcjV ADIKda;
    public long ETXmI;
    public boolean LyrUgTu;
    public Dr4CJZP QVd7WzeM;
    public long yzolvGg;

    public G4tDHF71Z(UXKMcjV uXKMcjV, Object obj, Dr4CJZP dr4CJZP, long j, long j2, boolean Ads_z) {
        Dr4CJZP dr4CJZP2;
        this.ADIKda = uXKMcjV;
        this.AAWjF6fH = EffectDef_lpDEzQ097.Nz1TwXGk(obj);
        if (dr4CJZP != null) {
            dr4CJZP2 = Timeline_lw0.LjzdkTaiR(dr4CJZP);
        } else {
            dr4CJZP2 = (Dr4CJZP) uXKMcjV.f6rOkeW.invoke(obj);
            dr4CJZP2.ul9uLJUM();
        }
        this.QVd7WzeM = dr4CJZP2;
        this.ETXmI = j;
        this.yzolvGg = j2;
        this.LyrUgTu = Ads_z;
    }

    public final Object ezDzCv6() {
        return this.ADIKda.whjgU.invoke(this.QVd7WzeM);
    }

    @Override // defpackage.de0C1i
    public final Object getValue() {
        return this.AAWjF6fH.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.AAWjF6fH.getValue() + ", velocity=" + ezDzCv6() + ", isRunning=" + this.LyrUgTu + ", lastFrameTimeNanos=" + this.ETXmI + ", finishedTimeNanos=" + this.yzolvGg + ')';
    }

    public /* synthetic */ G4tDHF71Z(UXKMcjV uXKMcjV, Object obj, Dr4CJZP dr4CJZP, int i) {
        this(uXKMcjV, obj, (i & 4) != 0 ? null : dr4CJZP, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }
}
