.class public final Lnp6HaGGA;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:LPoseTrack_I5TUgJER;

.field public final synthetic ADIKda:I


# direct methods
.method public synthetic constructor <init>(LPoseTrack_I5TUgJER;I)V
    .locals 0

    iput p2, p0, Lnp6HaGGA;->ADIKda:I

    iput-object p1, p0, Lnp6HaGGA;->AAWjF6fH:LPoseTrack_I5TUgJER;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, Lnp6HaGGA;->ADIKda:I

    sget-object v1, LRHta768t;->f6rOkeW:LRHta768t;

    const/4 v2, 0x6

    iget-object p0, p0, Lnp6HaGGA;->AAWjF6fH:LPoseTrack_I5TUgJER;

    const/4 v3, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x1

    packed-switch v0, :pswitch_data_0

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    if-eq v0, v4, :cond_0

    move v3, v5

    :cond_0
    and-int/2addr p2, v5

    invoke-virtual {p1, p2, v3}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result p2

    if-eqz p2, :cond_1

    sget-object p2, LPoseTrack_vP85tRaL;->f6rOkeW:LPoseTrack_vP85tRaL;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {p0, p2, p1, v0}, LPoseTrack_I5TUgJER;->whjgU(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_0
    return-object v1

    :pswitch_0
    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    if-eq v0, v4, :cond_2

    move v0, v5

    goto :goto_1

    :cond_2
    move v0, v3

    :goto_1
    and-int/2addr p2, v5

    invoke-virtual {p1, p2, v0}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result p2

    if-eqz p2, :cond_6

    sget-object p2, LEffectDef_kpF3wsvz;->ezDzCv6:LgLNyYS;

    sget-object v0, LDepthMeshTextureRenderer;->LjzdkTaiR:LNcUaWNd;

    invoke-static {p2, v0, p1, v3}, Lf5wae;->f6rOkeW(LsatMbpofb;LNcUaWNd;LPoseTrack_A9wpCYS;I)LuTZMx;

    move-result-object p2

    invoke-static {p1}, LTimeline_lEaEuxc;->YjE2wtb2(LPoseTrack_A9wpCYS;)I

    move-result v0

    invoke-virtual {p1}, LPoseTrack_A9wpCYS;->yzolvGg()LSLvc5Mh;

    move-result-object v3

    sget-object v4, LAg92vGOx1;->f6rOkeW:LAg92vGOx1;

    invoke-static {p1, v4}, LEffectDef_wMIEmhTEE;->hnbcH(LPoseTrack_A9wpCYS;LxxxBs8;)LxxxBs8;

    move-result-object v4

    sget-object v6, LmsyZfDThs;->whjgU:LaeKBw8qF;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, LaeKBw8qF;->whjgU:LKJ6awnFR5;

    invoke-virtual {p1}, LPoseTrack_A9wpCYS;->WfEYtijf()V

    iget-boolean v7, p1, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-eqz v7, :cond_3

    invoke-virtual {p1, v6}, LPoseTrack_A9wpCYS;->ETXmI(LOeH2scV0n;)V

    goto :goto_2

    :cond_3
    invoke-virtual {p1}, LPoseTrack_A9wpCYS;->tbvUv()V

    :goto_2
    sget-object v6, LaeKBw8qF;->UgSSdblux:LPoseTrack_B4nhmkOZi;

    invoke-static {p1, v6, p2}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object p2, LaeKBw8qF;->l844Z:LPoseTrack_B4nhmkOZi;

    invoke-static {p1, p2, v3}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object p2, LaeKBw8qF;->HFMOOd6dn:LPoseTrack_B4nhmkOZi;

    iget-boolean v3, p1, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-nez v3, :cond_4

    invoke-virtual {p1}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v3, v6}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5

    :cond_4
    invoke-static {v0, p1, v0, p2}, Lv9PYFr2V;->rGxYDgGQl(ILPoseTrack_A9wpCYS;ILPoseTrack_B4nhmkOZi;)V

    :cond_5
    sget-object p2, LaeKBw8qF;->ul9uLJUM:LPoseTrack_B4nhmkOZi;

    invoke-static {p1, p2, v4}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object p2, LPoseTrack_jmuqr;->f6rOkeW:LPoseTrack_jmuqr;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {p0, p2, p1, v0}, LPoseTrack_I5TUgJER;->whjgU(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1, v5}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    goto :goto_3

    :cond_6
    invoke-virtual {p1}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_3
    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
