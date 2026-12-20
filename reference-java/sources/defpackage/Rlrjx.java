package defpackage;

import android.os.Build;

/* loaded from: classes2.dex */
public class Rlrjx extends mTRd7Pzs5 {
    public final /* synthetic */ int ul9uLJUM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ Rlrjx(String str, String str2, int i) {
        super(str, str2);
        this.ul9uLJUM = i;
    }

    @Override // defpackage.mTRd7Pzs5
    public final boolean f6rOkeW() {
        switch (this.ul9uLJUM) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                if (Build.VERSION.SDK_INT >= 28) {
                }
                break;
            default:
                if (Build.VERSION.SDK_INT >= 29) {
                }
                break;
        }
        return true;
    }
}
