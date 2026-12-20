package defpackage;

import android.view.autofill.AutofillManager;

/* loaded from: classes.dex */
public final class pT1JkEEf extends VpuE4n implements vcdmTr {
    public final /* synthetic */ c9yJgA AAWjF6fH;
    public final /* synthetic */ MKA2OqNGg QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public pT1JkEEf(c9yJgA c9yjga, MKA2OqNGg mKA2OqNGg) {
        super(4);
        this.AAWjF6fH = c9yjga;
        this.QVd7WzeM = mKA2OqNGg;
    }

    @Override // defpackage.vcdmTr
    public final Object l844Z(Object obj, Object obj2, Object obj3, Object obj4) {
        int intValue = ((Number) obj).intValue();
        int intValue2 = ((Number) obj2).intValue();
        int intValue3 = ((Number) obj3).intValue();
        int intValue4 = ((Number) obj4).intValue();
        c9yJgA c9yjga = this.AAWjF6fH;
        c9yjga.UgSSdblux.set(intValue, intValue2, intValue3, intValue4);
        UI_UCRH6ME ucrh6me = c9yjga.f6rOkeW;
        ((AutofillManager) ucrh6me.AAWjF6fH).requestAutofill(c9yjga.ezDzCv6, this.QVd7WzeM.AAWjF6fH, c9yjga.UgSSdblux);
        return RHta768t.f6rOkeW;
    }
}
