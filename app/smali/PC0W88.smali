.class public final LPC0W88;
.super Lml5g8EE;
.source "SourceFile"

# interfaces
.implements LGDlMcAC;


# instance fields
.field public synthetic AAWjF6fH:LXaeDjnlqw;

.field public final synthetic ADIKda:I

.field public final synthetic ETXmI:LGraphics_uIY5Upc;

.field public final synthetic LyrUgTu:LDataModel_EyVXRY;

.field public synthetic QVd7WzeM:J

.field public final synthetic wZgCypW:Ljava/lang/Object;

.field public final synthetic yzolvGg:J


# direct methods
.method public constructor <init>(JLGraphics_uIY5Upc;LMpAp3zo;LDataModel_EyVXRY;LSkjdi;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LPC0W88;->ADIKda:I

    iput-wide p1, p0, LPC0W88;->yzolvGg:J

    iput-object p3, p0, LPC0W88;->ETXmI:LGraphics_uIY5Upc;

    iput-object p4, p0, LPC0W88;->wZgCypW:Ljava/lang/Object;

    iput-object p5, p0, LPC0W88;->LyrUgTu:LDataModel_EyVXRY;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p6}, Lml5g8EE;-><init>(ILSkjdi;)V

    return-void
.end method

.method public constructor <init>(LGraphics_uIY5Upc;Ljava/lang/String;JLDataModel_EyVXRY;LSkjdi;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LPC0W88;->ADIKda:I

    .line 16
    iput-object p1, p0, LPC0W88;->ETXmI:LGraphics_uIY5Upc;

    iput-object p2, p0, LPC0W88;->wZgCypW:Ljava/lang/Object;

    iput-wide p3, p0, LPC0W88;->yzolvGg:J

    iput-object p5, p0, LPC0W88;->LyrUgTu:LDataModel_EyVXRY;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p6}, Lml5g8EE;-><init>(ILSkjdi;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, LPC0W88;->ADIKda:I

    iget-object v1, p0, LPC0W88;->LyrUgTu:LDataModel_EyVXRY;

    sget-object v2, LRHta768t;->f6rOkeW:LRHta768t;

    iget-wide v3, p0, LPC0W88;->yzolvGg:J

    iget-object v5, p0, LPC0W88;->wZgCypW:Ljava/lang/Object;

    iget-object v6, p0, LPC0W88;->ETXmI:LGraphics_uIY5Upc;

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LPC0W88;->AAWjF6fH:LXaeDjnlqw;

    iget-wide v7, p0, LPC0W88;->QVd7WzeM:J

    invoke-static {p1}, LUI_s6jImW7A;->rGxYDgGQl(Ljava/lang/Object;)V

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v6, v5, v0, v7, v8}, LGraphics_uIY5Upc;->HFMOOd6dn(Ljava/lang/String;LXaeDjnlqw;J)V

    invoke-static {v7, v8, v3, v4}, LEffectDef_swMCD5Wa;->wG8XtF(JJ)Z

    move-result p0

    if-nez p0, :cond_0

    return-object v2

    :cond_0
    new-instance p0, Ljava/lang/Long;

    invoke-direct {p0, v7, v8}, Ljava/lang/Long;-><init>(J)V

    iput-object p0, v1, LDataModel_EyVXRY;->ADIKda:Ljava/lang/Object;

    new-instance p0, Ld1bFw6BF;

    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    throw p0

    :pswitch_0
    iget-object v0, p0, LPC0W88;->AAWjF6fH:LXaeDjnlqw;

    iget-wide v7, p0, LPC0W88;->QVd7WzeM:J

    invoke-static {p1}, LUI_s6jImW7A;->rGxYDgGQl(Ljava/lang/Object;)V

    cmp-long p0, v7, v3

    if-nez p0, :cond_1

    check-cast v5, LMpAp3zo;

    iget-object p0, v5, LMpAp3zo;->f6rOkeW:Ljava/lang/String;

    invoke-virtual {v6, p0, v0, v7, v8}, LGraphics_uIY5Upc;->HFMOOd6dn(Ljava/lang/String;LXaeDjnlqw;J)V

    iput-object v0, v1, LDataModel_EyVXRY;->ADIKda:Ljava/lang/Object;

    :cond_1
    return-object v2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final whjgU(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget v0, p0, LPC0W88;->ADIKda:I

    sget-object v1, LRHta768t;->f6rOkeW:LRHta768t;

    iget-object v2, p0, LPC0W88;->wZgCypW:Ljava/lang/Object;

    check-cast p1, LXaeDjnlqw;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    move-object v11, p3

    check-cast v11, LSkjdi;

    packed-switch v0, :pswitch_data_0

    new-instance v5, LPC0W88;

    move-object v7, v2

    check-cast v7, Ljava/lang/String;

    iget-wide v8, p0, LPC0W88;->yzolvGg:J

    iget-object v10, p0, LPC0W88;->LyrUgTu:LDataModel_EyVXRY;

    iget-object v6, p0, LPC0W88;->ETXmI:LGraphics_uIY5Upc;

    invoke-direct/range {v5 .. v11}, LPC0W88;-><init>(LGraphics_uIY5Upc;Ljava/lang/String;JLDataModel_EyVXRY;LSkjdi;)V

    iput-object p1, v5, LPC0W88;->AAWjF6fH:LXaeDjnlqw;

    iput-wide v3, v5, LPC0W88;->QVd7WzeM:J

    invoke-virtual {v5, v1}, LPC0W88;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1

    :pswitch_0
    new-instance v5, LPC0W88;

    move-object v9, v2

    check-cast v9, LMpAp3zo;

    iget-object v10, p0, LPC0W88;->LyrUgTu:LDataModel_EyVXRY;

    iget-wide v6, p0, LPC0W88;->yzolvGg:J

    iget-object v8, p0, LPC0W88;->ETXmI:LGraphics_uIY5Upc;

    invoke-direct/range {v5 .. v11}, LPC0W88;-><init>(JLGraphics_uIY5Upc;LMpAp3zo;LDataModel_EyVXRY;LSkjdi;)V

    iput-object p1, v5, LPC0W88;->AAWjF6fH:LXaeDjnlqw;

    iput-wide v3, v5, LPC0W88;->QVd7WzeM:J

    invoke-virtual {v5, v1}, LPC0W88;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
