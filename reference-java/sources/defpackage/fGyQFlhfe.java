package defpackage;

/* loaded from: classes.dex */
public final class fGyQFlhfe extends EffectDef_vg0 {
    public final /* synthetic */ rDW3mB K9OlLG;
    public final /* synthetic */ int LyrUgTu;
    public final /* synthetic */ EffectDef_uz VqSO4Lt;
    public final /* synthetic */ String wZgCypW;

    public /* synthetic */ fGyQFlhfe(rDW3mB rdw3mb, String str, EffectDef_uz uzVar, int i) {
        this.LyrUgTu = i;
        this.K9OlLG = rdw3mb;
        this.wZgCypW = str;
        this.VqSO4Lt = uzVar;
    }

    public final void tbvUv(Object obj, UI_UCRH6ME ucrh6me) {
        int i = this.LyrUgTu;
        String str = this.wZgCypW;
        rDW3mB rdw3mb = this.K9OlLG;
        EffectDef_uz uzVar = this.VqSO4Lt;
        switch (i) {
            case 0:
                JnfqfOBx jnfqfOBx = (JnfqfOBx) uzVar;
                Integer num = (Integer) rdw3mb.whjgU.get(str);
                if (num != null) {
                    rdw3mb.ul9uLJUM.add(str);
                    try {
                        rdw3mb.whjgU(num.intValue(), jnfqfOBx, obj, ucrh6me);
                        return;
                    } catch (Exception e) {
                        rdw3mb.ul9uLJUM.remove(str);
                        throw e;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + jnfqfOBx + " and input " + obj + ". You must ensure the ActivityResultLauncher Net_is registered before calling launch().");
            default:
                Integer num2 = (Integer) rdw3mb.whjgU.get(str);
                if (num2 != null) {
                    rdw3mb.ul9uLJUM.add(str);
                    try {
                        rdw3mb.whjgU(num2.intValue(), uzVar, obj, ucrh6me);
                        return;
                    } catch (Exception e2) {
                        rdw3mb.ul9uLJUM.remove(str);
                        throw e2;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + uzVar + " and input " + obj + ". You must ensure the ActivityResultLauncher Net_is registered before calling launch().");
        }
    }
}
