.class Ldev/palettelab/PaletteLabPanel$15;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel;->buildDiscover()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/palettelab/PaletteLabPanel;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel;)V
    .registers 2

    .prologue
    .line 475
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$15;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .prologue
    .line 475
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$15;->this$0:Ldev/palettelab/PaletteLabPanel;

    const/16 v1, 0x3c

    # += operator for: Ldev/palettelab/PaletteLabPanel;->shown:I
    invoke-static {v0, v1}, Ldev/palettelab/PaletteLabPanel;->access$1812(Ldev/palettelab/PaletteLabPanel;I)I

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$15;->this$0:Ldev/palettelab/PaletteLabPanel;

    # invokes: Ldev/palettelab/PaletteLabPanel;->refreshDiscover()V
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$1900(Ldev/palettelab/PaletteLabPanel;)V

    return-void
.end method
