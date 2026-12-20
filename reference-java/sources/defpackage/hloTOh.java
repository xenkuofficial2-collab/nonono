package defpackage;

import android.text.InputFilter;

/* loaded from: classes.dex */
public final class hloTOh extends Timeline_an1 {
    public final L3wMnJbb K9OlLG;

    public hloTOh(Graphics_x1Zv2n5 x1zv2n5) {
        this.K9OlLG = new L3wMnJbb(x1zv2n5);
    }

    @Override // defpackage.Timeline_an1
    public final void Je7HgT(boolean Ads_z) {
        boolean ul9uLJUM = nJkLoz.ul9uLJUM();
        L3wMnJbb l3wMnJbb = this.K9OlLG;
        if (ul9uLJUM) {
            l3wMnJbb.Je7HgT(Ads_z);
        } else {
            l3wMnJbb.qLct9R1Ik = Ads_z;
        }
    }

    @Override // defpackage.Timeline_an1
    public final InputFilter[] Nz1TwXGk(InputFilter[] inputFilterArr) {
        return !nJkLoz.ul9uLJUM() ? inputFilterArr : this.K9OlLG.Nz1TwXGk(inputFilterArr);
    }

    @Override // defpackage.Timeline_an1
    public final void VIhQS3(boolean Ads_z) {
        if (nJkLoz.ul9uLJUM()) {
            this.K9OlLG.VIhQS3(Ads_z);
        }
    }
}
