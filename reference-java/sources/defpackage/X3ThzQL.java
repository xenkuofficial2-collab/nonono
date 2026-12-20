package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes.dex */
public final class X3ThzQL extends PtZjJ {
    public final /* synthetic */ K6RMlE ezDzCv6;
    public final Context whjgU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public X3ThzQL(K6RMlE k6RMlE, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), 0);
        this.ezDzCv6 = k6RMlE;
        this.whjgU = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        int i = eOtbc5OOe.f6rOkeW;
        K6RMlE k6RMlE = this.ezDzCv6;
        Context context = this.whjgU;
        int ezDzCv6 = k6RMlE.ezDzCv6(context, i);
        int i2 = mIuZtFwRG.ezDzCv6;
        if (ezDzCv6 == 1 || ezDzCv6 == 2 || ezDzCv6 == 3 || ezDzCv6 == 9) {
            Intent whjgU = k6RMlE.whjgU(ezDzCv6, context, "n");
            k6RMlE.HFMOOd6dn(context, ezDzCv6, whjgU == null ? null : PendingIntent.getActivity(context, 0, whjgU, 201326592));
        }
    }
}
