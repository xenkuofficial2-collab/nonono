.class public final LPoseTrack_VyPP7qkcd;
.super LVpuE4n;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:I

.field public final synthetic ETXmI:LHZG6iE9;

.field public final synthetic QVd7WzeM:LVJuqY7Vsp;


# direct methods
.method public synthetic constructor <init>(LVJuqY7Vsp;LHZG6iE9;I)V
    .locals 0

    iput p3, p0, LPoseTrack_VyPP7qkcd;->AAWjF6fH:I

    iput-object p1, p0, LPoseTrack_VyPP7qkcd;->QVd7WzeM:LVJuqY7Vsp;

    iput-object p2, p0, LPoseTrack_VyPP7qkcd;->ETXmI:LHZG6iE9;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LVpuE4n;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, LPoseTrack_VyPP7qkcd;->AAWjF6fH:I

    sget-object v1, LRHta768t;->f6rOkeW:LRHta768t;

    iget-object v2, p0, LPoseTrack_VyPP7qkcd;->ETXmI:LHZG6iE9;

    const/4 v3, 0x2

    iget-object p0, p0, LPoseTrack_VyPP7qkcd;->QVd7WzeM:LVJuqY7Vsp;

    const/4 v4, 0x1

    const/4 v5, 0x0

    packed-switch v0, :pswitch_data_0

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    if-eq v0, v3, :cond_0

    move v0, v4

    goto :goto_0

    :cond_0
    move v0, v5

    :goto_0
    and-int/2addr p2, v4

    invoke-virtual {p1, p2, v0}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result p2

    if-eqz p2, :cond_e

    iget-object p2, p0, LVJuqY7Vsp;->ADIKda:LGraphics_x1Yof7A;

    const v0, 0x7f0800d6

    invoke-virtual {p2, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v3

    instance-of v6, v3, Ljava/util/Set;

    const/4 v7, 0x0

    if-eqz v6, :cond_2

    instance-of v6, v3, LySPXLQfd;

    if-eqz v6, :cond_1

    instance-of v6, v3, LruJt8t;

    if-eqz v6, :cond_2

    :cond_1
    check-cast v3, Ljava/util/Set;

    goto :goto_1

    :cond_2
    move-object v3, v7

    :goto_1
    if-nez v3, :cond_7

    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    instance-of v6, v3, Landroid/view/View;

    if-eqz v6, :cond_3

    check-cast v3, Landroid/view/View;

    goto :goto_2

    :cond_3
    move-object v3, v7

    :goto_2
    if-eqz v3, :cond_4

    invoke-virtual {v3, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    goto :goto_3

    :cond_4
    move-object v0, v7

    :goto_3
    instance-of v3, v0, Ljava/util/Set;

    if-eqz v3, :cond_6

    instance-of v3, v0, LySPXLQfd;

    if-eqz v3, :cond_5

    instance-of v3, v0, LruJt8t;

    if-eqz v3, :cond_6

    :cond_5
    move-object v3, v0

    check-cast v3, Ljava/util/Set;

    goto :goto_4

    :cond_6
    move-object v3, v7

    :cond_7
    :goto_4
    if-eqz v3, :cond_9

    iget-object v0, p1, LPoseTrack_A9wpCYS;->EdgpIq:LffmSgA9Py;

    if-nez v0, :cond_8

    new-instance v0, LffmSgA9Py;

    iget-object v6, p1, LPoseTrack_A9wpCYS;->pCMOplmOO:LPoseTrack_tjtcvTYgF;

    invoke-direct {v0, v6}, LffmSgA9Py;-><init>(LCNz0M;)V

    iput-object v0, p1, LPoseTrack_A9wpCYS;->EdgpIq:LffmSgA9Py;

    :cond_8
    invoke-interface {v3, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    iput-boolean v4, p1, LPoseTrack_A9wpCYS;->VqSO4Lt:Z

    iput-boolean v4, p1, LPoseTrack_A9wpCYS;->YjE2wtb2:Z

    iget-object v0, p1, LPoseTrack_A9wpCYS;->ezDzCv6:LC5oBVE;

    invoke-virtual {v0}, LC5oBVE;->UgSSdblux()V

    iget-object v0, p1, LPoseTrack_A9wpCYS;->j8bBm6Bc:LC5oBVE;

    invoke-virtual {v0}, LC5oBVE;->UgSSdblux()V

    iget-object v0, p1, LPoseTrack_A9wpCYS;->Nz1TwXGk:LyCstJF;

    iget-object v6, v0, LyCstJF;->f6rOkeW:LC5oBVE;

    iget-object v8, v6, LC5oBVE;->qLct9R1Ik:Ljava/util/HashMap;

    iput-object v8, v0, LyCstJF;->l844Z:Ljava/util/HashMap;

    iget-object v6, v6, LC5oBVE;->rj2oTU:LGd97N;

    iput-object v6, v0, LyCstJF;->UgSSdblux:LGd97N;

    :cond_9
    invoke-virtual {p1, p0}, LPoseTrack_A9wpCYS;->ADIKda(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p1}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v6

    sget-object v8, LFIgRr;->f6rOkeW:Lss1;

    if-nez v0, :cond_a

    if-ne v6, v8, :cond_b

    :cond_a
    new-instance v6, LD8e8vfH;

    invoke-direct {v6, p0, v7, v5}, LD8e8vfH;-><init>(LVJuqY7Vsp;LSkjdi;I)V

    invoke-virtual {p1, v6}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_b
    check-cast v6, LHZG6iE9;

    invoke-static {p1, v6, p2}, LEffectDef_wMIEmhTEE;->HyZdy(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    invoke-virtual {p1, p0}, LPoseTrack_A9wpCYS;->ADIKda(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p1}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_c

    if-ne v6, v8, :cond_d

    :cond_c
    new-instance v6, LD8e8vfH;

    invoke-direct {v6, p0, v7, v4}, LD8e8vfH;-><init>(LVJuqY7Vsp;LSkjdi;I)V

    invoke-virtual {p1, v6}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_d
    check-cast v6, LHZG6iE9;

    invoke-static {p1, v6, p2}, LEffectDef_wMIEmhTEE;->HyZdy(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object p2, LASzoc;->f6rOkeW:LjKCVpB2J;

    invoke-virtual {p2, v3}, LjKCVpB2J;->f6rOkeW(Ljava/lang/Object;)LUI_l8wZe;

    move-result-object p2

    new-instance v0, LPoseTrack_VyPP7qkcd;

    invoke-direct {v0, p0, v2, v5}, LPoseTrack_VyPP7qkcd;-><init>(LVJuqY7Vsp;LHZG6iE9;I)V

    const p0, -0x10b420f1

    invoke-static {p0, v0, p1}, LEffectDef_ahYTF0COw;->ABtCvv(ILEevsR;LPoseTrack_A9wpCYS;)LPoseTrack_I5TUgJER;

    move-result-object p0

    const/16 v0, 0x38

    invoke-static {p2, p0, p1, v0}, LEffectDef_gFtJR2g0;->ezDzCv6(LUI_l8wZe;LHZG6iE9;LPoseTrack_A9wpCYS;I)V

    goto :goto_5

    :cond_e
    invoke-virtual {p1}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_5
    return-object v1

    :pswitch_0
    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    if-eq v0, v3, :cond_f

    move v0, v4

    goto :goto_6

    :cond_f
    move v0, v5

    :goto_6
    and-int/2addr p2, v4

    invoke-virtual {p1, p2, v0}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result p2

    if-eqz p2, :cond_10

    iget-object p0, p0, LVJuqY7Vsp;->ADIKda:LGraphics_x1Yof7A;

    invoke-static {p0, v2, p1, v5}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f6rOkeW(LGraphics_x1Yof7A;LHZG6iE9;LPoseTrack_A9wpCYS;I)V

    goto :goto_7

    :cond_10
    invoke-virtual {p1}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_7
    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
