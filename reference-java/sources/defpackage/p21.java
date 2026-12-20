package defpackage;

import java.util.regex.Matcher;

/* loaded from: classes2.dex */
public final class p21 extends r21 {
    public final /* synthetic */ int K9OlLG;
    public final /* synthetic */ Object VqSO4Lt;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ p21(JFQRMx jFQRMx, CharSequence charSequence, Object obj, int i) {
        super(jFQRMx, charSequence);
        this.K9OlLG = i;
        this.VqSO4Lt = obj;
    }

    @Override // defpackage.r21
    public final int f6rOkeW(int i) {
        int i2 = this.K9OlLG;
        Object obj = this.VqSO4Lt;
        switch (i2) {
            case 0:
                CharSequence charSequence = this.QVd7WzeM;
                int length = charSequence.length();
                PoseTrack_ATPsxy9L.OR3ZV9Ue(i, length);
                while (i < length) {
                    if (((d21) obj).f6rOkeW(charSequence.charAt(i))) {
                        return i;
                    }
                    i++;
                }
                return -1;
            default:
                Matcher matcher = (Matcher) ((UI_kt) obj).AAWjF6fH;
                if (matcher.find(i)) {
                    return matcher.start();
                }
                return -1;
        }
    }

    @Override // defpackage.r21
    public final int whjgU(int i) {
        switch (this.K9OlLG) {
            case 0:
                return i + 1;
            default:
                return ((Matcher) ((UI_kt) this.VqSO4Lt).AAWjF6fH).end();
        }
    }
}
