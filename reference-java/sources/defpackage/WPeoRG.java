package defpackage;

/* loaded from: classes.dex */
public abstract class WPeoRG implements sBrs9isV1 {
    public AW1fgN AAWjF6fH;
    public WPeoRG ADIKda = this;
    public int ETXmI = -1;
    public S5IhT K9OlLG;
    public WPeoRG LyrUgTu;
    public Ws0Rd O6GpiiET;
    public int QVd7WzeM;
    public boolean VqSO4Lt;
    public boolean qLct9R1Ik;
    public boolean rGxYDgGQl;
    public boolean rj2oTU;
    public boolean v1apS;
    public hNBCIvdsp wZgCypW;
    public WPeoRG yzolvGg;

    public void Iae6nVod2() {
    }

    public void UwABhz() {
    }

    public void WAs82OgJ() {
        if (!this.v1apS) {
            C7CkTP.whjgU("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.rj2oTU) {
            C7CkTP.whjgU("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.rj2oTU = false;
        UwABhz();
        this.rGxYDgGQl = true;
    }

    public final umLoksz Wfzx5PyIL() {
        AW1fgN aW1fgN = this.AAWjF6fH;
        if (aW1fgN != null) {
            return aW1fgN;
        }
        AW1fgN whjgU = EffectDef_VVuLd.whjgU(((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(this)).getCoroutineContext().rGxYDgGQl(new ZArS6CTfJ((lbPc7RGt0) ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(this)).getCoroutineContext().O6GpiiET(Graphics_k91.VqSO4Lt))));
        this.AAWjF6fH = whjgU;
        return whjgU;
    }

    public void f8UnRI8() {
        if (!this.v1apS) {
            C7CkTP.whjgU("Cannot detach a node that Net_is not attached");
        }
        if (this.rj2oTU) {
            C7CkTP.whjgU("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.rGxYDgGQl) {
            C7CkTP.whjgU("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.v1apS = false;
        AW1fgN aW1fgN = this.AAWjF6fH;
        if (aW1fgN != null) {
            EffectDef_VVuLd.pCMOplmOO(aW1fgN, new aq6bnp("The Modifier.Node was detached", 2));
            this.AAWjF6fH = null;
        }
    }

    public boolean jaf6vzc1U() {
        return !(this instanceof vgsq4);
    }

    public void jdqpC() {
    }

    public void kpJ6UDC(WPeoRG wPeoRG) {
        this.ADIKda = wPeoRG;
    }

    public void mGCpGuKJ() {
        if (!this.v1apS) {
            C7CkTP.whjgU("node detached multiple times");
        }
        if (this.K9OlLG == null) {
            C7CkTP.whjgU("detach invoked on a node without a coordinator");
        }
        if (!this.rGxYDgGQl) {
            C7CkTP.whjgU("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.rGxYDgGQl = false;
        Ws0Rd ws0Rd = this.O6GpiiET;
        if (ws0Rd != null) {
            ws0Rd.f6rOkeW();
        }
        Iae6nVod2();
    }

    public void pKfbhz1(S5IhT s5IhT) {
        this.K9OlLG = s5IhT;
    }

    public void s58UT5AXy() {
        if (this.v1apS) {
            C7CkTP.whjgU("node attached multiple times");
        }
        if (this.K9OlLG == null) {
            C7CkTP.whjgU("attach invoked on a node without a coordinator");
        }
        this.v1apS = true;
        this.rj2oTU = true;
    }

    public void xBmcM() {
        if (!this.v1apS) {
            C7CkTP.whjgU("reset() called on an unattached node");
        }
        jdqpC();
    }
}
