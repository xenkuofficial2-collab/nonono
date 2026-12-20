package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes2.dex */
public abstract class zu implements qu {
    public ByteBuffer HFMOOd6dn;
    public ByteBuffer UgSSdblux;
    public os ezDzCv6;
    public os l844Z;
    public boolean pCMOplmOO;
    public os ul9uLJUM;
    public os whjgU;

    public zu() {
        ByteBuffer byteBuffer = qu.f6rOkeW;
        this.UgSSdblux = byteBuffer;
        this.HFMOOd6dn = byteBuffer;
        os osVar = os.l844Z;
        this.ul9uLJUM = osVar;
        this.l844Z = osVar;
        this.whjgU = osVar;
        this.ezDzCv6 = osVar;
    }

    public final ByteBuffer AAWjF6fH(int i) {
        if (this.UgSSdblux.capacity() < i) {
            this.UgSSdblux = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.UgSSdblux.clear();
        }
        ByteBuffer byteBuffer = this.UgSSdblux;
        this.HFMOOd6dn = byteBuffer;
        return byteBuffer;
    }

    public void ETXmI() {
    }

    public void LyrUgTu() {
    }

    public abstract os QVd7WzeM(os osVar);

    @Override // defpackage.qu
    public boolean UgSSdblux() {
        return this.l844Z != os.l844Z;
    }

    @Override // defpackage.qu
    public ByteBuffer ezDzCv6() {
        ByteBuffer byteBuffer = this.HFMOOd6dn;
        this.HFMOOd6dn = qu.f6rOkeW;
        return byteBuffer;
    }

    @Override // defpackage.qu
    public final void f6rOkeW(ot otVar) {
        this.HFMOOd6dn = qu.f6rOkeW;
        this.pCMOplmOO = false;
        this.whjgU = this.ul9uLJUM;
        this.ezDzCv6 = this.l844Z;
        yzolvGg();
    }

    @Override // defpackage.qu
    public boolean l844Z() {
        return this.pCMOplmOO && this.HFMOOd6dn == qu.f6rOkeW;
    }

    @Override // defpackage.qu
    public final void pCMOplmOO() {
        ByteBuffer byteBuffer = qu.f6rOkeW;
        this.HFMOOd6dn = byteBuffer;
        this.pCMOplmOO = false;
        this.UgSSdblux = byteBuffer;
        os osVar = os.l844Z;
        this.ul9uLJUM = osVar;
        this.l844Z = osVar;
        this.whjgU = osVar;
        this.ezDzCv6 = osVar;
        LyrUgTu();
    }

    @Override // defpackage.qu
    public final os ul9uLJUM(os osVar) {
        this.ul9uLJUM = osVar;
        this.l844Z = QVd7WzeM(osVar);
        return UgSSdblux() ? this.l844Z : os.l844Z;
    }

    @Override // defpackage.qu
    public final void whjgU() {
        this.pCMOplmOO = true;
        ETXmI();
    }

    public void yzolvGg() {
    }
}
