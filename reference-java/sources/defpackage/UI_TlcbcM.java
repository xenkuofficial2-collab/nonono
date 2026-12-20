package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import com.eureka.keytools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class UI_TlcbcM extends ViewGroup {
    public final ArrayList AAWjF6fH;
    public final int ADIKda;
    public final MediaCodec_khwFzL ETXmI;
    public final ArrayList QVd7WzeM;
    public int yzolvGg;

    public UI_TlcbcM(Context context) {
        super(context);
        this.ADIKda = 5;
        ArrayList arrayList = new ArrayList();
        this.AAWjF6fH = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.QVd7WzeM = arrayList2;
        this.ETXmI = new MediaCodec_khwFzL(10);
        setClipChildren(false);
        Graphics_ZoajxBLm zoajxBLm = new Graphics_ZoajxBLm(context);
        addView(zoajxBLm);
        arrayList.add(zoajxBLm);
        arrayList2.add(zoajxBLm);
        this.yzolvGg = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean Ads_z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
