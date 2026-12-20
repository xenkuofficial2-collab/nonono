package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes2.dex */
public final class dx implements qu {
    public ow AAWjF6fH;
    public boolean ADIKda;
    public ByteBuffer ETXmI;
    public os HFMOOd6dn;
    public long LyrUgTu;
    public ByteBuffer QVd7WzeM;
    public os UgSSdblux;
    public float ezDzCv6;
    public os l844Z;
    public os pCMOplmOO;
    public float ul9uLJUM;
    public boolean wZgCypW;
    public int whjgU;
    public long yzolvGg;

    @Override // defpackage.qu
    public final void ADIKda(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            ow owVar = this.AAWjF6fH;
            owVar.getClass();
            this.yzolvGg += byteBuffer.remaining();
            zv zvVar = owVar.ADIKda;
            int remaining = byteBuffer.remaining();
            int f6rOkeW = remaining / (zvVar.f6rOkeW() * owVar.whjgU);
            zvVar.ezDzCv6(f6rOkeW);
            zvVar.ADIKda(byteBuffer, remaining);
            owVar.AAWjF6fH += f6rOkeW;
            owVar.whjgU();
        }
    }

    @Override // defpackage.qu
    public final long HFMOOd6dn(long j) {
        if (this.LyrUgTu < 1024) {
            return (long) (j / this.ezDzCv6);
        }
        long j2 = this.yzolvGg;
        this.AAWjF6fH.getClass();
        long f6rOkeW = j2 - (r2.ADIKda.f6rOkeW() * (r2.AAWjF6fH * r2.whjgU));
        int i = this.pCMOplmOO.f6rOkeW;
        int i2 = this.HFMOOd6dn.f6rOkeW;
        long j3 = this.LyrUgTu;
        return i == i2 ? to0.LjzdkTaiR(j, j3, f6rOkeW, RoundingMode.DOWN) : to0.LjzdkTaiR(j, j3 * i2, f6rOkeW * i, RoundingMode.DOWN);
    }

    @Override // defpackage.qu
    public final boolean UgSSdblux() {
        if (this.UgSSdblux.f6rOkeW != -1) {
            return Math.abs(this.ezDzCv6 + (-1.0f)) >= 1.0E-4f || Math.abs(this.ul9uLJUM + (-1.0f)) >= 1.0E-4f || this.UgSSdblux.f6rOkeW != this.l844Z.f6rOkeW;
        }
        return false;
    }

    @Override // defpackage.qu
    public final ByteBuffer ezDzCv6() {
        ow owVar = this.AAWjF6fH;
        if (owVar != null) {
            zv zvVar = owVar.ADIKda;
            int i = owVar.whjgU;
            PoseTrack_ATPsxy9L.QsFrG(owVar.QVd7WzeM >= 0);
            int f6rOkeW = zvVar.f6rOkeW() * owVar.QVd7WzeM * i;
            if (f6rOkeW > 0) {
                if (this.QVd7WzeM.capacity() < f6rOkeW) {
                    this.QVd7WzeM = ByteBuffer.allocateDirect(f6rOkeW).order(ByteOrder.nativeOrder());
                } else {
                    this.QVd7WzeM.clear();
                }
                ByteBuffer byteBuffer = this.QVd7WzeM;
                PoseTrack_ATPsxy9L.QsFrG(owVar.QVd7WzeM >= 0);
                int min = Math.min(byteBuffer.remaining() / (zvVar.f6rOkeW() * i), owVar.QVd7WzeM);
                zvVar.pCMOplmOO(byteBuffer, min);
                owVar.QVd7WzeM -= min;
                System.arraycopy(zvVar.LyrUgTu(), min * i, zvVar.LyrUgTu(), 0, owVar.QVd7WzeM * i);
                this.QVd7WzeM.flip();
                this.LyrUgTu += f6rOkeW;
                this.ETXmI = this.QVd7WzeM;
            }
        }
        ByteBuffer byteBuffer2 = this.ETXmI;
        this.ETXmI = qu.f6rOkeW;
        return byteBuffer2;
    }

    @Override // defpackage.qu
    public final void f6rOkeW(ot otVar) {
        if (UgSSdblux()) {
            os osVar = this.l844Z;
            this.HFMOOd6dn = osVar;
            os osVar2 = this.UgSSdblux;
            this.pCMOplmOO = osVar2;
            if (this.ADIKda) {
                this.AAWjF6fH = new ow(osVar.f6rOkeW, osVar.whjgU, this.ezDzCv6, this.ul9uLJUM, osVar2.f6rOkeW, osVar.ezDzCv6 == 4);
            } else {
                ow owVar = this.AAWjF6fH;
                if (owVar != null) {
                    owVar.AAWjF6fH = 0;
                    owVar.QVd7WzeM = 0;
                    owVar.ETXmI = 0;
                    owVar.yzolvGg = 0;
                    owVar.LyrUgTu = 0;
                    owVar.wZgCypW = 0;
                    owVar.K9OlLG = 0;
                    owVar.VqSO4Lt = 0.0d;
                    owVar.ADIKda.l844Z();
                }
            }
        }
        this.ETXmI = qu.f6rOkeW;
        this.yzolvGg = 0L;
        this.LyrUgTu = 0L;
        this.wZgCypW = false;
    }

    @Override // defpackage.qu
    public final boolean l844Z() {
        if (this.wZgCypW) {
            ow owVar = this.AAWjF6fH;
            if (owVar != null) {
                PoseTrack_ATPsxy9L.QsFrG(owVar.QVd7WzeM >= 0);
                if (owVar.ADIKda.f6rOkeW() * owVar.QVd7WzeM * owVar.whjgU != 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.qu
    public final void pCMOplmOO() {
        this.ezDzCv6 = 1.0f;
        this.ul9uLJUM = 1.0f;
        os osVar = os.l844Z;
        this.l844Z = osVar;
        this.UgSSdblux = osVar;
        this.HFMOOd6dn = osVar;
        this.pCMOplmOO = osVar;
        ByteBuffer byteBuffer = qu.f6rOkeW;
        this.QVd7WzeM = byteBuffer;
        this.ETXmI = byteBuffer;
        this.whjgU = -1;
        this.ADIKda = false;
        this.AAWjF6fH = null;
        this.yzolvGg = 0L;
        this.LyrUgTu = 0L;
        this.wZgCypW = false;
    }

    @Override // defpackage.qu
    public final os ul9uLJUM(os osVar) {
        int i = osVar.ezDzCv6;
        if (i != 2 && i != 4) {
            throw new du("Unhandled input format:", osVar);
        }
        int i2 = this.whjgU;
        if (i2 == -1) {
            i2 = osVar.f6rOkeW;
        }
        this.l844Z = osVar;
        os osVar2 = new os(i2, osVar.whjgU, i);
        this.UgSSdblux = osVar2;
        this.ADIKda = true;
        return osVar2;
    }

    @Override // defpackage.qu
    public final void whjgU() {
        ow owVar = this.AAWjF6fH;
        if (owVar != null) {
            int i = owVar.AAWjF6fH;
            int i2 = owVar.wZgCypW;
            int i3 = owVar.QVd7WzeM;
            float f = owVar.ezDzCv6;
            float f2 = owVar.ul9uLJUM;
            int i4 = i3 + ((int) (((((((i - i2) / (f / f2)) + i2) + owVar.VqSO4Lt) + owVar.ETXmI) / (owVar.l844Z * f2)) + 0.5d));
            owVar.VqSO4Lt = 0.0d;
            int i5 = owVar.pCMOplmOO;
            int i6 = i5 + i5;
            zv zvVar = owVar.ADIKda;
            zvVar.ezDzCv6(i + i6);
            zvVar.yzolvGg(i * owVar.whjgU, i6);
            owVar.AAWjF6fH += i6;
            owVar.whjgU();
            if (owVar.QVd7WzeM > i4) {
                owVar.QVd7WzeM = Math.max(i4, 0);
            }
            owVar.AAWjF6fH = 0;
            owVar.wZgCypW = 0;
            owVar.ETXmI = 0;
        }
        this.wZgCypW = true;
    }
}
