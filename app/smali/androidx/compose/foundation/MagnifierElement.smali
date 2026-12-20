.class public final Landroidx/compose/foundation/MagnifierElement;
.super LpGtTvCWjs;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LpGtTvCWjs;"
    }
.end annotation


# instance fields
.field public final ezDzCv6:LUI_ogtn1Z;

.field public final f6rOkeW:LGraphics_e2XuJ;

.field public final whjgU:LPoseTrack_FNca4Px;


# direct methods
.method public constructor <init>(LGraphics_e2XuJ;LPoseTrack_FNca4Px;LUI_ogtn1Z;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/MagnifierElement;->f6rOkeW:LGraphics_e2XuJ;

    iput-object p2, p0, Landroidx/compose/foundation/MagnifierElement;->whjgU:LPoseTrack_FNca4Px;

    iput-object p3, p0, Landroidx/compose/foundation/MagnifierElement;->ezDzCv6:LUI_ogtn1Z;

    return-void
.end method


# virtual methods
.method public final ADIKda(LWPeoRG;)V
    .locals 7

    check-cast p1, LUI_fiqUS;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p1, LUI_fiqUS;->u7AVZt5:LUI_ogtn1Z;

    iget-object v1, p1, LUI_fiqUS;->nccOKIk2y:Landroid/view/View;

    iget-object v2, p1, LUI_fiqUS;->efpUr:LRIs4oPKOG;

    iget-object v3, p0, Landroidx/compose/foundation/MagnifierElement;->f6rOkeW:LGraphics_e2XuJ;

    iput-object v3, p1, LUI_fiqUS;->LjzdkTaiR:LGraphics_e2XuJ;

    iget-object v3, p0, Landroidx/compose/foundation/MagnifierElement;->whjgU:LPoseTrack_FNca4Px;

    iput-object v3, p1, LUI_fiqUS;->kYyJL6z:LPoseTrack_FNca4Px;

    iget-object p0, p0, Landroidx/compose/foundation/MagnifierElement;->ezDzCv6:LUI_ogtn1Z;

    iput-object p0, p1, LUI_fiqUS;->u7AVZt5:LUI_ogtn1Z;

    invoke-static {p1}, LTimeline_lw0;->RJNeFuOXC(LsBrs9isV1;)Landroid/view/View;

    move-result-object v3

    invoke-static {p1}, LEffectDef_ts0;->tGbU5au(LsBrs9isV1;)LMKA2OqNGg;

    move-result-object v4

    iget-object v4, v4, LMKA2OqNGg;->rDKpR1:LRIs4oPKOG;

    iget-object v5, p1, LUI_fiqUS;->wG8XtF:LLSwgB;

    if-eqz v5, :cond_2

    sget-object v5, LmIliQjoMj;->f6rOkeW:Ly2rNGlqb;

    const/high16 v5, 0x7fc00000    # Float.NaN

    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    move-result v6

    if-eqz v6, :cond_0

    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    move-result v6

    if-eqz v6, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p0}, LUI_ogtn1Z;->f6rOkeW()Z

    move-result v6

    if-eqz v6, :cond_1

    :goto_0
    invoke-static {v5, v5}, Lzoc2E;->whjgU(FF)Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-static {v5, v5}, Lzoc2E;->whjgU(FF)Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    invoke-virtual {v3, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    invoke-static {v4, v2}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    :cond_1
    invoke-virtual {p1}, LUI_fiqUS;->tDwmhV29()V

    :cond_2
    invoke-virtual {p1}, LUI_fiqUS;->MknLd6D()V

    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public final hashCode()I
    .locals 6

    iget-object v0, p0, Landroidx/compose/foundation/MagnifierElement;->f6rOkeW:LGraphics_e2XuJ;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit16 v0, v0, 0x3c1

    const/high16 v1, 0x7fc00000    # Float.NaN

    const/16 v2, 0x1f

    invoke-static {v1, v0, v2}, LlwH0w;->whjgU(FII)I

    move-result v0

    const/4 v3, 0x1

    invoke-static {v0, v2, v3}, LcJndfciT;->yzolvGg(IIZ)I

    move-result v0

    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    invoke-static {v4, v5, v0, v2}, Lx81uH1X;->UgSSdblux(JII)I

    move-result v0

    invoke-static {v1, v0, v2}, LlwH0w;->whjgU(FII)I

    move-result v0

    invoke-static {v1, v0, v2}, LlwH0w;->whjgU(FII)I

    move-result v0

    invoke-static {v0, v2, v3}, LcJndfciT;->yzolvGg(IIZ)I

    move-result v0

    iget-object v1, p0, Landroidx/compose/foundation/MagnifierElement;->whjgU:LPoseTrack_FNca4Px;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/2addr v1, v2

    iget-object p0, p0, Landroidx/compose/foundation/MagnifierElement;->ezDzCv6:LUI_ogtn1Z;

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result p0

    add-int/2addr p0, v1

    return p0
.end method

.method public final pCMOplmOO()LWPeoRG;
    .locals 3

    new-instance v0, LUI_fiqUS;

    iget-object v1, p0, Landroidx/compose/foundation/MagnifierElement;->f6rOkeW:LGraphics_e2XuJ;

    iget-object v2, p0, Landroidx/compose/foundation/MagnifierElement;->whjgU:LPoseTrack_FNca4Px;

    iget-object p0, p0, Landroidx/compose/foundation/MagnifierElement;->ezDzCv6:LUI_ogtn1Z;

    invoke-direct {v0, v1, v2, p0}, LUI_fiqUS;-><init>(LGraphics_e2XuJ;LPoseTrack_FNca4Px;LUI_ogtn1Z;)V

    return-object v0
.end method
