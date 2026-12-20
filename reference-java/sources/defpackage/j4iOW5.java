package defpackage;

/* loaded from: classes.dex */
public final class j4iOW5 implements qXZ6b {
    public final gJtZui6 AAWjF6fH;
    public final j4iOW5 ADIKda;

    public j4iOW5(j4iOW5 j4iow5, gJtZui6 gjtzui6) {
        this.ADIKda = j4iow5;
        this.AAWjF6fH = gjtzui6;
    }

    @Override // defpackage.URTwCe9Pt
    public final Object AAWjF6fH(HZG6iE9 hZG6iE9, Object obj) {
        return hZG6iE9.invoke(obj, this);
    }

    @Override // defpackage.URTwCe9Pt
    public final qXZ6b O6GpiiET(uv2HvE uv2hve) {
        return EffectDef_P7QN3tBz.LjzdkTaiR(this, uv2hve);
    }

    @Override // defpackage.qXZ6b
    public final uv2HvE getKey() {
        return Timeline_t78RT.kYyJL6z;
    }

    @Override // defpackage.URTwCe9Pt
    public final URTwCe9Pt rGxYDgGQl(URTwCe9Pt uRTwCe9Pt) {
        return EffectDef_P7QN3tBz.IexGxNR(this, uRTwCe9Pt);
    }

    public final void ul9uLJUM(gJtZui6 gjtzui6) {
        if (this.AAWjF6fH == gjtzui6) {
            Analytics_xd5R7wH.UgSSdblux("Calling updateData inside updateData on the same DataStore instance Net_is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        j4iOW5 j4iow5 = this.ADIKda;
        if (j4iow5 != null) {
            j4iow5.ul9uLJUM(gjtzui6);
        }
    }

    @Override // defpackage.URTwCe9Pt
    public final URTwCe9Pt yzolvGg(uv2HvE uv2hve) {
        return EffectDef_P7QN3tBz.wDcZsq(this, uv2hve);
    }
}
