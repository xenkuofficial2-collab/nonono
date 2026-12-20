.class public final LgwaE8Jhc2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f6rOkeW:LAds_rg0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LAds_rg0;

    const/4 v1, 0x6

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LAds_rg0;-><init>(IZ)V

    invoke-static {}, LnJkLoz;->ul9uLJUM()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, LAds_rg0;->K9OlLG()Lde0C1i;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iput-object v1, v0, LAds_rg0;->AAWjF6fH:Ljava/lang/Object;

    sput-object v0, LgwaE8Jhc2;->f6rOkeW:LAds_rg0;

    return-void
.end method
