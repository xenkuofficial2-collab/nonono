package com.google.ads.mediation;

import android.os.RemoteException;
import defpackage.JeXLXLO;
import defpackage.MCtRct;
import defpackage.Nah0nt;
import defpackage.O2U4fKawy;
import defpackage.SfPYoFu;
import defpackage.hi;
import defpackage.mi;
import defpackage.rz;
import defpackage.s90;
import defpackage.u0UCnMtVZ;
import defpackage.u5;
import defpackage.uj;

/* loaded from: classes2.dex */
public final class X5PRUel extends JeXLXLO {
    public final MCtRct ETXmI;
    public final AbstractAdViewAdapter QVd7WzeM;

    public X5PRUel(AbstractAdViewAdapter abstractAdViewAdapter, MCtRct mCtRct) {
        this.QVd7WzeM = abstractAdViewAdapter;
        this.ETXmI = mCtRct;
    }

    @Override // defpackage.lw0
    public final void Je7HgT(Object obj) {
        u0UCnMtVZ u0ucnmtvz = (u0UCnMtVZ) obj;
        AbstractAdViewAdapter abstractAdViewAdapter = this.QVd7WzeM;
        abstractAdViewAdapter.mInterstitialAd = u0ucnmtvz;
        MCtRct mCtRct = this.ETXmI;
        rz rzVar = new rz(abstractAdViewAdapter, mCtRct);
        hi hiVar = (hi) u0ucnmtvz;
        hiVar.getClass();
        try {
            mi miVar = hiVar.ezDzCv6;
            if (miVar != null) {
                miVar.v3ytl(new u5(rzVar));
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
        SfPYoFu sfPYoFu = (SfPYoFu) mCtRct;
        sfPYoFu.getClass();
        Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        s90.ezDzCv6("Adapter called onAdLoaded.");
        try {
            ((uj) sfPYoFu.AAWjF6fH).pCMOplmOO();
        } catch (RemoteException e2) {
            s90.ADIKda(e2, "#007 Could not call remote method.");
        }
    }

    @Override // defpackage.lw0
    public final void VIhQS3(O2U4fKawy o2U4fKawy) {
        ((SfPYoFu) this.ETXmI).UgSSdblux(o2U4fKawy);
    }
}
