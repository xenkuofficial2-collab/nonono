package defpackage;

import android.os.Build;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class Tr0c2nuhd extends EffectDef_a21 {
    public final /* synthetic */ OTe2Efpqy QVd7WzeM;

    public Tr0c2nuhd(OTe2Efpqy oTe2Efpqy) {
        this.QVd7WzeM = oTe2Efpqy;
    }

    @Override // defpackage.EffectDef_a21
    public final void oi1me3gJ(Graphics_hp hpVar) {
        OTe2Efpqy oTe2Efpqy = this.QVd7WzeM;
        oTe2Efpqy.ezDzCv6 = hpVar;
        Graphics_hp hpVar2 = (Graphics_hp) oTe2Efpqy.ezDzCv6;
        nJkLoz njkloz = (nJkLoz) oTe2Efpqy.f6rOkeW;
        oTe2Efpqy.whjgU = new UI_un0(hpVar2, njkloz.HFMOOd6dn, njkloz.ADIKda, Build.VERSION.SDK_INT >= 34 ? ShVwbcw.f6rOkeW() : Timeline_xc1.qLct9R1Ik());
        nJkLoz njkloz2 = (nJkLoz) oTe2Efpqy.f6rOkeW;
        ArrayList arrayList = new ArrayList();
        njkloz2.f6rOkeW.writeLock().lock();
        try {
            njkloz2.ezDzCv6 = 1;
            arrayList.addAll(njkloz2.whjgU);
            njkloz2.whjgU.clear();
            njkloz2.f6rOkeW.writeLock().unlock();
            njkloz2.ul9uLJUM.post(new WorkMgr_MmKZ60O(arrayList, njkloz2.ezDzCv6, (Throwable) null));
        } catch (Throwable th) {
            njkloz2.f6rOkeW.writeLock().unlock();
            throw th;
        }
    }

    @Override // defpackage.EffectDef_a21
    public final void rinpGNjq6(Throwable th) {
        ((nJkLoz) this.QVd7WzeM.f6rOkeW).UgSSdblux(th);
    }
}
