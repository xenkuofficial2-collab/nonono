.class final Landroidx/compose/ui/layout/RulerProviderModifierElement;
.super LpGtTvCWjs;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LpGtTvCWjs;"
    }
.end annotation


# instance fields
.field public final f6rOkeW:LPoseTrack_vIwlDUz;


# direct methods
.method public constructor <init>(LPoseTrack_vIwlDUz;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/ui/layout/RulerProviderModifierElement;->f6rOkeW:LPoseTrack_vIwlDUz;

    return-void
.end method


# virtual methods
.method public final ADIKda(LWPeoRG;)V
    .locals 1

    check-cast p1, LPoseTrack_UMFWM;

    iget-object v0, p1, LPoseTrack_UMFWM;->LjzdkTaiR:LPoseTrack_vIwlDUz;

    iget-object p0, p0, Landroidx/compose/ui/layout/RulerProviderModifierElement;->f6rOkeW:LPoseTrack_vIwlDUz;

    if-eq v0, p0, :cond_0

    iput-object p0, p1, LPoseTrack_UMFWM;->LjzdkTaiR:LPoseTrack_vIwlDUz;

    invoke-static {p1}, LEffectDef_ts0;->tGbU5au(LsBrs9isV1;)LMKA2OqNGg;

    move-result-object p0

    const/4 p1, 0x0

    const/4 v0, 0x7

    invoke-static {p0, p1, v0}, LMKA2OqNGg;->Je7HgT(LMKA2OqNGg;ZI)V

    :cond_0
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p1, p0, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, p1, Landroidx/compose/ui/layout/RulerProviderModifierElement;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    check-cast p1, Landroidx/compose/ui/layout/RulerProviderModifierElement;

    goto :goto_0

    :cond_1
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    iget-object v1, p1, Landroidx/compose/ui/layout/RulerProviderModifierElement;->f6rOkeW:LPoseTrack_vIwlDUz;

    :cond_2
    iget-object p0, p0, Landroidx/compose/ui/layout/RulerProviderModifierElement;->f6rOkeW:LPoseTrack_vIwlDUz;

    if-ne v1, p0, :cond_3

    :goto_1
    const/4 p0, 0x1

    return p0

    :cond_3
    const/4 p0, 0x0

    return p0
.end method

.method public final hashCode()I
    .locals 0

    iget-object p0, p0, Landroidx/compose/ui/layout/RulerProviderModifierElement;->f6rOkeW:LPoseTrack_vIwlDUz;

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result p0

    return p0
.end method

.method public final pCMOplmOO()LWPeoRG;
    .locals 1

    new-instance v0, LPoseTrack_UMFWM;

    iget-object p0, p0, Landroidx/compose/ui/layout/RulerProviderModifierElement;->f6rOkeW:LPoseTrack_vIwlDUz;

    invoke-direct {v0, p0}, LPoseTrack_UMFWM;-><init>(LPoseTrack_vIwlDUz;)V

    return-object v0
.end method
