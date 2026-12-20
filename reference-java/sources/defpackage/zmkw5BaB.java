package defpackage;

/* loaded from: classes.dex */
public final class zmkw5BaB implements bcOBOeMNL, umLoksz {
    public final URTwCe9Pt AAWjF6fH;
    public final /* synthetic */ bcOBOeMNL ADIKda;

    public zmkw5BaB(bcOBOeMNL bcoboemnl, URTwCe9Pt uRTwCe9Pt) {
        this.ADIKda = bcoboemnl;
        this.AAWjF6fH = uRTwCe9Pt;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ezDzCv6(OeH2scV0n oeH2scV0n, ZoQjxgQI zoQjxgQI) {
        wyTXEZcf wytxezcf;
        int i;
        try {
            if (zoQjxgQI instanceof wyTXEZcf) {
                wytxezcf = (wyTXEZcf) zoQjxgQI;
                int i2 = wytxezcf.ETXmI;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    wytxezcf.ETXmI = i2 - Integer.MIN_VALUE;
                    Object obj = wytxezcf.AAWjF6fH;
                    i = wytxezcf.ETXmI;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        wytxezcf.ADIKda = oeH2scV0n;
                        wytxezcf.ETXmI = 1;
                        PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(wytxezcf));
                        fphcpxco.rj2oTU();
                        if (fphcpxco.VqSO4Lt() == cHVQD.ADIKda) {
                            return;
                        }
                    } else if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return;
                    } else {
                        oeH2scV0n = wytxezcf.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    throw new FVZOGnye(2, (byte) 0);
                }
            }
            if (i != 0) {
            }
            throw new FVZOGnye(2, (byte) 0);
        } catch (Throwable th) {
            oeH2scV0n.f6rOkeW();
            throw th;
        }
        wytxezcf = new wyTXEZcf(this, zoQjxgQI);
        Object obj2 = wytxezcf.AAWjF6fH;
        i = wytxezcf.ETXmI;
    }

    @Override // defpackage.de0C1i
    public final Object getValue() {
        return this.ADIKda.getValue();
    }

    @Override // defpackage.bcOBOeMNL
    public final void setValue(Object obj) {
        this.ADIKda.setValue(obj);
    }

    @Override // defpackage.umLoksz
    public final URTwCe9Pt wZgCypW() {
        return this.AAWjF6fH;
    }
}
