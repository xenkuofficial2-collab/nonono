package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import defpackage.JgN65q;
import defpackage.Q2uPu3dxP;
import defpackage.gYOzq72AO;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements Q2uPu3dxP {
    @Override // defpackage.Q2uPu3dxP
    public final List f6rOkeW() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.Q2uPu3dxP
    public final Object whjgU(Context context) {
        Choreographer.getInstance().postFrameCallback(new JgN65q(this, context.getApplicationContext()));
        return new gYOzq72AO(4);
    }
}
