.class public final Lcom/alluka/keyflawx/ui/ThemeColorSettingsCompose;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final renderSection(ILPoseTrack_A9wpCYS;)V
    .locals 5

    const v0, 0x4b6f5219    # 1.5684121E7f

    invoke-virtual {p1, v0}, LPoseTrack_A9wpCYS;->tGbU5au(I)LPoseTrack_A9wpCYS;

    const/4 v0, 0x1

    and-int/lit8 v1, p0, 0x1

    if-eqz p0, :cond_0

    move v2, v0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    invoke-virtual {p1, v1, v2}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v1

    if-eqz v1, :cond_4

    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->whjgU:LjKCVpB2J;

    invoke-virtual {p1, v1}, LPoseTrack_A9wpCYS;->QVd7WzeM(LGYt7G;)Ljava/lang/Object;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type android.content.Context"

    invoke-static {v1, v2}, LSpeIa36AK;->gF9zmS4(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Landroid/content/Context;

    sget-object v2, Lcom/alluka/keyflawx/ui/ThemeColorManager;->VjuiSz15:Lcom/alluka/keyflawx/ui/ThemeColorManager;

    invoke-static {v1}, Lcom/alluka/keyflawx/ui/KeyflawUiKit;->GKq38MfC(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_1

    const-string v2, "Tampilan"

    goto :goto_1

    :cond_1
    const-string v2, "Appearance"

    :goto_1
    invoke-virtual {p1}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v3

    sget-object v4, LFIgRr;->f6rOkeW:Lss1;

    if-ne v3, v4, :cond_2

    new-instance v3, LPoseTrack_I5TUgJER;

    new-instance v4, LPoseTrack_J881hOZdp;

    invoke-direct {v4, v1}, LPoseTrack_J881hOZdp;-><init>(Landroid/content/Context;)V

    const v1, 0x39e2b147

    invoke-direct {v3, v4, v0, v1}, LPoseTrack_I5TUgJER;-><init>(Ljava/lang/Object;ZI)V

    invoke-virtual {p1, v3}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    instance-of v0, v3, LPoseTrack_I5TUgJER;

    if-eqz v0, :cond_3

    move-object v0, v3

    check-cast v0, LPoseTrack_I5TUgJER;

    new-instance v4, LPoseTrack_J881hOZdp;

    invoke-direct {v4, v1}, LPoseTrack_J881hOZdp;-><init>(Landroid/content/Context;)V

    iput-object v4, v0, LPoseTrack_I5TUgJER;->QVd7WzeM:Ljava/lang/Object;

    :cond_3
    :goto_2
    const-string v0, "null cannot be cast to non-null type defpackage.I5TUgJER"

    invoke-static {v3, v0}, LSpeIa36AK;->gF9zmS4(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, LPoseTrack_I5TUgJER;

    const/16 v0, 0x30

    invoke-static {v2, v3, p1, v0}, LEffectDef_BglaSBzKQ;->QVd7WzeM(Ljava/lang/String;LPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;I)V

    goto :goto_3

    :cond_4
    invoke-virtual {p1}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_3
    invoke-virtual {p1}, LPoseTrack_A9wpCYS;->v1apS()Ld1j8kzvbl;

    move-result-object p1

    if-eqz p1, :cond_5

    new-instance v0, LPoseTrack_megf4RcPAy;

    invoke-direct {v0, p0}, LPoseTrack_megf4RcPAy;-><init>(I)V

    iput-object v0, p1, Ld1j8kzvbl;->ul9uLJUM:LHZG6iE9;

    :cond_5
    return-void
.end method
